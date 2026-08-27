package com.skigear.mall.service.impl;

import com.skigear.mall.dto.AddressRequest;
import com.skigear.mall.entity.UserAddress;
import com.skigear.mall.exception.BusinessException;
import com.skigear.mall.mapper.AddressMapper;
import com.skigear.mall.service.AddressService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AddressServiceImpl implements AddressService {
    private final AddressMapper addressMapper;

    public AddressServiceImpl(AddressMapper addressMapper) {
        this.addressMapper = addressMapper;
    }

    @Override
    public List<UserAddress> list(Long userId) {
        return addressMapper.listByUserId(userId);
    }

    @Override
    public void save(Long userId, AddressRequest request) {
        UserAddress address = convert(userId, null, request);
        if (Integer.valueOf(1).equals(address.getIsDefault())) {
            addressMapper.clearDefault(userId);
        }
        addressMapper.insert(address);
    }

    @Override
    public void update(Long userId, Long id, AddressRequest request) {
        if (addressMapper.findById(id, userId) == null) {
            throw new BusinessException(404, "收货地址不存在");
        }
        UserAddress address = convert(userId, id, request);
        if (Integer.valueOf(1).equals(address.getIsDefault())) {
            addressMapper.clearDefault(userId);
        }
        addressMapper.update(address);
    }

    @Override
    public void delete(Long userId, Long id) {
        if (addressMapper.delete(id, userId) == 0) {
            throw new BusinessException(404, "收货地址不存在");
        }
    }

    @Override
    public UserAddress get(Long userId, Long id) {
        UserAddress address = addressMapper.findById(id, userId);
        if (address == null) {
            throw new BusinessException(404, "收货地址不存在");
        }
        return address;
    }

    @Override
    public void setDefault(Long userId, Long id) {
        if (addressMapper.findById(id, userId) == null) {
            throw new BusinessException(404, "收货地址不存在");
        }
        addressMapper.clearDefault(userId);
        addressMapper.setDefault(id, userId);
    }

    private UserAddress convert(Long userId, Long id, AddressRequest request) {
        UserAddress address = new UserAddress();
        address.setId(id);
        address.setUserId(userId);
        address.setReceiverName(request.getReceiverName());
        address.setReceiverPhone(request.getReceiverPhone());
        address.setProvince(request.getProvince());
        address.setCity(request.getCity());
        address.setDistrict(request.getDistrict());
        address.setDetailAddress(request.getDetailAddress());
        address.setIsDefault(request.getIsDefault() == null ? 0 : request.getIsDefault());
        return address;
    }
}
