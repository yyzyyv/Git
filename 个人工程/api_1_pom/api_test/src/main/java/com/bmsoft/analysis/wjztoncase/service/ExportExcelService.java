package com.bmsoft.analysis.wjztoncase.service;

import javax.servlet.http.HttpServletResponse;

/**
 * @Classname ExportExcelService
 * @Description TODO
 * @Date 2019/8/13 15:42
 * @Created by lxh
 */
public interface ExportExcelService {

  void exportExcel(String analysisKey, HttpServletResponse response, String sheetName) throws Exception;
}
