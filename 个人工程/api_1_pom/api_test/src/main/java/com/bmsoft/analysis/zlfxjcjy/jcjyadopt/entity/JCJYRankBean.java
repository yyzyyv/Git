package com.bmsoft.analysis.zlfxjcjy.jcjyadopt.entity;

import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class JCJYRankBean extends JCJYBaseBean {

  //编码
  private String code;
  //名称
  private String name;

  //提出数 同期
  private Integer tichuTQ;
  //偏差率
  private double pianchalv;
  //占提出总数比例
  private double zhanbi;
  //提出数同比
  private double tichuTB;
}
