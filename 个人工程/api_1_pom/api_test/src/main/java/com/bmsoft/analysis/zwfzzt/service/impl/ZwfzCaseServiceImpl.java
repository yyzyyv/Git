package com.bmsoft.analysis.zwfzzt.service.impl;

import com.bmsoft.analysis.wjztdic.mapper.WjztDicMapper;
import com.bmsoft.analysis.wjztdic.model.DicDTO;
import com.bmsoft.analysis.wjztoncase.mapper.WjztoncaseHistoryMapper;
import com.bmsoft.analysis.wjztoncase.model.DataShowDetail;
import com.bmsoft.analysis.wjztoncase.model.TargetResultMap;
import com.bmsoft.analysis.wjztoncase.model.WjztBaseReturn;
import com.bmsoft.analysis.wjztoncase.model.WjztOnCaseHistory;
import com.bmsoft.analysis.wjztoncase.model.WjztoncaseRequestDTO;
import com.bmsoft.analysis.wjztoncase.model.WxjsRequestDTO;
import com.bmsoft.analysis.wjztoncase.utils.ExportExcelUtils;
import com.bmsoft.analysis.zwfzzt.mapper.ZwfzCaseMapper;
import com.bmsoft.analysis.zwfzzt.service.ZwfzCaseService;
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

