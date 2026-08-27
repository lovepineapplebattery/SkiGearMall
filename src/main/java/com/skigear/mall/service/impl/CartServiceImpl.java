package com.skigear.mall.service.impl;

import com.skigear.mall.dto.CartRequest;
import com.skigear.mall.entity.Product;
import com.skigear.mall.entity.ShoppingCart;
import com.skigear.mall.exception.BusinessException;
import com.skigear.mall.mapper.CartMapper;
import com.skigear.mall.mapper.ProductMapper;
import com.skigear.mall.service.CartService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CartServiceImpl implements CartService {
    private final CartMapper cartMapper;
    private final ProductMapper productMapper;

    public CartServiceImpl(CartMapper cartMapper, ProductMapper productMapper) {
        this.cartMapper = cartMapper;
        this.productMapper = productMapper;
    }

    @Override
    public List<ShoppingCart> list(Long userId) {
        return cartMapper.listByUserId(userId);
    }

    @Override
    public void add(Long userId, CartRequest request) {
        Product product = productMapper.findById(request.getProductId());
        if (product == null || product.getStatus() == 0) {
            throw new BusinessException(404, "商品不存在或已下架");
        }
        ShoppingCart existing = cartMapper.findByUserAndProduct(userId, request.getProductId());
        int quantity = request.getQuantity() + (existing == null ? 0 : existing.getQuantity());
        if (quantity > product.getStock()) {
            throw new BusinessException("商品库存不足");
        }
        if (existing == null) {
            ShoppingCart cart = new ShoppingCart();
            cart.setUserId(userId);
            cart.setProductId(request.getProductId());
            cart.setQuantity(request.getQuantity());
            cartMapper.insert(cart);
        } else {
            cartMapper.updateQuantity(existing.getId(), userId, quantity);
        }
    }

    @Override
    public void update(Long userId, Long id, Integer quantity) {
        ShoppingCart cart = cartMapper.findById(id);
        if (cart == null || !userId.equals(cart.getUserId())) {
            throw new BusinessException(404, "购物车商品不存在");
        }
        Product product = productMapper.findById(cart.getProductId());
        if (product == null || quantity > product.getStock()) {
            throw new BusinessException("商品库存不足");
        }
        cartMapper.updateQuantity(id, userId, quantity);
    }

    @Override
    public void delete(Long userId, Long id) {
        if (cartMapper.delete(id, userId) == 0) {
            throw new BusinessException(404, "购物车商品不存在");
        }
    }

    @Override
    public void updateSelected(Long userId, Long id, Integer selected) {
        if (selected == null || (selected != 0 && selected != 1) || cartMapper.updateSelected(id, userId, selected) == 0) {
            throw new BusinessException("购物车选中状态不合法或商品不存在");
        }
    }
}
