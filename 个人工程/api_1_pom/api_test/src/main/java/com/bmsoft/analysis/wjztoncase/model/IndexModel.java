package com.bmsoft.analysis.wjztoncase.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @Classname IndexModel
 * @Description TODO
 * @Date 2019/8/2 10:34
 * @Created by lxh
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class IndexModel {

  private Integer id;
  private String codeNo;
  private String codeName;
  private String codeParentCode;
  private Integer codeFlag;
  private String codeView;
  private String codeDescribe;
  private Integer wxjsFlag;
  private String dataIndex;
  private String analysisIndex;
  private String unit;
}
