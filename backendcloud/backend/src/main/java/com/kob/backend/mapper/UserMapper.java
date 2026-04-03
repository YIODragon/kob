package com.kob.backend.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.kob.backend.pojo.User;
import org.apache.ibatis.annotations.Mapper;

//对数据库进行修改，相当于数据库的增删改查。
@Mapper
public interface UserMapper extends BaseMapper<User> {
}
