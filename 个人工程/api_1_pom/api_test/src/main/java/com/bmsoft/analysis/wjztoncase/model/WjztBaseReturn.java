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
public class WjztBaseReturn {

  private List<String> data;
  List<DataShowDetail> series;
  private List<String> xAxis;
  private List<Integer> yAxis;
  private String analysisNo;
  private Integer targetNo;
  private String baseFlag;
  private Integer dataCount;

}
