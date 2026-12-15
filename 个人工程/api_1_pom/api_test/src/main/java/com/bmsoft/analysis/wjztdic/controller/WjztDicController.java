package com.bmsoft.analysis.wjztdic.controller;

import com.bmsoft.analysis.common.controller.BaseController;
import com.bmsoft.analysis.common.model.BasicResponse;
import com.bmsoft.analysis.wjztdic.model.ProvinceTreeDTO;
import com.bmsoft.analysis.wjztdic.model.TimeTargetDTO;
import com.bmsoft.analysis.wjztdic.service.WjztDicService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


/**
 * @author liran created on 2019-08-01 专题分析初始化页面，部分接口实现
 */
@RestController
@RequestMapping("wjzt/dic")
public class WjztDicController extends BaseController {


  @Autowired
  private WjztDicService wjztDicService;

  /*
  实现省市区三级联动
   */
  @GetMapping("/getProvinceTree")
  public BasicResponse getProvinceTree() {

    List<ProvinceTreeDTO> provinceTreeDTOList = wjztDicService.getProvinceTree();
    return toResponseSuccess(provinceTreeDTOList);


  }

  /*
  获取时间选择维度
   */
  @GetMapping("/getTimeTarget")
  public BasicResponse getTimeTarget() {
    List<TimeTargetDTO> timeTargetDTOS = wjztDicService.getTimeTarget();
    return toResponseSuccess(timeTargetDTOS);
  }


}
