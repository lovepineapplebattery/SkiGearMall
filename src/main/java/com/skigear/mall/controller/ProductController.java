package com.skigear.mall.controller;

import com.skigear.mall.common.Result;
import com.skigear.mall.dto.ProductQuery;
import com.skigear.mall.entity.Product;
import com.skigear.mall.service.ProductService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public Result<?> page(ProductQuery query) {
        return Result.success(productService.page(query));
    }

    @GetMapping("/{id}")
    public Result<Product> detail(@PathVariable Long id) {
        return Result.success(productService.findById(id));
    }
}
