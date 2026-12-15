package com.bmsoft.analysis.overallbusiness.service.impl;

import com.bmsoft.analysis.overallbusiness.mapper.OverAllBusinessMapper;
import com.bmsoft.analysis.overallbusiness.model.Demo;
import com.bmsoft.analysis.overallbusiness.service.OverAllBusinessService;
import com.bmsoft.analysis.overallbusiness.vo.DemoVO;
import com.bmsoft.analysis.wjztdic.mapper.WjztDicMapper;
import com.bmsoft.analysis.wjztdic.model.DicDTO;
import com.bmsoft.analysis.wjztoncase.model.DataShowDetail;
import com.bmsoft.analysis.wjztoncase.model.TargetResultMap;
import com.bmsoft.analysis.wjztoncase.model.WjztOnCaseHistory;
import com.bmsoft.analysis.wjztoncase.model.WxjsRequestDTO;
import com.bmsoft.analysis.wjztoncase.model.WxjsRequestDTO.CodeVsName;

import lombok.Data;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class OverAllBusinessServiceImpl implements OverAllBusinessService {


  @Autowired
  private OverAllBusinessMapper overAllBusinessMapper;
  @Autowired
  private WjztDicMapper wjztDicMapper;

  @Override
  public Map<String, Object> queryState() {
    // TODO Auto-generated method stub
    Map<String, Object> resultMap = new HashMap<>();
    ArrayList<String> legendList = new ArrayList<>();
    ArrayList<String> yaxisList = new ArrayList<>();
    ArrayList<Integer> benyueList = new ArrayList<>();
    ArrayList<Integer> shangyueList = new ArrayList<>();
    ArrayList<Map<String, Object>> seriesList = new ArrayList<>();
    List<Demo> dateList = overAllBusinessMapper.queryState();
    List<String> dateBList = dateList.stream().filter(list -> list.getGmtCreate().equals("本月"))
        .map(Demo::getState).collect(Collectors.toList());
    List<String> dateSList = dateList.stream().filter(list -> list.getGmtCreate().equals("上月"))
        .map(Demo::getState).collect(Collectors.toList());
    List<String> allState = new ArrayList<>();
    allState.add("案件受理");
    allState.add("未办结");
    allState.add("已办结");
    allState.forEach(x -> {
      Demo demoPorary = new Demo();
      if (!dateBList.contains(x)) {
        demoPorary.setGmtCreate("本月");
        demoPorary.setState(x);
        demoPorary.setNumber(0);
      } else if (!dateSList.contains(x)) {
        demoPorary.setGmtCreate("上月");
        demoPorary.setState(x);
        demoPorary.setNumber(0);
      }
      if (StringUtils.isNotBlank(demoPorary.getState()) && StringUtils
          .isNotBlank(demoPorary.getGmtCreate())
          && demoPorary.getNumber() == 0) {
        dateList.add(demoPorary);
      }
    });
    dateList.sort(Comparator.comparing(Demo::getState).reversed());
    dateList.forEach(list -> {
      if (list.getGmtCreate().equals("本月")) {
        legendList.remove(list.getGmtCreate());
        legendList.add(list.getGmtCreate());
        yaxisList.remove(list.getState());
        yaxisList.add(list.getState());
        benyueList.add(list.getNumber());
      } else {
        legendList.remove("上月");
        legendList.add(list.getGmtCreate());
        yaxisList.remove(list.getState());
        yaxisList.add(list.getState());
        shangyueList.add(list.getNumber());
      }
    });
    legendList.forEach(name -> {
      Map<String, Object> seriesMap = new HashMap<>();
      if (name.equals("本月")) {
        seriesMap.put("name", name);
        seriesMap.put("data", benyueList);
      } else {
        seriesMap.put("name", name);
        seriesMap.put("data", shangyueList);
      }
      seriesList.add(seriesMap);
    });
    resultMap.put("xData", legendList);
    resultMap.put("yData", yaxisList);
    resultMap.put("data", seriesList);
    return resultMap;
  }


  @Override
  public Map<String, Object> queryNationwide() {
    // TODO Auto-generated method stub
    Map<String, Object> resultMap = new HashMap<>();
    Map<String, Object> qggfajpmMap = new HashMap<>();
    ArrayList<String> xData = new ArrayList<>();
    ArrayList<Object> source = new ArrayList<>();
    List<Demo> dateList = overAllBusinessMapper.queryNationwide();
    List<String> allReason = dateList.stream().filter(distinctByKey(Demo::getReason))
        .map(Demo::getReason).sorted().collect(Collectors.toList());
    List<String> breasonData = dateList.stream().filter(list -> list.getGmtCreate().equals("本月"))
        .map(Demo::getReason).collect(Collectors.toList());
    List<String> sreasonData = dateList.stream().filter(list -> list.getGmtCreate().equals("上月"))
        .map(Demo::getReason).collect(Collectors.toList());
    allReason.forEach(reason -> {
      if (!breasonData.contains(reason)) {
        Demo demoPorary = new Demo();
        demoPorary.setNumber(0);
        demoPorary.setGmtCreate("本月");
        demoPorary.setReason(reason);
        dateList.add(demoPorary);
      }
      if (!sreasonData.contains(reason)) {
        Demo demoPorary = new Demo();
        demoPorary.setNumber(0);
        demoPorary.setGmtCreate("上月");
        demoPorary.setReason(reason);
        dateList.add(demoPorary);
      }
    });
    dateList.sort(Comparator.comparing(Demo::getReason));
    List<Demo> bDate = dateList.stream().filter(list -> list.getGmtCreate().equals("本月"))
        .collect(Collectors.toList());
    List<Demo> sDate = dateList.stream().filter(list -> list.getGmtCreate().equals("上月"))
        .collect(Collectors.toList());
    for (int i = 0; i < bDate.size(); i++) {
      Demo bDemo = bDate.get(i);
      Demo sDemo = sDate.get(i);
      if (i == 0) {
        xData.add("product");
        xData.add(sDemo.getGmtCreate());
        xData.add(bDemo.getGmtCreate());
      }
      Map<String, Object> sourceMap = new LinkedHashMap<>();
      sourceMap.put("product", bDemo.getReason());
      sourceMap.put(sDemo.getGmtCreate(), sDemo.getNumber());
      sourceMap.put(bDemo.getGmtCreate(), bDemo.getNumber());
      source.add(sourceMap);
    }
    qggfajpmMap.put("xData", xData);
    qggfajpmMap.put("source", source);
    resultMap.put("data", qggfajpmMap);
    return resultMap;
  }


  @Override
  public Map<String, Object> queryFourLawCase() {
    // TODO Auto-generated method stub
    Map<String, Object> resultMap = new HashMap<>();
    List<String> legendList = new LinkedList<>();
    ArrayList<String> shouLiList = new ArrayList<>();
    ArrayList<String> weiBanList = new ArrayList<>();
    ArrayList<String> yibanList = new ArrayList<>();
    ArrayList<Map<String, Object>> seriesList = new ArrayList<>();
    List<Demo> dateList = overAllBusinessMapper.queryFourLawCaseByArea();
    List<String> allArea = dateList.stream().filter(distinctByKey(Demo::getArea)).map(Demo::getArea)
        .collect(Collectors.toList());
    dateList.forEach(list -> {
      if (list.getState().equals("案件受理")) {
        shouLiList.add(list.getArea());
      } else if (list.getState().equals("未办结")) {
        weiBanList.add(list.getArea());
      } else {
        yibanList.add(list.getArea());
      }
    });
    allArea.forEach(area -> {
      if (!shouLiList.contains(area)) {
        Demo demoPorary = new Demo();
        demoPorary.setNumber(0);
        demoPorary.setArea(area);
        demoPorary.setState("案件受理");
        dateList.add(demoPorary);
      }
      if (!weiBanList.contains(area)) {
        Demo demoPorary = new Demo();
        demoPorary.setNumber(0);
        demoPorary.setArea(area);
        demoPorary.setState("未办结");
        dateList.add(demoPorary);
      }
      if (!yibanList.contains(area)) {
        Demo demoPorary = new Demo();
        demoPorary.setNumber(0);
        demoPorary.setArea(area);
        demoPorary.setState("已办结");
        dateList.add(demoPorary);
      }
    });
    dateList.sort(Comparator.comparing(Demo::getState).reversed());
    List<Integer> shouLiData = dateList.stream().filter(list -> list.getState().equals("案件受理"))
        .sorted(Comparator.comparing(Demo::getArea)).map(Demo::getNumber)
        .collect(Collectors.toList());
    List<Integer> weiBanData = dateList.stream().filter(list -> list.getState().equals("未办结"))
        .sorted(Comparator.comparing(Demo::getArea)).map(Demo::getNumber)
        .collect(Collectors.toList());
    List<Integer> yibanData = dateList.stream().filter(list -> list.getState().equals("已办结"))
        .sorted(Comparator.comparing(Demo::getArea)).map(Demo::getNumber)
        .collect(Collectors.toList());
    legendList.add("案件受理");
    legendList.add("未办结");
    legendList.add("已办结");
    legendList.forEach(name -> {
      Map<String, Object> seriesMap = new HashMap<>();
      if (name.equals("案件受理")) {
        seriesMap.put("name", name);
        seriesMap.put("data", shouLiData);
      } else if (name.equals("未办结")) {
        seriesMap.put("name", name);
        seriesMap.put("data", weiBanData);
      } else if (name.equals("已办结")) {
        seriesMap.put("name", name);
        seriesMap.put("data", yibanData);
      }
      seriesList.add(seriesMap);
    });
    allArea = allArea.stream().sorted().collect(Collectors.toList());
    resultMap.put("xData", legendList);
    resultMap.put("yData", allArea);
    resultMap.put("data", seriesList);
    return resultMap;
  }


  @Override
  public Map<String, Object> queryFourLawCaseCircle() {
    Map<String, Object> resultMap = new HashMap<>();
    ArrayList<String> yaxisList = new ArrayList<>();
    List<Demo> listFour = overAllBusinessMapper.queryFourLawCaseCircle();
    listFour.forEach(list -> {
      yaxisList.add(list.getType());
    });
    resultMap.put("xData", yaxisList);
    resultMap.put("yData", listFour);

    return resultMap;
  }

  private static <T> Predicate<T> distinctByKey(Function<? super T, ?> keyExtractor) {
    Set<Object> seen = ConcurrentHashMap.newKeySet();
    return t -> seen.add(keyExtractor.apply(t));
  }

  public Map<String, Object> getBasicData() {
    Map<String, Object> resultMap = new HashMap<>();
    Map<String, Object> dataMap = new HashMap<>();
    ArrayList<Object> dataList = new ArrayList<>();
    List<DemoVO> list = overAllBusinessMapper.queryByPid();
    list.forEach(demoList -> {
      Map<String, Object> map = new HashMap<>();
      map.put("codeNo", demoList.getCodeNo());
      map.put("codeView", demoList.getCodeView());
      List<DemoVO> lists = overAllBusinessMapper.getBasicData(demoList.getCodeNo());
      ArrayList<Object> listAll = new ArrayList<>();
      lists.forEach(demoVO -> {
        Map<String, Object> map2 = new HashMap<>();
        map2.put("codeName", demoVO.getCodeName());
        map2.put("codeNo", demoVO.getCodeNo());
        map2.put("codeParentCode", demoVO.getCodeParentCode());
        listAll.add(map2);
      });
      map.put("data", listAll);
      dataList.add(map);
    });
    dataMap.put("list", dataList);
    resultMap.put("data", dataMap);
    return resultMap;
  }

  @Override
  public Map<String, Object> queryCadre() {
    Map<String, Object> resultMap = new HashMap<>();
    ArrayList<String> yaxisList = new ArrayList<>();
    List<Demo> listFour = overAllBusinessMapper.queryCadre();
    listFour.forEach(list -> {
      yaxisList.add(list.getType());
    });
    resultMap.put("xData", yaxisList);
    resultMap.put("yData", listFour);

    return resultMap;
  }

  @Override
  public Map<String, Object> getAnalysisTargetAll() {
    Map<String, Object> resultMap = new HashMap<>();
    Map<String, Object> dataMap = new HashMap<>();
    ArrayList<Object> dataList = new ArrayList<>();
    List<DemoVO> list = overAllBusinessMapper.queryByPid();
    list.forEach(demoList -> {
      Map<String, Object> map = new HashMap<>();
      map.put("codeNo", demoList.getCodeNo());
      map.put("codeView", demoList.getCodeView());
      List<DemoVO> lists = overAllBusinessMapper.getBasicData(demoList.getCodeNo());
      ArrayList<Object> listAll = new ArrayList<>();
      ArrayList<Object> listAlls = new ArrayList<>();
      if (demoList.getCodeNo().equals("1")) {
        List<DemoVO> listFX = overAllBusinessMapper.getAnalysisTarget();
        listFX.forEach(demoVOs -> {
          Map<String, Object> map3 = new HashMap<>();
          map3.put("codeName", demoVOs.getCodeName());
          map3.put("codeNo", demoVOs.getCodeNo());
          listAlls.add(map3);
        });
      } else if (demoList.getCodeNo().equals("2")) {
        List<DemoVO> listFX = overAllBusinessMapper.getAnalysisTargets();
        listFX.forEach(demoVOs -> {
          Map<String, Object> map3 = new HashMap<>();
          map3.put("codeName", demoVOs.getCodeName());
          map3.put("codeNo", demoVOs.getCodeNo());
          listAlls.add(map3);
        });
      }
      lists.forEach(demoVO -> {
        Map<String, Object> map2 = new HashMap<>();
        map2.put("codeName", demoVO.getCodeName());
        map2.put("codeNo", demoVO.getCodeNo());
        map2.put("codeParentCode", demoVO.getCodeParentCode());
        listAll.add(map2);
      });
      map.put("fxzb", listAll);
      map.put("jczb", listAlls);
      dataList.add(map);
    });
    dataMap.put("list", dataList);
    resultMap.put("data", dataMap);
    return resultMap;
  }
  

  public List<TargetResultMap> tranformCodeMap(List<TargetResultMap> targetResultMapList,
		  String parentCode, String parentCode2) {

	    List<DicDTO> dicDTOS = wjztDicMapper.getDic(parentCode);
	    List<DicDTO> dicDTOS2 = wjztDicMapper.getDic(parentCode2);
	    Map<String, String> map = new HashMap<>();
	    Map<String, String> map2 = new HashMap<>();
	    for (DicDTO dicDTO : dicDTOS) {
	      map.put(dicDTO.getDicCode(), dicDTO.getDicName());
	    }
	    for (DicDTO dicDTO : dicDTOS2) {
	      map2.put(dicDTO.getDicCode(), dicDTO.getDicName());
	    }

	    for (TargetResultMap targetResultMap : targetResultMapList) {
	      if (map2.get(targetResultMap.getSecondTargetName()) != null) {
	        targetResultMap.setSecondTargetName(map2.get(targetResultMap.getSecondTargetName()));
	      }
	      if (map.get(targetResultMap.getFirstTargetName()) != null) {
	        targetResultMap.setFirstTargetName(map.get(targetResultMap.getFirstTargetName()));
	      }
	      if (map.get(targetResultMap.getTargetName()) != null) {
	        targetResultMap.setTargetName(map.get(targetResultMap.getTargetName()));
	      }
	    }
	    return targetResultMapList;

  }
  
  

//不起诉案件数
public List<TargetResultMap> getTargetViewActionCountBQS(WxjsRequestDTO wxjsRequestDTO) {
	
	    String dicParentCode;
	    String analysisTarget2 = null;
//	    一次分析的唯一标识
	    String analysisNo = wxjsRequestDTO.getAnalysisNo();
	    int orderNo = wxjsRequestDTO.getAnalysisOrder();
//	    初始化操作步骤实体
	    WjztOnCaseHistory wjztOnCaseHistory = new WjztOnCaseHistory();
//	    分析指标CODE 分析指标中文  分析维度
	    wjztOnCaseHistory.setTargetCode(wxjsRequestDTO.getAnalysisTargetCode());
	    wjztOnCaseHistory.setTargetName(wxjsRequestDTO.getAnalysisTargetName());
	    wjztOnCaseHistory.setAnalysisDimension("案件");
	    wjztOnCaseHistory.setExplainWord("新增分析指标（" + wxjsRequestDTO.getAnalysisTargetName() + "）");
//	    分析唯一标识获取完整历史操作步骤 拼接历史分析条件（条件：1、标识一致 ）
//	    2、分析指标不为空 3、下钻选择不能为空(这2个条件未加)
	    List<WjztOnCaseHistory> wjztOnCaseHistoryList = overAllBusinessMapper
	        .getHistoryByAnalysisNo(analysisNo);
	    String newAnalysisTargetCode = wxjsRequestDTO.getAnalysisTargetCode();
	    wjztOnCaseHistory.setAnalysisNo(analysisNo);
	    for (WjztOnCaseHistory historyEntity : wjztOnCaseHistoryList) {
//	      从第一步中获取基础分析条件   省市区代码，时间区间
	      if (historyEntity.getTargetOrder() == 1) {
	        wxjsRequestDTO.setProvinceCode(historyEntity.getProvinceCode());
	        wxjsRequestDTO.setCityCode(historyEntity.getCityCode());
	        wxjsRequestDTO.setRegionCode(historyEntity.getRegionCode());
	        wxjsRequestDTO.setBeginTime(historyEntity.getBeginTime());
	        wxjsRequestDTO.setEndTime(historyEntity.getEndTime());
	      }
	    }
	    if (orderNo == 1) {
	      dicParentCode = newAnalysisTargetCode;
	      if (newAnalysisTargetCode.equals("SLRQ")) {
	        newAnalysisTargetCode = " DATE_FORMAT(B.SJRQ,'%Y%m') ";
	        wxjsRequestDTO.setAnalysisTargetCode(newAnalysisTargetCode + " targetName");
	        wxjsRequestDTO.setAnalysisConditon(
	            " group by " + newAnalysisTargetCode + " order by " + newAnalysisTargetCode);
	      } else {
	        dicParentCode = newAnalysisTargetCode;
	        wxjsRequestDTO.setAnalysisTargetCode(newAnalysisTargetCode + " targetName");
	        wxjsRequestDTO.setAnalysisConditon(
	            " group by " + newAnalysisTargetCode + " order by " + newAnalysisTargetCode);
	      }
	    } else {
	      Set<String> set1 = new LinkedHashSet<>();
	      Set<String> set2 = new LinkedHashSet<>();
	      for (WjztOnCaseHistory historyEntity : wjztOnCaseHistoryList) {

//	      从第一步中获取基础分析条件   省市区代码，时间区间
	        if (historyEntity.getTargetOrder() != 1) {

	          String codeStr = historyEntity.getAnalysisConditon();
	          String valueStr = historyEntity.getTargetSelected();
	          if (StringUtils.isNotBlank(codeStr)) {
	            set1.add(codeStr);
	          }
	          if (StringUtils.isNotBlank(valueStr)) {
	            set2.add(valueStr);
	          }
	        }
	      }
	      List<String> list1 = new ArrayList<>(set1);
	      List<String> list2 = new ArrayList<>(set2);

	      StringBuffer stringBuffer = new StringBuffer();
	      String con = "";

	      for (int i = 0; i < list2.size(); i++) {

	        String value = list2.get(i);
	        if (value.equals("null")) {
	          value = " is null ";
	        } else {
	          DicDTO dicDTO = wjztDicMapper.getOneDic(list1.get(i), list2.get(i));
	          if (dicDTO == null) {
	            value = " ='" + list2.get(i) + "' ";
	          } else {
	            value = " = '" + dicDTO.getDicCode() + "' ";
	          }
	        }
	        if ("SLRQ".equals(list1.get(i))) {
	          String slrq = " DATE_FORMAT(B.SJRQ,'%Y%m') ";
	          stringBuffer.append(" and " + slrq + value);
	        } else {
	          stringBuffer.append(" and " + list1.get(i) + value);
	        }
	      }
	      if (StringUtils.isNotBlank(stringBuffer.toString())) {
	        con = stringBuffer.toString()
	            .substring(0, stringBuffer.toString().length() - 1);
	      }
	      String analysisTarget1 = list1.get(list1.size() - 1);
	      analysisTarget2 = wxjsRequestDTO.getAnalysisTargetCode();
	      dicParentCode = analysisTarget1;
	      if ("SLRQ".equals(analysisTarget1)) {
	        analysisTarget1 = " DATE_FORMAT(B.SJRQ,'%Y%m') ";
	      }
	      if ("SLRQ".equals(analysisTarget2)) {
	        analysisTarget2 = " DATE_FORMAT(B.SJRQ,'%Y%m') ";
	      }
	      String targetCode = " " + analysisTarget1
	          + " firstTargetName," + analysisTarget2 + " secondTargetName ";
	      con +=
	          " group by " + analysisTarget1 + "," + analysisTarget2 + " order by " + analysisTarget1;
	      wxjsRequestDTO.setAnalysisTargetCode(targetCode);
	      wxjsRequestDTO.setAnalysisConditon(con);
	    }

//	    执行分析SQL
	    List<TargetResultMap> targetResultMapList = overAllBusinessMapper
		        .getTargetViewActionCountBQS(wxjsRequestDTO);

	    tranformCodeMap(targetResultMapList, dicParentCode, analysisTarget2);
	    return targetResultMapList;


}
//
//CHQSRQ
//撤回起诉案件数
public List<TargetResultMap> getTargetViewActionCount(WxjsRequestDTO wxjsRequestDTO) {
	
    String dicParentCode;
    String analysisTarget2 = null;
//    一次分析的唯一标识
    String analysisNo = wxjsRequestDTO.getAnalysisNo();
    int orderNo = wxjsRequestDTO.getAnalysisOrder();
//    初始化操作步骤实体
    WjztOnCaseHistory wjztOnCaseHistory = new WjztOnCaseHistory();
//    分析指标CODE 分析指标中文  分析维度
    wjztOnCaseHistory.setTargetCode(wxjsRequestDTO.getAnalysisTargetCode());
    wjztOnCaseHistory.setTargetName(wxjsRequestDTO.getAnalysisTargetName());
    wjztOnCaseHistory.setAnalysisDimension("案件");
    wjztOnCaseHistory.setExplainWord("新增分析指标（" + wxjsRequestDTO.getAnalysisTargetName() + "）");
//    分析唯一标识获取完整历史操作步骤 拼接历史分析条件（条件：1、标识一致 ）
//    2、分析指标不为空 3、下钻选择不能为空(这2个条件未加)
    List<WjztOnCaseHistory> wjztOnCaseHistoryList = overAllBusinessMapper
        .getHistoryByAnalysisNo(analysisNo);
    String newAnalysisTargetCode = wxjsRequestDTO.getAnalysisTargetCode();
    wjztOnCaseHistory.setAnalysisNo(analysisNo);
    for (WjztOnCaseHistory historyEntity : wjztOnCaseHistoryList) {
//      从第一步中获取基础分析条件   省市区代码，时间区间
      if (historyEntity.getTargetOrder() == 1) {
        wxjsRequestDTO.setProvinceCode(historyEntity.getProvinceCode());
        wxjsRequestDTO.setCityCode(historyEntity.getCityCode());
        wxjsRequestDTO.setRegionCode(historyEntity.getRegionCode());
        wxjsRequestDTO.setBeginTime(historyEntity.getBeginTime());
        wxjsRequestDTO.setEndTime(historyEntity.getEndTime());
      }
    }
    if (orderNo == 1) {
      dicParentCode = newAnalysisTargetCode;
      if (newAnalysisTargetCode.equals("SLRQ")) {
        newAnalysisTargetCode = " DATE_FORMAT(CHQSRQ,'%Y%m') ";
        wxjsRequestDTO.setAnalysisTargetCode(newAnalysisTargetCode + " targetName");
        wxjsRequestDTO.setAnalysisConditon(
            " group by " + newAnalysisTargetCode + " order by " + newAnalysisTargetCode);
      } else {
        dicParentCode = newAnalysisTargetCode;
        wxjsRequestDTO.setAnalysisTargetCode(newAnalysisTargetCode + " targetName");
        wxjsRequestDTO.setAnalysisConditon(
            " group by " + newAnalysisTargetCode + " order by " + newAnalysisTargetCode);
      }
    } else {
      Set<String> set1 = new LinkedHashSet<>();
      Set<String> set2 = new LinkedHashSet<>();
      for (WjztOnCaseHistory historyEntity : wjztOnCaseHistoryList) {

//      从第一步中获取基础分析条件   省市区代码，时间区间
        if (historyEntity.getTargetOrder() != 1) {

          String codeStr = historyEntity.getAnalysisConditon();
          String valueStr = historyEntity.getTargetSelected();
          if (StringUtils.isNotBlank(codeStr)) {
            set1.add(codeStr);
          }
          if (StringUtils.isNotBlank(valueStr)) {
            set2.add(valueStr);
          }
        }
      }
      List<String> list1 = new ArrayList<>(set1);
      List<String> list2 = new ArrayList<>(set2);

      StringBuffer stringBuffer = new StringBuffer();
      String con = "";
      for (int i = 0; i < list2.size(); i++) {
        String value = list2.get(i);
        if (value.equals("null")) {
          value = " is null ";
        } else {
          DicDTO dicDTO = wjztDicMapper.getOneDic(list1.get(i), list2.get(i));
          if (dicDTO == null) {
            value = " ='" + list2.get(i) + "' ";
          } else {
            value = " = '" + dicDTO.getDicCode() + "' ";
          }
        }
        if ("SLRQ".equals(list1.get(i))) {
          String slrq = " DATE_FORMAT(CHQSRQ,'%Y%m') ";
          stringBuffer.append(" and " + slrq + value);
        } else {
          stringBuffer.append(" and " + list1.get(i) + value);
        }
      }
      if (StringUtils.isNotBlank(stringBuffer.toString())) {
        con = stringBuffer.toString()
            .substring(0, stringBuffer.toString().length() - 1);
      }
      String analysisTarget1 = list1.get(list1.size() - 1);
      analysisTarget2 = wxjsRequestDTO.getAnalysisTargetCode();
      dicParentCode = analysisTarget1;
      if ("SLRQ".equals(analysisTarget1)) {
        analysisTarget1 = " DATE_FORMAT(CHQSRQ,'%Y%m') ";
      }
      if ("SLRQ".equals(analysisTarget2)) {
        analysisTarget2 = " DATE_FORMAT(CHQSRQ,'%Y%m') ";
      }
      String targetCode = " " + analysisTarget1
          + " firstTargetName," + analysisTarget2 + " secondTargetName ";
      con +=
          " group by " + analysisTarget1 + "," + analysisTarget2 + " order by " + analysisTarget1;
      wxjsRequestDTO.setAnalysisTargetCode(targetCode);
      wxjsRequestDTO.setAnalysisConditon(con);
    }

//    执行分析SQL
    List<TargetResultMap> targetResultMapList = overAllBusinessMapper
	        .getActionCaseCountAnalysis(wxjsRequestDTO);
	    tranformCodeMap(targetResultMapList, dicParentCode, analysisTarget2);
	    return targetResultMapList;  
}

//抗诉数
public List<TargetResultMap> getTargetViewActionCountKSS(WxjsRequestDTO wxjsRequestDTO) {
	    String dicParentCode;
	    String analysisTarget2 = null;
	    String analysisTarget3 = null;
//	    一次分析的唯一标识
	    String analysisNo = wxjsRequestDTO.getAnalysisNo();
	    int orderNo = wxjsRequestDTO.getAnalysisOrder();
//	    初始化操作步骤实体
	    WjztOnCaseHistory wjztOnCaseHistory = new WjztOnCaseHistory();
//	    分析指标CODE 分析指标中文  分析维度
	    wjztOnCaseHistory.setTargetCode(wxjsRequestDTO.getAnalysisTargetCode());
	    wjztOnCaseHistory.setTargetName(wxjsRequestDTO.getAnalysisTargetName());
	    wjztOnCaseHistory.setAnalysisDimension("案件");
	    wjztOnCaseHistory.setExplainWord("新增分析指标（" + wxjsRequestDTO.getAnalysisTargetName() + "）");
//	    分析唯一标识获取完整历史操作步骤 拼接历史分析条件（条件：1、标识一致 ）
//	    2、分析指标不为空 3、下钻选择不能为空(这2个条件未加)
	    List<WjztOnCaseHistory> wjztOnCaseHistoryList = overAllBusinessMapper
	        .getHistoryByAnalysisNo(analysisNo);
	    String newAnalysisTargetCode = wxjsRequestDTO.getAnalysisTargetCode();
	    String analysisTargetCodeTwo=wxjsRequestDTO.getAnalysisTargetCode();
	    wjztOnCaseHistory.setAnalysisNo(analysisNo);
	    for (WjztOnCaseHistory historyEntity : wjztOnCaseHistoryList) {
//	      从第一步中获取基础分析条件   省市区代码，时间区间
	      if (historyEntity.getTargetOrder() == 1) {
	        wxjsRequestDTO.setProvinceCode(historyEntity.getProvinceCode());
	        wxjsRequestDTO.setCityCode(historyEntity.getCityCode());
	        wxjsRequestDTO.setRegionCode(historyEntity.getRegionCode());
	        wxjsRequestDTO.setBeginTime(historyEntity.getBeginTime());
	        wxjsRequestDTO.setEndTime(historyEntity.getEndTime());
	      }
	    }
	    if (orderNo == 1) {
	      dicParentCode = newAnalysisTargetCode;
	      if (newAnalysisTargetCode.equals("SLRQ")) {
	    	  wxjsRequestDTO.setAlias(" b.targetName targetName");
	    	  wxjsRequestDTO.setAliasTwo(" s.targetName targetName");
	        newAnalysisTargetCode = " DATE_FORMAT(SLRQ,'%Y%m') ";
	        wxjsRequestDTO.setAnalysisTargetCode(newAnalysisTargetCode + " targetName");
	        wxjsRequestDTO.setAnalysisConditon(
	            " group by " + newAnalysisTargetCode + " order by " + newAnalysisTargetCode);
	      } else {
	        wxjsRequestDTO.setAnalysisTargetCode(newAnalysisTargetCode + " targetName");
	        wxjsRequestDTO.setAnalysisConditon(
	            " group by " + newAnalysisTargetCode + " order by " + newAnalysisTargetCode);
	          wxjsRequestDTO.setAlias(" b.targetName targetName");
	    	  wxjsRequestDTO.setAliasTwo(" s.targetName targetName");
	    	  
	      }
	    } else {
	      Set<String> set1 = new LinkedHashSet<>();
	      Set<String> set2 = new LinkedHashSet<>();
	      for (WjztOnCaseHistory historyEntity : wjztOnCaseHistoryList) {

//	      从第一步中获取基础分析条件   省市区代码，时间区间
	        if (historyEntity.getTargetOrder() != 1) {

	          String codeStr = historyEntity.getAnalysisConditon();
	          String valueStr = historyEntity.getTargetSelected();
	          if (StringUtils.isNotBlank(codeStr)) {
	            set1.add(codeStr);
	          }
	          if (StringUtils.isNotBlank(valueStr)) {
	            set2.add(valueStr);
	          }
	        }
	      }
	      List<String> list1 = new ArrayList<>(set1);
	      List<String> list2 = new ArrayList<>(set2);

	      StringBuffer stringBuffer = new StringBuffer();
	      String con = "";

	      for (int i = 0; i < list2.size(); i++) {

	        String value = list2.get(i);
	        if (value.equals("null")) {
	          value = " is null ";
	        } else {
	          DicDTO dicDTO = wjztDicMapper.getOneDic(list1.get(i), list2.get(i));
	          if (dicDTO == null) {
	            value = " ='" + list2.get(i) + "' ";
	          } else {
	            value = " ='" + dicDTO.getDicCode() + "' ";
	          }
	        }
	        if ("SLRQ".equals(list1.get(i))) {
	          String slrq = " DATE_FORMAT(SLRQ,'%Y%m') ";
	          stringBuffer.append(" and " + slrq + value);
	        } else {
	          stringBuffer.append(" and " + list1.get(i) + value);
	        }
	      }
	      if (StringUtils.isNotBlank(stringBuffer.toString())) {
	        con = stringBuffer.toString()
	            .substring(0, stringBuffer.toString().length() - 1);
	      }
	      String analysisTarget1 = list1.get(list1.size() - 1);
	      analysisTarget2 = wxjsRequestDTO.getAnalysisTargetCode();
	      dicParentCode = analysisTarget1;
	      if ("SLRQ".equals(analysisTarget1)) {
	        analysisTarget1 = " DATE_FORMAT(SLRQ,'%Y%m') ";
	      }
	      if ("SLRQ".equals(analysisTarget2)) {
	        analysisTarget2 = " DATE_FORMAT(SLRQ,'%Y%m') ";
	      }
	      String targetCode = " " + analysisTarget1
	          + " firstTargetName," +  analysisTarget2 + " secondTargetName ";
	      con +=
	          " group by " + analysisTarget1 + "," + analysisTarget2 + " order by " + analysisTarget1;
	      wxjsRequestDTO.setAnalysisTargetCode(targetCode);
	      wxjsRequestDTO.setAnalysisConditon(con);
	      wxjsRequestDTO.setAlias( " b.firstTargetName firstTargetName,"+ " b.secondTargetName secondTargetName" );
	      wxjsRequestDTO.setAliasTwo( " s.firstTargetName firstTargetName,"+ " s.secondTargetName secondTargetName" );
	    }
	    
	    if (orderNo == 1) {
		      dicParentCode = analysisTargetCodeTwo;
		      if (analysisTargetCodeTwo.equals("SLRQ")) {
		    	  wxjsRequestDTO.setAliass(" a.targetName targetName");
		    	  wxjsRequestDTO.setAliasThree("s.targetName");
		    	  analysisTargetCodeTwo = " DATE_FORMAT(TCKSRQ,'%Y%m') ";
		        wxjsRequestDTO.setAnalysisTargetCodeTwo(analysisTargetCodeTwo + " targetName");
		        wxjsRequestDTO.setAnalysisConditoTwo(
		            " group by " + analysisTargetCodeTwo + " order by " + analysisTargetCodeTwo);
		      } else {
		        wxjsRequestDTO.setAnalysisTargetCodeTwo(analysisTargetCodeTwo + " targetName");
		        wxjsRequestDTO.setAnalysisConditoTwo(
		            " group by " + analysisTargetCodeTwo + " order by " + analysisTargetCodeTwo);
		          wxjsRequestDTO.setAliass(" a.targetName targetName");
		    	  wxjsRequestDTO.setAliasThree("s.targetName");
		      }
		    } else {
		      Set<String> set1 = new LinkedHashSet<>();
		      Set<String> set2 = new LinkedHashSet<>();
		      for (WjztOnCaseHistory historyEntity : wjztOnCaseHistoryList) {

//		      从第一步中获取基础分析条件   省市区代码，时间区间
		        if (historyEntity.getTargetOrder() != 1) {

		          String codeStr = historyEntity.getAnalysisConditon();
		          String valueStr = historyEntity.getTargetSelected();
		          if (StringUtils.isNotBlank(codeStr)) {
		            set1.add(codeStr);
		          }
		          if (StringUtils.isNotBlank(valueStr)) {
		            set2.add(valueStr);
		          }
		        }
		      }
		      List<String> list1 = new ArrayList<>(set1);
		      List<String> list2 = new ArrayList<>(set2);

		      StringBuffer stringBuffer = new StringBuffer();
		      String conTwo = "";

		      for (int i = 0; i < list2.size(); i++) {

		        String value = list2.get(i);
		        if (value.equals("null")) {
		          value = " is null ";
		        } else {
		          DicDTO dicDTO = wjztDicMapper.getOneDic(list1.get(i), list2.get(i));
		          if (dicDTO == null) {
		            value = " ='" + list2.get(i) + "' ";
		          } else {
		            value = " ='" + dicDTO.getDicCode() + "' ";
		          }
		        }
		        if ("SLRQ".equals(list1.get(i))) {
		          String slrq = " DATE_FORMAT(TCKSRQ,'%Y%m') ";
		          stringBuffer.append(" and " + slrq + value);
		        } else {
		          stringBuffer.append(" and " + list1.get(i) + value);
		        }
		      }
		      if (StringUtils.isNotBlank(stringBuffer.toString())) {
		    	  conTwo = stringBuffer.toString()
		            .substring(0, stringBuffer.toString().length() - 1);
		      }
		      String analysisTarget4 = list1.get(list1.size() - 1);
		      analysisTarget3 = wxjsRequestDTO.getAnalysisTargetCode();
		      dicParentCode = analysisTarget4;
		      if ("SLRQ".equals(analysisTarget4)) {
		    	  analysisTarget4 = " DATE_FORMAT(TCKSRQ,'%Y%m') ";
		      }
		      if ("SLRQ".equals(analysisTarget3)) { 
		    	  analysisTarget3 = " DATE_FORMAT(TCKSRQ,'%Y%m') ";
		      }
		      String targetCodeTwo = " " + analysisTarget4
		          + " firstTargetName," +analysisTargetCodeTwo + " secondTargetName ";
		      conTwo +=
		          " group by " + analysisTarget4 + "," + analysisTargetCodeTwo + " order by " +analysisTarget4;
		      wxjsRequestDTO.setAnalysisTargetCodeTwo(targetCodeTwo);
		      wxjsRequestDTO.setAnalysisConditoTwo(conTwo);
		      wxjsRequestDTO.setAliass( " a.firstTargetName firstTargetName,"+ " a.secondTargetName secondTargetName" );
		      wxjsRequestDTO.setAliasThree("s.firstTargetName,s.secondTargetName");
		    }
        //执行分析SQL
	    List<TargetResultMap> targetResultMapList = overAllBusinessMapper
	        .getTargetViewActionCountKSS(wxjsRequestDTO);

	    tranformCodeMap(targetResultMapList, dicParentCode, analysisTarget2);
	    return targetResultMapList;  
}


@Override
public Map<String, Object> getJrfzAnalysisTargetAnBasic() {
	 Map<String, Object> resultMap = new HashMap<>();
	    Map<String, Object> dataMap = new HashMap<>();
	    ArrayList<Object> dataList = new ArrayList<>();
	    List<DemoVO> list = overAllBusinessMapper.queryJrfzByPid();
	    list.forEach(demoList -> {
	    	Map<String, Object> map = new HashMap<>();
	    	if(demoList.getCodeView().equals("案卡")){
	    		map.put("codeNo", "1");
	    	}
	    	if(demoList.getCodeView().equals("嫌疑人")){
	    		map.put("codeNo", "2");
	    	}
	      map.put("codeView", demoList.getCodeView());
	      List<DemoVO> lists = overAllBusinessMapper.getJrfzBasicData(demoList.getCodeNo());
	      ArrayList<Object> listAll = new ArrayList<>();
	      ArrayList<Object> listAlls = new ArrayList<>();
	      if (demoList.getCodeNo().equals("10")) {
	        List<DemoVO> listFX = overAllBusinessMapper.getJrfzAnalysisTarget();
	        listFX.forEach(demoVOs -> {
	          Map<String, Object> map3 = new HashMap<>();
	          map3.put("codeName", demoVOs.getCodeName());
	          map3.put("codeNo", demoVOs.getCodeNo());
	          listAlls.add(map3);
	        });
	      } else if (demoList.getCodeNo().equals("11")) {
	        List<DemoVO> listFX = overAllBusinessMapper.getJrfzAnalysisTargets();
	        listFX.forEach(demoVOs -> {
	          Map<String, Object> map3 = new HashMap<>();
	          map3.put("codeName", demoVOs.getCodeName());
	          map3.put("codeNo", demoVOs.getCodeNo());
	          listAlls.add(map3);
	        });
	      }
	      lists.forEach(demoVO -> {
	        Map<String, Object> map2 = new HashMap<>();
	        
	        if(demoVO.getCodeParentCode().equals("10")){
	        	 map2.put("codeParentCode", "1");
	        }
	        if(demoVO.getCodeParentCode().equals("11")){
	        	 map2.put("codeParentCode", "2");
	        }
	        map2.put("codeName", demoVO.getCodeName());
	        map2.put("codeNo", demoVO.getCodeNo());
	        listAll.add(map2);
	      });
	      map.put("fxzb", listAll);
	      map.put("jczb", listAlls);
	      dataList.add(map);
	    });
	    dataMap.put("list", dataList);
	    resultMap.put("data", dataMap);
	    return resultMap;
}


@Override
public Map<String, Object> getZwfzztAnalysisTargetAnBasic() {
	 Map<String, Object> resultMap = new HashMap<>();
	    Map<String, Object> dataMap = new HashMap<>();
	    ArrayList<Object> dataList = new ArrayList<>();
	    List<DemoVO> list = overAllBusinessMapper.queryZwfzByPid();
	    list.forEach(demoList -> {
	    	Map<String, Object> map = new HashMap<>();
	    	if(demoList.getCodeView().equals("案卡")){
	    		map.put("codeNo", "1");
	    	}
	    	if(demoList.getCodeView().equals("嫌疑人")){
	    		map.put("codeNo", "2");
	    	}
	      map.put("codeView", demoList.getCodeView());
	      List<DemoVO> lists = overAllBusinessMapper.getZwfzBasicData(demoList.getCodeNo());
	      ArrayList<Object> listAll = new ArrayList<>();
	      ArrayList<Object> listAlls = new ArrayList<>();
	      if (demoList.getCodeNo().equals("15")) {
	        List<DemoVO> listFX = overAllBusinessMapper.getZwfzAnalysisTarget();
	        listFX.forEach(demoVOs -> {
	          Map<String, Object> map3 = new HashMap<>();
	          map3.put("codeName", demoVOs.getCodeName());
	          map3.put("codeNo", demoVOs.getCodeNo());
	          listAlls.add(map3);
	        });
	      } else if (demoList.getCodeNo().equals("16")) {
	        List<DemoVO> listFX = overAllBusinessMapper.getZwfzAnalysisTargets();
	        listFX.forEach(demoVOs -> {
	          Map<String, Object> map3 = new HashMap<>();
	          map3.put("codeName", demoVOs.getCodeName());
	          map3.put("codeNo", demoVOs.getCodeNo());
	          listAlls.add(map3);
	        });
	      }
	      lists.forEach(demoVO -> {
	        Map<String, Object> map2 = new HashMap<>();
	        
	        if(demoVO.getCodeParentCode().equals("15")){
	        	 map2.put("codeParentCode", "1");
	        }
	        if(demoVO.getCodeParentCode().equals("16")){
	        	 map2.put("codeParentCode", "2");
	        }
	        map2.put("codeName", demoVO.getCodeName());
	        map2.put("codeNo", demoVO.getCodeNo());
	        listAll.add(map2);
	      });
	      map.put("fxzb", listAll);
	      map.put("jczb", listAlls);
	      dataList.add(map);
	    });
	    dataMap.put("list", dataList);
	    resultMap.put("data", dataMap);
	    return resultMap;
}


@Override
public Map<String, Object> getAnalysisTargetAnBasic() {
	 Map<String, Object> resultMap = new HashMap<>();
	    Map<String, Object> dataMap = new HashMap<>();
	    ArrayList<Object> dataList = new ArrayList<>();
	    List<DemoVO> list = overAllBusinessMapper.queryWcrnfzByPid();
	    list.forEach(demoList -> {
	    	Map<String, Object> map = new HashMap<>();
	    	if(demoList.getCodeView().equals("案卡")){
	    		map.put("codeNo", "1");
	    	}
	    	if(demoList.getCodeView().equals("嫌疑人")){
	    		map.put("codeNo", "2");
	    	}
	      map.put("codeView", demoList.getCodeView());
	      List<DemoVO> lists = overAllBusinessMapper.getWcrnfzBasicData(demoList.getCodeNo());
	      ArrayList<Object> listAll = new ArrayList<>();
	      ArrayList<Object> listAlls = new ArrayList<>();
	      if (demoList.getCodeNo().equals("19")) {
	        List<DemoVO> listFX = overAllBusinessMapper.getWcrnfzAnalysisTarget();
	        listFX.forEach(demoVOs -> {
	          Map<String, Object> map3 = new HashMap<>();
	          map3.put("codeName", demoVOs.getCodeName());
	          map3.put("codeNo", demoVOs.getCodeNo());
	          listAlls.add(map3);
	        });
	      } else if (demoList.getCodeNo().equals("20")) {
	        List<DemoVO> listFX = overAllBusinessMapper.getWcrnfzAnalysisTargets();
	        listFX.forEach(demoVOs -> {
	          Map<String, Object> map3 = new HashMap<>();
	          map3.put("codeName", demoVOs.getCodeName());
	          map3.put("codeNo", demoVOs.getCodeNo());
	          listAlls.add(map3);
	        });
	      }
	      lists.forEach(demoVO -> {
	        Map<String, Object> map2 = new HashMap<>();
	        
	        if(demoVO.getCodeParentCode().equals("19")){
	        	 map2.put("codeParentCode", "1");
	        }
	        if(demoVO.getCodeParentCode().equals("20")){
	        	 map2.put("codeParentCode", "2");
	        }
	        map2.put("codeName", demoVO.getCodeName());
	        map2.put("codeNo", demoVO.getCodeNo());
	        listAll.add(map2);
	      });
	      map.put("fxzb", listAll);
	      map.put("jczb", listAlls);
	      dataList.add(map);
	    });
	    dataMap.put("list", dataList);
	    resultMap.put("data", dataMap);
	    return resultMap;
}
}
