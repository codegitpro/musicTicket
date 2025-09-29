package com.itticket.controller;


import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itticket.common.Result;
import com.itticket.config.AuthAccess;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

import com.itticket.service.IConcertService;
import com.itticket.entity.Concert;

import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * <p>
 * 前端控制器
 * </p>
 *
 * @author 只羊
 * @since 2023-07-12
 */
/**
 * 演唱会相关接口
 */
@RestController
@RequestMapping("/concert")
public class ConcertController {

    @Resource
    private IConcertService concertService;

    // 新增或者更新
    @PostMapping
    public Result save(@RequestBody Concert concert) {
        concertService.saveOrUpdate(concert);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Integer id) {
        concertService.removeById(id);
        return Result.success();
    }

    @PostMapping("/del/batch")
    public Result deleteBatch(@RequestBody List<Integer> ids) {
        concertService.removeByIds(ids);
        return Result.success();
    }

    @GetMapping
    public Result findAll() {
        return Result.success(concertService.list());
    }

    @GetMapping("/{id}")
    public Result findOne(@PathVariable Integer id) {
        return Result.success(concertService.getAllById(id));
    }

//    @AuthAccess
    @GetMapping("/page")
    public Result findPage(@RequestParam Integer pageNum,
                           @RequestParam Integer pageSize,
                           @RequestParam String name) {
        QueryWrapper<Concert> queryWrapper = new QueryWrapper<>();
        if (!StrUtil.isBlankIfStr(name)) {
            queryWrapper.like("name", name);
        }
        queryWrapper.orderByDesc("id");
        return Result.success(concertService.getAllListByPage(pageNum, pageSize, name));
    }

}

