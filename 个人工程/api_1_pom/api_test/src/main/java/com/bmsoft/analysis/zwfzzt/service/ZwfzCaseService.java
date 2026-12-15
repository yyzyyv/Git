package com.bmsoft.analysis.zwfzzt.service;

import javax.servlet.http.HttpServletResponse;

import com.bmsoft.analysis.wjztoncase.model.WjztBaseReturn;
import com.bmsoft.analysis.wjztoncase.model.WjztoncaseRequestDTO;
import com.bmsoft.analysis.wjztoncase.model.WxjsRequestDTO;

public interface ZwfzCaseService {

	  //初始化数据
	  WjztBaseReturn getInitCaseAnalysis(WjztoncaseRequestDTO wjztoncaseRequestDTO);

	  //下钻
	  WjztBaseReturn getDownView(WxjsRequestDTO wxjsRequestDTO);

	  //新增分析指标
	  WjztBaseReturn getAnalysisView(WxjsRequestDTO wxjsRequestDTO);

	  //上钻
	  WjztBaseReturn getUpTarget(WxjsRequestDTO wxjsRequestDTO);

	  //导出
	  void getCaseExport(String analysisNo, HttpServletResponse response) throws Exception;
}
