package com.bmsoft.analysis.zlfxjcjy.jcjyadopt.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class JCJYBaseBean {

  //提出数
  protected Integer tichushu;
  //采纳数
  protected Integer cainashu;
  //采纳率
  protected Double cainalv;
}
