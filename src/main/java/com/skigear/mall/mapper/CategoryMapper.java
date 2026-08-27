package com.skigear.mall.mapper;

import com.skigear.mall.entity.ProductCategory;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface CategoryMapper {
    @Select("select * from product_category where status=1 order by sort_order asc, id asc")
    List<ProductCategory> listEnabled();

    @Select("select * from product_category order by sort_order asc, id asc")
    List<ProductCategory> listAll();

    @Select("select * from product_category where id=#{id}")
    ProductCategory findById(Long id);

    @Insert("insert into product_category(name,sort_order,status,create_time,update_time) values(#{name},#{sortOrder},#{status},now(),now())")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(ProductCategory category);

    @Update("update product_category set name=#{name},sort_order=#{sortOrder},status=#{status},update_time=now() where id=#{id}")
    int update(ProductCategory category);

    @Delete("delete from product_category where id=#{id}")
    int delete(Long id);
}
