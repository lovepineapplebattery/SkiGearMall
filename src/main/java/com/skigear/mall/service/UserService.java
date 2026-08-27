package com.skigear.mall.service;

import com.skigear.mall.dto.LoginRequest;
import com.skigear.mall.dto.RegisterRequest;
import com.skigear.mall.entity.SysUser;
import com.skigear.mall.vo.LoginVO;

public interface UserService {
    LoginVO login(LoginRequest request, boolean adminOnly);

    void register(RegisterRequest request);

    SysUser profile(Long userId);

    void updateProfile(Long userId, SysUser request);
}
