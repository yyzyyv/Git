package com.bmsoft.analysis.wjztoncase.model;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @Classname AnalysisIndexRS
 * @Description 基础/分析指标
 * @Date 2019/8/2 9:58
 * @Created by lxh
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AnalysisIndexRS {

  //X轴基础数据指标名称
  private List<String> data;
  //Y轴数据
  private List<Series> series;
  //分析操作的key
  private String analysisNo;
  //是否选中的基础数据全为空，为空则为0，不为空则为1
  private Integer dataCount;

  @Data
  @Builder
  @NoArgsConstructor
  @AllArgsConstructor
  public static class Series {

    @Builder.Default
    private String type = "bar";
    //柱图宽度.x轴超过12个，barWidth 属性去掉
    @Builder.Default
    private Integer barWidth = 50;
    @Builder.Default
    private String stack = "使用情况";
    //单个柱子分段名称
    private String name;
    //单个柱子分段数据
    private List<Integer> data;
  }

}
