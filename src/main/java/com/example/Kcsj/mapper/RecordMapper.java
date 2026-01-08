package com.example.Kcsj.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.Kcsj.entity.Record;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface RecordMapper extends BaseMapper<Record> {
    // 这里的 BaseMapper<Record> 就像是给了它一本“操作指南”
    // 让它自动学会了 insert, deleteById, selectList 等方法
    // 所以你的 Controller 就不再报错了！
}