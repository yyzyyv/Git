package com.bmsoft.analysis.overallbusiness.mapper;

import com.bmsoft.analysis.overallbusiness.model.Demo;
import com.bmsoft.analysis.overallbusiness.vo.DemoVO;
import com.bmsoft.analysis.wjztdic.model.DicDTO;
import com.bmsoft.analysis.wjztoncase.model.TargetResultMap;
import com.bmsoft.analysis.wjztoncase.model.WjztOnCaseHistory;
import com.bmsoft.analysis.wjztoncase.model.WxjsRequestDTO;

import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface OverAllBusinessMapper {

  List<Demo> queryState();

  List<Demo> queryNationwide();

  List<Demo> queryCadre();

  List<Demo> queryFourLawCaseByArea();

  List<Demo> queryFourLawCaseCircle();

  @Select("select * from bsf_bm_ztfx_code  where  id in(1,2)")
  List<DemoVO> queryByPid();
  @Select("select code_parent_code,code_name,code_no from bsf_bm_ztfx_code  where  code_parent_code=#{codeNo}")
  List<DemoVO> getBasicData(String codeNo);

  @Select("select code_name,code_no from bsf_bm_ztfx_code  where  code_parent_code='6'")
  List<DemoVO> getAnalysisTarget();
  
  @Select("select code_name,code_no from bsf_bm_ztfx_code  where  code_parent_code='7'")
  List<DemoVO> getAnalysisTargets();
  
  @Select("select code_parent_code,code_name,code_no from bsf_bm_ztfx_code  where  code_parent_code=#{codeNo}")
  List<DemoVO> getAnalysisTargetAll(@Param("codeNo")String codeNo);

  List<TargetResultMap> getTargetViewActionCountKSS(WxjsRequestDTO wxjsRequestDTO5);

  List<TargetResultMap> getActionCaseCountAnalysis(WxjsRequestDTO wxjsRequestDTO);

  List<WjztOnCaseHistory> getHistoryByAnalysisNo(String analysisNo);

  List<TargetResultMap> getTargetViewActionCountBQS(WxjsRequestDTO wxjsRequestDTO3);


  DicDTO getOneDic(String string, String string2);

  
  @Select("select * from bsf_bm_ztfx_code  where  id in(91,92)")
  List<DemoVO> queryJrfzByPid();
  @Select("select code_parent_code,code_name,code_no from bsf_bm_ztfx_code  where  code_parent_code=#{codeNo}")
  List<DemoVO> getJrfzBasicData(String codeNo);
  @Select("select code_name,code_no from bsf_bm_ztfx_code  where  code_parent_code='13'")
  List<DemoVO> getJrfzAnalysisTarget();
  @Select("select code_name,code_no from bsf_bm_ztfx_code  where  code_parent_code='14'")
  List<DemoVO> getJrfzAnalysisTargets();
  
  
  
  @Select("select * from bsf_bm_ztfx_code  where  id in(160,161)")
  List<DemoVO> queryZwfzByPid();
  @Select("select code_parent_code,code_name,code_no from bsf_bm_ztfx_code  where  code_parent_code=#{codeNo}")
  List<DemoVO> getZwfzBasicData(String codeNo);
  @Select("select code_name,code_no from bsf_bm_ztfx_code  where  code_parent_code='17'")
  List<DemoVO> getZwfzAnalysisTarget();
  @Select("select code_name,code_no from bsf_bm_ztfx_code  where  code_parent_code='18'")
  List<DemoVO> getZwfzAnalysisTargets();
  
  
  @Select("select * from bsf_bm_ztfx_code  where  id in(218,219)")
  List<DemoVO> queryWcrnfzByPid();
  @Select("select code_parent_code,code_name,code_no from bsf_bm_ztfx_code  where  code_parent_code=#{codeNo}")
  List<DemoVO> getWcrnfzBasicData(String codeNo);
  @Select("select code_name,code_no from bsf_bm_ztfx_code  where  code_parent_code='21'")
  List<DemoVO> getWcrnfzAnalysisTarget();
  @Select("select code_name,code_no from bsf_bm_ztfx_code  where  code_parent_code='22'")
  List<DemoVO> getWcrnfzAnalysisTargets();
  
  
}
