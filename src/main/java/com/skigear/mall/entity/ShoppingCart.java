package com.skigear.mall.entity;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ShoppingCart {
    private Long id;
    private Long userId;
    private Long productId;
    private String productName;
    private String productImage;
    private java.math.BigDecimal productPrice;
    private Integer quantity;
    private Integer selected;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
