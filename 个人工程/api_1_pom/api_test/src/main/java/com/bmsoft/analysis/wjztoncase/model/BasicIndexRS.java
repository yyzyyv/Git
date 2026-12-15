package com.bmsoft.analysis.wjztoncase.model;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @Classname BasicIndexRS
 * @Description 基础数据指标
 * @Date 2019/8/2 9:58
 * @Created by lxh
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BasicIndexRS {

  //分析指标信息
  private List<BasicIndexInfo> basicIndexInfo;

  @Data
  @Builder
  @NoArgsConstructor
  @AllArgsConstructor
  public static class BasicIndexInfo {

    //单位
    private String unit;
    //分析基础数据指标代码
    private String code;
    //分析基础数据指标名称
    private String name;
    //数量
    private Long count;
    //数量
    private List<CodeVsCount> codeVsCountList;
  }

}
