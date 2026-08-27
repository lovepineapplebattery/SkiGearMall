package com.skigear.mall.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class ProductQuery {
    private String keyword;
    private Long categoryId;
    private BigDecimal minPrice;
    private BigDecimal maxPrice;
    private Integer pageNum = 1;
    private Integer pageSize = 10;
}
