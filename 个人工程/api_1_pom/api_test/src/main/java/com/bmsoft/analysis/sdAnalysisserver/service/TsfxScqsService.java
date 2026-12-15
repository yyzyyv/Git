package com.bmsoft.analysis.sdAnalysisserver.service;

import java.util.List;
import java.util.Map;

public interface TsfxScqsService {


    List<Map<String,Object>> queryDituData(String bmId, String dwbm, String fdwbm, String dituType, String startDate, String endDate);

    Map getqsajdata(String bmId, String dwbm, String fdwbm, String type, String startDate, String endDate);

    Map getqsbqsdata(String bmId, String dwbm, String fdwbm, String type, String startDate, String endDate, Map<String, Object> pballDataMap);

    Map getqsbjdata(String bmId, String dwbm, String fdwbm, String type, String startDate, String endDate, Map<String, Object> pballDataMap);

    Map getbqsfyfhdata(String bmId, String dwbm, String fdwbm, String startDate, String endDate);

    Map querypjqkdata(String bmId, String dwbm, String fdwbm, String startDate, String endDate);
    //查询起诉页面全部内容
    Map queryAll(String bmId, String dwbm, String fdwbm, String type, String startDate, String endDate);

    //定时任务方法
    Map<String,Object> queryScheduledTask(String bmId, String dwbm, String fdwbm, String type, String startDate, String endDate);

    Map<String, Object> queryPie(String bmId, String dwbm, String fdwbm, String type, String startDate, String endDate);
}
