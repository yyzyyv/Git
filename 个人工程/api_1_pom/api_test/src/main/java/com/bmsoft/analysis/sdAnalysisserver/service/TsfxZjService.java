package com.bmsoft.analysis.sdAnalysisserver.service;

import java.util.Map;

public interface TsfxZjService {

    Map<String, Object> xsspjd(String bmId, String dwbm, String fdwbm, String startDate, String endDate);

    Map<String, Object> jdjzjjz(String bmId, String dwbm, String fdwbm, String startDate, String endDate);

    Map<String, Object> jdjzxszxwf(String bmId, String dwbm, String fdwbm, String startDate, String endDate);

    Map<String, Object> sqjzzxjd1(String bmId, String dwbm, String fdwbm, String startDate, String endDate);

    Map<String, Object> sqjzzxjd2(String bmId, String dwbm, String fdwbm, String startDate, String endDate);

    Map<String, Object> ccxzjd(String bmId, String dwbm, String fdwbm, String startDate, String endDate);

    Map<String, Object> blfxrycxfz(String bmId, String dwbm, String fdwbm, String startDate, String endDate);

    Map<String, Object> queryZjAll(String bmId, String dwbm, String fdwbm, String type, String startDate, String endDate);
}
