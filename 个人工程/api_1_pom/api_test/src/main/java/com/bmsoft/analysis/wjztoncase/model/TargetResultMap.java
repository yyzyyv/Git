package com.bmsoft.analysis.wjztoncase.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class TargetResultMap {

  private String targetName;
  private String firstTargetName;
  private String secondTargetName;
  private Integer targetValue;

}
