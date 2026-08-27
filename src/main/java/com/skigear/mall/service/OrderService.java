package com.skigear.mall.service;

import com.skigear.mall.dto.CreateOrderRequest;
import com.skigear.mall.entity.OrderInfo;

import java.util.List;

public interface OrderService {
    OrderInfo create(Long userId, CreateOrderRequest request);

    List<OrderInfo> list(Long userId);

    OrderInfo detail(Long userId, Long id);

    void pay(Long userId, Long id);

    void cancel(Long userId, Long id);

    void confirmReceive(Long userId, Long id);
}
