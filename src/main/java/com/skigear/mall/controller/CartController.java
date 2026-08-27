package com.skigear.mall.controller;

import com.skigear.mall.common.Result;
import com.skigear.mall.config.UserContext;
import com.skigear.mall.dto.CartRequest;
import com.skigear.mall.service.CartService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cart")
public class CartController {
    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    @GetMapping
    public Result<?> list() {
        return Result.success(cartService.list(UserContext.getUserId()));
    }

    @PostMapping
    public Result<Void> add(@Valid @RequestBody CartRequest request) {
        cartService.add(UserContext.getUserId(), request);
        return Result.success();
    }

    @PutMapping("/{id}")
    public Result<Void> update(@PathVariable Long id, @RequestParam @Min(1) Integer quantity) {
        cartService.update(UserContext.getUserId(), id, quantity);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        cartService.delete(UserContext.getUserId(), id);
        return Result.success();
    }

    @PutMapping("/{id}/selected")
    public Result<Void> updateSelected(@PathVariable Long id, @RequestParam Integer selected) {
        cartService.updateSelected(UserContext.getUserId(), id, selected);
        return Result.success();
    }
}
