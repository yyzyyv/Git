package com.bmsoft.analysis.wjztdic.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
public class TimeTargetDTO {

  private String value;
  private String label;
}
