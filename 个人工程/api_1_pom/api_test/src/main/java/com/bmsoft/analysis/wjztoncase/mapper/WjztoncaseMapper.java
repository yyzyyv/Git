package com.bmsoft.analysis.wjztoncase.mapper;

import com.bmsoft.analysis.wjztoncase.model.TargetResultMap;
import com.bmsoft.analysis.wjztoncase.model.WjztOnCaseHistory;
import com.bmsoft.analysis.wjztoncase.model.WjztoncaseRequestDTO;
import com.bmsoft.analysis.wjztoncase.model.WxjsRequestDTO;
import java.util.List;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface WjztoncaseMapper {

  int getAcceptCaseCount(WjztoncaseRequestDTO wjztoncaseRequestDTO);

  int getActionCaseCount(WjztoncaseRequestDTO wjztoncaseRequestDTO);

  int getNoActionCaseCount(WjztoncaseRequestDTO wjztoncaseRequestDTO);

  int getRecallActionCaseCount(WjztoncaseRequestDTO wjztoncaseRequestDTO);

  int getOpposeActionCaseCount(WjztoncaseRequestDTO wjztoncaseRequestDTO);

  //  获取一次分析的完整操作步骤
  List<WjztOnCaseHistory> getWjztOnCaseHistory(String analysisNo);

  // 新增分析指标进行分析
  List<TargetResultMap> getAcceptCaseCountAnalysis(WxjsRequestDTO wxjsRequestDTO);

  List<TargetResultMap> getActionCaseCountAnalysis(WxjsRequestDTO wxjsRequestDTO);
}
