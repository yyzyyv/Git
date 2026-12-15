package com.bmsoft.analysis.wjztoncase.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class Test {

  private String bMSAH;
  private String tYSAH;
  private String sFSC;
  private String sFYGXTSJ;
  private String cBDW_BM;
  private String cBDW_MC;
  private String fQDWBM;
  private String fQL;
  private String cJSJ;
  private String zHXGSJ;
  private String sLRQ;
  private String aJMC;
  private String aJLB_BM;
  private String aJLB_MC;
  private String ySAY_AYDM;
  private String ySAY_AYMC;
  private String ySDW_DWMC;
  private String ySDW_DWDM;
  private String dQJD;
  private String sfdbaj;
  private String sfswaj;
  private String sfzxhd;
  private String yjzt;
  private String jyyjzt;
  private String sfjbaj;

  /**
   * 嫌疑人基本信息表字段
   */
  private String xyrbmsah;
  private String xyrtysah;
  private String xyrbh;
  private String xyrsfsc;
  private String xyrcbdwbm;
  private String xyrcbdwmc;
  private String xyrfqdwbm;
  private String xyrfqdwmc;
  private String xyrfql;
  private String xyrcjsj;
  private String xyrzhxgsj;
  private String xyrsfzf;
  private String xyrxm;

  /**
   * 嫌疑人情况
   */
  private String sjrq;
  private String cHQSRQ;
//  private String xyrqkbmsah;
//  private String xyrqkxyrbh;

  /**
   * 审查起诉表
   */
   private String sJQKMC;
   private String tCKSRQ;
   private String yctcrq; //一次退回补充侦查数
   private String ectcrq; //二次退回补充侦查案件数
  /**
   * TZGAJGLARQ
   * GAJGZDLARQ
   * LATZGACARQ
   * LAGAJGZDCARQ
   * AJLB_BM
   */
  private String tzgajglarq;
  private String gajgzdlarq;
  private String latzgacarq;
  private String lagajgzdcarq;

}