package com.itticket.service.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itticket.common.Constants;
import com.itticket.entity.Order;
import com.itticket.entity.Ticket;
import com.itticket.entity.User;
import com.itticket.exception.ServiceException;
import com.itticket.mapper.OrderMapper;
import com.itticket.mapper.TicketMapper;
import com.itticket.mapper.UserMapper;
import com.itticket.service.IOrderService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.itticket.service.ITicketService;
import com.itticket.utils.OrderTimeoutHandler;
import com.itticket.utils.TokenUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;
import java.util.Random;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author 只羊
 * @since 2023-07-17
 */
@Service
public class OrderServiceImpl extends ServiceImpl<OrderMapper, Order> implements IOrderService {

    @Resource
    private OrderMapper orderMapper;

    @Resource
    private UserMapper userMapper;

    @Resource
    private TicketMapper ticketMapper;

    @Resource
    private ITicketService ticketService;
    private final OrderTimeoutHandler timeoutHandler;

    @Autowired
    public OrderServiceImpl(OrderTimeoutHandler timeoutHandler) {
        this.timeoutHandler = timeoutHandler;
    }

    @Override
    public Order generateOrder(Order order) {
        // 唯一订单号生成
        // 获取当前时间戳
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmssSSS");
        String timestamp = sdf.format(new Date());
        // 生成随机数
        Random random = new Random();
        int randomNum = random.nextInt(1000);
        // 拼接订单号
        String orderNumber = timestamp + randomNum;
        order.setOrderNo(orderNumber);
        LocalDateTime now = LocalDateTime.now();
        order.setOrderTime(now);
        // 根据ticket_id获取票价
        Ticket ticket = ticketMapper.selectById(order.getTicketId());
        double price = ticket.getPrice();
        Integer ticketTotal = order.getTicketTotal();
        double totalPrice = ticketTotal * price;
        order.setTotalPrice(totalPrice);
        // #TODO 用netty的HashedWheelTime做订单定时
        timeoutHandler.handleOrderTimeout(order.getOrderNo()); // 处理订单的超时逻辑
        orderMapper.insert(order);
        return order;
    }


    /**
     * 查询所有订单信息
     *
     * @return 完整订单信息
     */
    @Override
    public List<Order> orderList() {
        List<Order> orderList = orderMapper.selectList(null);
        resolver(orderList);
        return orderList;
    }

    /**
     * 根据id查询完整信息
     *
     * @param id 订单id
     * @return 订单完整信息
     */
    @Override
    public Order getOrderById(Integer id) {
        Order order = orderMapper.selectById(id);
        User user = userMapper.selectById(order.getUserId());
        order.setUser(user);
        Ticket ticket = ticketService.getTicketById(order.getTicketId());
        order.setTicket(ticket);
        return order;
    }

    /**
     * 获取完整订单信息分页
     *
     * @param pageNum  当前页数
     * @param pageSize 一页数量
     * @param orderNo  订单号模糊查询
     * @return 订单完整信息
     */
    @Override
    public Page<Order> orderListPage(Integer pageNum, Integer pageSize, String orderNo) {
        QueryWrapper<Order> queryWrapper = new QueryWrapper<>();
        if (!StrUtil.isBlankIfStr(orderNo)) {
            queryWrapper.like("order_no", orderNo);
        }
        queryWrapper.orderByDesc("id");
        Page<Order> orderPage = orderMapper.selectPage(new Page<>(pageNum, pageSize), queryWrapper);
        List<Order> records = orderPage.getRecords();
        resolver(records);
        orderPage.setRecords(records);
        return orderPage;
    }

    @Override
    public Page<Order> orderListPageByUserId(Integer pageNum, Integer pageSize, String orderNo) {
        // 利用jwt获取当前登录用户信息
        User currentUser = TokenUtils.getCurrentUser();
        Page<Order> orderPage = null;
        QueryWrapper<Order> queryWrapper = new QueryWrapper<>();
        if (!StrUtil.isBlankIfStr(orderNo)) {
            queryWrapper.like("order_no", orderNo);
        }
        if (currentUser == null) {
            throw new ServiceException(Constants.CODE_200, "身份验证过期请重新登录");
        }
        queryWrapper.eq("user_id", currentUser.getId());
        queryWrapper.orderByDesc("field(status,3,2,1)", "id");

        orderPage = orderMapper.selectPage(new Page<>(pageNum, pageSize), queryWrapper);
        List<Order> records = orderPage.getRecords();
        resolver(records);
        orderPage.setRecords(records);
        return orderPage;
    }

    /**
     * 序列化数据
     *
     * @param orderList 所有订单信息
     */
    private void resolver(List<Order> orderList) {
        for (Order order : orderList) {
            User user = userMapper.selectById(order.getUserId());
            order.setUser(user);
            Ticket ticket = ticketService.getTicketById(order.getTicketId());
            order.setTicket(ticket);
        }
    }
}
