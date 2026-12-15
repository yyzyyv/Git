package com.bmsoft.analysis.criminalinspection.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class ReturnValueDTO {

  private String name;
  private Integer value;

}
