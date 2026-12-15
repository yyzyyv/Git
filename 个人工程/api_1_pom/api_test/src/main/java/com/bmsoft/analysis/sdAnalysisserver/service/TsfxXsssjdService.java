package com.bmsoft.analysis.sdAnalysisserver.service;

import java.util.Map;

public interface TsfxXsssjdService {
    //监督立案
    Map<String,Object> queryJdla(String bmId, String dwbm, String fdwbm, String type, String startDate, String endDate);

    Map<String,Object> queryKtfx(String type);

    Map<String,Object> queryZmfx(String type);

    Map<String,Object> queryBhbqs();

    Map<String,Object> queryBhqpx();
   //监督撤案
    Map<String, Object> queryJdca(String bmId, String dwbm, String fdwbm, String type, String startDate, String endDate);

    Map<String, Object> queryJdlaPjqk(String bmId, String dwbm, String fdwbm, String type, String startDate, String endDate);
   ////侦查监督工作;监督纠正侦查机关活动违法各地采纳率情况
    Map<String, Object> queryZcjd1(String bmId, String dwbm, String fdwbm, String type, String startDate, String endDate);
    //侦查监督工作;监督纠正漏捕情况
    Map<String, Object> queryZcjd2(String bmId, String dwbm, String fdwbm, String type, String startDate, String endDate);
    //侦查监督工作;监督纠正漏诉情况
    Map<String, Object> queryJzls(String bmId, String dwbm, String fdwbm, String type, String startDate, String endDate);
    //侦查监督工作;刑事审判监督工作
    Map<String, Object> queryXssp(String bmId, String dwbm, String fdwbm, String type, String startDate, String endDate);
    //查询刑事诉讼监督页面的全部数据
    public Map<String, Object> queryXsssjdAll(String bmId, String dwbm, String fdwbm, String type, String startDate, String endDate);
}
