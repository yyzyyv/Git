package com.bmsoft.analysis.sdAnalysisserver.service;

import java.util.List;
import java.util.Map;

public interface TsfxDjdjService {

    List<Map<String,Object>> getZzjgTree(String dwbm);

    Map<String, Object> queryData(String dwbm, String type);

    Map<String, List> getCriteriaList();

    List<Map<String, Object>> QueryJcg(String xm, String dwbm, String zzmmbm, String sfye, String nlbm, String zgxlbm, String flbm, String swbm, String zbqkbm);

    Map<String, Object> querydyData(String dwbm, String type);

    List<Map<String,Object>> queryJc(String jcbm, String bmbm, String dwbm, String xm, String start, String end);

    List<Map<String,Object>> queryJclb();

    List<Map<String, Object>> queryXx(String sfzh);

    List<Map<String,Object>> dwglLogin(String cardId);
}
