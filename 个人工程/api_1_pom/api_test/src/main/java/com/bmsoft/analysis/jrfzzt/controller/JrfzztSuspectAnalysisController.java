package com.bmsoft.analysis.jrfzzt.controller;

import com.bmsoft.analysis.common.controller.BaseController;
import com.bmsoft.analysis.common.model.BasicResponse;
import com.bmsoft.analysis.jrfzzt.service.JrfzztSuspectAnalysisService;
import com.bmsoft.analysis.wjztoncase.converter.AnalysisIndexRQRSConverter;
import com.bmsoft.analysis.wjztoncase.model.AnalysisIndexRQ;
import com.bmsoft.analysis.wjztoncase.model.AnalysisIndexRS;
import com.bmsoft.analysis.wjztoncase.model.BasicIndexRQ;
import com.bmsoft.analysis.wjztoncase.model.BasicIndexRS;
import com.bmsoft.analysis.wjztoncase.service.ExportExcelService;
import com.bmsoft.analysis.wjztoncase.model.WjztoncaseRequestDTO;
import com.bmsoft.analysis.wjztoncase.model.WxjsRequestDTO;
import com.google.common.base.Joiner;
import javax.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @Classname JrfzztSuspectAnalysisController
 * @Description 嫌疑人分析，x轴基础数据指标和y轴分析维度指标, 1. 获取基础数据指标（初始化基础数据指标），支持多基础指标，表现形式为多柱单段 2.
 * 添加分析指标，只能添加一个，（下钻之后可以再添加）表现形式为多柱多段 3. 选中任意x轴基础指标下钻，表现形式为多柱单段 4. 添加分析指标，只能添加一个，（下钻之后可以再添加）表现形式为多柱多段
 * 5. 选中任意x轴基础指标下钻，表现形式为多柱单段 6. 。。。
 * @Date 2019/8/2 9:26
 * @Created by lxh
 */
@RestController
@RequestMapping("/jrfzzt/suspect_analysis")
@Slf4j
public class JrfzztSuspectAnalysisController extends BaseController {

  @Autowired
  private JrfzztSuspectAnalysisService jrfzztSuspectAnalysisService;
  @Autowired
  private ExportExcelService exportExcelService;

  /**
   * @Description （统一化）查询嫌疑人的基础数据指标， 初始化基础数据指标，包括起诉人数、不起诉人数、一审判决数、二审判决数、不起诉复议人数、撤回起诉人数
   * @date 2019/8/2 17:16
   * @author lxh
   */
  @RequestMapping("/getSuspectAnalysisInit")
  public BasicResponse getSuspectAnalysisInit(
      @RequestBody WjztoncaseRequestDTO wjztoncaseRequestDTO) {

    try {
      AnalysisIndexRS analysisIndexRS = jrfzztSuspectAnalysisService
          .getSuspectAnalysisInit(wjztoncaseRequestDTO);
      return toResponseSuccess(analysisIndexRS);
    } catch (Exception e) {
      e.printStackTrace();
      return toResponseMsgFail(e.getMessage());
    }
  }

  /**
   * @Description （未统一化）查询嫌疑人的基础数据指标， 初始化基础数据指标，包括起诉人数、不起诉人数、一审判决数、二审判决数、不起诉复议人数、撤回起诉人数
   * @date 2019/8/2 17:16
   * @author lxh
   */
  //@RequestMapping("/getSuspectAnalysisInit/old")
  public BasicResponse getSuspectAnalysisInit(@RequestBody BasicIndexRQ basicIndexRQ) {

    try {
      BasicIndexRS basicIndexRS = jrfzztSuspectAnalysisService.getSuspectAnalysisInit(basicIndexRQ);
      return toResponseSuccess(basicIndexRS);
    } catch (Exception e) {
      e.printStackTrace();
      return toResponseMsgFail(e.getMessage());
    }
  }

  /**
   * @Description (统一化)基础数据添加分析指标
   * @date 2019/8/8 10:22
   * @author lxh
   */
  @RequestMapping("/getSuspectAnalysisByIndex")
  public BasicResponse getSuspectAnalysisByIndex(@RequestBody WxjsRequestDTO wxjsRequestDTO) {

    try {
      AnalysisIndexRQ analysisIndexRQ = AnalysisIndexRQRSConverter
          .transformToAnalysisIndexRQ(wxjsRequestDTO);
      AnalysisIndexRS analysisIndexRS = jrfzztSuspectAnalysisService
          .getSuspectAnalysisByIndex(analysisIndexRQ);
      return toResponseSuccess(analysisIndexRS);
    } catch (Exception e) {
      e.printStackTrace();
      return toResponseMsgFail(e.getMessage());
    }
  }

