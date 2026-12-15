package com.ctsi.sddx.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;


/**
 * @Author : lizzu
 * @create 2022/9/3 17:37
 */
@FeignClient(value = "feign-provider",fallback = UserHystrix.class)
public interface UserFegin {

    @GetMapping("user/get")
    String findAll();
}