import org.apache.commons.lang.StringUtils;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ZwfzCaseServiceImpl implements ZwfzCaseService {
	  @Autowired
	  private ZwfzCaseMapper zwfzCaseMapper;
	  @Autowired
	  private WjztoncaseHistoryMapper wjztoncaseHistoryMapper;
	  @Autowired
	  private WjztDicMapper wjztDicMapper;

	  /**
	   * 初始化
	   * 根据传入的 基础指标数组,循环查询出每个基础指标符合条件的的案件数，进行返回数据格式封装。
	   * 每个基础指标的查询 为一个独立的SQL，调用单独的一个Mapper中的方法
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
	            int acceptCaseCount = zwfzCaseMapper.getAcceptCaseCount(wjztoncaseRequestDTO);
	            yAxis.add(acceptCaseCount);
	            i += acceptCaseCount;
	            xAxis.add("受理案件数");
	            break;
	          case "QSAJS":
	            int actionCaseCount = zwfzCaseMapper.getActionCaseCount(wjztoncaseRequestDTO);
	            yAxis.add(actionCaseCount);
	            i += actionCaseCount;
	            xAxis.add("起诉案件数");
	            break;
	          case "BQSAJS":
	            int noActionCaseCount = zwfzCaseMapper.getNoActionCaseCount(wjztoncaseRequestDTO);
	            yAxis.add(noActionCaseCount);
	            i += noActionCaseCount;
	            xAxis.add("不起诉案件数");
	            break;
	          case "CHQSAJS":
	            int recallActionCaseCount = zwfzCaseMapper
	                .getRecallActionCaseCount(wjztoncaseRequestDTO);
	            yAxis.add(recallActionCaseCount);
	            i += recallActionCaseCount;
	            xAxis.add("撤回起诉案件数");
	            break;
	          case "KSS":
	            int kssCaseCount = zwfzCaseMapper
	                .getKssCaseCount(wjztoncaseRequestDTO);
	            yAxis.add(kssCaseCount);
	            i += kssCaseCount;
	            xAxis.add("抗诉数");
	            break;
	          case "YCTHBCZCS":
	            int ycthCaseCount = zwfzCaseMapper
	                .getYcthbczcsCaseCount(wjztoncaseRequestDTO);
	            yAxis.add(ycthCaseCount);
	            i += ycthCaseCount;
	            xAxis.add("一次退回补充侦查数");
	            break;
	          case "ECTHBCZCS":
		            int tqjrajsCaseCount = zwfzCaseMapper
		                .getResultMapEcthbczcs(wjztoncaseRequestDTO);
		            yAxis.add(tqjrajsCaseCount);
		            i += tqjrajsCaseCount;
		            xAxis.add("二次退回补充侦查数");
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
	      wjztOnCaseHistory.setAnalysisDimension("职务犯罪案件维度");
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


	  /**
	   * 新增分析指标
	   * 新增分为2个不同的种类，前提是必须选择了一个特定的基础指标后
	   * 1）在基础指标上第一次添加分析指标 2）非第一次添加
	   * 1）当第一次添加时，group by 字段为添加的分析指标字段
	   * 2）group by 前一次分析指标字段  新添加分析指标字段
	   * @param wxjsRequestDTO
	   * @return
	   */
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
	            List<TargetResultMap> bqsajsResultMapList = this
	                .getResultMapBqsajs(wxjsRequestDTO3);
	            result.add(bqsajsResultMapList);
	            break;
	          case "CHQSAJS":
	            WxjsRequestDTO wxjsRequestDTO4 = new WxjsRequestDTO();
	            BeanUtils.copyProperties(wxjsRequestDTO, wxjsRequestDTO4);
	            xAxisList.add("撤回起诉案件数");
	            List<TargetResultMap> chsqajsResultMapList = this
	                .getResultMapChqssajs(wxjsRequestDTO4);
	            result.add(chsqajsResultMapList);
	            break;
	          case "KSS":
	            WxjsRequestDTO wxjsRequestDTO5 = new WxjsRequestDTO();
	            BeanUtils.copyProperties(wxjsRequestDTO, wxjsRequestDTO5);
	            xAxisList.add("抗诉数");
	            List<TargetResultMap> kssResultMapList = this
	                .getResultMapKss(wxjsRequestDTO5);
	            result.add(kssResultMapList);
	            break;
	          case "YCTHBCZCS":
	            WxjsRequestDTO wxjsRequestDTO6 = new WxjsRequestDTO();
	            BeanUtils.copyProperties(wxjsRequestDTO, wxjsRequestDTO6);
	            xAxisList.add("一次退回补充侦查数");
	            List<TargetResultMap> ycthbczcsResultMapList = this
	                .getResultMapYcthbczcs(wxjsRequestDTO6);
	            result.add(ycthbczcsResultMapList);
	            break;
	          case "ECTHBCZCS":
		            WxjsRequestDTO wxjsRequestDTO7 = new WxjsRequestDTO();
		            BeanUtils.copyProperties(wxjsRequestDTO, wxjsRequestDTO7);
		            xAxisList.add("二次退回补充侦查数");
		            List<TargetResultMap> tqjrajsResultMapList = this
		                .getResultMapEcthbczcs(wxjsRequestDTO7);
		            result.add(tqjrajsResultMapList);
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
//	      targetList = tranformCode(targetList, dicParentCOde);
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
	        case "SLAJS":
	          targetResultMapList = this.getTargetViewAcceptCount(wxjsRequestDTO);
	          break;
	        case "QSAJS":
	          targetResultMapList = this.getTargetViewActionCount(wxjsRequestDTO);
	          break;
	        case "BQSAJS":
	          targetResultMapList = this.getResultMapBqsajs(wxjsRequestDTO);
	          break;
	        case "CHQSAJS":
	          targetResultMapList = this.getResultMapChqssajs(wxjsRequestDTO);
	          break;
	        case "KSS":
	          targetResultMapList = this.getResultMapKss(wxjsRequestDTO);
	          break;
	        case "YCTHBCZCS":
	          targetResultMapList = this.getResultMapYcthbczcs(wxjsRequestDTO);
	          break;
	        case "ECTHBCZCS":
	          targetResultMapList = this.getResultMapEcthbczcs(wxjsRequestDTO);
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
	        newAxis.add(rs);
	      }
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



	/**
	   * 将分析结果中的CODE码转为中文
	   * @param targetResultMapList
	   * @param parentCode
	   * @param parentCode2
	   * @return
	   */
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
	   * 1、拼接查询条件
	   * 2、拼接分组字段
	   */
	  private List<TargetResultMap> getTargetViewAcceptCount(WxjsRequestDTO wxjsRequestDTO) {
	    String dicParentCode = null;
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
	    List<WjztOnCaseHistory> wjztOnCaseHistoryList = wjztoncaseHistoryMapper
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
	    List<TargetResultMap> targetResultMapList = zwfzCaseMapper
	        .getAcceptCaseCountAnalysis(wxjsRequestDTO);

	    tranformCodeMap(targetResultMapList, dicParentCode, analysisTarget2);
	    return targetResultMapList;
	  }

	  /**
	   * 起诉案件数 新增分析指标
	   */
	  private List<TargetResultMap> getTargetViewActionCount(WxjsRequestDTO wxjsRequestDTO) {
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
	    List<WjztOnCaseHistory> wjztOnCaseHistoryList = wjztoncaseHistoryMapper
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
	        newAnalysisTargetCode = " DATE_FORMAT(C.SJRQ,'%Y%m') ";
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
	          String slrq = " DATE_FORMAT(C.SJRQ,'%Y%m') ";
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
	        analysisTarget1 = " DATE_FORMAT(C.SJRQ,'%Y%m') ";
	      }
	      if ("SLRQ".equals(analysisTarget2)) {
	        analysisTarget2 = " DATE_FORMAT(C.SJRQ,'%Y%m') ";
	      }
	      String targetCode = " " + analysisTarget1
	          + " firstTargetName," + analysisTarget2 + " secondTargetName ";
	      con +=
	          " group by " + analysisTarget1 + "," + analysisTarget2 + " order by " + analysisTarget1;
	      wxjsRequestDTO.setAnalysisTargetCode(targetCode);
	      wxjsRequestDTO.setAnalysisConditon(con);
	    }

