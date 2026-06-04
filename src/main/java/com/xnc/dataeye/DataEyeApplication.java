package com.xnc.dataeye;

import com.github.pagehelper.autoconfigure.PageHelperAutoConfiguration;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.xnc.dataeye.admin.dao")
public class DataEyeApplication {

    public static void main(String[] args) {
        SpringApplication.run(DataEyeApplication.class, args);
    }

}
