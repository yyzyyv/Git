package com.bmsoft.analysis.wjztoncase.mapper;

import com.bmsoft.analysis.wjztoncase.model.AnalysisIndexTemporary;
import com.bmsoft.analysis.wjztoncase.model.BasicIndexRQ.Area;
import com.bmsoft.analysis.wjztoncase.model.BasicIndexRQ.DateInterval;
import com.bmsoft.analysis.wjztoncase.model.CodeVsCount;
import com.bmsoft.analysis.wjztoncase.model.IndexModel;
import java.util.List;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

/**
 * @Classname SuspectAnalysisMapper
 * @Description TODO
 * @Date 2019/8/2 10:31
 * @Created by lxh
 */
@Mapper
public interface SuspectAnalysisMapper {

  @Select({
      "<script>",
      "SELECT a.* FROM bsf_bm_ztfx_code a ",
      "WHERE a.data_index = 'wjzt_suspect' and a.code_no in",
      "<foreach item='item' index='index' collection='basicIndexNameList'",
      "open='(' separator=',' close=')'>",
      "#{item}",
      "</foreach>",
      "</script>"
  })
  List<IndexModel> findIndexByBasicIndexCodeIn(
      @Param("basicIndexNameList") List<String> basicIndexNameList);

  Long countQSRSByAreaAndDateInterval(@Param("area") Area area,
      @Param("dateInterval") DateInterval dateInterval);

  Long countBQSRSByAreaAndDateInterval(@Param("area") Area area,
      @Param("dateInterval") DateInterval dateInterval);

  Long countYSPJSByAreaAndDateInterval(@Param("area") Area area,
      @Param("dateInterval") DateInterval dateInterval);

  Long countESPJSByAreaAndDateInterval(@Param("area") Area area,
      @Param("dateInterval") DateInterval dateInterval);

  Long countBQSFYRSByAreaAndDateInterval(@Param("area") Area area,
      @Param("dateInterval") DateInterval dateInterval);

  Long countCHQSRSByAreaAndDateInterval(@Param("area") Area area,
      @Param("dateInterval") DateInterval dateInterval);

  @Select("select * from bsf_b_analysis_temporary where stage = 1 and analysisKey = #{analysisKey}")
  AnalysisIndexTemporary findFirstTemporaryByAnalysisKey(String analysisKey);

  @Select("select * from bsf_b_analysis_temporary where analysisKey = #{analysisKey} and crumbsKey = #{crumbsKey}")
  AnalysisIndexTemporary findTemporaryByAnalysisKey(@Param("analysisKey") String analysisKey,
      @Param("crumbsKey") String crumbsKey);

  @Select({
      "<script>",
      "select * from bsf_b_analysis_temporary where analysisKey = #{analysisKey} and upView = #{upView} ",
      "<choose>",
      "<when  test = 'crumbsKey !=null and crumbsKey !=\"\"'>",
      "and crumbsKey = #{crumbsKey}",
      "</when >",
      "<otherwise>",
      "and (crumbsKey = '' or crumbsKey is null) ",
      "</otherwise>",
      "</choose>",
      "</script>"
  })
  AnalysisIndexTemporary findTemporaryByAnalysisKeyAndUpView(
      @Param("analysisKey") String analysisKey,
      @Param("crumbsKey") String crumbsKey, @Param("upView") Integer upView);

  @Select("SELECT a.* FROM bsf_bm_ztfx_code a WHERE a.data_index = 'wjzt_suspect' and a.code_no = #{analysisIndex}")
  IndexModel findIndexByAnalysisIndexCode(
      @Param("analysisIndex") String analysisIndex);

  @Select("${sql}")
  List<CodeVsCount> getResultBySql(@Param("sql") String sql);

  @Insert(
      "insert into bsf_b_analysis_temporary (analysisKey, crumbsKey, stage, "
          + "analysisIndexRQ, analysisIndexRS, basicIndexRQ, "
          + "upView, crumbsKeyCn) values "
          + "(#{analysisKey}, #{crumbsKey}, #{stage}, "
          + "#{analysisIndexRQ}, #{analysisIndexRS}, #{basicIndexRQ}, "
          + "#{upView}, #{crumbsKeyCn})")
  void insertAnalysisIndexTemporary(AnalysisIndexTemporary build);

  @Update("update bsf_b_analysis_temporary set basicCondition = #{basicCondition} where stage = 1 and analysisKey = #{analysisKey}")
  void updateAnalysisIndexTemporary(AnalysisIndexTemporary build);

  @Delete("delete from bsf_b_analysis_temporary where analysisKey = #{analysisKey} and id > #{id}")
  void deleteTemporaryByAnalysisKeyAndIdGt(AnalysisIndexTemporary temporary);

  @Select("select * from bsf_b_analysis_temporary where analysisKey = #{analysisKey}")
  List<AnalysisIndexTemporary> findAllTemporaryByAnalysisKey(String analysisKey);

  @Select({
      "<script>",
      "select * from bsf_b_analysis_temporary where analysisKey = #{analysisKey} and (upView = '' or upView is null) ",
      "<choose>",
      "<when  test = 'crumbsKey !=null and crumbsKey !=\"\"'>",
      "and crumbsKey = #{crumbsKey}",
      "</when >",
      "<otherwise>",
      "and (crumbsKey = '' or crumbsKey is null) ",
      "</otherwise>",
      "</choose>",
      "</script>"
  })
  AnalysisIndexTemporary findTemporaryByAnalysisKeyAndUpViewNot(@Param("analysisKey") String analysisKey, @Param("crumbsKey")String crumbsKey);
}
