package com.bmsoft.analysis.sdAnalysisserver.service;

import java.util.List;
import java.util.Map;

public interface TsfxQstjService {
    Map<String,Object> queryQstj(String dwbm, String fdwbm, String startDate, String endDate);
    //地图受理数查询
    List<Map<String,Object>> queryDituData(String bmId, String dwbm, String fdwbm, String dituType, String startDate, String endDate);
}


