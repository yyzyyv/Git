package com.bmsoft.analysis.wjztdic.model;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
public class ProvinceDTO {

  private String provinceCode;
  private String provinceName;
  private String cityCode;
  private String cityName;
  private String regionCode;
  private String regionName;
  private List<ProvinceTreeDTO> children;
}
