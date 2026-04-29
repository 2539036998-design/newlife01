package com.group01.newlife01;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.group01.newlife01")
public class NewLife01Application {

    public static void main(String[] args) {
        SpringApplication.run(NewLife01Application.class, args);
    }

}
