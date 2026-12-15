package com.bmsoft.analysis.wjztdic.model;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DicDTO {

  private String dicCode;
  private String dicName;

}
