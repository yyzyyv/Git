package com.bmsoft.analysis.wjztoncase.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @Classname AnalysisIndexTemporary
 * @Description TODO
 * @Date 2019/8/7 9:43
 * @Created by lxh
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AnalysisIndexTemporary {

  private Integer id;
  //key
  private String analysisKey;
  //面包屑
  private String crumbsKey;
  //面包屑
  private String crumbsKeyCn;
  //分析RQ
  private String analysisIndexRQ;
  //分析RS
  private String analysisIndexRS;
  //基础指标RQ，只有保存地域条件和时间条件
  private String basicIndexRQ;
  //阶段，获取基础数据指标初始化操作位阶段1
  private Integer stage;
  //多柱单段标识
  private Integer upView;
  //where条件，仅保存在stage=1的。即第一条数据里面
  private String basicCondition;
}
