package com.itticket.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itticket.entity.Concert;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * <p>
 * 服务类
 * </p>
 *
 * @author 只羊
 * @since 2023-07-12
 */
public interface IConcertService extends IService<Concert> {

    public Concert getAllById(Integer id);

    public List<Concert> getAllList();

    public Page<Concert> getAllListByPage(Integer pageNum, Integer pageSize, String name);
}
