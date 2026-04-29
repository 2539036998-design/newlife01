package com.group01.newlife01.imp;

import com.group01.newlife01.dao.UserMapper;
import com.group01.newlife01.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component; // 或 @Service
import java.util.List;

@Component // 1. 必须加注解，让 Spring 扫描到
public class UserMapperImp implements UserMapper {

    // 2. 注入 Mapper 接口
    @Autowired
    private UserMapper userMapper;

    /**
     * 这是你自己写的实现逻辑
     */
    @Override
    public List<User> selectUserById() {
        // 3. 在这里调用接口方法，触发 XML 中的 SQL
        // 假设你想查 ID 为 1 的用户
        Long targetId = 1L;
        List<User> user = userMapper.selectUserById();

        // 4. 在这里做你的数据转换或业务逻辑
        // 例如：把单个 User 包装成 List 返回
        if (user != null) {
            return user;
        }

        return null;
    }
}