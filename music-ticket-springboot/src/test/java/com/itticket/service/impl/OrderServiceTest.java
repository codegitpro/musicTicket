package com.itticket.service.impl;

import com.itticket.entity.Order;
import com.itticket.service.IOrderService;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import javax.annotation.Resource;
import java.util.List;

/**
 * @author 
 * @version 1.1.0
 * @date 2025/7/17 15:00
 * @Description order测试类
 */
@SpringBootTest
public class OrderServiceTest {

    @Resource
    private IOrderService orderService;

    @Test
    public void orderListTest() {
        List<Order> orders = orderService.orderList();
        System.out.println(orders);
    }

    @Test
    public void orderUpdateTest() {
//        List<Order> orders = orderService.saveOrUpdate(new Order());
//        System.out.println(orders);
    }

}
