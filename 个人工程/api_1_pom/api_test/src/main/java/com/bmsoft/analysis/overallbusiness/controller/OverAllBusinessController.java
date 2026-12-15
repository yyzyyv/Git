package com.bmsoft.analysis.overallbusiness.controller;

import com.bmsoft.analysis.common.controller.BaseController;
import com.bmsoft.analysis.common.model.BasicResponse;
import com.bmsoft.analysis.overallbusiness.service.OverAllBusinessService;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author Administrator
 *
 * 案件状态的查询 四大检查案件办理情况总览（条形图） 四大检查案件办理情况总览（饼图） 入额干部案件办理情况总览 全国高发案件排名
 */
@RestController
@RequestMapping("")
public class OverAllBusinessController extends BaseController {


  @Autowired
  private OverAllBusinessService overAllBusinessService;


  @RequestMapping("/overAll/getZtywAnalysis")
  public BasicResponse getZtywAnalysis() {
    try {
      Map<String, Object> map = new HashMap<String, Object>();
      Map<String, Object> map1 = overAllBusinessService.queryState();
      Map<String, Object> map2 = overAllBusinessService.queryFourLawCase();
      Map<String, Object> map3 = overAllBusinessService.queryFourLawCaseCircle();
      Map<String, Object> map4 = overAllBusinessService.queryCadre();
      Map<String, Object> map5 = overAllBusinessService.queryNationwide();
      map.put("ajblzl", map1);
      map.put("sdjcajProvince", map2);
      map.put("sdjcajblzl", map3);
      map.put("regbajblzl", map4);
      map.put("qggfajpm", map5);
      return toResponseSuccess(map);
    } catch (Exception e) {
      e.printStackTrace();
      return toResponseMsgFail(e.getMessage());
    }
  }


  @RequestMapping("/overAll/getBasicData")
  public BasicResponse getBasicData() {
    try {
      Map<String, Object> list = overAllBusinessService.getBasicData();
      return toResponseSuccess(list);
    } catch (Exception e) {
      e.printStackTrace();
      return toResponseMsgFail(e.getMessage());
    }
  }

  @RequestMapping(value = "/overAll/getAnalysisTargetAnBasic", method = RequestMethod.GET)
  public BasicResponse getAnalysisTargetAll() {
    try {
      Map<String, Object> list = overAllBusinessService.getAnalysisTargetAll();
      return toResponseSuccess(list);
    } catch (Exception e) { 
      e.printStackTrace();
      return toResponseMsgFail(e.getMessage());
    }
  }

	
  @RequestMapping(value = "/jrfzztoncase/getJrfzAnalysisTargetAnBasic", method = RequestMethod.GET)
  public BasicResponse getJrfzAnalysisTargetAnBasic() {
	try {
	  Map<String, Object> list = overAllBusinessService.getJrfzAnalysisTargetAnBasic();
	  return toResponseSuccess(list);
	 } catch (Exception e) {
	  e.printStackTrace();
	  return toResponseMsgFail(e.getMessage());
	 }
  }
  
  
  @RequestMapping(value = "/zwfzztoncase/getAnalysisTargetAnBasic", method = RequestMethod.GET)
  public BasicResponse getZwfzztAnalysisTargetAnBasic() {
	try {
	  Map<String, Object> list = overAllBusinessService.getZwfzztAnalysisTargetAnBasic();
	  return toResponseSuccess(list);
	 } catch (Exception e) {
	  e.printStackTrace();
	  return toResponseMsgFail(e.getMessage());
	 }
  }
  
  
  @RequestMapping(value = "/wcnrfzztoncase/getAnalysisTargetAnBasic", method = RequestMethod.GET)
  public BasicResponse getAnalysisTargetAnBasic() {
	try {
	  Map<String, Object> list = overAllBusinessService.getAnalysisTargetAnBasic();
	  return toResponseSuccess(list);
	 } catch (Exception e) {
	  e.printStackTrace();
	  return toResponseMsgFail(e.getMessage());
	 }
  }
}
