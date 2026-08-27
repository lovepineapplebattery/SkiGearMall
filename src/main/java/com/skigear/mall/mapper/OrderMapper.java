package com.skigear.mall.mapper;

import com.skigear.mall.entity.OrderInfo;
import com.skigear.mall.entity.OrderItem;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface OrderMapper {
    @Insert("insert into order_info(order_no,user_id,address_id,total_amount,pay_amount,status,receiver_name,receiver_phone,receiver_address,create_time,update_time) values(#{orderNo},#{userId},#{addressId},#{totalAmount},#{payAmount},#{status},#{receiverName},#{receiverPhone},#{receiverAddress},now(),now())")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insertOrder(OrderInfo order);

    @Insert("insert into order_item(order_id,order_no,product_id,product_name,product_image,product_price,quantity,total_price,create_time) values(#{orderId},#{orderNo},#{productId},#{productName},#{productImage},#{productPrice},#{quantity},#{totalPrice},now())")
    int insertItem(OrderItem item);

    @Update("update order_info set total_amount=#{totalAmount},pay_amount=#{payAmount},update_time=now() where id=#{id}")
    int updateAmount(OrderInfo order);

    @Select("select * from order_info where id=#{id} and user_id=#{userId}")
    OrderInfo findById(@Param("id") Long id, @Param("userId") Long userId);

    @Select("select * from order_info where user_id=#{userId} order by id desc")
    List<OrderInfo> listByUserId(Long userId);

    @Select("select * from order_info order by id desc")
    List<OrderInfo> listAll();

    @Select("select * from order_info where id=#{id}")
    OrderInfo findByIdAdmin(Long id);

    @Select("select * from order_item where order_id=#{orderId} order by id")
    List<OrderItem> listItems(Long orderId);

    @Update("update order_info set status=2,pay_time=now(),update_time=now() where id=#{id} and user_id=#{userId} and status=1")
    int pay(@Param("id") Long id, @Param("userId") Long userId);

    @Update("update order_info set status=0,update_time=now() where id=#{id} and user_id=#{userId} and status=1")
    int cancel(@Param("id") Long id, @Param("userId") Long userId);

    @Update("update order_info set status=3,ship_time=now(),update_time=now() where id=#{id} and status=2")
    int ship(Long id);

    @Update("update order_info set status=4,finish_time=now(),update_time=now() where id=#{id} and user_id=#{userId} and status=3")
    int confirmReceive(@Param("id") Long id, @Param("userId") Long userId);
}
