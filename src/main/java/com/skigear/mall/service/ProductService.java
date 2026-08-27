package com.skigear.mall.service;

import com.skigear.mall.common.PageResult;
import com.skigear.mall.dto.ProductQuery;
import com.skigear.mall.entity.Product;

public interface ProductService {
    PageResult<Product> page(ProductQuery query);

    Product findById(Long id);

    void save(Product product);

    void update(Product product);

    void updateStatus(Long id, Integer status);
}
