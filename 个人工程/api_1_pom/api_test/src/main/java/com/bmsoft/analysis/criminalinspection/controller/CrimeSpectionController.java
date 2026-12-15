package com.bmsoft.analysis.criminalinspection.controller;

import com.bmsoft.analysis.common.controller.BaseController;
import com.bmsoft.analysis.common.model.BasicResponse;
import com.bmsoft.analysis.criminalinspection.model.CrimeSpection;
import com.bmsoft.analysis.criminalinspection.service.CrimeSpectionService;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author liran created on 2019-07-05
 */
@RestController
@RequestMapping("xjt/analysis")
public class CrimeSpectionController extends BaseController {

  @Autowired
  private CrimeSpectionService crimeSpectionService;

  @GetMapping("getXjtAnalysis")
  public BasicResponse zzt() {

    List<CrimeSpection> crimeSpectionList = crimeSpectionService.listCrimeSpection();
    System.out.println(crimeSpectionList);
    Map<String, Object> pkqkMap = crimeSpectionService.getPkqkMap();
    Map<String, Object> qsqkMap = crimeSpectionService.getQsqkMap();
    Map<String, Object> akqkztrsMap = crimeSpectionService.getAkqkztrsMap();
    Map<String, Object> akqkztjsMap = crimeSpectionService.getAkqkztjsMap();
    Map<String, Object> akqkbtrsMap = crimeSpectionService.getAkqkbtrsMap();
    Map<String, Object> akqkbtjsMap = crimeSpectionService.getAkqkbtjsMap();
    Map<String, Object> gfajphqkdqMap = crimeSpectionService.getGfajphqkdqMap();
    Map<String, Object> gfajphqkayMap = crimeSpectionService.getGfajphqkayMap();
    Map<String, Object> zchdjdqkMap = crimeSpectionService.getZchdjdqkMap();
    Map<String, Object> lajdqkMap = crimeSpectionService.getLajdqkMap();
    Map<String, Object> spjdqkMap = crimeSpectionService.getSpjdqkMap();

    Map<String, Map> resultMap = new HashMap<>();
    resultMap.put("pbqk", pkqkMap);
    resultMap.put("qsqk", qsqkMap);
    resultMap.put("akqkztrs", akqkztrsMap);
    resultMap.put("akqkztjs", akqkztjsMap);
    resultMap.put("akqkbtrs", akqkbtrsMap);
    resultMap.put("akqkbtjs", akqkbtjsMap);
    resultMap.put("gfajphqkdq", gfajphqkdqMap);
    resultMap.put("gfajphqkay", gfajphqkayMap);
    resultMap.put("zchdjdqk", zchdjdqkMap);
    resultMap.put("lajdqk", lajdqkMap);
    resultMap.put("spjdqk", spjdqkMap);

    return toResponseSuccess(resultMap);

  }

}
