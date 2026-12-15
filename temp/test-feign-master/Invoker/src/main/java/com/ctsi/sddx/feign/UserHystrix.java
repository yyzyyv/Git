package com.ctsi.sddx.feign;

import org.springframework.stereotype.Component;

/**
 * @Author : lizzu
 * @create 2022/9/3 17:38
 */
@Component
public class UserHystrix implements UserFegin {
    @Override
    public String findAll() {
        return "服务调用失败！！！";
    }
}

