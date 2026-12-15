package com.bmsoft.analysis.zlfxjcjy.jcjyadopt.entity;


import java.util.Date;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class JCJYSelBean {

  //当前开始时间
  private Date curStart;
  //当前结束时间
  private Date curEnd;
  //当前开始时间去年此时
  private Date lastStart;
  //当前结束时间去年此时
  private Date lastEnd;
  //地市编码
  private String cityCode;
  //地市等级
  private byte level;
  //模糊查询  地市编码
  private String likeCode;
  //案件类别编码
  private String ajlb_bm;
  //当前时间的当月第一天
  private Date curFristDayOfMonth;
  //当前时间的当前月的最后一天
  private Date curLastDayOfMonth;


}
