package com.bmsoft.analysis.wjztoncase.mapper;

import com.bmsoft.analysis.wjztoncase.model.WjztOnCaseHistory;
import com.bmsoft.analysis.wjztoncase.model.WxjsRequestDTO;
import java.util.List;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface WjztoncaseHistoryMapper {

  //将分析结果插入到历史表
  void insertAnalysisHistory(WjztOnCaseHistory wjztOnCaseHistory);

  //获取分析历史数据根据 分析号码【一个用户在一个页面的分析流程】
  List<WjztOnCaseHistory> getHistoryByAnalysisNo(String analysisNo);

  //根据提供的分析步数、分析号码 获取指定的一条历史数据
  WjztOnCaseHistory getHistoryByOrdey(Integer analysisOrder, String analysisNo);

  //根据分析号码、分析指标获取符合要求的一条历史数据
  WjztOnCaseHistory getByNoAndCode(WxjsRequestDTO wxjsRequestDTO);

  void deleteAnalysisHistory(WxjsRequestDTO wxjsRequestDTO);

//  List<WjztOnCaseHistory> getTargetX(String analysisNo);

//  List<WjztOnCaseHistory> getTargetSelectedList(String analysisNo);
}
