package com.ctsi.sddx.controller;

import com.ctsi.sddx.feign.UserFegin;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * @Author : lizzu
 * @create 2022/9/3 17:10
 */
@RestController
@RequestMapping("/user")
public class UserController {


    @Resource
    private UserFegin userFegin;

    @PostMapping("feign")
    public String getDeviceListByPage() {
        return userFegin.findAll();
    }


//
//    @Autowired
//    OrderServiceInterface orderServiceInterface;
//    OrderServiceClient orderServiceClient;

//    @ApiOperation("分页查询订单信息")
//    @PostMapping("findOrderByPage")
//    public String getDeviceListByPage(@RequestBody OrderDTO orderDTO) {
////        orderDTO.validate();//分页参数校验
//
//        //远程调用
//        return userFegin.findAll(orderDTO);
//    }

//    @PostMapping("feign")
//    public PageResult<OrderBO> getDeviceListByPage(@RequestBody com.ctsi.sddx.order.dto.OrderDTO orderDTO){
//        return orderServiceInterface.getDeviceListByPage(orderDTO);
//    }
}
