package com.skigear.mall.mapper;

import com.skigear.mall.entity.UserAddress;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface AddressMapper {
    @Select("select * from user_address where user_id=#{userId} order by is_default desc,id desc")
    List<UserAddress> listByUserId(Long userId);

    @Select("select * from user_address where id=#{id} and user_id=#{userId}")
    UserAddress findById(@Param("id") Long id, @Param("userId") Long userId);

    @Insert("insert into user_address(user_id,receiver_name,receiver_phone,province,city,district,detail_address,is_default,create_time,update_time) values(#{userId},#{receiverName},#{receiverPhone},#{province},#{city},#{district},#{detailAddress},#{isDefault},now(),now())")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(UserAddress address);

    @Update("update user_address set is_default=0 where user_id=#{userId}")
    int clearDefault(Long userId);

    @Update("update user_address set receiver_name=#{receiverName},receiver_phone=#{receiverPhone},province=#{province},city=#{city},district=#{district},detail_address=#{detailAddress},is_default=#{isDefault},update_time=now() where id=#{id} and user_id=#{userId}")
    int update(UserAddress address);

    @Delete("delete from user_address where id=#{id} and user_id=#{userId}")
    int delete(@Param("id") Long id, @Param("userId") Long userId);

    @Update("update user_address set is_default=1,update_time=now() where id=#{id} and user_id=#{userId}")
    int setDefault(@Param("id") Long id, @Param("userId") Long userId);
}
