package com.bmsoft.analysis.sdAnalysisserver.service;

import java.util.List;
import java.util.Map;

public interface TsfxScdbService {

    List<Map<String,Object>> queryDituData(String bmId, String dwbm, String fdwbm, String dituType, String startDate, String endDate);

    Map<String,Object> queryKtfx(String bmId, String dwbm, String fdwbm, String type, String startDate, String endDate, Map<String, Object> pballDataMap);

    Map<String,Object> queryZmfx(String bmId, String dwbm, String fdwbm, String type, String startDate, String endDate, Map<String, Object> pballDataMap);

    Map<String,Object> queryBhbqs(String bmId, String dwbm, String fdwbm, String startDate, String endDate);

    Map<String,Object> queryBhqpx(String bmId, String dwbm, String fdwbm, String startDate, String endDate);

    Map<String,Object> queryBbfyfh(String bmId, String dwbm, String fdwbm, String startDate, String endDate);

    Map<String,Object> queryAll(String bmId, String dwbm, String fdwbm, String type, String startDate, String endDate);

    public  void queryBpbfyfhCity(String bmId, String dwbm, String fdwbm, Map<String, Object> resultMap, String startDate, String endDate, Map<String, Object> pballDataMap);

    //定时任务执行
    Map<String,Object> queryScheduledTask(String bmId, String dwbm, String fdwbm, String type, String startDate, String endDate);

    //查询饼图数据
    Map<String,Object> queryPie(String bmId, String dwbm, String fdwbm, String type, String startDate, String endDate);



}
