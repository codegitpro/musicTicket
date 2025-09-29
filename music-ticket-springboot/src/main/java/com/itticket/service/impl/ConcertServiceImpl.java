package com.itticket.service.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itticket.entity.Concert;
import com.itticket.entity.Venue;
import com.itticket.mapper.ConcertMapper;
import com.itticket.mapper.VenueMapper;
import com.itticket.service.IConcertService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author 只羊
 * @since 2023-07-12
 */
@Service
public class ConcertServiceImpl extends ServiceImpl<ConcertMapper, Concert> implements IConcertService {

    @Resource
    private ConcertMapper concertMapper;

    @Resource
    private VenueMapper venueMapper;

    @Override
    public Concert getAllById(Integer id) {
        Concert concert = concertMapper.selectById(id);
        Integer venueId = concert.getVenueId();
        Venue venue = venueMapper.selectById(venueId);
        concert.setVenue(venue);
        return concert;
    }

    @Override
    public List<Concert> getAllList() {
        List<Concert> concerts = concertMapper.selectList(null);
        resolver(concerts);
        return concerts;
    }

    @Override
    public Page<Concert> getAllListByPage(Integer pageNum, Integer pageSize, String name) {
        QueryWrapper<Concert> queryWrapper = new QueryWrapper<>();
        if (!StrUtil.isBlankIfStr(name)) {
            queryWrapper.like("name", name);
        }
        queryWrapper.orderByDesc("id");
        Page<Concert> concertPage = concertMapper.selectPage(new Page<>(pageNum, pageSize), queryWrapper);
        List<Concert> concerts = concertPage.getRecords();
        resolver(concerts);
        concertPage.setRecords(concerts);
        return concertPage;
    }

    private void resolver(List<Concert> concerts) {
        for (Concert concert : concerts) {
            Integer venueId = concert.getVenueId();
            Venue venue = venueMapper.selectById(venueId);
            concert.setVenue(venue);
        }
    }
}
