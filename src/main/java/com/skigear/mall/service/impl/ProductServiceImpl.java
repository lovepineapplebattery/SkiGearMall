package com.skigear.mall.service.impl;

import com.skigear.mall.common.PageResult;
import com.skigear.mall.dto.ProductQuery;
import com.skigear.mall.entity.Product;
import com.skigear.mall.exception.BusinessException;
import com.skigear.mall.mapper.ProductMapper;
import com.skigear.mall.service.ProductService;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {
    private final ProductMapper productMapper;

    public ProductServiceImpl(ProductMapper productMapper) {
        this.productMapper = productMapper;
    }

    @Override
    public PageResult<Product> page(ProductQuery query) {
        int pageNum = query.getPageNum() == null || query.getPageNum() < 1 ? 1 : query.getPageNum();
        int pageSize = query.getPageSize() == null || query.getPageSize() < 1 ? 10 : Math.min(query.getPageSize(), 50);
        int offset = (pageNum - 1) * pageSize;
        List<Product> records = productMapper.page(query.getKeyword(), query.getCategoryId(),
                query.getMinPrice(), query.getMaxPrice(), offset, pageSize);
        long total = productMapper.count(query.getKeyword(), query.getCategoryId(),
                query.getMinPrice(), query.getMaxPrice());
        return new PageResult<>(records, total, pageNum, pageSize);
    }

    @Override
    public Product findById(Long id) {
        Product product = productMapper.findById(id);
        if (product == null) {
            throw new BusinessException(404, "商品不存在");
        }
        return product;
    }

    @Override
    public void save(Product product) {
        validate(product);
        product.setStatus(product.getStatus() == null ? 1 : product.getStatus());
        productMapper.insert(product);
    }

    @Override
    public void update(Product product) {
        if (product.getId() == null) {
            throw new BusinessException("商品ID不能为空");
        }
        validate(product);
        productMapper.update(product);
    }

    @Override
    public void updateStatus(Long id, Integer status) {
        if (productMapper.updateStatus(id, status) == 0) {
            throw new BusinessException(404, "商品不存在");
        }
    }

    private void validate(Product product) {
        if (!StringUtils.hasText(product.getName())) {
            throw new BusinessException("商品名称不能为空");
        }
        if (product.getCategoryId() == null || product.getPrice() == null || product.getPrice().signum() < 0
                || product.getStock() == null || product.getStock() < 0) {
            throw new BusinessException("商品分类、价格和库存参数不合法");
        }
    }
}
