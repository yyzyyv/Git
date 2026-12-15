package com.bmsoft.analysis.wjztoncase.service;

import com.bmsoft.analysis.wjztoncase.model.AnalysisIndexRQ;
import com.bmsoft.analysis.wjztoncase.model.AnalysisIndexRS;
import com.bmsoft.analysis.wjztoncase.model.AnalysisIndexTemporary;
import com.bmsoft.analysis.wjztoncase.model.BasicIndexRQ;
import com.bmsoft.analysis.wjztoncase.model.BasicIndexRS;
import com.bmsoft.analysis.wjztoncase.model.WjztoncaseRequestDTO;
import java.util.List;

/**
 * @Classname SuspectAnalysisService
 * @Description TODO
 * @Date 2019/8/2 9:32
 * @Created by lxh
 */
public interface SuspectAnalysisService {

  AnalysisIndexRS getSuspectAnalysisInit(WjztoncaseRequestDTO wjztoncaseRequestDTO)
      throws Exception;

  BasicIndexRS getSuspectAnalysisInit(BasicIndexRQ basicIndexRQ) throws Exception;

  AnalysisIndexRS getSuspectAnalysisByIndex(AnalysisIndexRQ analysisIndexRQ) throws Exception;

  AnalysisIndexRS getDownView(AnalysisIndexRQ analysisIndexRQ) throws Exception;

  AnalysisIndexRS getUpView(AnalysisIndexRQ analysisIndexRQ) throws Exception;

  List<AnalysisIndexTemporary> findAllTemporaryByAnalysisKey(String analysisKey) throws Exception;

  AnalysisIndexRS getUpViewNew(AnalysisIndexRQ analysisIndexRQ) throws Exception;
}
