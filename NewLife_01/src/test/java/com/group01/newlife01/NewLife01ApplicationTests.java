package com.group01.newlife01;

import com.group01.newlife01.dao.UserMapper;
import com.group01.newlife01.entity.User;
import com.group01.newlife01.imp.UserMapperImp;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
class NewLife01ApplicationTests {

    @Test
    void contextLoads() {
    }

    @Autowired
    private UserMapperImp userMapperImp;

    @Test
    public void select() {
        List<User> list = userMapperImp.selectUserById();
        list.forEach(System.out::println);
    }

}
