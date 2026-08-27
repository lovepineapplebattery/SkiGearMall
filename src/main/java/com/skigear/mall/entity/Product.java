package com.skigear.mall.entity;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class Product {
    private Long id;
    private Long categoryId;
    private String categoryName;
    private String name;
    private String brand;
    private BigDecimal price;
    private Integer stock;
    private Integer sales;
    private String mainImage;
    private String description;
    private String specification;
    private String targetUser;
    private Integer status;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
