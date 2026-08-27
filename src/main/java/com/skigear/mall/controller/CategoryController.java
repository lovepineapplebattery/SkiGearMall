package com.skigear.mall.controller;

import com.skigear.mall.common.Result;
import com.skigear.mall.entity.ProductCategory;
import com.skigear.mall.mapper.CategoryMapper;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {
    private final CategoryMapper categoryMapper;

    public CategoryController(CategoryMapper categoryMapper) {
        this.categoryMapper = categoryMapper;
    }

    @GetMapping
    public Result<?> list() {
        return Result.success(categoryMapper.listEnabled());
    }
}
