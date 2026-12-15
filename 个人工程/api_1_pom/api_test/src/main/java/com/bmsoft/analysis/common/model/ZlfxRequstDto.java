package com.bmsoft.analysis.common.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class ZlfxRequstDto {

  private String code;
  private int lvl;

  private int nextLvl;
  private int upLvl;

  @Builder.Default
  private String beginTime = LocalDate.now().getYear() + "-01-01";
  @Builder.Default
  private String endTime = LocalDate.now().format(DateTimeFormatter.ISO_DATE);
  
  private String upBeginTime;
  private String upEndTime;

  //当前页
  private int pageNum=1;
  //每页条数
  private int pageSize=5;
  @Builder.Default
  private String mark="";
  //查询不同人员列表传的标识
  private String rybs="";
  //查询不同案件列表传的标识
  private String ajbs="";


}
