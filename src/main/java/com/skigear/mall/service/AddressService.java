package com.skigear.mall.service;

import com.skigear.mall.dto.AddressRequest;
import com.skigear.mall.entity.UserAddress;

import java.util.List;

public interface AddressService {
    List<UserAddress> list(Long userId);

    void save(Long userId, AddressRequest request);

    void update(Long userId, Long id, AddressRequest request);

    void delete(Long userId, Long id);

    UserAddress get(Long userId, Long id);

    void setDefault(Long userId, Long id);
}
