package com.bmsoft.analysis.zlfxjcjy.jcjyadopt.dto.responseDto;

import com.bmsoft.analysis.zlfxjcjy.jcjyadopt.entity.JCJYBaseBean;
import java.util.List;
import java.util.Map;
import lombok.Data;

@Data
public class JcjyHistogramDetails {

  //月份列表
  private List<String> months;
  //按月份为键的数据详情
  private Map<String, JCJYBaseBean> details;
  //提出数列表
  private List<Integer> tcList;
  //采纳数列表
  private List<Integer> cnList;
  //采纳率 列表
  private List<Double> cnlList;


}
