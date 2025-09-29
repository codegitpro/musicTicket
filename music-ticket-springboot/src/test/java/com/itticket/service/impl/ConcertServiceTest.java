package com.itticket.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itticket.entity.Concert;
import com.itticket.entity.Ticket;
import com.itticket.service.IConcertService;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import javax.annotation.Resource;
import java.util.List;

/**
 * @author 
 * @version 1.1.0
 * @date 2025/7/12 19:49
 * @Description service测试类
 */
@SpringBootTest
public class ConcertServiceTest {
    @Resource
    private IConcertService concertService;

    // 查询全部用户业务模块测试
    @Test
    public void findAllTest() {
        List<Concert> list = concertService.getAllList();
        System.out.println(list);
    }

    // 查询单个演唱会业务模块测试
    @Test
    public void findOneTest() {
        Concert allById = concertService.getAllById(1);
        System.out.println(allById);
    }

    // 查询全部演唱会分页查询业务模块测试
    @Test
    public void page(){
        Page<Concert> page = concertService.getAllListByPage(1, 10,null);
        System.out.println(page.getRecords());
    }

}
