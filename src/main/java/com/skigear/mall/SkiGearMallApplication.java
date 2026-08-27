package com.skigear.mall;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.skigear.mall.mapper")
public class SkiGearMallApplication {

    public static void main(String[] args) {
        SpringApplication.run(SkiGearMallApplication.class, args);
    }
}
