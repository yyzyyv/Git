package com.bmsoft.analysis.wjztoncase.converter;

import com.bmsoft.analysis.wjztoncase.model.AnalysisIndexRQ;
import com.bmsoft.analysis.wjztoncase.model.WxjsRequestDTO;
import com.bmsoft.analysis.wjztoncase.model.WxjsRequestDTO.CodeVsName;
import com.google.common.base.Joiner;
import com.google.common.base.Splitter;
import com.google.common.collect.Lists;
import java.util.List;

/**
 * @Classname AnalysisIndexRQRSConverter
 * @Description 转化类，案件分析和嫌疑人分析由两个人开发，因此接口定义的参数和返回值各不相同，这里做统一化转化
 * @Date 2019/8/12 14:11
 * @Created by lxh
 */
public class AnalysisIndexRQRSConverter {

  public static AnalysisIndexRQ transformToAnalysisIndexRQ(WxjsRequestDTO wxjsRequestDTO) {

    List<String> crumbsKeyArr = Lists
        .transform(wxjsRequestDTO.getCrumbsKeyArr(), CodeVsName::getCodeNo);
    List<String> crumbsKeyArrCn = Lists
        .transform(wxjsRequestDTO.getCrumbsKeyArr(), CodeVsName::getCodeName);
    return AnalysisIndexRQ.builder()
        .analysisKey(wxjsRequestDTO.getAnalysisNo())
        .crumbsKey(Joiner.on(",").join(crumbsKeyArr))
        .crumbsKeyArr(crumbsKeyArr)
        .crumbsKeyCn(Joiner.on(",").join(crumbsKeyArrCn))
        .build();
  }

  public static AnalysisIndexRQ transformToDownViewAnalysisIndexRQ(WxjsRequestDTO wxjsRequestDTO) {

    List<String> crumbsKeyArr = Lists
        .transform(wxjsRequestDTO.getCrumbsKeyArr(), CodeVsName::getCodeNo);
    List<String> crumbsKeyArrCn = Lists
        .transform(wxjsRequestDTO.getCrumbsKeyArr(), CodeVsName::getCodeName);

    String crumbsKey = Joiner.on(",").join(crumbsKeyArr);
    List<String> stringList = Splitter.on(",").splitToList(crumbsKey);
    String basicIndexCode = "";
    if (stringList.size() > 1) {
      basicIndexCode = stringList.get(stringList.size() - 2);
    }
    return AnalysisIndexRQ.builder()
        .analysisKey(wxjsRequestDTO.getAnalysisNo())
        .crumbsKey(crumbsKey)
        .crumbsKeyArr(crumbsKeyArr)
        .crumbsKeyCn(Joiner.on(",").join(crumbsKeyArrCn))
        .basicIndexCode(basicIndexCode)
        .basicIndexName(wxjsRequestDTO.getDetailCode())
        .build();
  }

  public static AnalysisIndexRQ transformToUpViewAnalysisIndexRQ(WxjsRequestDTO wxjsRequestDTO) {

    List<String> crumbsKeyArr = Lists
        .transform(wxjsRequestDTO.getCrumbsKeyArr(), CodeVsName::getCodeNo);
    List<String> crumbsKeyArrCn = Lists
        .transform(wxjsRequestDTO.getCrumbsKeyArr(), CodeVsName::getCodeName);

    return AnalysisIndexRQ.builder()
        .analysisKey(wxjsRequestDTO.getAnalysisNo())
        .crumbsKey(Joiner.on(",").join(crumbsKeyArr))
        .crumbsKeyArr(crumbsKeyArr)
        .crumbsKeyCn(Joiner.on(",").join(crumbsKeyArrCn))
        .build();
  }
}