  /**
   * @Description (未统一化)基础数据添加分析指标
   * @date 2019/8/8 10:22
   * @author lxh
   */
  @RequestMapping("/getSuspectAnalysisByIndex/old")
  public BasicResponse getSuspectAnalysisByIndex(@RequestBody AnalysisIndexRQ analysisIndexRQ) {

    try {
      analysisIndexRQ.setCrumbsKey(Joiner.on(",").join(analysisIndexRQ.getCrumbsKeyArr()));
      AnalysisIndexRS analysisIndexRS = jrfzztSuspectAnalysisService
          .getSuspectAnalysisByIndex(analysisIndexRQ);
      return toResponseSuccess(analysisIndexRS);
    } catch (Exception e) {
      e.printStackTrace();
      return toResponseMsgFail(e.getMessage());
    }
  }

  /**
   * @Description (统一化)下钻
   * @date 2019/8/8 10:23
   * @author lxh
   */
  @RequestMapping("/getDownView")
  public BasicResponse getDownView(@RequestBody WxjsRequestDTO wxjsRequestDTO) {

    try {
      AnalysisIndexRQ analysisIndexRQ = AnalysisIndexRQRSConverter
          .transformToDownViewAnalysisIndexRQ(wxjsRequestDTO);
      AnalysisIndexRS analysisIndexRS = jrfzztSuspectAnalysisService
          .getDownView(analysisIndexRQ);
      return toResponseSuccess(analysisIndexRS);
    } catch (Exception e) {
      e.printStackTrace();
      return toResponseMsgFail(e.getMessage());
    }
  }

  /**
   * @Description (未统一化)下钻
   * @date 2019/8/8 10:23
   * @author lxh
   */
  @RequestMapping("/getDownView/old")
  public BasicResponse getDownView(@RequestBody AnalysisIndexRQ analysisIndexRQ) {

    try {
      analysisIndexRQ.setCrumbsKey(Joiner.on(",").join(analysisIndexRQ.getCrumbsKeyArr()));
      AnalysisIndexRS analysisIndexRS = jrfzztSuspectAnalysisService
          .getDownView(analysisIndexRQ);
      return toResponseSuccess(analysisIndexRS);
    } catch (Exception e) {
      e.printStackTrace();
      return toResponseMsgFail(e.getMessage());
    }
  }

  /**
   * @Description (统一化)上钻
   * @date 2019/8/8 10:23
   * @author lxh
   */
  @RequestMapping("/getUpView")
  public BasicResponse getUpView(@RequestBody WxjsRequestDTO wxjsRequestDTO) {

    try {
      AnalysisIndexRQ analysisIndexRQ = AnalysisIndexRQRSConverter
          .transformToUpViewAnalysisIndexRQ(wxjsRequestDTO);
      AnalysisIndexRS analysisIndexRS = jrfzztSuspectAnalysisService
          .getUpViewNew(analysisIndexRQ);
      return toResponseSuccess(analysisIndexRS);
    } catch (Exception e) {
      e.printStackTrace();
      return toResponseMsgFail(e.getMessage());
    }
  }

  /**
   * @Description (未统一化)上钻
   * @date 2019/8/8 10:23
   * @author lxh
   */
  @RequestMapping("/getUpView/old")
  public BasicResponse getUpView(@RequestBody AnalysisIndexRQ analysisIndexRQ) {

    try {
      analysisIndexRQ.setCrumbsKey(Joiner.on(",").join(analysisIndexRQ.getCrumbsKeyArr()));
      AnalysisIndexRS analysisIndexRS = jrfzztSuspectAnalysisService
          .getUpViewNew(analysisIndexRQ);
      return toResponseSuccess(analysisIndexRS);
    } catch (Exception e) {
      e.printStackTrace();
      return toResponseMsgFail(e.getMessage());
    }
  }

  /**
   * @Description 导出
   * @date 2019/8/8 10:23
   * @author lxh
   */
  @RequestMapping("/exportExcel")
  public BasicResponse exportExcel(String analysisNo,
      HttpServletResponse response) {

    try {
      exportExcelService.exportExcel(analysisNo, response, "金融犯罪专题分析");
      return toResponseMsgSuccess("执行成功");
    } catch (Exception e) {
      e.printStackTrace();
      return toResponseMsgFail(e.getMessage());
    }
  }
}
