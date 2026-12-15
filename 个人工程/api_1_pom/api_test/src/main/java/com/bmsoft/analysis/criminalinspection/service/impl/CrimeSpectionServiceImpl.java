package com.bmsoft.analysis.criminalinspection.service.impl;

import com.bmsoft.analysis.criminalinspection.mapper.CrimeSpectionMapper;
import com.bmsoft.analysis.criminalinspection.model.CrimeSpection;
import com.bmsoft.analysis.criminalinspection.model.ReturnValueDTO;
import com.bmsoft.analysis.criminalinspection.service.CrimeSpectionService;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CrimeSpectionServiceImpl implements CrimeSpectionService {


  @Autowired
  private CrimeSpectionMapper crimeSpectionMapper;

  public List<CrimeSpection> listCrimeSpection() {
    try {
      return crimeSpectionMapper.selectViewCrime();
    } catch (Exception e) {
      e.printStackTrace();
      return null;
    }
  }


  /**
   * xData: ['受理','审结'] yData:[ {value:68, name:'受理'}, {value:450, name:'审结'} ]
   */
  @Override
  public Map<String, Object> getPkqkMap() {
    try {
      Map<String, Object> map = new HashMap<>();
      List<String> listX = new ArrayList<>();
      listX.add("受理");
      listX.add("审结");
      map.put("xData", listX);
      List<ReturnValueDTO> listY = new ArrayList<>();
      CrimeSpection crimeSpection = crimeSpectionMapper.getPkqk();
      listY
          .add(ReturnValueDTO.builder().name("受理").value(crimeSpection.getAcceptanceSum()).build());
      listY.add(ReturnValueDTO.builder().name("审结").value(crimeSpection.getConcludeSum()).build());
      map.put("yData", listY);
      return map;
    } catch (Exception e) {
      e.printStackTrace();
      return null;
    }
  }

  /**
   * xData: ['受理','审结'] yData:[ {value:200, name:'受理'}, {value:61, name:'审结'} ]
   */
  @Override
  public Map<String, Object> getQsqkMap() {
    try {
      Map<String, Object> map = new HashMap<>();
      List<String> listX = new ArrayList<>();
      listX.add("受理");
      listX.add("审结");
      map.put("xData", listX);
      List<ReturnValueDTO> listY = new ArrayList<>();
      CrimeSpection crimeSpection = crimeSpectionMapper.getQsqk();
      listY
          .add(ReturnValueDTO.builder().name("受理").value(crimeSpection.getAcceptanceSum()).build());
      listY.add(ReturnValueDTO.builder().name("审结").value(crimeSpection.getConcludeSum()).build());
      map.put("yData", listY);
      return map;
    } catch (Exception e) {
      e.printStackTrace();
      return null;
    }
  }

  /**
   * xData : ['复议数', '复合数', '不捕申诉数', '逮捕申诉数'], yData:[430, 54, 30, 31]
   */
  @Override
  public Map<String, Object> getAkqkztrsMap() {
    try {
      Map<String, Object> map = new HashMap<>();
      List<String> listX = new ArrayList<>();
      List<Integer> listY = new ArrayList<>();
      listX.add("复议数");
      listX.add("复合数");
      listX.add("不捕申诉数");
      listX.add("逮捕申诉数");
      map.put("xData", listX);
      CrimeSpection crimeSpection1 = crimeSpectionMapper.getAkqkztrs1();
      CrimeSpection crimeSpection2 = crimeSpectionMapper.getAkqkztrs2();
      CrimeSpection crimeSpection3 = crimeSpectionMapper.getAkqkztrs3();
      CrimeSpection crimeSpection4 = crimeSpectionMapper.getAkqkztrs4();
      listY.add(crimeSpection1.getCaseSum());
      listY.add(crimeSpection2.getCaseSum());
      listY.add(crimeSpection3.getCaseSum());
      listY.add(crimeSpection4.getCaseSum());
      map.put("yData", listY);
      return map;
    } catch (Exception e) {
      e.printStackTrace();
      return null;
    }
  }

  /**
   * xData : ['复议数', '复合数', '不捕申诉数', '逮捕申诉数'], yData:[430, 54, 30, 31]
   */
  @Override
  public Map<String, Object> getAkqkztjsMap() {
    try {
      Map<String, Object> map = new HashMap<>();
      List<String> listX = new ArrayList<>();
      List<Integer> listY = new ArrayList<>();
      listX.add("复议数");
      listX.add("复合数");
      listX.add("不捕申诉数");
      listX.add("逮捕申诉数");
      map.put("xData", listX);
      CrimeSpection crimeSpection1 = crimeSpectionMapper.getAkqkztrs1();
      CrimeSpection crimeSpection2 = crimeSpectionMapper.getAkqkztrs2();
      CrimeSpection crimeSpection3 = crimeSpectionMapper.getAkqkztrs3();
      CrimeSpection crimeSpection4 = crimeSpectionMapper.getAkqkztrs4();
      listY.add(crimeSpection1.getPersonSum());
      listY.add(crimeSpection2.getPersonSum());
      listY.add(crimeSpection3.getPersonSum());
      listY.add(crimeSpection4.getPersonSum());
      map.put("yData", listY);
      return map;
    } catch (Exception e) {
      e.printStackTrace();
      return null;
    }
  }

  /**
   * xData:['审结不起诉','附条件不起诉','附条件起诉','审结起诉'] yData:[ {value:335, name:'审结不起诉'}, {value:310,
   * name:'附条件不起诉'}, {value:234, name:'附条件起诉'}, {value:135, name:'审结起诉'} ]
   */
  @Override
  public Map<String, Object> getAkqkbtrsMap() {
    try {
      Map<String, Object> map = new HashMap<>();
      List<String> listX = new ArrayList<>();
      listX.add("审结不起诉");
      listX.add("附条件不起诉");
      listX.add("附条件起诉");
      listX.add("审结起诉");
      map.put("xData", listX);
      CrimeSpection crimeSpection1 = crimeSpectionMapper.getAkqkbtrs1();
      CrimeSpection crimeSpection2 = crimeSpectionMapper.getAkqkbtrs2();
      CrimeSpection crimeSpection3 = crimeSpectionMapper.getAkqkbtrs3();
      CrimeSpection crimeSpection4 = crimeSpectionMapper.getAkqkbtrs4();
      List<ReturnValueDTO> listY = new ArrayList<>();
      listY
          .add(ReturnValueDTO.builder().name("审结不起诉")
              .value(crimeSpection1 == null ? 0 : crimeSpection1.getPersonSum()).build());
      listY.add(
          ReturnValueDTO.builder().name("附条件不起诉")
              .value(crimeSpection2 == null ? 0 : crimeSpection2.getPersonSum()).build());
      listY
          .add(ReturnValueDTO.builder().name("附条件起诉")
              .value(crimeSpection3 == null ? 0 : crimeSpection3.getPersonSum()).build());
      listY.add(ReturnValueDTO.builder().name("审结起诉")
          .value(crimeSpection4 == null ? 0 : crimeSpection4.getPersonSum()).build());
      map.put("yData", listY);
      return map;
    } catch (Exception e) {
      e.printStackTrace();
      return null;
    }
  }

  /**
   * xData:['审结不起诉','附条件不起诉','附条件起诉','审结起诉'] yData:[ {value:312, name:'审结不起诉'}, {value:320,
   * name:'附条件不起诉'}, {value:644, name:'附条件起诉'}, {value:830, name:'审结起诉'} ]
   */
  @Override
  public Map<String, Object> getAkqkbtjsMap() {
    try {
      Map<String, Object> map = new HashMap<>();
      List<String> listX = new ArrayList<>();
      listX.add("审结不起诉");
      listX.add("附条件不起诉");
      listX.add("附条件起诉");
      listX.add("审结起诉");
      map.put("xData", listX);
      CrimeSpection crimeSpection1 = crimeSpectionMapper.getAkqkbtrs1();
      CrimeSpection crimeSpection2 = crimeSpectionMapper.getAkqkbtrs2();
      CrimeSpection crimeSpection3 = crimeSpectionMapper.getAkqkbtrs3();
      CrimeSpection crimeSpection4 = crimeSpectionMapper.getAkqkbtrs4();
      List<ReturnValueDTO> listY = new ArrayList<>();
      listY.add(ReturnValueDTO.builder().name("审结不起诉")
          .value(crimeSpection1 == null ? 0 : crimeSpection1.getCaseSum()).build());
      listY.add(ReturnValueDTO.builder().name("附条件不起诉")
          .value(crimeSpection2 == null ? 0 : crimeSpection2.getCaseSum()).build());
      listY.add(ReturnValueDTO.builder().name("附条件起诉")
          .value(crimeSpection3 == null ? 0 : crimeSpection3.getCaseSum()).build());
      listY.add(ReturnValueDTO.builder().name("审结起诉")
          .value(crimeSpection4 == null ? 0 : crimeSpection4.getCaseSum()).build());
      map.put("yData", listY);
      return map;
    } catch (Exception e) {
      e.printStackTrace();
      return null;
    }
  }

  /**
   * xData: ['浙江省','上海市','江苏省','广东省','北京市','深圳市','福建省'] yData: [999, 888, 777, 666,555, 444, 333]
   */
  @Override
  public Map<String, Object> getGfajphqkdqMap() {
    try {
      Map<String, Object> map = new HashMap<>();
      List<String> listX = new ArrayList<>();
      List<Integer> listY = new ArrayList<>();
      List<CrimeSpection> crimeSpectionList = crimeSpectionMapper.getGfajphqkdq();
      for (CrimeSpection crimeSpection : crimeSpectionList
      ) {
        listX.add(crimeSpection.getProvinceName());
        listY.add(crimeSpection.getCaseSum());
      }
      map.put("xData", listX);
      map.put("yData", listY);
      return map;
    } catch (Exception e) {
      e.printStackTrace();
      return null;
    }
  }

  /**
   * xData: ['危险驾驶罪','诈骗罪','偷盗罪','拐卖人口罪','放火罪','决水罪','故意伤害罪'] yData: [999, 888, 777, 666,555, 444,
   * 333]
   */
  @Override
  public Map<String, Object> getGfajphqkayMap() {
    try {
      Map<String, Object> map = new HashMap<>();
      List<String> listX = new ArrayList<>();
      List<Integer> listY = new ArrayList<>();
      List<CrimeSpection> crimeSpectionList = crimeSpectionMapper.getGfajphqkay();
      for (CrimeSpection crimeSpection : crimeSpectionList
      ) {
        listX.add(crimeSpection.getCaseCauseName());
        listY.add(crimeSpection.getCaseSum());
      }
      map.put("xData", listX);
      map.put("yData", listY);
      return map;
    } catch (Exception e) {
      e.printStackTrace();
      return null;
    }
  }

  /**
   * data:['书面监督纠正','已纠正'] xData:['18/8','18/9','18/10','18/11','18/12','19/1','19/2','19/3',
   * '19/4','19/5','19/6','19/7'] yData:[ { name:'书面监督纠正', data:[120, 132, 101, 134, 90, 230, 210,
   * 132, 101, 134, 90, 230, 210] }, { name:'已纠正', data:[220, 182, 191, 234, 290, 330, 310, 132,
   * 101, 134, 90, 230, 210] } ]
   */
  @Override
  public Map<String, Object> getZchdjdqkMap() {
    try {
      Map<String, Object> map = new HashMap<>();
      List<String> dataList = new ArrayList<>();
      dataList.add("书面监督纠正");
      dataList.add("已纠正");
      map.put("data", dataList);
      List<String> yearMonthList = getYearMonth();
      map.put("xData", yearMonthList);
      List<CrimeSpection> crimeSpectionList1 = crimeSpectionMapper.getZchdjdqkOne();
      Map<String, Object> mapOneResult = new HashMap<>();
      List<Integer> listOne = new ArrayList<>();
      mapOneResult.put("name", "书面监督纠正");
      Map<String, Object> mapTwoResult = new HashMap<>();
      mapTwoResult.put("name", "已纠正");
      List<Integer> listTwo = new ArrayList<>();
      for (String s : yearMonthList) {
        listOne.add(0);
        listTwo.add(0);
        for (CrimeSpection c : crimeSpectionList1) {
          if (c.getJdjzFlag() == 0) {

            if (s.equals(c.getYearMonth())) {
              listOne.add(c.getCaseSum());
            } else {
              continue;
            }
          }
          if (c.getJdjzFlag() == 1) {

            if (s.equals(c.getYearMonth())) {
              listTwo.add(c.getCaseSum());
            } else {
              continue;
            }
          }
        }
      }
      mapOneResult.put("data", listOne);
      mapTwoResult.put("data", listTwo);
      List<Map<String, Object>> listY = new ArrayList<>();
      listY.add(mapOneResult);
      listY.add(mapTwoResult);
      map.put("yData", listY);
      return map;
    } catch (Exception e) {
      e.printStackTrace();
      return null;
    }
  }

  /**
   * data:['书面监督纠正','已纠正'] xData:['18/8','18/9','18/10','18/11','18/12','19/1','19/2','19/3',
   * '19/4','19/5','19/6','19/7'] yData:[ { name:'书面监督纠正', data:[120, 132, 101, 134, 90, 230, 210,
   * 132, 101, 134, 90, 230, 210] }, { name:'已纠正', data:[220, 182, 191, 234, 290, 330, 310, 132,
   * 101, 134, 90, 230, 210] } ]
   */
  @Override
  public Map<String, Object> getLajdqkMap() {
    try {
      Map<String, Object> map = new HashMap<>();
      List<String> dataList = new ArrayList<>();
      dataList.add("书面监督纠正");
      dataList.add("已纠正");
      map.put("data", dataList);
      List<String> yearMonthList = getYearMonth();
      map.put("xData", yearMonthList);
      List<CrimeSpection> crimeSpectionList1 = crimeSpectionMapper.getLajdqkOne();
      Map<String, Object> mapOneResult = new HashMap<>();
      List<Integer> listOne = new ArrayList<>();
      mapOneResult.put("name", "书面监督纠正");
      Map<String, Object> mapTwoResult = new HashMap<>();
      mapTwoResult.put("name", "已纠正");
      List<Integer> listTwo = new ArrayList<>();
      for (String s : yearMonthList) {
        listOne.add(0);
        listTwo.add(0);
        for (CrimeSpection c : crimeSpectionList1) {
          if (c.getJdjzFlag() == 0) {

            if (s.equals(c.getYearMonth())) {
              listOne.add(c.getCaseSum());
            } else {
              continue;
            }
          }
          if (c.getJdjzFlag() == 1) {

            if (s.equals(c.getYearMonth())) {
              listTwo.add(c.getCaseSum());
            } else {
              continue;
            }
          }
        }
      }
      mapOneResult.put("data", listOne);
      mapTwoResult.put("data", listTwo);
      List<Map<String, Object>> listY = new ArrayList<>();
      listY.add(mapOneResult);
      listY.add(mapTwoResult);
      map.put("yData", listY);
      return map;
    } catch (Exception e) {
      e.printStackTrace();
      return null;
    }
  }

  /**
   * data:['书面监督纠正','已纠正'] xData:['18/8','18/9','18/10','18/11','18/12','19/1','19/2','19/3',
   * '19/4','19/5','19/6','19/7'] yData:[ { name:'书面监督纠正', data:[120, 132, 101, 134, 90, 230, 210,
   * 132, 101, 134, 90, 230, 210] }, { name:'已纠正', data:[220, 182, 191, 234, 290, 330, 310, 132,
   * 101, 134, 90, 230, 210] } ]
   */
  @Override
  public Map<String, Object> getSpjdqkMap() {
    try {
      Map<String, Object> map = new HashMap<>();
      List<String> dataList = new ArrayList<>();
      dataList.add("书面监督纠正");
      dataList.add("已纠正");
      map.put("data", dataList);
      List<String> yearMonthList = getYearMonth();
      map.put("xData", yearMonthList);
      List<CrimeSpection> crimeSpectionList1 = crimeSpectionMapper.getSpjdqkOne();
      Map<String, Object> mapOneResult = new HashMap<>();
      List<Integer> listOne = new ArrayList<>();
      mapOneResult.put("name", "书面监督纠正");
      Map<String, Object> mapTwoResult = new HashMap<>();
      mapTwoResult.put("name", "已纠正");
      List<Integer> listTwo = new ArrayList<>();
      for (String s : yearMonthList) {
        listOne.add(0);
        listTwo.add(0);
        for (CrimeSpection c : crimeSpectionList1) {

          if (c.getJdjzFlag() == 0) {
            if (s.equals(c.getYearMonth())) {
              listOne.add(c.getCaseSum());
            } else {
              continue;
            }
          }
          if (c.getJdjzFlag() == 1) {
            if (s.equals(c.getYearMonth())) {
              listTwo.add(c.getCaseSum());
            } else {
              continue;
            }
          }
        }
      }
      mapOneResult.put("data", listOne);
      mapTwoResult.put("data", listTwo);
      List<Map<String, Object>> listY = new ArrayList<>();
      listY.add(mapOneResult);
      listY.add(mapTwoResult);
      map.put("yData", listY);
      return map;
    } catch (Exception e) {
      e.printStackTrace();
      return null;
    }
  }


  private List<String> getYearMonth() {

    List<String> list = new ArrayList<>();
    LocalDate today = LocalDate.now();
    for (long i = 12L; i >= 1L; i--) {
      LocalDate localDate = today.minusMonths(i);
      String ss = localDate.toString().substring(0, 7);
      list.add(ss);
    }
    return list;
  }
}
