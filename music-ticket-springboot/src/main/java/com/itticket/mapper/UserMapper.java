package com.itticket.mapper;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itticket.controller.dto.UserPasswordDTO;
import com.itticket.entity.User;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Update;

/**
 * <p>
 *  Mapper 接口
 * </p>
 * @author 
 * @version 1.1.0
 * @date 2025/7/11 9:24
 * @Description
 */
public interface UserMapper extends BaseMapper<User> {

    @Update("update sys_user set password = #{newPassword} where username = #{username} and password = #{password}")
    int updatePassword(UserPasswordDTO userPasswordDTO);

    Page<User> findPage(Page<User> page, @Param("username") String username, @Param("email") String email, @Param("address") String address);
}
