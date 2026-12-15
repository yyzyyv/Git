package com.bmsoft.analysis.sdAnalysisserver.service;

import java.util.Map;

public interface TsfxWjService {

    Map<String,Object> wcnrbb(String startDate, String endDate, String bmid, String dwbm, String fdwbm);

    Map<String,Object> wcnrbqs(String startDate, String endDate, String bmid, String dwbm, String fdwbm);

    Map<String,Object> wcnrftjbqs(String startDate, String endDate, String bmid, String dwbm, String fdwbm);

    Map<String,Object> wcnrpbs(String startDate, String endDate, String bmid, String dwbm, String fdwbm);

    Map<String,Object> wcnrqss(String startDate, String endDate, String bmid, String dwbm, String fdwbm);

    Map<String,Object> queryWjAll(String type, String startDate, String endDate, String bmid, String dwbm, String fdwbm);

    Map<String,Object> wcnrxyr(String startDate, String endDate, String bmid, String dwbm, String fdwbm);

    Map<String,Object> wcnrqhkt(String startDate, String endDate, String bmid, String dwbm, String fdwbm);

    //定时任务方法
    Map<String,Object> queryScheduledTask(String bmId, String dwbm, String fdwbm, String type, String startDate, String endDate);

}
