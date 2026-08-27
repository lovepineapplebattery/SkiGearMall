package com.skigear.mall.entity;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ProductCategory {
    private Long id;
    private String name;
    private Integer sortOrder;
    private Integer status;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
