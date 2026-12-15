package com.bmsoft.analysis.zlfxjcjy.jcjyadopt.entity;

import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class JCJYHistogrBean extends JCJYBaseBean {

  //年-月的 String 日期
  private String yearOfMonth;
}
