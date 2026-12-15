package com.bmsoft.analysis.wjztoncase.model;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @Classname AnalysisIndexRQ
 * @Description 分析指标
 * @Date 2019/8/2 9:58
 * @Created by lxh
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AnalysisIndexRQ {

  //分析的操作的key,获取基础数据指标拿到，以后的每一次操作都需要这个key
  private String analysisKey;
  //面包屑，前台不传递，传递面包屑数组
  private String crumbsKey;
  //面包屑，前台不传递，传递面包屑数组
  private String crumbsKeyCn;
  //面包屑数组，前台使用
  private List<String> crumbsKeyArr;
  //x轴中文名称
  private String basicIndexCode;
  //x轴对应的分析指标，前台不传递，根据面包屑拿到
  private String basicIndexName;
}
