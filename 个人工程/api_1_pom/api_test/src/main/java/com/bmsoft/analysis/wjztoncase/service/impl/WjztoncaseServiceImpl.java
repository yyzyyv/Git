package com.bmsoft.analysis.wjztoncase.service.impl;

import com.bmsoft.analysis.overallbusiness.service.impl.OverAllBusinessServiceImpl;
import com.bmsoft.analysis.wjztdic.mapper.WjztDicMapper;
import com.bmsoft.analysis.wjztdic.model.DicDTO;
import com.bmsoft.analysis.wjztoncase.mapper.WjztoncaseHistoryMapper;
import com.bmsoft.analysis.wjztoncase.mapper.WjztoncaseMapper;
import com.bmsoft.analysis.wjztoncase.mapper.WxjsOrgnazitionMapper;
import com.bmsoft.analysis.wjztoncase.model.DataShowDetail;
import com.bmsoft.analysis.wjztoncase.model.TargetResultMap;
import com.bmsoft.analysis.wjztoncase.model.Test;
import com.bmsoft.analysis.wjztoncase.model.WjztBaseReturn;
import com.bmsoft.analysis.wjztoncase.model.WjztOnCaseHistory;
import com.bmsoft.analysis.wjztoncase.model.WjztoncaseRequestDTO;
import com.bmsoft.analysis.wjztoncase.model.WxjsOrgnatition;
import com.bmsoft.analysis.wjztoncase.model.WxjsRequestDTO;
import com.bmsoft.analysis.wjztoncase.service.WjztoncaseService;
import com.bmsoft.analysis.wjztoncase.utils.ExportExcelUtils;
import com.google.common.base.Preconditions;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import javax.servlet.http.HttpServletResponse;
import org.apache.commons.lang.RandomStringUtils;
import org.apache.commons.lang.StringUtils;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class WjztoncaseServiceImpl implements WjztoncaseService {

  @Autowired
  private WjztoncaseMapper wjztoncaseMapper;
  @Autowired
  private WjztDicMapper wjztDicMapper;
  @Autowired
  private WjztoncaseHistoryMapper wjztoncaseHistoryMapper;
  @Autowired
  private WxjsOrgnazitionMapper wxjsOrgnazitionMapper;
  @Autowired
  private OverAllBusinessServiceImpl overAllBusinessServiceImpl;

  /**
   * 初始化基础分析指标
   */
  @Override
  public WjztBaseReturn getInitCaseAnalysis(WjztoncaseRequestDTO wjztoncaseRequestDTO) {

    List<DataShowDetail> dataShowDetails = new ArrayList<>();

    List<String> flagList = wjztoncaseRequestDTO.getBaseFlagList();
    int i = 0;
    if (flagList.size() > 0) {
      List<String> xAxis = new ArrayList<>();

      List<List<Integer>> yAxisList = new ArrayList<>();
      List<Integer> yAxis = new ArrayList<>();
      for (String analysisFlag : flagList) {

        switch (analysisFlag) {
          case "SLAJS":
            int acceptCaseCount = wjztoncaseMapper.getAcceptCaseCount(wjztoncaseRequestDTO);
            yAxis.add(acceptCaseCount);
            i += acceptCaseCount;
            xAxis.add("受理案件数");

            break;
          case "QSAJS":
            int actionCaseCount = wjztoncaseMapper.getActionCaseCount(wjztoncaseRequestDTO);
            yAxis.add(actionCaseCount);
            i += actionCaseCount;
            xAxis.add("起诉案件数");

            break;
          case "BQSAJS":
            int noActionCaseCount = wjztoncaseMapper.getNoActionCaseCount(wjztoncaseRequestDTO);
            yAxis.add(noActionCaseCount);
            i += noActionCaseCount;
            xAxis.add("不起诉案件数");

            break;
          case "CHQSAJS":
            int recallActionCaseCount = wjztoncaseMapper
                .getRecallActionCaseCount(wjztoncaseRequestDTO);
            yAxis.add(recallActionCaseCount);
            i += recallActionCaseCount;
            xAxis.add("撤回起诉案件数");

            break;
          case "KSS":
            int opposeActionCaseCount = wjztoncaseMapper
                .getOpposeActionCaseCount(wjztoncaseRequestDTO);
            yAxis.add(opposeActionCaseCount);
            i += opposeActionCaseCount;

            xAxis.add("抗诉数");

            break;
          default:
            break;
        }

      }
      yAxisList.add(yAxis);
      String a = null;
      if (xAxis.size() <= 12) {
        a = "50";
      }

      dataShowDetails.add(new DataShowDetail("总数", yAxisList.get(0),
          a));

      WjztOnCaseHistory wjztOnCaseHistory = new WjztOnCaseHistory();
      String x = xAxis.toString().replace("'", "");
      String y = yAxisList.toString().replace("'", "");
      Integer targetNo = 1;
      wjztOnCaseHistory.setAnalysisDimension("案件");
      wjztOnCaseHistory.setBeginTime(wjztoncaseRequestDTO.getBeginTime());
      wjztOnCaseHistory.setEndTime(wjztoncaseRequestDTO.getEndTime());
      wjztOnCaseHistory.setProvinceCode(wjztoncaseRequestDTO.getProvinceCode());
      wjztOnCaseHistory.setCityCode(wjztoncaseRequestDTO.getCityCode());
      wjztOnCaseHistory.setRegionCode(wjztoncaseRequestDTO.getRegionCode());
      wjztOnCaseHistory.setExplainWord("初始化基础指标分析");
      wjztOnCaseHistory.setResultX(x);
      wjztOnCaseHistory.setResultY(y);
      wjztOnCaseHistory.setTargetOrder(targetNo);
      String analysisNo = UUID.randomUUID().toString();
      wjztOnCaseHistory.setAnalysisNo(analysisNo);
      wjztoncaseHistoryMapper.insertAnalysisHistory(wjztOnCaseHistory);

      return WjztBaseReturn.builder().data(xAxis).series(dataShowDetails).analysisNo(analysisNo)
          .targetNo(targetNo).dataCount(i).build();
    }
    return null;
  }


  //新增指标
  @Override
  public WjztBaseReturn getAnalysisView(WxjsRequestDTO wxjsRequestDTO) {

    int targetNo = wxjsRequestDTO.getAnalysisOrder();
    String analysisNo = wxjsRequestDTO.getAnalysisNo();
    List<String> xAxisList = new ArrayList<>();
    List<String> baseTargetCodeList = wxjsRequestDTO.getBaseTargetCodeList();
    List<List<TargetResultMap>> result = new ArrayList<>();
    wjztoncaseHistoryMapper.deleteAnalysisHistory(wxjsRequestDTO);
    if (targetNo == 1) {
      for (String baseTargetCodeStr : baseTargetCodeList) {
        switch (baseTargetCodeStr) {
          //受理案件数
          case "SLAJS":
            WxjsRequestDTO wxjsRequestDTO1 = new WxjsRequestDTO();
            BeanUtils.copyProperties(wxjsRequestDTO, wxjsRequestDTO1);
            xAxisList.add("受理案件数");
            List<TargetResultMap> slajsResultMapList = this
                .getTargetViewAcceptCount(wxjsRequestDTO1);
            result.add(slajsResultMapList);
            break;
          case "QSAJS":
            WxjsRequestDTO wxjsRequestDTO2 = new WxjsRequestDTO();
            BeanUtils.copyProperties(wxjsRequestDTO, wxjsRequestDTO2);
            xAxisList.add("起诉案件数");
            List<TargetResultMap> qsajsResultMapList = this
                .getTargetViewActionCount(wxjsRequestDTO2);
            result.add(qsajsResultMapList);
            break;
          case "BQSAJS":
            WxjsRequestDTO wxjsRequestDTO3 = new WxjsRequestDTO();
            BeanUtils.copyProperties(wxjsRequestDTO, wxjsRequestDTO3);
            xAxisList.add("不起诉案件数");

            List<TargetResultMap> bqsajsResultMapList = overAllBusinessServiceImpl
                .getTargetViewActionCountBQS(wxjsRequestDTO3);
            result.add(bqsajsResultMapList);
            break;
          case "CHQSAJS":
            WxjsRequestDTO wxjsRequestDTO4 = new WxjsRequestDTO();
            BeanUtils.copyProperties(wxjsRequestDTO, wxjsRequestDTO4);
            xAxisList.add("撤回起诉案件数");
            List<TargetResultMap> chsqajsResultMapList = overAllBusinessServiceImpl
                .getTargetViewActionCount(wxjsRequestDTO4);
            result.add(chsqajsResultMapList);
            break;
          case "KSS":
            WxjsRequestDTO wxjsRequestDTO5 = new WxjsRequestDTO();
            BeanUtils.copyProperties(wxjsRequestDTO, wxjsRequestDTO5);
            xAxisList.add("抗诉数");
            List<TargetResultMap> kssResultMapList = overAllBusinessServiceImpl
                .getTargetViewActionCountKSS(wxjsRequestDTO5);
            result.add(kssResultMapList);
            break;
        }
      }
    }
    WjztOnCaseHistory wjztOnCaseHistory = new WjztOnCaseHistory();
    String requestTargetCode = wxjsRequestDTO.getAnalysisTargetCode();
    String requestTargetName = wxjsRequestDTO.getAnalysisTargetName();

    //添加的分析指标
    wjztOnCaseHistory.setTargetCode(requestTargetCode);
    wjztOnCaseHistory.setAnalysisConditon(requestTargetCode);
    wjztOnCaseHistory.setAnalysisDimension("案件");
    //分析码
    wjztOnCaseHistory.setAnalysisNo(wxjsRequestDTO.getAnalysisNo());
    //叠加使用
    Set<String> xZhou = new LinkedHashSet<>();
    Set<String> targetZhou = new LinkedHashSet<>();
    Map<String, Integer> map = new HashMap<>();
    //第一次添加分析指标，那么为 多基础指标，单分析指标进行分析。
    //那么可能有多个List<TargetResultMap>返回，则需要统一分层数
    if (targetNo == 1) {
      Set<String> set1 = new LinkedHashSet<>();
      List<List<Integer>> yAxisList = new ArrayList<>();
      List<String> targetList = new ArrayList<>();

      int c = 0;
      List<Map<String, TargetResultMap>> list = new ArrayList<>();

      for (List<TargetResultMap> targetResultMapList : result) {

        Map<String, TargetResultMap> map2 = new HashMap<>();

        if (targetResultMapList != null && targetResultMapList.size() > 0) {
          for (TargetResultMap targetResultMap : targetResultMapList) {
            String targetCode = targetResultMap.getTargetName();
            set1.add(targetCode);
            map2.put(targetCode + "#" + c, targetResultMap);
          }
        }
        c++;
        list.add(map2);
      }

      for (String str : set1) {
        if (str != null) {
          str = str.trim();
        }
        targetList.add(str);
      }
      for (String showTargetCode : targetList) {

        List<Integer> yAxis = new ArrayList<>();

        for (int w = 0; w < xAxisList.size(); w++) {

          Map<String, TargetResultMap> s = list.get(w);

          if (s.get(showTargetCode + "#" + w) != null) {
            yAxis.add(s.get(showTargetCode + "#" + w).getTargetValue());
          } else {
            yAxis.add(0);
          }
        }
        yAxisList.add(yAxis);
      }

      String a = null;
      if (xAxisList.size() <= 12) {
        a = "50";
      }

      List<DataShowDetail> dataShowDetails = new ArrayList<>();
      for (int i = 0; i < targetList.size(); i++) {

        dataShowDetails.add(new DataShowDetail(targetList.get(i), yAxisList.get(i),
            a));
      }
      //分析顺序号
      wjztOnCaseHistory.setTargetOrder(2);
      //维度CODE码
      String dimensionCode = baseTargetCodeList.toString().replace("'", "").replace(" ", "");
      wjztOnCaseHistory.setDimensionCode(dimensionCode);
      //X轴展现
      String xAxisStr = xAxisList.toString().replace("'", "").replace(" ", "");
      wjztOnCaseHistory.setResultX(xAxisStr);
      //Y轴展现
      String yAxisStr = yAxisList.toString().replace("'", "").replace(" ", "");
      wjztOnCaseHistory.setResultY(yAxisStr);
      //指标叠加展现（下钻后的X轴展现）
//      targetList = tranformCode(targetList, dicParentCOde);
      String targetStr = targetList.toString().replace("'", "").replace(" ", "");
      wjztOnCaseHistory.setTargetX(targetStr);

      wjztOnCaseHistory.setExplainWord("新增分析指标（" + requestTargetName + "）");
      wjztoncaseHistoryMapper.insertAnalysisHistory(wjztOnCaseHistory);

      return WjztBaseReturn.builder().data(xAxisList).series(dataShowDetails)
          .analysisNo(analysisNo)
          .targetNo(2).build();
    } else {

      //新增指标
      String baseFlag = wxjsRequestDTO.getBaseFlag();
      List<TargetResultMap> targetResultMapList = new ArrayList<>();
      switch (baseFlag) {
        //受理案件数
        case "SLAJS":
          targetResultMapList = this.getTargetViewAcceptCount(wxjsRequestDTO);
          break;
        case "QSAJS":
          targetResultMapList = this.getTargetViewActionCount(wxjsRequestDTO);
          break;
        case "BQSAJS":
          targetResultMapList = overAllBusinessServiceImpl
              .getTargetViewActionCountBQS(wxjsRequestDTO);
          break;
        case "CHQSAJS":
          targetResultMapList = overAllBusinessServiceImpl.getTargetViewActionCount(wxjsRequestDTO);
          break;
        case "KSS":
          targetResultMapList = overAllBusinessServiceImpl
              .getTargetViewActionCountKSS(wxjsRequestDTO);
          break;
      }
      for (TargetResultMap targetResultMap : targetResultMapList) {
        String firstTargetName = targetResultMap.getFirstTargetName();
        String secondTargetName = targetResultMap.getSecondTargetName();
        int targetValue = targetResultMap.getTargetValue();
        map.put(firstTargetName + "@" + secondTargetName, targetValue);
        xZhou.add(firstTargetName);
        targetZhou.add(secondTargetName.trim());
      }
      List<DataShowDetail> dataShowDetails = new ArrayList<>();
      List<List<Integer>> resultY = new ArrayList<>();
      List<String> newAxis = new ArrayList<>();

      for (String x : xZhou) {
        String rs = x.trim();
        newAxis.add(x);
      }
//      List list = new ArrayList(targetZhou);
//      System.out.println(list);
//      System.out.println(dicParentCOde);
//      list = tranformCode(list, dicParentCOde);
//      newAxis = tranformCode(newAxis,wxjsRequestDTO.getAnalysisTargetCode());
      String a = null;
      if (newAxis.size() <= 12) {
        a = "50";
      }

      for (String t : targetZhou) {
        List<Integer> yAxis = new ArrayList<>();
        for (String x : xZhou) {
          Integer v = map.get(x + "@" + t);
          if (v == null) {
            yAxis.add(0);
          } else {
            yAxis.add(v);
          }
        }

        resultY.add(yAxis);
        dataShowDetails
            .add(new DataShowDetail(t, yAxis, a));
      }

      int resultOrder = targetNo + 1;
      String x = newAxis.toString().replace("'", "").replace(" ", "");
      String y = resultY.toString().replace("'", "").replace(" ", "");
      String targetX = targetZhou.toString().replace("'", "").replace(" ", "");
      wjztOnCaseHistory.setTargetOrder(resultOrder);
      wjztOnCaseHistory.setResultX(x);
      wjztOnCaseHistory.setResultY(y);
      wjztOnCaseHistory.setTargetX(targetX);
      wjztOnCaseHistory.setExplainWord("再次新增分析指标（" + requestTargetName + "）");

      wjztoncaseHistoryMapper.insertAnalysisHistory(wjztOnCaseHistory);
      return WjztBaseReturn.builder().data(newAxis).series(dataShowDetails).analysisNo(analysisNo)
          .targetNo(resultOrder).baseFlag(baseFlag).build();

    }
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


  /**
   * 受理案件数  新增分析指标
   */
  @Override
  public List<TargetResultMap> getTargetViewAcceptCount(WxjsRequestDTO wxjsRequestDTO) {
    String dicParentCode = null;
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
    List<WjztOnCaseHistory> wjztOnCaseHistoryList = wjztoncaseHistoryMapper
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
      if (newAnalysisTargetCode.equals("SLRQ")) {
        newAnalysisTargetCode = " DATE_FORMAT(SLRQ,'%Y%m') ";
        wxjsRequestDTO.setAnalysisTargetCode(newAnalysisTargetCode + " targetName");
        wxjsRequestDTO.setAnalysisConditon(
            "and " + newAnalysisTargetCode + " is not null  group by "
                + newAnalysisTargetCode + " order by " + newAnalysisTargetCode);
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
            value = " ='" + list2.get(i).trim() + "' ";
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
          + " firstTargetName," + analysisTarget2 + " secondTargetName ";
      con +=
          " and " + analysisTarget1 + " is not null and " + analysisTarget2
              + " is not null group by " + analysisTarget1 + "," + analysisTarget2 + " order by "
              + analysisTarget1;
      wxjsRequestDTO.setAnalysisTargetCode(targetCode);
      wxjsRequestDTO.setAnalysisConditon(con);
    }

    //    执行分析SQL
    List<TargetResultMap> targetResultMapList = wjztoncaseMapper
        .getAcceptCaseCountAnalysis(wxjsRequestDTO);

    tranformCodeMap(targetResultMapList, dicParentCode, analysisTarget2);
    return targetResultMapList;
  }


  /**
   * 起诉案件数 新增分析指标
   */
  @Override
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
    List<WjztOnCaseHistory> wjztOnCaseHistoryList = wjztoncaseHistoryMapper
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
        newAnalysisTargetCode = " DATE_FORMAT(c.SJRQ,'%Y%m') ";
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
          System.out.println(codeStr + "   " + valueStr);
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

      System.out.println(list1);
      System.out.println(list2);
      StringBuffer stringBuffer = new StringBuffer();
      String con = "";

      for (int i = 0; i < list2.size(); i++) {

        String value = list2.get(i);
        if (value.equals("null")) {
          value = " is null ";
        } else {
          DicDTO dicDTO = wjztDicMapper.getOneDic(list1.get(i), list2.get(i));

          if (dicDTO == null) {
            value = " ='" + list2.get(i).trim() + "' ";
          } else {
            value = " = '" + dicDTO.getDicCode() + "' ";
          }
        }
        if ("SLRQ".equals(list1.get(i))) {
          String slrq = " DATE_FORMAT(c.SJRQ,'%Y%m') ";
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
        analysisTarget1 = " DATE_FORMAT(c.SJRQ,'%Y%m') ";
      }
      if ("SLRQ".equals(analysisTarget2)) {
        analysisTarget2 = " DATE_FORMAT(c.SJRQ,'%Y%m') ";
      }
      String targetCode = " " + analysisTarget1
          + " firstTargetName," + analysisTarget2 + " secondTargetName ";
      con +=
          " group by " + analysisTarget1 + "," + analysisTarget2 + " order by " + analysisTarget1;
      wxjsRequestDTO.setAnalysisTargetCode(targetCode);
      wxjsRequestDTO.setAnalysisConditon(con);
    }

//    执行分析SQL
    List<TargetResultMap> targetResultMapList = wjztoncaseMapper
        .getActionCaseCountAnalysis(wxjsRequestDTO);

    tranformCodeMap(targetResultMapList, dicParentCode, analysisTarget2);
    return targetResultMapList;
  }

  //下钻指标步骤1
  @Override
  public WjztBaseReturn getDownView(WxjsRequestDTO wxjsRequestDTO) {

    wjztoncaseHistoryMapper.deleteAnalysisHistory(wxjsRequestDTO);
    return this.getDownTargetViewAcceptCount(wxjsRequestDTO);

  }

  /**
   * 下钻步骤2
   */
  @Override
  public WjztBaseReturn getDownTargetViewAcceptCount(WxjsRequestDTO wxjsRequestDTO) {

    WjztOnCaseHistory wjztOnCaseHistory = wjztoncaseHistoryMapper
        .getHistoryByOrdey(wxjsRequestDTO.getAnalysisOrder(), wxjsRequestDTO.getAnalysisNo());

    String[] targetX = wjztOnCaseHistory.getTargetX()
        .replace("[", "").replace("]", "").split(",");
    List<String> xZhou = new ArrayList<>();

    for (String x : targetX) {
      xZhou.add(x.trim());
    }

    String[] resultX = wjztOnCaseHistory.getResultX()
        .replace("[", "").replace("]", "").split(",");

    List<String> xAxis = new ArrayList<>(Arrays.asList(resultX));

    String[] resultY = wjztOnCaseHistory.getResultY().split("],");

    List<List<Integer>> targetY = new ArrayList<>();
    String baseFlag = null;
    int i = xAxis.indexOf(wxjsRequestDTO.getDetailCode());
    wjztOnCaseHistory.setTargetSelected(wxjsRequestDTO.getDetailCode());
    wjztOnCaseHistory.setAnalysisConditon(wjztOnCaseHistory.getAnalysisConditon());
    wjztOnCaseHistory.setAnalysisDimension(wxjsRequestDTO.getAnalysisTargetName());
    if (wxjsRequestDTO.getAnalysisOrder() == 2) {
      String[] dimensionCode = wjztOnCaseHistory.getDimensionCode()
          .replace("[", "").replace("]", "").replace(" ", "").split(",");
      i = xAxis.indexOf(wxjsRequestDTO.getDetailCode());
      wjztOnCaseHistory.setAnalysisDimension(wxjsRequestDTO.getDetailCode());
      wjztOnCaseHistory.setTargetSelected(null);
      baseFlag = dimensionCode[i];
    }

    List<Integer> r = new ArrayList<>();
    int l = resultY.length;
    for (int g = 0; g < l; g++) {
      String[] ry = resultY[g].replace("[", "").replace("]", "").split(",");
      r.add(Integer.parseInt(ry[i].trim()));
    }
    targetY.add(r);

    String x = xZhou.toString().replace("'", "").replace(" ", "");

    String y = targetY.toString().replace("'", "").replace(" ", "");

    int resultOrder = wxjsRequestDTO.getAnalysisOrder() + 1;
    wjztOnCaseHistory.setDimensionCode(baseFlag);
    wjztOnCaseHistory.setAnalysisNo(wxjsRequestDTO.getAnalysisNo());
//    wjztOnCaseHistory.setAnalysisDimension("案件");
    wjztOnCaseHistory.setTargetOrder(resultOrder);
    wjztOnCaseHistory.setResultX(x);
    wjztOnCaseHistory.setResultY(y);
    wjztOnCaseHistory.setTargetX(null);
    wjztOnCaseHistory.setExplainWord(
        wjztOnCaseHistory.getExplainWord() + ",分析指标下钻（" + wxjsRequestDTO.getDetailCode() + "）");
    wjztoncaseHistoryMapper.insertAnalysisHistory(wjztOnCaseHistory);
    List<DataShowDetail> dataShowDetails = new ArrayList<>();

    String a = null;
    if (xZhou.size() <= 12) {
      a = "50";
    }

    for (int z = 0; z < targetY.size(); z++) {
      dataShowDetails
          .add(new DataShowDetail("总数", targetY.get(z), a));
    }
    return WjztBaseReturn.builder().data(xZhou).series(dataShowDetails)
        .analysisNo(wxjsRequestDTO.getAnalysisNo()).baseFlag(wxjsRequestDTO.getBaseFlag())
        .targetNo(resultOrder).baseFlag(baseFlag).build();
  }

  /**
   * 上钻
   */
  @Override
  public WjztBaseReturn getUpTarget(WxjsRequestDTO wxjsRequestDTO) {

    String analysisBaseCode = wxjsRequestDTO.getBaseFlag();
    String analysisNo = wxjsRequestDTO.getAnalysisNo();

    if (StringUtils.isBlank(analysisBaseCode)) {
      wxjsRequestDTO.setAnalysisTargetCode(null);
    }

    WjztOnCaseHistory wjztOnCaseHistory = wjztoncaseHistoryMapper.getByNoAndCode(wxjsRequestDTO);
    if (wjztOnCaseHistory != null) {
      int resultOrder = wjztOnCaseHistory.getTargetOrder();
      String baseFlag = wjztOnCaseHistory.getDimensionCode();
      wxjsRequestDTO.setAnalysisOrder(wjztOnCaseHistory.getTargetOrder());
      wjztoncaseHistoryMapper.deleteAnalysisHistory(wxjsRequestDTO);
      //跳转到某个分析指标

      String[] targetX = wjztOnCaseHistory.getTargetX()
          .replace("[", "").replace("]", "").replace(" ", "").split(",");
      List<String> targetXList = Arrays.asList(targetX);
      String[] resultX = wjztOnCaseHistory.getResultX()
          .replace("[", "").replace("]", "").replace(" ", "").split(",");
      List<String> resultXList = Arrays.asList(resultX);

      List<DataShowDetail> dataShowDetails = new ArrayList<>();

      String[] resultY1 = wjztOnCaseHistory.getResultY().split("],");
      String a = null;
      if (resultXList.size() <= 12) {
        a = "50";
      }

      int cout = 0;
      for (int i = 0; i < resultY1.length; i++) {
        List<Integer> list = new ArrayList<>();
        String[] resultY2 = resultY1[i].replace("[[", "").replace("]]", "")
            .replace("[", "").replace("]", "").replace(" ", "")
            .split(",");
        for (String str2 : resultY2) {
          int r = Integer.parseInt(str2.trim());
          list.add(r);
          cout += r;
        }
        dataShowDetails.add(new DataShowDetail(targetXList.get(i), list, a));
      }

      return WjztBaseReturn.builder().data(resultXList).series(dataShowDetails)
          .analysisNo(analysisNo).dataCount(cout)
          .targetNo(resultOrder).baseFlag(baseFlag).build();

    }
    return null;
  }

  /**
   * 导出
   */
  @Override
  public void getCaseExport(String analysisNo, HttpServletResponse response) throws Exception {
    Preconditions.checkNotNull(analysisNo);

    // 创建工作簿对象
    HSSFWorkbook workbook = new HSSFWorkbook();

    List<WjztOnCaseHistory> historyList = wjztoncaseHistoryMapper
        .getHistoryByAnalysisNo(analysisNo);
    List<List<String>> allData = new ArrayList<>();
    int length = historyList.size();
    int endLength = length - 1;
    if (length % 2 == 0) {
      endLength = endLength - 1;
    }
    List<String> ydataList = new ArrayList<>();
    for (int i = 0; i < length; i++) {

      if (i % 2 != 0) {
        continue;
      }
      String yData = historyList.get(i).getResultY();
      String xData = historyList.get(i).getResultX();
      List<String> xdataList = new ArrayList<>();
      String[] xStrArr = xData.replace("[", "").replace("]", "").replace(" ", "").split(",");
      xdataList.add(historyList.get(i).getExplainWord());
      for (int ind = 0; ind < xStrArr.length; ind++) {
        xdataList.add(xStrArr[ind]);
      }
      allData.add(xdataList);
      if (i == endLength) {
        String[] yStrArr = yData.replace("[", "").replace("]", "").replace(" ", "").split(",");
        ydataList.add("结果");
        for (int ind = 0; ind < yStrArr.length; ind++) {
          ydataList.add(yStrArr[ind]);
        }
        allData.add(ydataList);
      }

    }
    ExportExcelUtils exportExcel = new ExportExcelUtils(workbook, "危险驾驶专题分析导出表",
        "危险驾驶分析", allData, 0, response);
    exportExcel.export();

    if (workbook != null) {
      try {

        String fileName =
            "Excel-危险驾驶专题分析导出表.xls";
        String utf8 = new String(toUtf8String(fileName).getBytes(), "UTF-8");
        String headStr = "attachment; filename=\"" + utf8 + "\"";
        response.setContentType("APPLICATION/OCTET-STREAM");
        response.setHeader("Content-Disposition", headStr);
        OutputStream out = response.getOutputStream();
        workbook.write(out);
      } catch (IOException e) {
        e.printStackTrace();
      }
    }
  }

  private String toUtf8String(String s) {
    StringBuffer sb = new StringBuffer();
    for (int i = 0; i < s.length(); i++) {
      char c = s.charAt(i);
      if (c >= 0 && c <= 255) {
        sb.append(c);
      } else {
        byte[] b;
        try {
          b = Character.toString(c).getBytes("utf-8");
        } catch (Exception ex) {
          System.out.println(ex);
          b = new byte[0];
        }
        for (int j = 0; j < b.length; j++) {
          int k = b[j];
          if (k < 0) {
            k += 256;
          }
          sb.append("%" + Integer.toHexString(k).toUpperCase());
        }
      }
    }
    return sb.toString();
  }

  @Override
  public void getCaseExportV2(String analysisNo, HttpServletResponse response) throws Exception {
    Preconditions.checkNotNull(analysisNo);

    // 创建工作簿对象
    HSSFWorkbook workbook = new HSSFWorkbook();

    List<WjztOnCaseHistory> historyList = wjztoncaseHistoryMapper
        .getHistoryByAnalysisNo(analysisNo);

    int historyListSize = historyList.size();

    List<List<String>> allData = new ArrayList<>();

    if (historyListSize <= 3) {

      String yData = historyList.get(0).getResultY();
      String xData = historyList.get(0).getResultX();
      List<String> xdataList = new ArrayList<>();
      List<String> ydataList = new ArrayList<>();
      String[] xStrArr = xData.replace("[", "").replace("]", "").replace(" ", "").split(",");
      String[] yStrArr = yData.replace("[", "").replace("]", "").replace(" ", "").split(",");
      xdataList.add(historyList.get(0).getExplainWord());
      ydataList.add("结果");
      for (int ind = 0; ind < xStrArr.length; ind++) {
        xdataList.add(xStrArr[ind]);
        ydataList.add(yStrArr[ind]);
      }
      allData.add(xdataList);
      allData.add(ydataList);
    } else {

      if (historyListSize % 2 == 0) {
        historyListSize -= 1;
      }

      String baseStr = "";
      if (historyListSize >= 3) {
        baseStr = historyList.get(2).getAnalysisDimension();
      }

      String showStr = null;
      for (int i = 0; i < historyListSize - 1; i++) {

        WjztOnCaseHistory wjztOnCaseHistory = historyList.get(i);
        List<String> dataList = new ArrayList<>();
        if (i == 0) {
          dataList.add(wjztOnCaseHistory.getExplainWord());
          String[] s1 = wjztOnCaseHistory.getResultX().replace("[", "")
              .replace("]", "").split(",");
          dataList.add(baseStr);

          for (int p = 0; p < s1.length; p++) {
            if (!s1[p].trim().equals(baseStr)) {
              dataList.add(s1[p]);
            }
          }
          allData.add(dataList);
          continue;
        }
        if (i == 1) {
          WjztOnCaseHistory wjztOnCaseHistory2 = historyList.get(2);

          showStr = wjztOnCaseHistory.getExplainWord() + "," + wjztOnCaseHistory2.getExplainWord();

          i = 2;
          continue;
        }

        WjztOnCaseHistory wjztOnCaseHistory2 = historyList.get(i + 1);

        String[] s1 = wjztOnCaseHistory.getResultX().replace("[", "")
            .replace("]", "").split(",");
        String s2 = wjztOnCaseHistory2.getTargetSelected();
        dataList.add(showStr);
        showStr = wjztOnCaseHistory.getExplainWord() + "," + wjztOnCaseHistory2.getExplainWord();
        dataList.add(s2);

        for (int p = 0; p < s1.length; p++) {
          if (!s1[p].trim().equals(s2)) {
            dataList.add(s1[p]);
          }
        }
        allData.add(dataList);
        if (i == historyListSize - 2) {

          List<String> dataList1 = new ArrayList<>();
          String[] s3 = wjztOnCaseHistory2.getResultX().replace("[", "")
              .replace("]", "").split(",");
          dataList1.add(showStr);
          for (String ss : s3) {
            dataList1.add(ss);
          }

          List<String> dataList2 = new ArrayList<>();
          String[] s4 = wjztOnCaseHistory2.getResultY().replace("[", "")
              .replace("]", "").split(",");
          dataList2.add("结束");
          for (String ss : s4) {
            dataList2.add(ss);
          }
          allData.add(dataList1);
          allData.add(dataList2);
        }
        i++;
      }
    }
    ExportExcelUtils exportExcel = new ExportExcelUtils(workbook, "危险驾驶专题分析导出表",
        "危险驾驶分析", allData, 0, response);
    exportExcel.export();

    if (workbook != null) {
      try {
        String fileName =
            "Excel-" + String.valueOf(System.currentTimeMillis()).substring(4, 13) + ".xls";
        String headStr = "attachment; filename=\"" + fileName + "\"";
        response.setContentType("APPLICATION/OCTET-STREAM");
        response.setHeader("Content-Disposition", headStr);
        OutputStream out = response.getOutputStream();
        workbook.write(out);
      } catch (IOException e) {
        e.printStackTrace();
      }
    }
  }


  //创造随机数据
  @Override
  public void makeRandomBaseData() {

    List<WxjsOrgnatition> wxjsOrgnatitionList = wxjsOrgnazitionMapper.getAllOrgnatition();

    String dqjd = "受理";
    String sfdbaj = "N";
    String sfswaj = "N";
    String sfjbaj = "N";
    String sfzxhd = "N";
    String yjzt = "0";
    String jyyjzt = "0";
    String sJQKMC = "起诉";
    String slrq = "03";
    String thrq = "05";
    String sjrq = "06";
    String ethrq = "07";
    String[] arr = {"Y", "N"};
    String[] djarr = {"受理", "结案"};
    String[] qsarr = {"起诉", "不起诉"};
    String[] yjarr = {"0", "1", "2"};
    String[] jyyjarr = {"0", "1", "2"};
    String[] ajlbbmarr = {"0301"};//, "0204", "0201", "0214"
    int i = (int) (Math.random() * 50000);
    for (WxjsOrgnatition wxjsOrgnatition : wxjsOrgnatitionList) {
      for (int c = 0; c < 2; c++) {
        dqjd = djarr[c];
        for (int d = 0; d < 2; d++) {
          sJQKMC = qsarr[d];
          for (int e = 0; e < 3; e++) {
            jyyjzt = jyyjarr[e];
            for (int f = 0; f < 3; f++) {
              yjzt = yjarr[f];

              for (int j = 0; j < 2; j++) {
                sfdbaj = arr[j];

                for (int l = 0; l < 2; l++) {
                  sfswaj = arr[l];

                  for (int a = 0; a < 2; a++) {
                    sfjbaj = arr[a];

                    for (int b = 0; b < 2; b++) {
                      sfzxhd = arr[b];

                      for (int g = 3; g <= 5; g++) {

                        int m = g + 2;
                        int n = g + 1;
                        int nn = g + 3;
                        for (int u = 0; u < 1; u++) {
                          i++;
                          String ajlbbm = ajlbbmarr[u];

                          if (g < 10) {
                            thrq = "0" + n;
                            sjrq = "0" + m;
                            slrq = "0" + g;
                            ethrq = "0" + nn;
                          }

                          String ajlbmc = "一审公诉案件";
//                          String ajmc = "金融罪";
//                          String ysayaydm = "9903103050400";
//                          String ysayaymc = "金融凭证诈骗罪";
                          String ajmc = "职务罪";
                          String ysayaydm = "9903108040000";
                          String ysayaymc = "单位受贿罪";
                          int num = (int) (Math.random() * 100000);
                          String cbdwbm = wxjsOrgnatition.getORG_LEV4_CODE();
                          String cbdwmc = wxjsOrgnatition.getORG_LEV4_NAME();
                          String fqdwbm = cbdwbm.substring(0, 4);
                          String fql = "2019";
                          String bmsah = cbdwmc + "起诉受" + cbdwbm + num + "号";
                          String tysah = cbdwbm + i;
                          String ysdwmc = cbdwmc + "移送单位" + slrq;
                          String ysdwbm = cbdwbm;

                          sjrq = "2019-" + sjrq + "-02 10:10:10";
                          slrq = "2019-" + slrq + "-02 10:10:10";
                          thrq = "2019-" + thrq + "-02 10:10:10";
                          ethrq = "2019-" + ethrq + "-02 10:10:10";
                          String xyrbh1 = RandomStringUtils.randomAlphanumeric(7);
                          Test test1 = Test.builder().aJLB_BM(ajlbbm).aJLB_MC(ajlbmc).aJMC(ajmc)
                              .bMSAH(bmsah)
                              .tCKSRQ(thrq)
                              .cBDW_BM(cbdwbm).cBDW_MC(cbdwmc).cJSJ(slrq).fQDWBM(fqdwbm)
                              .fQL(fql)
                              .sFSC("N")
                              .sjrq(sjrq)
                              .sFYGXTSJ("N").sfzxhd(sfzxhd).sLRQ(slrq).ySDW_DWDM(ysdwbm)
                              .ySDW_DWMC(ysdwmc)
                              .sfjbaj(sfjbaj)
                              .dQJD(dqjd).sfdbaj(sfdbaj).sfswaj(sfswaj).yjzt(yjzt).jyyjzt(jyyjzt)
                              .sJQKMC(sJQKMC)
                              .tYSAH(tysah).ySAY_AYDM(ysayaydm).ySAY_AYMC(ysayaymc).zHXGSJ(thrq)
                              .build();
                          Test xyr1 = Test.builder().xyrbmsah(bmsah).xyrtysah(tysah).xyrxm("张三")
                              .xyrbh(xyrbh1).yctcrq(thrq).ectcrq(ethrq)
                              .cHQSRQ(thrq)
                              .xyrcbdwbm(cbdwbm).xyrcbdwmc(cbdwmc).xyrfqdwbm(cbdwbm)
                              .xyrfqdwmc(cbdwmc)
                              .xyrfql(fql)
                              .xyrsfsc("N").xyrsfzf("N").xyrcjsj(slrq).xyrzhxgsj(thrq)
                              .sjrq(sjrq)
                              .sJQKMC(sJQKMC)
                              .tCKSRQ(thrq)
                              .build();
                          String xyrbh2 = RandomStringUtils.randomAlphanumeric(7);
                          Test xyr2 = Test.builder().xyrbmsah(bmsah).xyrtysah(tysah).xyrxm("李四")
                              .xyrbh(xyrbh2)
                              .cHQSRQ(null)
                              .xyrcbdwbm(cbdwbm).xyrcbdwmc(cbdwmc).xyrfqdwbm(cbdwbm)
                              .xyrfqdwmc(cbdwmc)
                              .xyrfql(fql)
                              .xyrsfsc("N").xyrsfzf("N").xyrcjsj(slrq).xyrzhxgsj(thrq)
                              .sjrq(sjrq)
                              .sJQKMC(sJQKMC)
                              .tCKSRQ(thrq)
                              .build();
                          String xyrbh3 = RandomStringUtils.randomAlphanumeric(7);
                          Test xyr3 = Test.builder().xyrbmsah(bmsah).xyrtysah(tysah).xyrxm("王五")
                              .xyrbh(xyrbh3)
                              .cHQSRQ(thrq)
                              .xyrcbdwbm(cbdwbm).xyrcbdwmc(cbdwmc).xyrfqdwbm(cbdwbm)
                              .xyrfqdwmc(cbdwmc)
                              .xyrfql(fql)
                              .xyrsfsc("N").xyrsfzf("N").xyrcjsj(slrq).xyrzhxgsj(thrq)
                              .sjrq(sjrq).build();
//                        Test lajd = Test.builder().xyrbmsah(bmsah).xyrtysah(tysah).xyrxm("王五")
//                            .xyrbh(xyrbh3)
//                            .cHQSRQ(datetime)
//                            .xyrcbdwbm(cbdwbm).xyrcbdwmc(cbdwmc).xyrfqdwbm(cbdwbm).xyrfqdwmc(cbdwmc)
//                            .xyrfql(fql)
//                            .xyrsfsc("N").xyrsfzf("N").xyrcjsj(datetime).xyrzhxgsj(datetime)
//                            .sjrq(datetime).build();

                          try {
                            wxjsOrgnazitionMapper.insertAJJCXX(test1);
                            //wxjsOrgnazitionMapper.insertXYRJBXX(xyr1);
                            //wxjsOrgnazitionMapper.insertXYRQKXX(xyr1);
                            //wxjsOrgnazitionMapper.insertSCQS(test1);
                            wxjsOrgnazitionMapper.insertLajd(test1);

                            //调用lxh接口
                            //代码已删除
                          } catch (Exception en) {
                            en.printStackTrace();
                          }
                        }
                      }
                    }
                  }
                }
              }
            }
          }
        }
      }
    }


  }


}

