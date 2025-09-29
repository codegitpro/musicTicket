package com.itticket.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itticket.entity.Concert;
import com.itticket.entity.Venue;
import com.itticket.mapper.ConcertMapper;
import com.itticket.mapper.VenueMapper;
import com.itticket.service.IVenueService;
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
 * @since 2023-07-14
 */
@Service
public class VenueServiceImpl extends ServiceImpl<VenueMapper, Venue> implements IVenueService {

    @Resource
    private ConcertMapper concertMapper;

    @Resource
    private VenueMapper venueMapper;

    /**
     * 根据id获取完整会馆数据
     *
     * @param id id
     * @return venue对象
     */

    @Override
    public Venue getVenueById(Integer id) {
        QueryWrapper<Concert> queryWrapper = new QueryWrapper<>();
        Venue venue = venueMapper.selectById(id);
        queryWrapper.eq("venue_id", venue.getId());
        List<Concert> concerts = concertMapper.selectList(queryWrapper);
        venue.setConcertList(concerts);
        return venue;
    }

    /**
     * 获取会馆的完整信息
     *
     * @param pageNum  当前页数
     * @param pageSize 一页数量
     * @param name     模糊查询
     * @return page对象
     */
    @Override
    public Page<Venue> venuePage(Integer pageNum, Integer pageSize, String name) {
        QueryWrapper<Venue> queryWrapper = new QueryWrapper<>();
        queryWrapper.orderByDesc("id");
        queryWrapper.like("name", name);
        Page<Venue> venuePage = venueMapper.selectPage(new Page<>(pageNum, pageSize), queryWrapper);
        List<Venue> venueList = venuePage.getRecords();
        for (Venue v : venueList) {
            QueryWrapper<Concert> queryWrapper2 = new QueryWrapper<>();
            queryWrapper2.eq("venue_id", v.getId());
            List<Concert> concerts = concertMapper.selectList(queryWrapper2);
            v.setConcertList(concerts);
        }
        venuePage.setRecords(venueList);
        return venuePage;
    }
}
