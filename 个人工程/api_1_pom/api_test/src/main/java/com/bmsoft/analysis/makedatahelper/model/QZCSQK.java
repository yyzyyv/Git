package com.bmsoft.analysis.makedatahelper.model;

import java.math.BigDecimal;
import java.util.Date;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class QZCSQK {

  private String bmsah;

  private String tysah;

  private String xyrbh;

  private String qzcsbh;

  private String sfsc;

  private String cbdwBm;

  private String cbdwMc;

  private Integer fqdwbm;

  private String fql;

  //date->string
  private String cjsj;

  //date->string
  private String zhxgsj;

  private String qzcsDm;

  private String qzcsMc;

  private Date qzcsbgrq;

  private String qzcsbgqkDm;

  private String qzcsbgqkMc;

  //date->string
  private String qzcscqrq;

  private Date bgqzcssqblrq;

  private String bgqzcssqblqkDm;

  private String bgqzcssqblqkMc;

  private String qzcsbglyDm;

  private String qzcsbglyMc;

  private String pzjg;

  private String qzcsdd;

  private String jycs;

  private String zxjg;

  private String jsjzdd;

  private String bzrxm;

  private String bzj;

  //date->string
  private String zxrq;

  //date->string
  private String qzcsjcrq;

  private Date jybyxsctcjyrq;

  private Date bajgcnrq;

  private Date bqssfrq;

  private String zxhzrq;
}