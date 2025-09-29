package com.itticket.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itticket.controller.dto.UserDTO;
import com.itticket.controller.dto.UserPasswordDTO;
import com.itticket.entity.User;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 *  服务类
 * </p>
 * @author 
 * @version 1.1.0
 * @date 2025/7/11 9:25
 * @Description
 */
public interface IUserService extends IService<User> {

    UserDTO login(UserDTO userDTO);

    User register(UserDTO userDTO);

    void updatePassword(UserPasswordDTO userPasswordDTO);

    Page<User> findPage(Page<User> objectPage, String username, String email, String address);
}
