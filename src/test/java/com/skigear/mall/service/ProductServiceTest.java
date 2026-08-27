package com.skigear.mall.service;

import com.skigear.mall.dto.ProductQuery;
import com.skigear.mall.entity.Product;
import com.skigear.mall.exception.BusinessException;
import com.skigear.mall.mapper.ProductMapper;
import com.skigear.mall.service.impl.ProductServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {
    @Mock
    private ProductMapper productMapper;

    @InjectMocks
    private ProductServiceImpl productService;

    @Test
    void shouldNormalizePageParameters() {
        ProductQuery query = new ProductQuery();
        query.setPageNum(0);
        query.setPageSize(100);
        when(productMapper.page(any(), any(), any(), any(), anyInt(), anyInt())).thenReturn(List.of());
        when(productMapper.count(any(), any(), any(), any())).thenReturn(0L);

        var result = productService.page(query);

        assertEquals(1, result.getPageNum());
        assertEquals(50, result.getPageSize());
    }

    @Test
    void shouldRejectInvalidProduct() {
        Product product = new Product();
        product.setName("测试商品");
        product.setCategoryId(1L);
        product.setPrice(new BigDecimal("-1"));
        product.setStock(1);

        assertThrows(BusinessException.class, () -> productService.save(product));
    }
}
