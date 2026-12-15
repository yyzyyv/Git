package com.bmsoft.analysis.sdAnalysisserver.mapper;

import com.bmsoft.analysis.common.annotations.TargetDataSource;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface XyrDao {
    @TargetDataSource("datasourceTyyw")
    public List<Map<String,Object>> xryJbxx(@Param("bmsah") String bmsah, @Param("xyrbh") String xyrbh);
    @TargetDataSource("datasourceTyyw")
    public List<Map<String,Object>> xyrQzcs(@Param("bmsah") String bmsah, @Param("xyrbh") String xyrbh);
    @TargetDataSource("datasourceTyyw")
    public List<Map<String,Object>> xyrTaQt(@Param("bmsah") String bmsah);
    @TargetDataSource("datasourceTyyw")
    public List<Map<String,Object>> xyrGlaj(@Param("sfzh") String sfzh, @Param("bmsah") String bmsah);
    @TargetDataSource("datasourceTyyw")
    List<Map<String, Object>> xyrGlajList(@Param("sfzh") String sfzh, @Param("bmsah") String bmsah);
}
