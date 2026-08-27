package com.skigear.mall.controller;

import com.skigear.mall.common.Constants;
import com.skigear.mall.common.Result;
import com.skigear.mall.entity.Product;
import com.skigear.mall.entity.ProductCategory;
import com.skigear.mall.entity.OrderInfo;
import com.skigear.mall.entity.SysUser;
import com.skigear.mall.mapper.CategoryMapper;
import com.skigear.mall.mapper.OrderMapper;
import com.skigear.mall.mapper.ProductMapper;
import com.skigear.mall.mapper.SysUserMapper;
import com.skigear.mall.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
public class AdminController {
    private final ProductService productService;
    private final ProductMapper productMapper;
    private final CategoryMapper categoryMapper;
    private final OrderMapper orderMapper;
    private final SysUserMapper userMapper;

    public AdminController(ProductService productService, ProductMapper productMapper, CategoryMapper categoryMapper,
                            OrderMapper orderMapper, SysUserMapper userMapper) {
        this.productService = productService;
        this.productMapper = productMapper;
        this.categoryMapper = categoryMapper;
        this.orderMapper = orderMapper;
        this.userMapper = userMapper;
    }

    @GetMapping("/products")
    public Result<?> products() {
        return Result.success(productMapper.listAll());
    }

    @GetMapping("/products/{id}")
    public Result<Product> product(@PathVariable Long id) {
        return Result.success(productService.findById(id));
    }

    @PostMapping("/products")
    public Result<Void> saveProduct(@Valid @RequestBody Product product) {
        productService.save(product);
        return Result.success();
    }

    @PutMapping("/products/{id}")
    public Result<Void> updateProduct(@PathVariable Long id, @RequestBody Product product) {
        product.setId(id);
        productService.update(product);
        return Result.success();
    }

    @PutMapping("/products/{id}/status")
    public Result<Void> updateProductStatus(@PathVariable Long id, @RequestParam Integer status) {
        if (status == null || (status != Constants.PRODUCT_ON && status != Constants.PRODUCT_OFF)) {
            throw new IllegalArgumentException("商品状态不合法");
        }
        productService.updateStatus(id, status);
        return Result.success();
    }

    @DeleteMapping("/products/{id}")
    public Result<Void> deleteProduct(@PathVariable Long id) {
        if (productMapper.delete(id) == 0) {
            throw new IllegalArgumentException("商品不存在");
        }
        return Result.success();
    }

    @GetMapping("/categories")
    public Result<?> categories() {
        return Result.success(categoryMapper.listAll());
    }

    @PostMapping("/categories")
    public Result<Void> saveCategory(@RequestBody ProductCategory category) {
        category.setStatus(category.getStatus() == null ? 1 : category.getStatus());
        category.setSortOrder(category.getSortOrder() == null ? 0 : category.getSortOrder());
        categoryMapper.insert(category);
        return Result.success();
    }

    @PutMapping("/categories/{id}")
    public Result<Void> updateCategory(@PathVariable Long id, @RequestBody ProductCategory category) {
        category.setId(id);
        categoryMapper.update(category);
        return Result.success();
    }

    @DeleteMapping("/categories/{id}")
    public Result<Void> deleteCategory(@PathVariable Long id) {
        categoryMapper.delete(id);
        return Result.success();
    }

    @GetMapping("/orders")
    public Result<?> orders() {
        return Result.success(orderMapper.listAll());
    }

    @GetMapping("/orders/{id}")
    public Result<OrderInfo> order(@PathVariable Long id) {
        OrderInfo order = orderMapper.findByIdAdmin(id);
        if (order == null) {
            throw new IllegalArgumentException("订单不存在");
        }
        order.setItems(orderMapper.listItems(id));
        return Result.success(order);
    }

    @PutMapping("/orders/{id}/ship")
    public Result<Void> ship(@PathVariable Long id) {
        if (orderMapper.ship(id) == 0) {
            throw new IllegalArgumentException("订单状态不允许发货");
        }
        return Result.success();
    }

    @GetMapping("/users")
    public Result<?> users() {
        return Result.success(userMapper.listAll());
    }

    @PutMapping("/users/{id}/status")
    public Result<Void> updateUserStatus(@PathVariable Long id, @RequestParam Integer status) {
        if (status == null || (status != 0 && status != 1) || userMapper.updateStatus(id, status) == 0) {
            throw new IllegalArgumentException("用户状态不合法或用户不存在");
        }
        return Result.success();
    }
}
