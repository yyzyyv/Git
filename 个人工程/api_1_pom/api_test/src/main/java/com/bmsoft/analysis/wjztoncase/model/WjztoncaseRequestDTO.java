package com.bmsoft.analysis.wjztoncase.model;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class WjztoncaseRequestDTO {

  private List<String> baseFlagList;
  private String provinceCode;
  private String cityCode;
  private String regionCode;
  private String beginTime;
  private String endTime;

  private String analysisFlag;

}
