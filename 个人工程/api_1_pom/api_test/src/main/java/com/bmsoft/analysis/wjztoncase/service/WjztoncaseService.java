package com.bmsoft.analysis.wjztoncase.service;


import com.bmsoft.analysis.wjztoncase.model.AnalysisIndexDTO;
import com.bmsoft.analysis.wjztoncase.model.TargetResultMap;
import com.bmsoft.analysis.wjztoncase.model.WjztBaseReturn;
import com.bmsoft.analysis.wjztoncase.model.WjztoncaseRequestDTO;
import com.bmsoft.analysis.wjztoncase.model.WxjsRequestDTO;
import java.util.List;
import javax.servlet.http.HttpServletResponse;

public interface WjztoncaseService {

  WjztBaseReturn getInitCaseAnalysis(WjztoncaseRequestDTO wjztoncaseRequestDTO);

  List<TargetResultMap> getTargetViewAcceptCount(WxjsRequestDTO wxjsRequestDTO);

  WjztBaseReturn getDownTargetViewAcceptCount(WxjsRequestDTO wxjsRequestDTO);

  List<TargetResultMap>  getTargetViewActionCount(WxjsRequestDTO wxjsRequestDTO);

  WjztBaseReturn getDownView(WxjsRequestDTO wxjsRequestDTO);

  WjztBaseReturn getAnalysisView(WxjsRequestDTO wxjsRequestDTO);

  WjztBaseReturn getUpTarget(WxjsRequestDTO wxjsRequestDTO);

  void makeRandomBaseData();

  void getCaseExport(String analysisNo, HttpServletResponse response) throws Exception;

  void getCaseExportV2(String analysisNo, HttpServletResponse response) throws Exception;
}
