package com.bmsoft.analysis.wjztoncase.model;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @Classname BasicIndexRQ
 * @Description 基础数据指标
 * @Date 2019/8/2 9:58
 * @Created by lxh
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BasicIndexRQ {

  //地域条件
  private Area area;
  //日期区间条件
  private DateInterval dateInterval;

  //专题分析名称，如危驾专题分析、金融类犯罪情况分析。。。
  private String topicName;
  //分析指标名称，如案卡分析、嫌疑人分析
  private String analysisIndexName;
  //基本数据指标名称，英文
  private List<String> basicIndexName;


  @Data
  @Builder
  @NoArgsConstructor
  @AllArgsConstructor
  public static class Area {

    //省级代码
    private String provinceCode;
    //省级名称
    private String provinceName;
    //市级代码
    private String cityCode;
    //市级名称
    private String cityName;
    //区、县级代码
    private String townCode;
    //区、县级名称
    private String townName;
  }

  @Data
  @Builder
  @NoArgsConstructor
  @AllArgsConstructor
  public static class DateInterval {

    //查询日期名称，如受理日期、审结日期
    private String queryName;
    //起始时间
    private String from;
    //截至时间
    private String to;
  }
}
