package com.skigear.mall.service.impl;

import com.skigear.mall.common.Constants;
import com.skigear.mall.dto.LoginRequest;
import com.skigear.mall.dto.RegisterRequest;
import com.skigear.mall.entity.SysUser;
import com.skigear.mall.exception.BusinessException;
import com.skigear.mall.mapper.SysUserMapper;
import com.skigear.mall.service.UserService;
import com.skigear.mall.util.JwtUtil;
import com.skigear.mall.vo.LoginVO;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service
public class UserServiceImpl implements UserService {
    private final SysUserMapper userMapper;
    private final JwtUtil jwtUtil;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public UserServiceImpl(SysUserMapper userMapper, JwtUtil jwtUtil) {
        this.userMapper = userMapper;
        this.jwtUtil = jwtUtil;
    }

    @Override
    public LoginVO login(LoginRequest request, boolean adminOnly) {
        SysUser user = userMapper.findByUsername(request.getUsername());
        if (user == null || !passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new BusinessException(401, "用户名或密码错误");
        }
        if (user.getStatus() != Constants.STATUS_ENABLED) {
            throw new BusinessException(403, "账号已被禁用");
        }
        if (adminOnly && user.getRole() != Constants.ROLE_ADMIN) {
            throw new BusinessException(403, "无后台访问权限");
        }
        String token = jwtUtil.generateToken(user.getId(), user.getUsername(), user.getRole());
        return new LoginVO(token, user.getId(), user.getUsername(), user.getRole());
    }

    @Override
    public void register(RegisterRequest request) {
        if (userMapper.findByUsername(request.getUsername()) != null) {
            throw new BusinessException("用户名已存在");
        }
        SysUser user = new SysUser();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setPhone(request.getPhone());
        user.setEmail(request.getEmail());
        user.setRole(Constants.ROLE_USER);
        user.setStatus(Constants.STATUS_ENABLED);
        userMapper.insert(user);
    }

    @Override
    public SysUser profile(Long userId) {
        SysUser user = userMapper.findById(userId);
        if (user == null) {
            throw new BusinessException(404, "用户不存在");
        }
        user.setPassword(null);
        return user;
    }

    @Override
    public void updateProfile(Long userId, SysUser request) {
        if (!StringUtils.hasText(request.getPhone()) && !StringUtils.hasText(request.getEmail())) {
            throw new BusinessException("至少填写手机号或邮箱");
        }
        request.setId(userId);
        userMapper.updateProfile(request);
    }
}
