package com.itticket.demo;

/**
 * @author 
 * @version 1.1.0
 * @date 2025/7/18 11:11
 * @Description TODO
 */
import io.netty.util.HashedWheelTimer;
import io.netty.util.Timeout;
import io.netty.util.TimerTask;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

import io.netty.util.HashedWheelTimer;
import io.netty.util.Timeout;
import io.netty.util.TimerTask;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

public class OrderTimeoutHandler {
    private static final int TIMEOUT = 5; // 订单超时时间，单位为秒
    private HashedWheelTimer timer; // HashedWheelTimer实例
    private Map<String, Timeout> timeoutMap; // 保存订单号与定时任务的映射关系

    public OrderTimeoutHandler() {
        timer = new HashedWheelTimer();  // 创建HashedWheelTimer实例
        timeoutMap = new HashMap<>();  // 创建订单号与定时任务的映射关系的容器
    }

    public void handleOrderTimeout(String orderId) {
        Timeout timeout = timeoutMap.get(orderId);  // 根据订单号获取之前的定时任务
        if (timeout != null) {
            timeout.cancel();  // 取消之前的定时任务
        }

        Timeout newTimeout = timer.newTimeout(new TimerTask() {  // 创建新的定时任务
            @Override
            public void run(Timeout timeout) throws Exception {
                // 订单超时处理逻辑
                System.out.println("订单 " + orderId + " 已超时，进行处理...");
            }
        }, TIMEOUT, TimeUnit.SECONDS);

        timeoutMap.put(orderId, newTimeout);  // 更新订单号与定时任务的映射关系

        System.out.println("订单 " + orderId + " 设置超时时间：" + LocalDateTime.now().plusSeconds(TIMEOUT));
    }

    public static void main(String[] args) {
        OrderTimeoutHandler timeoutHandler = new OrderTimeoutHandler();

        // 模拟订单创建
        String orderId1 = "ORDER001";
        timeoutHandler.handleOrderTimeout(orderId1);

        // 等待一段时间
        try {
            Thread.sleep((TIMEOUT + 2) * 1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // 模拟订单创建
        String orderId2 = "ORDER002";
        timeoutHandler.handleOrderTimeout(orderId2);
    }
}
