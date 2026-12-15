package com.bmsoft.analysis.overallbusiness.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Demo {

  // id
  private String id;
  // 地区
  private String area;
  // 案件状态1.案件受理
  private String state;
  // 案由
  private String reason;
  // 案件数量
  private Integer number;
  // 案件类型
  private String type;
  //创建时间
  private String gmtCreate;



}
