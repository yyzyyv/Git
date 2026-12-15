package com.bmsoft.analysis.makedatahelper.controller;

import com.bmsoft.analysis.common.controller.BaseController;
import com.bmsoft.analysis.common.model.BasicResponse;
import com.bmsoft.analysis.makedatahelper.service.MakeDataService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @Classname MakeDataController
 * @Description TODO
 * @Date 2019/9/23 17:15
 * @Created by lxh
 */
@RestController
@RequestMapping("/makeData")
public class MakeDataController extends BaseController {

  @Autowired
  private MakeDataService makeDataService;

  /**
   * @Description 造数据
   * @date 2019/8/8 10:23
   * @author lxh
   */
  @RequestMapping("/init")
  public BasicResponse init() {

    try {
      makeDataService.init();
      return toResponseMsgSuccess("执行成功");
    } catch (Exception e) {
      e.printStackTrace();
      return toResponseMsgFail(e.getMessage());
    }
  }

  /**
   * @Description 造数据
   * @date 2019/8/8 10:23
   * @author lxh
   */
  @RequestMapping("/makeRandomBaseData")
  public BasicResponse makeRandomBaseData() {

    try {
      makeDataService.makeRandomBaseData();
      return toResponseMsgSuccess("执行成功");
    } catch (Exception e) {
      e.printStackTrace();
      return toResponseMsgFail(e.getMessage());
    }
  }
}
