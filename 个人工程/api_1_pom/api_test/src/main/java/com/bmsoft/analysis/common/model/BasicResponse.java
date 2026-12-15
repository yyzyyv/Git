package com.bmsoft.analysis.common.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class BasicResponse {

  private Integer reCode;
  private String reMsg;
  private Object req;
  private Object data;
}
