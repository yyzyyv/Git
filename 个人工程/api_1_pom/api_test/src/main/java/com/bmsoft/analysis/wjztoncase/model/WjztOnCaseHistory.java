package com.bmsoft.analysis.wjztoncase.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class WjztOnCaseHistory {

  private Integer id;
  private String analysisNo;
  private String analysisDimension;
  private String provinceCode;
  private String provinceName;
  private String cityCode;
  private String cityName;
  private String regionCode;
  private String regionName;
  private String beginTime;
  private String endTime;
  private String targetCode;
  private String targetName;
  private String resultX;
  private String resultY;
  private String targetSelected;
  private String explainWord;
  private Integer targetOrder;
  private String targetX;
  private String analysisConditon;
  private String dimensionCode;
  private String sfdbaj;
}
