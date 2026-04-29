package com.group01.newlife01.controller; // 建议放在 controller 包下

import com.group01.newlife01.entity.User;    // 你的实体类
import com.group01.newlife01.imp.UserMapperImp; // 你的实现类
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// 1. 加上 @RestController 注解，表示这是一个控制器，且返回的数据直接作为 JSON 返回
@RestController
// 给这一组接口加个前缀，比如 /user
@RequestMapping("/user")
public class UserController {

    // 2. 注入你的实现类 (UserMapperImp)
    // 注意：这里虽然注入的是 Imp，但推荐面向接口编程，写成 UserMapper 也可以，只要 Imp 实现了它
    @Autowired
    private UserMapperImp userMapperImp;


    /**
     * 4. 定义接口：查询所有用户 (如果你的 Imp 类里有这个方法)
     * 访问路径示例: GET http://localhost:8080/user/list
     */
    @GetMapping("/list")
    public List<User> getAllUsers() {
        return userMapperImp.selectUserById(); // 假设你的 Imp 里写了这个方法
    }
}