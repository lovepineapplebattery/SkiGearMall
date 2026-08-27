package com.skigear.mall.mapper;

import com.skigear.mall.entity.Product;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface ProductMapper {
    @Select("""
        <script>
        select p.*, c.name category_name from product p
        left join product_category c on p.category_id=c.id
        where p.status=1
        <if test='keyword != null and keyword != ""'>and (p.name like concat('%',#{keyword},'%') or p.brand like concat('%',#{keyword},'%'))</if>
        <if test='categoryId != null'>and p.category_id=#{categoryId}</if>
        <if test='minPrice != null'>and p.price &gt;= #{minPrice}</if>
        <if test='maxPrice != null'>and p.price &lt;= #{maxPrice}</if>
        order by p.create_time desc
        limit #{offset},#{pageSize}
        </script>
        """)
    List<Product> page(@Param("keyword") String keyword, @Param("categoryId") Long categoryId,
                       @Param("minPrice") java.math.BigDecimal minPrice, @Param("maxPrice") java.math.BigDecimal maxPrice,
                       @Param("offset") int offset, @Param("pageSize") int pageSize);

    @Select("""
        <script>
        select count(*) from product p where p.status=1
        <if test='keyword != null and keyword != ""'>and (p.name like concat('%',#{keyword},'%') or p.brand like concat('%',#{keyword},'%'))</if>
        <if test='categoryId != null'>and p.category_id=#{categoryId}</if>
        <if test='minPrice != null'>and p.price &gt;= #{minPrice}</if>
        <if test='maxPrice != null'>and p.price &lt;= #{maxPrice}</if>
        </script>
        """)
    long count(@Param("keyword") String keyword, @Param("categoryId") Long categoryId,
               @Param("minPrice") java.math.BigDecimal minPrice, @Param("maxPrice") java.math.BigDecimal maxPrice);

    @Select("select p.*, c.name category_name from product p left join product_category c on p.category_id=c.id where p.id=#{id}")
    Product findById(Long id);

    @Select("select p.*, c.name category_name from product p left join product_category c on p.category_id=c.id order by p.id desc")
    List<Product> listAll();

    @Insert("""
        insert into product(category_id,name,brand,price,stock,sales,main_image,description,specification,target_user,status,create_time,update_time)
        values(#{categoryId},#{name},#{brand},#{price},#{stock},0,#{mainImage},#{description},#{specification},#{targetUser},#{status},now(),now())
        """)
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Product product);

    @Update("""
        update product set category_id=#{categoryId},name=#{name},brand=#{brand},price=#{price},stock=#{stock},
        main_image=#{mainImage},description=#{description},specification=#{specification},target_user=#{targetUser},
        status=#{status},update_time=now() where id=#{id}
        """)
    int update(Product product);

    @Update("update product set status=#{status},update_time=now() where id=#{id}")
    int updateStatus(@Param("id") Long id, @Param("status") Integer status);

    @Delete("delete from product where id=#{id}")
    int delete(Long id);

    @Update("update product set stock=stock-#{quantity}, sales=sales+#{quantity} where id=#{productId} and stock >= #{quantity}")
    int decreaseStock(@Param("productId") Long productId, @Param("quantity") Integer quantity);

    @Update("update product set stock=stock+#{quantity}, sales=sales-#{quantity} where id=#{productId}")
    int increaseStock(@Param("productId") Long productId, @Param("quantity") Integer quantity);
}
