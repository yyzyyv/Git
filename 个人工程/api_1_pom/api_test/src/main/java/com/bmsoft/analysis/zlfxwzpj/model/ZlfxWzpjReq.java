package com.bmsoft.analysis.zlfxwzpj.model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class ZlfxWzpjReq {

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

  //无罪判决省份排名-标识
  @Builder.Default
  private String flagWzpjSfPm="ys";

  //无罪判决案由排名-标识
  @Builder.Default
  private String flagWzpjAyPm="ys";

  //无罪判决情况 数字部分-标识
  @Builder.Default
  private String flagWzpjSz="ys";

  //人员列表-标识
  @Builder.Default
  private String kpiType="一审";

}
