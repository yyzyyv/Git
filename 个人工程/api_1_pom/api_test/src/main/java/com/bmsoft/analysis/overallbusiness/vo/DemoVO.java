package com.bmsoft.analysis.overallbusiness.vo;

import lombok.Data;

@Data
public class DemoVO {

  //
  private Integer id;
  //唯一CODE值
  private String codeNo;
  //code代表名字
  private String codeName;
  //父级CODE码
  private String codeParentCode;
  //展示名称
  private String codeView;


}
