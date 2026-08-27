package com.skigear.mall.mapper;

import com.skigear.mall.entity.SysUser;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface SysUserMapper {
    @Select("select * from sys_user where username = #{username} limit 1")
    SysUser findByUsername(String username);

    @Select("select * from sys_user where id = #{id}")
    SysUser findById(Long id);

    @Insert("""
        insert into sys_user(username,password,phone,email,role,status,create_time,update_time)
        values(#{username},#{password},#{phone},#{email},#{role},#{status},now(),now())
        """)
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(SysUser user);

    @Update("update sys_user set phone=#{phone}, email=#{email}, update_time=now() where id=#{id}")
    int updateProfile(SysUser user);

    @Select("select id,username,phone,email,avatar,role,status,create_time,update_time from sys_user order by id desc")
    List<SysUser> listAll();

    @Update("update sys_user set status=#{status},update_time=now() where id=#{id} and role=0")
    int updateStatus(@Param("id") Long id, @Param("status") Integer status);
}
