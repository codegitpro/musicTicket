package com.itticket.demo;

import cn.hutool.json.JSONUtil;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.redis.core.StringRedisTemplate;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;

/**
 * @author 
 * @version 1.1.0
 * @date 2025/7/19 15:09
 * @Description redis测试类
 */
@SpringBootTest
public class RedisTest {
    @Autowired
    private StringRedisTemplate stringRedisTemplate;

    @Test
    public void saveRedis() {
        Map<String, Object> map = new HashMap<>();

        LocalDateTime dateTime = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss");
        String dateString = dateTime.format(formatter);
        map.put("123321", dateString);
        stringRedisTemplate.opsForValue().set("1", JSONUtil.toJsonStr(map));
    }

    @Test
    public void takeRedis() {
        String dateString = stringRedisTemplate.opsForValue().get("1");
        HashMap hashMap = JSONUtil.toBean(dateString, HashMap.class);
        String o = (String) hashMap.get("123321");
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss");
        LocalDateTime dateTime = LocalDateTime.parse(o, formatter);
        System.out.println(dateTime);
    }
}
