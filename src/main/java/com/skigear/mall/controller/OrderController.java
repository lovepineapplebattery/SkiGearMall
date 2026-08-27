package com.skigear.mall.controller;

import com.skigear.mall.common.Result;
import com.skigear.mall.config.UserContext;
import com.skigear.mall.dto.CreateOrderRequest;
import com.skigear.mall.entity.OrderInfo;
import com.skigear.mall.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public Result<OrderInfo> create(@Valid @RequestBody CreateOrderRequest request) {
        return Result.success(orderService.create(UserContext.getUserId(), request));
    }

    @GetMapping
    public Result<?> list() {
        return Result.success(orderService.list(UserContext.getUserId()));
    }

    @GetMapping("/{id}")
    public Result<OrderInfo> detail(@PathVariable Long id) {
        return Result.success(orderService.detail(UserContext.getUserId(), id));
    }

    @PutMapping("/{id}/pay")
    public Result<Void> pay(@PathVariable Long id) {
        orderService.pay(UserContext.getUserId(), id);
        return Result.success();
    }

    @PutMapping("/{id}/cancel")
    public Result<Void> cancel(@PathVariable Long id) {
        orderService.cancel(UserContext.getUserId(), id);
        return Result.success();
    }

    @PutMapping("/{id}/receive")
    public Result<Void> confirmReceive(@PathVariable Long id) {
        orderService.confirmReceive(UserContext.getUserId(), id);
        return Result.success();
    }
}
