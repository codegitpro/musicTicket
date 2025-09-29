package com.itticket.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itticket.entity.Order;
import com.baomidou.mybatisplus.extension.service.IService;
import com.itticket.entity.User;

import java.util.List;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author 只羊
 * @since 2023-07-17
 */
public interface IOrderService extends IService<Order> {
    public Order generateOrder(Order order);

    public List<Order> orderList();

    public Order getOrderById(Integer id);

    public Page<Order> orderListPage(Integer pageNum, Integer pageSize, String orderNo);

    public Page<Order> orderListPageByUserId(Integer pageNum, Integer pageSize, String orderNo);
}
