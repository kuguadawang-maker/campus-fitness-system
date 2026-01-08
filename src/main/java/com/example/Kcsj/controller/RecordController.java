package com.example.Kcsj.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.example.Kcsj.common.Result;
import com.example.Kcsj.entity.Record;
import com.example.Kcsj.mapper.RecordMapper; // 👈 记得要有这个Mapper接口
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/record")
public class RecordController {

    @Autowired
    private RecordMapper recordMapper; // 可能会报红，先别管，看下一步

    // 1. 获取记录列表
    @GetMapping("/list")
    public Result<?> findList(@RequestParam(defaultValue = "") String name) {
        QueryWrapper<Record> query = new QueryWrapper<>();
        if (!"".equals(name)) {
            query.like("student_name", name);
        }
        query.orderByDesc("create_time");
        List<Record> list = recordMapper.selectList(query);
        return Result.success(list);
    }

    // 2. 新增记录
    @PostMapping("/save")
    public Result<?> save(@RequestBody Record record) {
        recordMapper.insert(record);
        return Result.success();
    }

    // 3. 删除记录
    @DeleteMapping("/{id}")
    public Result<?> delete(@PathVariable Long id) {
        recordMapper.deleteById(id);
        return Result.success();
    }
}