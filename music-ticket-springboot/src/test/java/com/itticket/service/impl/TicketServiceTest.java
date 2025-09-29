package com.itticket.service.impl;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itticket.entity.Ticket;
import com.itticket.service.ITicketService;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import javax.annotation.Resource;

/**
 * @author 
 * @version 1.1.0
 * @date 2025/7/14 10:40
 * @Description ticket测试类
 */
@SpringBootTest
public class TicketServiceTest {

    @Resource
    private ITicketService iTicketService;

    @Test
    public void ticketByIdTest(){
        Ticket ticket = iTicketService.getTicketById(1);
        System.out.println(ticket);
    }

    @Test
    public void page(){
        Page<Ticket> page = iTicketService.ticketListPage(1, 10,null);
        System.out.println(page.getRecords());
    }
}
