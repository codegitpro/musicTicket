package com.itticket.controller;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

import com.itticket.common.Result;
import com.itticket.service.ITicketService;
import com.itticket.entity.Ticket;

import java.util.List;

import org.springframework.web.bind.annotation.RestController;

/**
 * <p>
 * 前端控制器
 * </p>
 *
 * @author 只羊
 * @since 2023-07-14
 */
/**
 * 票务相关接口
 */
@RestController
@RequestMapping("/ticket")
public class TicketController {

    @Resource
    private ITicketService ticketService;

    // 新增或者更新
    @PostMapping
    public Result save(@RequestBody Ticket ticket) {
        ticketService.saveOrUpdate(ticket);
        return Result.success();
    }

    // 根据id删除
    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Integer id) {
        ticketService.removeById(id);
        return Result.success();
    }

    // 根据id批量删除
    @PostMapping("/del/batch")
    public Result deleteBatch(@RequestBody List<Integer> ids) {
        ticketService.removeByIds(ids);
        return Result.success();
    }

    // 获取所有信息
    @GetMapping
    public Result findAll() {
        return Result.success(ticketService.ticketList());
    }

    // 根据id查找
    @GetMapping("/{id}")
    public Result findOne(@PathVariable Integer id) {
        return Result.success(ticketService.getTicketById(id));
    }

    // 分页查询
    @GetMapping("/page")
    public Result findPage(@RequestParam Integer pageNum,
                           @RequestParam Integer pageSize,
                           @RequestParam String level) {
        return Result.success(ticketService.ticketListPage(pageNum, pageSize,level));
    }

}

