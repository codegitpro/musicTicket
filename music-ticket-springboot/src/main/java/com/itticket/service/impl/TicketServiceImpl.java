package com.itticket.service.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itticket.entity.Concert;
import com.itticket.entity.Ticket;
import com.itticket.entity.Venue;
import com.itticket.mapper.ConcertMapper;
import com.itticket.mapper.TicketMapper;
import com.itticket.mapper.VenueMapper;
import com.itticket.service.ITicketService;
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
public class TicketServiceImpl extends ServiceImpl<TicketMapper, Ticket> implements ITicketService {

    @Resource
    private TicketMapper ticketMapper;

    @Resource
    private ConcertMapper concertMapper;

    @Resource
    private VenueMapper venueMapper;

    /**
     * 查询所有票的信息
     *
     * @return 所有票完整信息
     */
    @Override
    public List<Ticket> ticketList() {
        List<Ticket> tickets = ticketMapper.selectList(null);
        resolver(tickets);
        return tickets;
    }

    /**
     * 根据id查询票的信息
     *
     * @return 票完整信息
     */
    @Override
    public Ticket getTicketById(Integer id) {
        Ticket ticket = ticketMapper.selectById(id);
        try {
            Integer concertId = ticket.getConcertId();
            Concert concert = concertMapper.selectById(concertId);
            Integer venueId = concert.getVenueId();
            Venue venue = venueMapper.selectById(venueId);
            concert.setVenue(venue);
            ticket.setConcert(concert);
            return ticket;
        } catch (Exception e) {
            return ticket;
        }
    }
//    @Override
//    public Ticket getTicketById(Integer id) {
//        Ticket ticket = ticketMapper.selectById(id);
//        try {
//            Integer concertId = ticket.getConcertId();
//            Concert concert = concertMapper.selectById(concertId);
//            Integer venueId = concert.getVenueId();
//            Venue venue = venueMapper.selectById(venueId);
//            concert.setVenue(venue);
//            ticket.setConcert(concert);
//            return ticket;
//        } catch (Exception e) {
//            return ticket;
//        }
//    }

    /**
     * 分页查询票务完整信息
     *
     * @param pageNum  当前页数
     * @param pageSize 一页数据量
     * @return 分页对象
     */
    @Override
    public Page<Ticket> ticketListPage(Integer pageNum, Integer pageSize, String level) {
        QueryWrapper<Ticket> queryWrapper = new QueryWrapper<>();
        if (!StrUtil.isBlankIfStr(level)) {
            queryWrapper.eq("level", level);
        }
        queryWrapper.orderByDesc("id");
        Page<Ticket> ticketPage = ticketMapper.selectPage(new Page<>(pageNum, pageSize), queryWrapper);
        List<Ticket> tickets = ticketPage.getRecords();
        resolver(tickets);
        ticketPage.setRecords(tickets);
        return ticketPage;
    }

    /**
     * 序列化数据
     *
     * @param tickets 所有票
     */
    private void resolver(List<Ticket> tickets) {

        for (Ticket ticket : tickets) {
            try {
                Integer concertId = ticket.getConcertId();
                Concert concert = concertMapper.selectById(concertId);
                Integer venueId = concert.getVenueId();
                Venue venue = venueMapper.selectById(venueId);
                concert.setVenue(venue);
                ticket.setConcert(concert);
            } catch (Exception e) {
                continue;
            }
        }


    }
}
