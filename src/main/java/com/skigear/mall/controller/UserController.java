package com.skigear.mall.controller;

import com.skigear.mall.common.Result;
import com.skigear.mall.config.UserContext;
import com.skigear.mall.dto.LoginRequest;
import com.skigear.mall.dto.RegisterRequest;
import com.skigear.mall.entity.SysUser;
import com.skigear.mall.service.UserService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/login")
    public Result<?> login(@Valid @RequestBody LoginRequest request) {
        return Result.success(userService.login(request, false));
    }

    @PostMapping("/register")
    public Result<Void> register(@Valid @RequestBody RegisterRequest request) {
        userService.register(request);
        return Result.success();
    }

    @GetMapping("/profile")
    public Result<SysUser> profile() {
        return Result.success(userService.profile(UserContext.getUserId()));
    }

    @PutMapping("/profile")
    public Result<Void> updateProfile(@RequestBody SysUser request) {
        userService.updateProfile(UserContext.getUserId(), request);
        return Result.success();
    }
}
