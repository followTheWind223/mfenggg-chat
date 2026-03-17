package com.mfenggg.deepseek;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@MapperScan("com.mfenggg.deepseek.mapper")
@SpringBootApplication
public class DeepseekApplication {

    public static void main(String[] args) {
        SpringApplication.run(DeepseekApplication.class, args);
    }

}
