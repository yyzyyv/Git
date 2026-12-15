package com.bmsoft.analysis.jrfzzt.service;

import com.bmsoft.analysis.wjztoncase.model.WjztBaseReturn;
import com.bmsoft.analysis.wjztoncase.model.WjztoncaseRequestDTO;
import com.bmsoft.analysis.wjztoncase.model.WxjsRequestDTO;
import javax.servlet.http.HttpServletResponse;

/**
 * 金融犯罪逻辑接口
 */
public interface JrfzCaseService {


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
