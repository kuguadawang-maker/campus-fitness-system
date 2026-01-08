package com.example.Kcsj.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.example.Kcsj.common.Result;
import com.example.Kcsj.entity.User;
import com.example.Kcsj.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserMapper userMapper;

    // 1. 登录
    @PostMapping("/login")
    public Result<?> login(@RequestBody User user) {
        QueryWrapper<User> query = new QueryWrapper<>();
        query.eq("username", user.getUsername());
        query.eq("password", user.getPassword());
        User res = userMapper.selectOne(query);
        if (res == null) {
            return Result.error("-1", "用户名或密码错误");
        }
        return Result.success(res);
    }

    // 2. 新增用户
    @PostMapping("/add")
    public Result<?> add(@RequestBody User user) {
        if (user.getPassword() == null) {
            user.setPassword("123456"); // 默认密码
        }
        userMapper.insert(user);
        return Result.success();
    }

    // 3. 查询用户列表 (解决 '接口路径找不到')
    @GetMapping("/list")
    public Result<?> findList(@RequestParam(defaultValue = "") String username) {
        QueryWrapper<User> query = new QueryWrapper<>();
        if (!"".equals(username)) {
            query.like("username", username);
        }
        List<User> list = userMapper.selectList(query);
        return Result.success(list);
    }

    // 4. 删除用户
    @DeleteMapping("/{id}")
    public Result<?> delete(@PathVariable Long id) {
        userMapper.deleteById(id);
        return Result.success();
    }

    // 5. 查询用户详情 (解决 '405 Method Not Allowed')
    @GetMapping("/{id}")
    public Result<?> getById(@PathVariable String id) {
        QueryWrapper<User> query = new QueryWrapper<>();
        // 兼容传ID查询或者传用户名查询
        if (id.matches("\\d+")) {
            query.eq("id", id);
        } else {
            query.eq("username", id);
        }
        User user = userMapper.selectOne(query);
        return Result.success(user);
    }
}