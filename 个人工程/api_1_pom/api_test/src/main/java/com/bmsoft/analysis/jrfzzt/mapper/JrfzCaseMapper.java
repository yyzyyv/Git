package com.bmsoft.analysis.jrfzzt.mapper;

import com.bmsoft.analysis.wjztoncase.model.TargetResultMap;
import com.bmsoft.analysis.wjztoncase.model.WjztOnCaseHistory;
import com.bmsoft.analysis.wjztoncase.model.WjztoncaseRequestDTO;
import com.bmsoft.analysis.wjztoncase.model.WxjsRequestDTO;
import java.util.List;
import org.apache.ibatis.annotations.Mapper;

/**
 * 金融犯罪专题  mapper接口类
 */
@Mapper
public interface JrfzCaseMapper {

  int getAcceptCaseCount(WjztoncaseRequestDTO wjztoncaseRequestDTO);

  int getActionCaseCount(WjztoncaseRequestDTO wjztoncaseRequestDTO);

  int getNoActionCaseCount(WjztoncaseRequestDTO wjztoncaseRequestDTO);

  int getRecallActionCaseCount(WjztoncaseRequestDTO wjztoncaseRequestDTO);

  int getJdlaCaseCount(WjztoncaseRequestDTO wjztoncaseRequestDTO);

  int getJdcxCaseCount(WjztoncaseRequestDTO wjztoncaseRequestDTO);

  // 受理案件数
  List<TargetResultMap> getAcceptCaseCountAnalysis(WxjsRequestDTO wxjsRequestDTO);

  //起诉案件数
  List<TargetResultMap> getActionCaseCountAnalysis(WxjsRequestDTO wxjsRequestDTO);

  //不起诉案件数
  List<TargetResultMap> getTargetViewActionCountBQS(WxjsRequestDTO wxjsRequestDTO);

  //撤回起诉案件数
  List<TargetResultMap> getChqsajs(WxjsRequestDTO wxjsRequestDTO);

  //监督立案案件数
  List<TargetResultMap> getResultMapJdlaajs(WxjsRequestDTO wxjsRequestDTO);

  //监督撤销案件数
  List<TargetResultMap> getResultMapJdcxajs(WxjsRequestDTO wxjsRequestDTO);


}
