package com.itticket.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

import com.itticket.common.Result;
import com.itticket.service.IVenueService;
import com.itticket.entity.Venue;

import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * <p>
 * 前端控制器
 * </p>
 *
 * @author 只羊
 * @since 2023-07-14
 */
/**
 * 会馆相关接口
 */
@RestController
@RequestMapping("/venue")
public class VenueController {

    @Resource
    private IVenueService venueService;

    // 新增或者更新
    @PostMapping
    public Result save(@RequestBody Venue venue) {
        venueService.saveOrUpdate(venue);
        return Result.success();
    }

    // 根据id删除
    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Integer id) {
        venueService.removeById(id);
        return Result.success();
    }

    // 根据id批量删除
    @PostMapping("/del/batch")
    public Result deleteBatch(@RequestBody List<Integer> ids) {
        venueService.removeByIds(ids);
        return Result.success();
    }

    // 获取所有信息
    @GetMapping
    public Result findAll() {
        return Result.success(venueService.list());
    }

    // 根据id查找
    @GetMapping("/{id}")
    public Result findOne(@PathVariable Integer id) {
        return Result.success(venueService.getVenueById(id));
    }

    // 分页查询
    @GetMapping("/page")
    public Result findPage(@RequestParam Integer pageNum,
                           @RequestParam Integer pageSize,
                           @RequestParam String name) {
        return Result.success(venueService.venuePage(pageNum, pageSize, name));
    }

}

