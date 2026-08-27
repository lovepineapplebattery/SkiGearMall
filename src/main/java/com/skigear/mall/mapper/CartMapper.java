package com.skigear.mall.mapper;

import com.skigear.mall.entity.ShoppingCart;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface CartMapper {
    @Select("select c.*,p.name product_name,p.main_image product_image,p.price product_price from shopping_cart c join product p on c.product_id=p.id where c.user_id=#{userId} order by c.id desc")
    List<ShoppingCart> listByUserId(Long userId);

    @Select("select * from shopping_cart where user_id=#{userId} and product_id=#{productId} limit 1")
    ShoppingCart findByUserAndProduct(@Param("userId") Long userId, @Param("productId") Long productId);

    @Select("select c.*,p.name product_name,p.main_image product_image,p.price product_price from shopping_cart c join product p on c.product_id=p.id where c.id=#{id}")
    ShoppingCart findById(Long id);

    @Insert("insert into shopping_cart(user_id,product_id,quantity,selected,create_time,update_time) values(#{userId},#{productId},#{quantity},1,now(),now())")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(ShoppingCart cart);

    @Update("update shopping_cart set quantity=#{quantity},update_time=now() where id=#{id} and user_id=#{userId}")
    int updateQuantity(@Param("id") Long id, @Param("userId") Long userId, @Param("quantity") Integer quantity);

    @Delete("delete from shopping_cart where id=#{id} and user_id=#{userId}")
    int delete(@Param("id") Long id, @Param("userId") Long userId);

    @Delete("delete from shopping_cart where user_id=#{userId} and product_id in (select product_id from order_item where order_id=#{orderId})")
    int deleteOrderedItems(@Param("userId") Long userId, @Param("orderId") Long orderId);

    @Update("update shopping_cart set selected=#{selected},update_time=now() where id=#{id} and user_id=#{userId}")
    int updateSelected(@Param("id") Long id, @Param("userId") Long userId, @Param("selected") Integer selected);
}
