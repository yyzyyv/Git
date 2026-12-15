package com.ctsi.sddx;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

/**
 * @Author : lizzu
 * @create 2022/9/3 17:03
 */
@EnableDiscoveryClient
@SpringBootApplication
public class TestFeignApplication {

    public static void main(String[] args) {
        SpringApplication.run(TestFeignApplication.class, args);
    }
}
