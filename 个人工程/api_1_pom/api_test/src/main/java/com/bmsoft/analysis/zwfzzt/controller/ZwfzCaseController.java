package com.bmsoft.analysis.zwfzzt.controller;

import lombok.extern.slf4j.Slf4j;

import javax.servlet.http.HttpServletResponse;

import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.bmsoft.analysis.common.controller.BaseController;
import com.bmsoft.analysis.common.model.BasicResponse;
import com.bmsoft.analysis.wjztoncase.model.WjztBaseReturn;
import com.bmsoft.analysis.wjztoncase.model.WjztoncaseRequestDTO;
import com.bmsoft.analysis.wjztoncase.model.WxjsRequestDTO;
import com.bmsoft.analysis.zwfzzt.service.ZwfzCaseService;

@RestController
@RequestMapping("/zwfzztoncase")
@Slf4j
public class ZwfzCaseController extends BaseController{

	@Autowired
	  private ZwfzCaseService zwfzCaseService;

	  /**
	   * 获取【案卡】维度，多基础指标的初始化分析
	   */
	  @RequestMapping(value = "/getInitCaseAnalysis", method = RequestMethod.POST)
	  public BasicResponse getInitCaseAnalysis(@RequestBody WjztoncaseRequestDTO wjztoncaseRequestDTO) {

	    WjztBaseReturn result = zwfzCaseService.getInitCaseAnalysis(wjztoncaseRequestDTO);
	    return toResponseSuccess(result);
	  }

	  /**
	   * 新增分析指标（第一次添加【可多基础指标】，再次添加【明确基础指标】） 下钻【明确基础指标，明确分析指标【明确基础指标】】
	   */
	  @RequestMapping(value = "/getTargetAnalysis", method = RequestMethod.POST)
	  public BasicResponse getTargetDetailAnalysis(@RequestBody WxjsRequestDTO wxjsRequestDTO) {
	    WjztBaseReturn slajsResult = null;
	    String analysisTargetCode = wxjsRequestDTO.getAnalysisTargetCode();
	    String detailCode = wxjsRequestDTO.getDetailCode();
	    int orderNum = wxjsRequestDTO.getAnalysisOrder();
	    if (orderNum % 2 == 0 && StringUtils.isBlank(detailCode)) {
	      return toResponseMsgFail("请确认正确传递下钻坐标");
	    }
	    //传递了  基础指标CODE/分析指标CODE/下钻的柱图CODE   （判定为下钻）
	    if (StringUtils.isNotBlank(analysisTargetCode) && StringUtils.isNotBlank(detailCode)) {
	      slajsResult = zwfzCaseService.getDownView(wxjsRequestDTO);
	    }
	    if (StringUtils.isNotBlank(analysisTargetCode) && StringUtils.isBlank(detailCode)) {
	      slajsResult = zwfzCaseService.getAnalysisView(wxjsRequestDTO);
	    }
	    return toResponseSuccess(slajsResult);
	  }


	  /**
	   * 2019-08-12 上钻【1、上钻到初始化数据 2、上钻到某个分析指标】
	   */
	  @RequestMapping(value = "/getUpTarget", method = RequestMethod.POST)
	  public BasicResponse getUpTarget(@RequestBody WxjsRequestDTO wxjsRequestDTO) {
	    WjztBaseReturn result = zwfzCaseService.getUpTarget(wxjsRequestDTO);
	    return toResponseSuccess(result);
	  }

	  /**
	   * 导出
	   */
	  @RequestMapping(value = "/getCaseExport", method = RequestMethod.GET)
	  public void getCaseExport(String analysisNo, HttpServletResponse response) {
		  
	    try {
	    	zwfzCaseService.getCaseExport(analysisNo, response);
	    } catch (Exception e) {
	      e.printStackTrace();
	    }
	  }

}