//	    执行分析SQL
	    List<TargetResultMap> targetResultMapList = zwfzCaseMapper
	        .getActionCaseCountAnalysis(wxjsRequestDTO);

	    tranformCodeMap(targetResultMapList, dicParentCode, analysisTarget2);
	    return targetResultMapList;
	  }

	  /**
	   * 不起诉案件数 新增分析指标
	   * 1、拼接查询条件
	   * 2、拼接分组字段
	   * @param wxjsRequestDTO
	   * @return
	   */
	  public List<TargetResultMap> getResultMapBqsajs(WxjsRequestDTO wxjsRequestDTO) {

	    String dicParentCode;
	    String analysisTarget2 = null;
//		    一次分析的唯一标识
	    String analysisNo = wxjsRequestDTO.getAnalysisNo();
	    int orderNo = wxjsRequestDTO.getAnalysisOrder();
//		    初始化操作步骤实体
	    WjztOnCaseHistory wjztOnCaseHistory = new WjztOnCaseHistory();
//		    分析指标CODE 分析指标中文  分析维度
	    wjztOnCaseHistory.setTargetCode(wxjsRequestDTO.getAnalysisTargetCode());
	    wjztOnCaseHistory.setTargetName(wxjsRequestDTO.getAnalysisTargetName());
	    wjztOnCaseHistory.setAnalysisDimension("案件");
	    wjztOnCaseHistory.setExplainWord("新增分析指标（" + wxjsRequestDTO.getAnalysisTargetName() + "）");
//		    分析唯一标识获取完整历史操作步骤 拼接历史分析条件（条件：1、标识一致 ）
//		    2、分析指标不为空 3、下钻选择不能为空(这2个条件未加)
	    List<WjztOnCaseHistory> wjztOnCaseHistoryList = wjztoncaseHistoryMapper
	        .getHistoryByAnalysisNo(analysisNo);
	    String newAnalysisTargetCode = wxjsRequestDTO.getAnalysisTargetCode();
	    wjztOnCaseHistory.setAnalysisNo(analysisNo);
	    for (WjztOnCaseHistory historyEntity : wjztOnCaseHistoryList) {
//		      从第一步中获取基础分析条件   省市区代码，时间区间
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

//		    执行分析SQL
	    List<TargetResultMap> targetResultMapList = zwfzCaseMapper
	        .getTargetViewActionCountBQS(wxjsRequestDTO);

	    tranformCodeMap(targetResultMapList, dicParentCode, analysisTarget2);
	    return targetResultMapList;


	  }

	  /**
	   * 撤回起诉案件数 新增分析指标
	   * 1、拼接查询条件
	   * 2、拼接分组字段
	   * @param wxjsRequestDTO
	   * @return
	   */
	  public List<TargetResultMap> getResultMapChqssajs(WxjsRequestDTO wxjsRequestDTO) {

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
	    List<WjztOnCaseHistory> wjztOnCaseHistoryList = wjztoncaseHistoryMapper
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

//	    执行分析SQL
	    List<TargetResultMap> targetResultMapList = zwfzCaseMapper
	        .getChqsajs(wxjsRequestDTO);
	    tranformCodeMap(targetResultMapList, dicParentCode, analysisTarget2);
	    return targetResultMapList;
	  }

	  /**
	   * 抗诉数 新增分析指标
	   * 1、拼接查询条件
	   * 2、拼接分组字段
	   * @param wxjsRequestDTO
	   * @return
	   */
	  private List<TargetResultMap> getResultMapKss(WxjsRequestDTO wxjsRequestDTO) {
		    String dicParentCode;
		    String analysisTarget2 = null;
		    String analysisTarget3 = null;
//		    一次分析的唯一标识
		    String analysisNo = wxjsRequestDTO.getAnalysisNo();
		    int orderNo = wxjsRequestDTO.getAnalysisOrder();
//		    初始化操作步骤实体
		    WjztOnCaseHistory wjztOnCaseHistory = new WjztOnCaseHistory();
//		    分析指标CODE 分析指标中文  分析维度
		    wjztOnCaseHistory.setTargetCode(wxjsRequestDTO.getAnalysisTargetCode());
		    wjztOnCaseHistory.setTargetName(wxjsRequestDTO.getAnalysisTargetName());
		    wjztOnCaseHistory.setAnalysisDimension("案件");
		    wjztOnCaseHistory.setExplainWord("新增分析指标（" + wxjsRequestDTO.getAnalysisTargetName() + "）");
//		    分析唯一标识获取完整历史操作步骤 拼接历史分析条件（条件：1、标识一致 ）
//		    2、分析指标不为空 3、下钻选择不能为空(这2个条件未加)
		    List<WjztOnCaseHistory> wjztOnCaseHistoryList = wjztoncaseHistoryMapper
		        .getHistoryByAnalysisNo(analysisNo);
		    String newAnalysisTargetCode = wxjsRequestDTO.getAnalysisTargetCode();
		    String analysisTargetCodeTwo=wxjsRequestDTO.getAnalysisTargetCode();
		    wjztOnCaseHistory.setAnalysisNo(analysisNo);
		    for (WjztOnCaseHistory historyEntity : wjztOnCaseHistoryList) {
//		      从第一步中获取基础分析条件   省市区代码，时间区间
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

//			      从第一步中获取基础分析条件   省市区代码，时间区间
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
		    List<TargetResultMap> targetResultMapList = zwfzCaseMapper
		        .getResultMapKss(wxjsRequestDTO);

		    tranformCodeMap(targetResultMapList, dicParentCode, analysisTarget2);
		    return targetResultMapList;  
	  }

	  /**
	   * 一次退回补充侦查数  新增分析指标
	   * 1、拼接查询条件
	   * 2、拼接分组字段
	   * @param wxjsRequestDTO
	   * @return
	   */
	  private List<TargetResultMap> getResultMapYcthbczcs(WxjsRequestDTO wxjsRequestDTO) {
	    String dicParentCode = null;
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
	    List<WjztOnCaseHistory> wjztOnCaseHistoryList = wjztoncaseHistoryMapper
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
	      if (newAnalysisTargetCode.equals("SLRQ")) {
	        newAnalysisTargetCode = " DATE_FORMAT(YCTCRQ,'%Y%m') ";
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
	            value = " ='" + list2.get(i).trim() + "' ";
	          } else {
	            value = " ='" + dicDTO.getDicCode() + "' ";
	          }

	        }
	        if ("SLRQ".equals(list1.get(i))) {
	          String slrq = " DATE_FORMAT(YCTCRQ,'%Y%m') ";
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

	        analysisTarget1 = " DATE_FORMAT(YCTCRQ,'%Y%m') ";
	      }
	      if ("SLRQ".equals(analysisTarget2)) {
	        analysisTarget2 = " DATE_FORMAT(YCTCRQ,'%Y%m') ";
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
	    List<TargetResultMap> targetResultMapList = zwfzCaseMapper
	        .getResultMapYcthbczcs(wxjsRequestDTO);

	    tranformCodeMap(targetResultMapList, dicParentCode, analysisTarget2);
	    return targetResultMapList;
	  }

	  
	  /**
	   * 二次退回补充侦查数  新增分析指标
	   * 1、拼接查询条件
	   * 2、拼接分组字段
	   * @param wxjsRequestDTO
	   * @return
	   */
	  private List<TargetResultMap> getResultMapEcthbczcs(WxjsRequestDTO wxjsRequestDTO) {
	    String dicParentCode = null;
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
	    List<WjztOnCaseHistory> wjztOnCaseHistoryList = wjztoncaseHistoryMapper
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
	      if (newAnalysisTargetCode.equals("SLRQ")) {
	        newAnalysisTargetCode = " DATE_FORMAT(ECTCRQ,'%Y%m') ";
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
	            value = " ='" + list2.get(i).trim() + "' ";
	          } else {
	            value = " ='" + dicDTO.getDicCode() + "' ";
	          }

	        }
	        if ("SLRQ".equals(list1.get(i))) {
	          String slrq = " DATE_FORMAT(ECTCRQ,'%Y%m') ";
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

	        analysisTarget1 = " DATE_FORMAT(ECTCRQ,'%Y%m') ";
	      }
	      if ("SLRQ".equals(analysisTarget2)) {
	        analysisTarget2 = " DATE_FORMAT(ECTCRQ,'%Y%m') ";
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
	    List<TargetResultMap> targetResultMapList = zwfzCaseMapper
	        .getResultMapTqjrajs(wxjsRequestDTO);

	    tranformCodeMap(targetResultMapList, dicParentCode, analysisTarget2);
	    return targetResultMapList;
	  }

	  /**
	   * 下钻步骤一
	   * 1、删除下钻步骤后的步骤历史
	   * 2、调用步骤2，进行下钻数据
	   * @param wxjsRequestDTO
	   * @return
	   */
	  @Override
	  public WjztBaseReturn getDownView(WxjsRequestDTO wxjsRequestDTO) {

	    wjztoncaseHistoryMapper.deleteAnalysisHistory(wxjsRequestDTO);
	    return this.getDownTargetViewAcceptCount(wxjsRequestDTO);

	  }

	  /**
	   * 下钻步骤2
	   * 将数据进行转换，并返回需要的格式
	   */
	  private WjztBaseReturn getDownTargetViewAcceptCount(WxjsRequestDTO wxjsRequestDTO) {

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
//	    wjztOnCaseHistory.setAnalysisDimension("案件");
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
	   * 1）删除上钻步骤之后的步骤。
	   * 2）展示上钻的内容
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
	   * 导出职务犯罪
	   * 1）展示基础指标结果
	   * 2）展示分析结果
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
	    ExportExcelUtils exportExcel = new ExportExcelUtils(workbook, "职务犯罪专题分析导出表",
	        "职务犯罪专题分析", allData, 0, response);
	    exportExcel.export();

	    if (workbook != null) {
	      try {
	        String fileName =
	            "Excel-职务犯罪专题分析导出表.xls";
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

	  /**
	   * 将字符串转成UTF8
	   * @param s
	   * @return
	   */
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


}
