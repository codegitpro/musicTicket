package com.itticket.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

import com.itticket.common.Result;
import com.itticket.service.IOrderService;
import com.itticket.entity.Order;

import java.util.List;

import org.springframework.web.bind.annotation.RestController;

/**
 * <p>
 * 前端控制器
 * </p>
 *
 * @author 只羊
 * @since 2023-07-17
 */
/**
 * 订单相关接口
 */
@RestController
@RequestMapping("/order")
public class OrderController {

    @Resource
    private IOrderService orderService;

    // 新增或者更新
    @PostMapping
    public Result update(@RequestBody Order order) {
        orderService.saveOrUpdate(order);
        return Result.success();
    }
    // 订单生成接口
    @PostMapping("/generate")
    public Result save(@RequestBody Order order) {
        return Result.success(orderService.generateOrder(order));
    }

    // 根据id删除
    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Integer id) {
        orderService.removeById(id);
        return Result.success();
    }

    // 根据id批量删除
    @PostMapping("/del/batch")
    public Result deleteBatch(@RequestBody List<Integer> ids) {
        orderService.removeByIds(ids);
        return Result.success();
    }

    // 获取所有信息
    @GetMapping
    public Result findAll() {
        return Result.success(orderService.orderList());
    }

    // 根据id查找
    @GetMapping("/{id}")
    public Result findOne(@PathVariable Integer id) {
        return Result.success(orderService.getOrderById(id));
    }

    // 分页查询
    @GetMapping("/page")
    public Result findPage(@RequestParam Integer pageNum,
                           @RequestParam Integer pageSize,
                           @RequestParam String orderNo) {
        return Result.success(orderService.orderListPage(pageNum, pageSize, orderNo));
    }
    // 分页查询
    @GetMapping("/front/page")
    public Result findFrontPage(@RequestParam Integer pageNum,
                           @RequestParam Integer pageSize,
                           @RequestParam String orderNo) {
        return Result.success(orderService.orderListPageByUserId(pageNum, pageSize, orderNo));
    }

}

