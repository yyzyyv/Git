package com.bmsoft.analysis.criminalinspection.service;

import com.bmsoft.analysis.criminalinspection.model.CrimeSpection;
import java.util.List;
import java.util.Map;

/**
 * @author liran  created on 2019-07-05
 * 刑检厅案件分析业务接口
 */
public interface CrimeSpectionService {

  List<CrimeSpection> listCrimeSpection();

  Map<String, Object> getPkqkMap();

  Map<String, Object> getQsqkMap();

  Map<String, Object> getAkqkztrsMap();

  Map<String, Object> getAkqkztjsMap();

  Map<String, Object> getAkqkbtrsMap();

  Map<String, Object> getAkqkbtjsMap();

  Map<String, Object> getGfajphqkdqMap();

  Map<String, Object> getGfajphqkayMap();

  Map<String, Object> getZchdjdqkMap();

  Map<String, Object> getLajdqkMap();

  Map<String, Object> getSpjdqkMap();


}
