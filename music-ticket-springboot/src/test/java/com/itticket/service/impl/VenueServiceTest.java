package com.itticket.service.impl;

import com.itticket.entity.Venue;
import com.itticket.service.IVenueService;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import javax.annotation.Resource;

/**
 * @author 
 * @version 1.1.0
 * @date 2025/7/17 17:23
 * @Description venue测试类
 */
@SpringBootTest
public class VenueServiceTest {

    @Resource
    private IVenueService venueService;

    @Test
    public void getVenueByIdTest(){
        Venue venueById = venueService.getVenueById(2);
        System.out.println(venueById);
    }
}
