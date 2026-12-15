package com.bmsoft.analysis.sdAnalysisserver.mapper;

import com.bmsoft.analysis.common.annotations.TargetDataSource;
import com.bmsoft.analysis.sdAnalysisserver.model.pieModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;


import java.util.List;
import java.util.Map;

@Mapper
public interface TyyhDao {
    //地图查询方法
    @TargetDataSource("datasourceTyyw")
    List<Map<String,Object>> queryDituData(@Param("sql") String sql);

    //饼图合起来执行sql
    @TargetDataSource("datasourceTyyw")
    List<pieModel> queryPieData(@Param("sql") String sql);
    @TargetDataSource("datasourceTyyw")
    List<Map>getTyyhList(@Param("sql") String sql);
    @TargetDataSource("datasourceTyyw")
    List<Map> getQsData(@Param("dwbm") String dwbm, @Param("fdwbm") String fdwbm, @Param("qss") String qss, @Param("bqss") String bqss);
    @TargetDataSource("datasourceTyyw")
    List<Map> getPbData(@Param("dwbm") String dwbm, @Param("fdwbm") String fdwbm, @Param("pbbm") String pbbm, @Param("bpbbm") String bpbbm);

    //查询地图sql+柱状图+折线图+各个数据展示
    @TargetDataSource("datasourceTyyw")
    Map<String,Object> querySql(@Param("bmId") String bmId, @Param("dwbm") String dwbm, @Param("fdwbm") String fdwbm, @Param("dituType") String dituType, @Param("startDate") String startDate, @Param("endDate") String endDate);
    //查询饼图+layui表格
    @TargetDataSource("datasourceTyyw")
    Map<String,Object> querySqlBybm(@Param("bm") String bm, @Param("dwbm") String dwbm, @Param("fdwbm") String fdwbm, @Param("type") String type, @Param("lx") String lx, @Param("startDate") String startDate, @Param("endDate") String endDate);

    //针对逮捕起诉模块的饼形图的数据查询
    @TargetDataSource("datasourceTyyw")
    Map<String,Object> newquerySqlBybm(@Param("bm") String bm, @Param("dwbm") String dwbm, @Param("fdwbm") String fdwbm, @Param("type") String type, @Param("lx") String lx, @Param("startDate") String startDate, @Param("endDate") String endDate);

    //查询配置表
    @TargetDataSource("datasourceTyyw")
    List<Map<String, Object>> queryPzb(@Param("bmdm") String bmdm, @Param("mkbm") String mkbm);

    //查询配置表(针对全省统计用 //mkbm ：99)
    @TargetDataSource("datasourceTyyw")
    List<Map<String, Object>> queryPzbQs(@Param("mkbm") String mkbm);

    //查询门户的TJBM的映射编码
    @TargetDataSource("datasourceTyyw")
    List<Map<String, Object>> queryTjbmMapper();
    @TargetDataSource("datasourceTyyw")
    List<Map<String,Object>> queryCaseTable(@Param("sql") String sql);
    @TargetDataSource("datasourceTyyw")
    List<Map<String,Object>> queryXyrCaseTable();
    @TargetDataSource("datasourceTyyw")
    Map<String,Object> queryDetailSql(Map<String, String> map);
    @TargetDataSource("datasourceTyyw")
    Integer queryTableCount(@Param("sql") String sql);
    @TargetDataSource("datasourceTyyw")
    String querySfzh(@Param("dwbm") String dwbm, @Param("gh") String gh);

    //根据身份证号查询单位和工号
    @TargetDataSource("datasourceTyyw")
    List<Map<String,Object>> queryDwbmAndGh(@Param("sfzh") String sfzh);



}
