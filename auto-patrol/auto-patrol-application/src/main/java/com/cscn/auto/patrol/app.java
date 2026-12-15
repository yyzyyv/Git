package com.cscn.auto.patrol;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.EnableScheduling;

/**
 * 项目启动
 *
 */
@SpringBootApplication(scanBasePackages = "com.cscn.auto")
@EnableScheduling
@EnableAsync
public class app {
    public static void main( String[] args ) {
        SpringApplication.run(app.class, args);
    }
}
