package com.itticket.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itticket.entity.Ticket;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * <p>
 * 服务类
 * </p>
 *
 * @author 只羊
 * @since 2023-07-14
 */
public interface ITicketService extends IService<Ticket> {
    public List<Ticket> ticketList();

    public Ticket getTicketById(Integer id);

    public Page<Ticket> ticketListPage(Integer pageNum, Integer pageSize, String level);
}
