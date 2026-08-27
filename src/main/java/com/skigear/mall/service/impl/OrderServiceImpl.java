package com.skigear.mall.service.impl;

import com.skigear.mall.common.Constants;
import com.skigear.mall.dto.CreateOrderRequest;
import com.skigear.mall.entity.*;
import com.skigear.mall.exception.BusinessException;
import com.skigear.mall.mapper.*;
import com.skigear.mall.service.OrderService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.UUID;

@Service
public class OrderServiceImpl implements OrderService {
    private final OrderMapper orderMapper;
    private final CartMapper cartMapper;
    private final AddressMapper addressMapper;
    private final ProductMapper productMapper;

    public OrderServiceImpl(OrderMapper orderMapper, CartMapper cartMapper,
                            AddressMapper addressMapper, ProductMapper productMapper) {
        this.orderMapper = orderMapper;
        this.cartMapper = cartMapper;
        this.addressMapper = addressMapper;
        this.productMapper = productMapper;
    }

    @Override
    @Transactional
    public OrderInfo create(Long userId, CreateOrderRequest request) {
        UserAddress address = addressMapper.findById(request.getAddressId(), userId);
        if (address == null) {
            throw new BusinessException(404, "收货地址不存在");
        }
        List<ShoppingCart> carts = cartMapper.listByUserId(userId).stream()
                .filter(item -> Integer.valueOf(1).equals(item.getSelected()))
                .toList();
        if (carts.isEmpty()) {
            throw new BusinessException("购物车没有选中的商品");
        }

        BigDecimal total = BigDecimal.ZERO;
        List<Product> products = new java.util.ArrayList<>();
        for (ShoppingCart cart : carts) {
            Product product = productMapper.findById(cart.getProductId());
            if (product == null || product.getStatus() != Constants.PRODUCT_ON || product.getStock() < cart.getQuantity()) {
                throw new BusinessException("商品库存不足或已下架：" + cart.getProductName());
            }
            products.add(product);
            total = total.add(product.getPrice().multiply(BigDecimal.valueOf(cart.getQuantity())));
        }

        OrderInfo order = new OrderInfo();
        String orderNo = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"))
                + UUID.randomUUID().toString().replace("-", "").substring(0, 6);
        order.setOrderNo(orderNo);
        order.setUserId(userId);
        order.setAddressId(address.getId());
        order.setStatus(Constants.ORDER_PENDING_PAY);
        order.setTotalAmount(total);
        order.setPayAmount(total);
        order.setReceiverName(address.getReceiverName());
        order.setReceiverPhone(address.getReceiverPhone());
        order.setReceiverAddress(address.getProvince() + address.getCity() + address.getDistrict() + address.getDetailAddress());

        orderMapper.insertOrder(order);
        for (int i = 0; i < carts.size(); i++) {
            ShoppingCart cart = carts.get(i);
            Product product = products.get(i);
            if (productMapper.decreaseStock(product.getId(), cart.getQuantity()) == 0) {
                throw new BusinessException("商品库存不足：" + product.getName());
            }
            BigDecimal itemTotal = product.getPrice().multiply(BigDecimal.valueOf(cart.getQuantity()));
            OrderItem item = new OrderItem();
            item.setOrderId(order.getId());
            item.setOrderNo(orderNo);
            item.setProductId(product.getId());
            item.setProductName(product.getName());
            item.setProductImage(product.getMainImage());
            item.setProductPrice(product.getPrice());
            item.setQuantity(cart.getQuantity());
            item.setTotalPrice(itemTotal);
            orderMapper.insertItem(item);
        }
        cartMapper.deleteOrderedItems(userId, order.getId());
        return detail(userId, order.getId());
    }

    @Override
    public List<OrderInfo> list(Long userId) {
        return orderMapper.listByUserId(userId);
    }

    @Override
    public OrderInfo detail(Long userId, Long id) {
        OrderInfo order = orderMapper.findById(id, userId);
        if (order == null) {
            throw new BusinessException(404, "订单不存在");
        }
        order.setItems(orderMapper.listItems(id));
        return order;
    }

    @Override
    public void pay(Long userId, Long id) {
        if (orderMapper.pay(id, userId) == 0) {
            throw new BusinessException("订单状态不允许支付");
        }
    }

    @Override
    @Transactional
    public void cancel(Long userId, Long id) {
        OrderInfo order = detail(userId, id);
        if (orderMapper.cancel(id, userId) == 0) {
            throw new BusinessException("订单状态不允许取消");
        }
        for (OrderItem item : order.getItems()) {
            productMapper.increaseStock(item.getProductId(), item.getQuantity());
        }
    }

    @Override
    public void confirmReceive(Long userId, Long id) {
        if (orderMapper.confirmReceive(id, userId) == 0) {
            throw new BusinessException("订单状态不允许确认收货");
        }
    }
}
