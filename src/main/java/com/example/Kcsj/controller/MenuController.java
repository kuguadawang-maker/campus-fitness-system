package com.example.Kcsj.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.example.Kcsj.common.Result;
import com.example.Kcsj.entity.Menu;
import com.example.Kcsj.mapper.MenuMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/menu")
public class MenuController {

    @Autowired
    private MenuMapper menuMapper;

    // 1. 获取所有菜单列表
    @GetMapping("/list")
    public Result<?> findList(@RequestParam(defaultValue = "") String name) {
        QueryWrapper<Menu> query = new QueryWrapper<>();
        if (!"".equals(name)) {
            query.like("name", name);
        }
        query.orderByDesc("id");
        List<Menu> list = menuMapper.selectList(query);
        return Result.success(list);
    }

    // 2. 新增或更新菜单
    @PostMapping("/save")
    public Result<?> save(@RequestBody Menu menu) {
        if (menu.getId() == null) {
            menuMapper.insert(menu); // 新增
        } else {
            menuMapper.updateById(menu); // 更新
        }
        return Result.success();
    }

    // 3. 删除菜单
    @DeleteMapping("/{id}")
    public Result<?> delete(@PathVariable Long id) {
        menuMapper.deleteById(id);
        return Result.success();
    }
}