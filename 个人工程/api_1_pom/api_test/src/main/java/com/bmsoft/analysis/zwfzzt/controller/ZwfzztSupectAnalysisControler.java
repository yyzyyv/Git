package com.bmsoft.analysis.zwfzzt.controller;

import com.bmsoft.analysis.common.controller.BaseController;
import com.bmsoft.analysis.common.model.BasicResponse;
import com.bmsoft.analysis.wjztoncase.converter.AnalysisIndexRQRSConverter;
import com.bmsoft.analysis.wjztoncase.model.AnalysisIndexRQ;
import com.bmsoft.analysis.wjztoncase.model.AnalysisIndexRS;
import com.bmsoft.analysis.wjztoncase.service.ExportExcelService;
import com.bmsoft.analysis.wjztoncase.model.WjztoncaseRequestDTO;
import com.bmsoft.analysis.wjztoncase.model.WxjsRequestDTO;
import com.bmsoft.analysis.zwfzzt.service.ZwfzztSupectAnalysisService;
import javax.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/zwfzzt/suspect_analysis")
@Slf4j
public class ZwfzztSupectAnalysisControler extends BaseController {

  @Autowired
  private ZwfzztSupectAnalysisService zwfzztSupectAnalysisService;

  @Autowired
  private ExportExcelService exportExcelService;

  /**
   * @Description （统一化）查询嫌疑人的基础数据指标， 初始化基础数据指标，包括起诉人数、不起诉人数、一审判决数、二审判决数、不起诉复议人数、撤回起诉人数
   */
  @RequestMapping("/getSuspectAnalysisInit")
  public BasicResponse getSuspectAnalysisInit(
      @RequestBody WjztoncaseRequestDTO wjztoncaseRequestDTO) {

    try {
      AnalysisIndexRS analysisIndexRS = zwfzztSupectAnalysisService
          .getSuspectAnalysisInit(wjztoncaseRequestDTO);
      return toResponseSuccess(analysisIndexRS);
    } catch (Exception e) {
      e.printStackTrace();
      return toResponseMsgFail(e.getMessage());
    }
  }

  /**
   * @Description (统一化)基础数据添加分析指标
   * @date
   * @author
   */
  @RequestMapping("/getSuspectAnalysisByIndex")
  public BasicResponse getSuspectAnalysisByIndex(@RequestBody WxjsRequestDTO wxjsRequestDTO) {

    try {
      AnalysisIndexRQ analysisIndexRQ = AnalysisIndexRQRSConverter
          .transformToAnalysisIndexRQ(wxjsRequestDTO);
      AnalysisIndexRS analysisIndexRS = zwfzztSupectAnalysisService
          .getSuspectAnalysisByIndex(analysisIndexRQ);
      return toResponseSuccess(analysisIndexRS);
    } catch (Exception e) {
      e.printStackTrace();
      return toResponseMsgFail(e.getMessage());
    }
  }

  /**
   * @Description (统一化)下钻
   * @date
   * @author
   */
  @RequestMapping("/getDownView")
  public BasicResponse getDownView(@RequestBody WxjsRequestDTO wxjsRequestDTO) {

    try {
      AnalysisIndexRQ analysisIndexRQ = AnalysisIndexRQRSConverter
          .transformToDownViewAnalysisIndexRQ(wxjsRequestDTO);
      AnalysisIndexRS analysisIndexRS = zwfzztSupectAnalysisService
          .getDownView(analysisIndexRQ);
      return toResponseSuccess(analysisIndexRS);
    } catch (Exception e) {
      e.printStackTrace();
      return toResponseMsgFail(e.getMessage());
    }
  }

  /**
   * @Description (统一化)上钻
   * @date
   * @author
   */
  @RequestMapping("/getUpView")
  public BasicResponse getUpView(@RequestBody WxjsRequestDTO wxjsRequestDTO) {

    try {
      AnalysisIndexRQ analysisIndexRQ = AnalysisIndexRQRSConverter
          .transformToUpViewAnalysisIndexRQ(wxjsRequestDTO);
      AnalysisIndexRS analysisIndexRS = zwfzztSupectAnalysisService
          .getUpViewNew(analysisIndexRQ);
      return toResponseSuccess(analysisIndexRS);
    } catch (Exception e) {
      e.printStackTrace();
      return toResponseMsgFail(e.getMessage());
    }
  }

  /**
   * @Description 导出
   */
  @RequestMapping("/exportExcel")
  public BasicResponse exportExcel(String analysisNo,
      HttpServletResponse response) {

    try {
      exportExcelService.exportExcel(analysisNo, response, "职务犯罪专题分析");
      return toResponseMsgSuccess("执行成功");
    } catch (Exception e) {
      e.printStackTrace();
      return toResponseMsgFail(e.getMessage());
    }
  }
}
