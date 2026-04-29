package com.group01.newlife01.dao;

import com.group01.newlife01.entity.User;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface UserMapper {
    /**
     * 自定义方法：根据 ID 查询 User
     * 注意：这里没有花括号，只是一个方法声明
     */
    List<User> selectUserById();
}
