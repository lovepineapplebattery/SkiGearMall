package com.skigear.mall.service;

import com.skigear.mall.dto.CartRequest;
import com.skigear.mall.entity.ShoppingCart;

import java.util.List;

public interface CartService {
    List<ShoppingCart> list(Long userId);

    void add(Long userId, CartRequest request);

    void update(Long userId, Long id, Integer quantity);

    void delete(Long userId, Long id);

    void updateSelected(Long userId, Long id, Integer selected);
}
