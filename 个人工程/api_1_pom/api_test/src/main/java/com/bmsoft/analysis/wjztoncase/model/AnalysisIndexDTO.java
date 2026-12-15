package com.bmsoft.analysis.wjztoncase.model;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class AnalysisIndexDTO {

  private List<String> baseFlagList;
  private String analysisNo;
  private Integer targetNo;
  private String targetCode;
  private String targetName;
  private String baseFlagCode;
  private String baseFlagName;
  private String provinceCode;
  private String cityCode;
  private String regionCode;
  private String beginTime;
  private String endTime;
  private String targetValue;
  private String analysisConditon;

  //数据展现的横坐标
  private List<String> dataList;
  //数据叠加图展现对象
  private List<DataShowDetail> seriersList;
  //数据下钻的维度
  private String dataCode;
  //数据分析下钻的分析指标
  private String anlysisCode;
  //数据分析下钻额分析指标个数
  private String analysisValue;


}
