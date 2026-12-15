package com.ctsi.sddx;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @Author : lizzu
 * @create 2022/9/3 17:01
 */
@RestController
@RequestMapping("/user")
public class UserController {

    @GetMapping("/get")
    public String findAll() {
        return "服务调用成功";
    }

}