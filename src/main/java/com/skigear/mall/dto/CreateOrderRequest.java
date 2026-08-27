package com.skigear.mall.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreateOrderRequest {
    @NotNull(message = "收货地址不能为空")
    private Long addressId;
}
