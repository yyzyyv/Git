package com.bmsoft.analysis.zlfx.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class ZlfxRequest {

  private List<String> baseFlagList;

  private String provinceCode;
  private String cityCode;
  private String regionCode;
  private String beginTime;
  private String endTime;

  // 上层不捕案件数
  private int bbajs;
  // 上层不捕嫌疑人数
  private int bbxyrs;

}
