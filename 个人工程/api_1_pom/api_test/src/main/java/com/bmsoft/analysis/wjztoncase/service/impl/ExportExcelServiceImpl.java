package com.bmsoft.analysis.wjztoncase.service.impl;

import com.bmsoft.analysis.wjztoncase.service.ExportExcelService;
import com.bmsoft.analysis.wjztoncase.service.SuspectAnalysisService;
import com.bmsoft.analysis.wjztoncase.utils.SuspectExportExcelUtils;
import com.bmsoft.analysis.wjztoncase.model.AnalysisIndexRS;
import com.bmsoft.analysis.wjztoncase.model.AnalysisIndexTemporary;
import com.bmsoft.analysis.wjztoncase.model.ExportExcelModel;
import com.google.common.base.Preconditions;
import com.google.common.base.Splitter;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import javax.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * @Classname ExportExcelServiceImpl
 * @Description 导出excel
 * @Date 2019/8/13 15:42
 * @Created by lxh
 */
@Service
public class ExportExcelServiceImpl implements ExportExcelService {

  private static Gson gson = new Gson();
  private static List<Integer> all = new ArrayList<>();
  private static List<Object> dataList2 = new ArrayList<>();
  @Autowired
  private SuspectAnalysisService suspectAnalysisService;

  @Override
  public void exportExcel(String analysisKey, HttpServletResponse response, String sheetName)
      throws Exception {

    Preconditions.checkNotNull(analysisKey);

    List<AnalysisIndexTemporary> list = suspectAnalysisService
        .findAllTemporaryByAnalysisKey(analysisKey);
    //初始化
    all = new ArrayList<>();
    dataList2 = new ArrayList<>();
    //1. 读取数据库的操作流程，转变为ExportExcelModel格式化
    List<ExportExcelModel> exportExcelModelList = this.transformToExportExcelModel(list);

    //2. 导出
    SuspectExportExcelUtils exportExcel = new SuspectExportExcelUtils(response, "数据展示区", sheetName,
        exportExcelModelList, dataList2);
    exportExcel.export1();

  }

  private List<ExportExcelModel> transformToExportExcelModel(List<AnalysisIndexTemporary> list) {

    //1. 过滤获取基础指标初始化的数据，即stage=1
    List<AnalysisIndexTemporary> firstCollect = list.stream()
        .filter(t -> t.getStage() != null)
        .filter(t2 -> t2.getStage().equals(1))
        .collect(Collectors.toList());

    //2. 过滤多柱单段，即upView=1,然后再排除stage=1的数据
    List<AnalysisIndexTemporary> upViewCollect = list.stream()
        .filter(t -> t.getUpView() != null)
        .filter(t2 -> t2.getUpView().equals(1))
        .filter(t3 -> {
          if (t3.getStage() != null) {
            if (!t3.getStage().equals(1)) {
              return true;
            } else {
              return false;
            }
          } else {
            return true;
          }
        })
        .collect(Collectors.toList());

    AnalysisIndexRS firstAnalysisIndexRS = gson
        .fromJson(firstCollect.get(0).getAnalysisIndexRS(), AnalysisIndexRS.class);

    //勾选的基础指标，可能多个
    List<ExportExcelModel> firstExportExcelModelList = new ArrayList<>();
    for (int i = 0; i < firstAnalysisIndexRS.getData().size(); i++) {
      String name = firstAnalysisIndexRS.getData().get(i);
      Integer count = firstAnalysisIndexRS.getSeries().get(0).getData().get(i);
      firstExportExcelModelList.add(ExportExcelModel.builder()
          .name(name)
          .count(count)
          .description("勾选基础指标")
          .child(new ArrayList<>())
          .curColSize(1)
          .colSize(1)
          .build());
    }

    Map<String, ExportExcelModel> firstExportExcelModelMap = firstExportExcelModelList.stream()
        .collect(Collectors.toMap(t -> t.getName(), t -> t));

    //获取下钻的where条件
    String basicCondition = firstCollect.get(0).getBasicCondition();
    if (basicCondition != null && !"".equals(basicCondition)) {

      List<String> whereConditionList = Splitter.on(",").splitToList(basicCondition);

      this.recursion(0, whereConditionList,
          firstExportExcelModelList, firstExportExcelModelMap, upViewCollect);

      Collections.sort(firstExportExcelModelList);
      if (firstExportExcelModelList.get(0).getChild().size() > 0) {
        this.recursion2(firstExportExcelModelList);
      } else {
        firstExportExcelModelList.forEach(t -> dataList2.add(t.getCount()));
      }

      this.recursion3(firstExportExcelModelList);

    } else {
      firstExportExcelModelList.forEach(t -> dataList2.add(t.getCount()));
    }

    return firstExportExcelModelList;
  }

