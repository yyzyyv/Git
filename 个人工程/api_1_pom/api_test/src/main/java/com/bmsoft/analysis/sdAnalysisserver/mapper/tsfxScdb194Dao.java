package com.bmsoft.analysis.sdAnalysisserver.mapper;


import com.bmsoft.analysis.common.annotations.TargetDataSource;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface tsfxScdb194Dao {

    //查询单位名称
    @TargetDataSource("datasourceBmsoftdata")
    Map<String,Object> queryDwmc(@Param("dwbm") String dwbm, @Param("fdwbm") String fdwbm);
    //根据单位编码+父单位编码  查询某一单位编码下的所有地市编码
    @TargetDataSource("datasourceBmsoftdata")
    List<Map<String,Object>> queryDwbm(@Param("dwbm") String dwbm, @Param("fdwbm") String fdwbm);
    //根据单位编码+父单位编码  查询某一单位编码下的所有地市编码
    @TargetDataSource("datasourceBmsoftdata")
    List<Map<String,Object>> queryDwbm2(@Param("dwbm") String dwbm, @Param("fdwbm") String fdwbm);
    //地图地市不足时的地图数据的补充
    @TargetDataSource("datasourceBmsoftdata")
    List<Map<String,Object>> queryDwbm3(@Param("dwbm") String dwbm, @Param("fdwbm") String fdwbm);
    //地图地市不足时的地图数据的补充(针对与区院)
    @TargetDataSource("datasourceBmsoftdata")
    List<Map<String,Object>> queryDwbm4(@Param("dwbm") String dwbm, @Param("fdwbm") String fdwbm);
    //根据身份证信息查询身份证
    @TargetDataSource("datasourceBmsoftdata")
    List<Map<String,Object>> queryRyxx(@Param("cardId") String cardId);
    //根据单位编码查询父单位编码
    @TargetDataSource("datasourceBmsoftdata")
    List<Map<String,Object>> queryfdwbm(@Param("dwbm") String dwbm);
}

















































































