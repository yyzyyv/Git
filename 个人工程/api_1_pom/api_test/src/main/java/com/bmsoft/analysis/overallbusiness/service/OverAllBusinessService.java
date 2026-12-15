package com.bmsoft.analysis.overallbusiness.service;

import java.util.Map;


public interface OverAllBusinessService {

  Map<String, Object> queryState();

  Map<String, Object> queryFourLawCase();

  Map<String, Object> queryNationwide();

  Map<String, Object> queryCadre();

  Map<String, Object> queryFourLawCaseCircle();

  Map<String, Object> getBasicData();
  
  Map<String, Object> getAnalysisTargetAll();

  Map<String, Object> getJrfzAnalysisTargetAnBasic();

  Map<String, Object> getZwfzztAnalysisTargetAnBasic();

  Map<String, Object> getAnalysisTargetAnBasic();

}