  private void recursion(int j, List<String> whereConditionList,
      List<ExportExcelModel> firstExportExcelModelList,
      Map<String, ExportExcelModel> firstExportExcelModelMap,
      List<AnalysisIndexTemporary> upViewCollect) {
    if (whereConditionList.size() > j && whereConditionList.get(j) != null) {

      String whereCondition = whereConditionList.get(j);
      List<String> downViewName = Splitter.on("|").splitToList(whereCondition);

      //如果upView存在，即分析并下钻了，否则只分析没有下钻
      if (upViewCollect.size() > j && upViewCollect.get(j) != null) {
        //勾选的基础指标，可能多个，选取其中一个下钻，下钻的x轴名称
        ExportExcelModel exportExcelModel = firstExportExcelModelMap.get(downViewName.get(1));

        AnalysisIndexTemporary upViewTemporary = upViewCollect.get(j);
        List<String> crumbsKeyCnList = Splitter.on(",")
            .splitToList(upViewTemporary.getCrumbsKeyCn());

        AnalysisIndexRS upViewAnalysisIndexRS = gson
            .fromJson(upViewTemporary.getAnalysisIndexRS(), AnalysisIndexRS.class);

        List<ExportExcelModel> childExportExcelModelList = new ArrayList<>();
        for (int i = 0; i < upViewAnalysisIndexRS.getData().size(); i++) {
          String name = upViewAnalysisIndexRS.getData().get(i);
          Integer count = upViewAnalysisIndexRS.getSeries().get(0).getData().get(i);
          childExportExcelModelList.add(ExportExcelModel.builder()
              .name(name)
              .count(count)
              .description(
                  "添加【" + crumbsKeyCnList.get(crumbsKeyCnList.size() - 1) + "】分析指标, 下钻【"
                      + downViewName.get(1) + "】")
              .child(new ArrayList<>())
              .curColSize(1)
              .colSize(1)
              .build());
        }
        exportExcelModel.setChild(childExportExcelModelList);
        exportExcelModel.setCurColSize(childExportExcelModelList.size());
        Collections.sort(firstExportExcelModelList);

        Map<String, ExportExcelModel> childExportExcelModelMap = childExportExcelModelList.stream()
            .collect(Collectors.toMap(t -> t.getName(), t -> t));
        recursion(j + 1, whereConditionList, childExportExcelModelList, childExportExcelModelMap,
            upViewCollect);
      }
    }

  }

  private void recursion2(List<ExportExcelModel> firstExportExcelModelList) {

    if (dataList2.size() > 0) {
      dataList2.remove(0);
      for (int i = 0; i < firstExportExcelModelList.size(); i++) {
        ExportExcelModel exportExcelModel = firstExportExcelModelList.get(i);
        dataList2.add(i, exportExcelModel.getCount());
      }
    } else {
      firstExportExcelModelList.forEach(t -> dataList2.add(t.getCount()));
    }

    if (firstExportExcelModelList.get(0).getChild().size() > 0) {

      //第一个值跨多少列
      int curColSize = firstExportExcelModelList.get(0).getCurColSize();
      all.add(curColSize);
      recursion2(firstExportExcelModelList.get(0).getChild());
    }
  }

  private void recursion3(List<ExportExcelModel> firstExportExcelModelList) {

    if (all.size() > 0) {
      if (firstExportExcelModelList.get(0).getChild().size() > 0) {

        int sum = all.stream().mapToInt(Integer::intValue).sum();
        firstExportExcelModelList.get(0).setColSize(sum - all.size() + 1);
        all.remove(0);
        recursion3(firstExportExcelModelList.get(0).getChild());
      }
    }
  }

}
