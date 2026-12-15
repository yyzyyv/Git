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
public class ProvinceTreeDTO {

  private String value;
  private String label;
  private List<ProvinceTreeDTO> children;

}
