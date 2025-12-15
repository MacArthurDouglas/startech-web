package com.startech;

import com.startech.service.UserService;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.ServletComponentScan;

@SpringBootApplication
@ServletComponentScan
@MapperScan("com.startech.mapper")
public class StarTechWebApplication {

    public static void main(String[] args) {
        SpringApplication.run(StarTechWebApplication.class, args);
    }

}
