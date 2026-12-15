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
public class WxjsRequestDTO {

  private List<String> baseTargetCodeList;
  private String baseTargetCode;
  private String baseTargetName;
  private List<String> analysisTargetCodeList;
  private String analysisTargetCode;
  private String analysisTargetName;
  private String detailCode;
  private String detailName;
  private List<String> xAxis;
  private List<DataShowDetail> dataShowDetailList;
  private String analysisNo;
  private Integer analysisOrder;

  private String provinceCode;
  private String cityCode;
  private String regionCode;
  private String beginTime;
  private String endTime;
  private String analysisConditon;
  private String baseFlag;
  //我设置的
  private String alias;
  private String aliass;
  private String aliasTwo;
  private String analysisTargetCodeTwo;
  private String analysisConditoTwo;
  private String aliasThree;
  /*嫌疑人分析维度*/
  private List<CodeVsName> crumbsKeyArr;

  @Data
  @Builder
  @NoArgsConstructor
  @AllArgsConstructor
  public static class CodeVsName {

    private String codeNo;
    private String codeName;
  }

}
