package com.itticket.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itticket.entity.Venue;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 * 服务类
 * </p>
 *
 * @author 只羊
 * @since 2023-07-14
 */
public interface IVenueService extends IService<Venue> {

    public Venue getVenueById(Integer id);

    public Page<Venue> venuePage(Integer pageNum, Integer pageSize, String name);


}
