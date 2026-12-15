package com.bmsoft.analysis.makedatahelper.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class MX {

  private String bmsah;

  private String tysah;

  private String sfsc;

  private String cbdwBm;

  private String cbdwMc;

  private Integer fqdwbm;

  private String fql;

  //date->string
  private String cjsj;

  //date->string
  private String zhxgsj;
  private String ajxzDm;
  private String ajxzMc;
}