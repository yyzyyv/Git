package com.bmsoft.analysis.sdAnalysisserver.mapper;

import com.bmsoft.analysis.common.annotations.TargetDataSource;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface OaDao {

    @TargetDataSource("datasourceOa")
    List<Map<String,Object>> queryFwCount();
    @TargetDataSource("datasourceOa")
    List<Map<String,Object>> querySwCount();
    @TargetDataSource("datasourceOa")
    List<Map<String,Object>> queryFwQk();
    @TargetDataSource("datasourceOa")
    List<Map<String,Object>> queryFwMj();
    @TargetDataSource("datasourceOa")
    List<Map<String,Object>> queryFwDw();
    @TargetDataSource("datasourceOa")
    List<Map<String,Object>> querySwQk();
    @TargetDataSource("datasourceOa")
    List<Map<String,Object>> querySwMj();
    @TargetDataSource("datasourceOa")
    List<Map<String,Object>> querySwDw();
}
