package com.bmsoft.analysis.criminalinspection.model;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class CrimeSpection {

  private Integer acceptanceSum;
  private Integer concludeSum;
  private Integer caseSum;
  private Integer personSum;
  private String provinceName;
  private String caseCauseName;
  private String yearMonth;
  private Integer jdjzFlag;

}
