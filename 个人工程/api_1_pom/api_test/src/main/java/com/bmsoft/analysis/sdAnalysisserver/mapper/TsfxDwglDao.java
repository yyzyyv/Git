package com.bmsoft.analysis.sdAnalysisserver.mapper;

import com.bmsoft.analysis.common.annotations.TargetDataSource;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface TsfxDwglDao {
    List<Map<String,Object>> djdjCount(@Param("dwbm") String dwbm, @Param("type") String type);

    @TargetDataSource("datasourceDwgl")
    Map<String,Object> dwCount(@Param("dwbm") String dwbm, @Param("type") String type);
    @TargetDataSource("datasourceDwgl")
    Map<String,Object> dwyeCount(@Param("dwbm") String dwbm, @Param("type") String type);

    @TargetDataSource("datasourceDwgl")
    List<Map<String,Object>> queryP1(@Param("dwbm") String dwbm, @Param("type") String type);
    @TargetDataSource("datasourceDwgl")
    List<Map<String,Object>> queryP2(@Param("dwbm") String dwbm, @Param("type") String type);
    @TargetDataSource("datasourceDwgl")
    List<Map<String,Object>> queryP3(@Param("dwbm") String dwbm, @Param("type") String type);
    @TargetDataSource("datasourceDwgl")
    List<Map<String,Object>> queryP4(@Param("dwbm") String dwbm, @Param("type") String type);
    @TargetDataSource("datasourceDwgl")
    List<Map<String,Object>> queryP5(@Param("dwbm") String dwbm, @Param("type") String type);
    @TargetDataSource("datasourceDwgl")
    List<Map<String,Object>> queryP6(@Param("dwbm") String dwbm, @Param("type") String type);
    @TargetDataSource("datasourceDwgl")
    List<Map<String,Object>> queryP7(@Param("dwbm") String dwbm, @Param("type") String type);
    @TargetDataSource("datasourceDwgl")
    List<Map<String,Object>> queryP8(@Param("dwbm") String dwbm, @Param("type") String type);
    @TargetDataSource("datasourceDwgl")
    List<Map<String,Object>> queryP9(@Param("dwbm") String dwbm, @Param("type") String type);
    @TargetDataSource("datasourceDwgl")
    List<Map<String,Object>> queryP10(@Param("dwbm") String dwbm, @Param("type") String type);
    @TargetDataSource("datasourceDwgl")
    List<Map<String,Object>> queryP11(@Param("dwbm") String dwbm, @Param("type") String type);
    @TargetDataSource("datasourceDwgl")
    List<Map<String,Object>> queryP12(@Param("dwbm") String dwbm, @Param("type") String type);
    @TargetDataSource("datasourceDwgl")
    List<Map<String,Object>> queryP13(@Param("dwbm") String dwbm, @Param("type") String type);
    @TargetDataSource("datasourceDwgl")
    List<Map<String,Object>> getZjjgTree(@Param("dwbm") String dwbm, @Param("type") String type);
    @TargetDataSource("datasourceDwgl")
    Map<String,Object> dyCount(@Param("dwbm") String dwbm, @Param("type") String type);
    @TargetDataSource("datasourceDwgl")
    Map<String,Object> dyCount1(@Param("dwbm") String dwbm, @Param("type") String type);
    @TargetDataSource("datasourceDwgl")
    Map<String,Object> dyCount2(@Param("dwbm") String dwbm, @Param("type") String type);
    @TargetDataSource("datasourceDwgl")
    Map<String,Object> dyCount3(@Param("dwbm") String dwbm, @Param("type") String type);

    @TargetDataSource("datasourceDwgl")
    List<Map<String,Object>> queryZzmm();
    @TargetDataSource("datasourceDwgl")
    List<Map<String,Object>> querySzbz();
    @TargetDataSource("datasourceDwgl")
    List<Map<String,Object>> queryFl();
    @TargetDataSource("datasourceDwgl")
    List<Map<String,Object>> queryZgxl();
    @TargetDataSource("datasourceDwgl")
    List<Map<String,Object>> queryJclb();

    //查询语句
    @TargetDataSource("datasourceDwgl")
    List<Map<String, Object>> QueryJcg(@Param("xm") String xm, @Param("dwbm") String dwbm, @Param("zzmmbm") String zzmmbm, @Param("sfye") String sfye, @Param("nlbm") String nlbm, @Param("zgxlbm") String zgxlbm, @Param("flbm") String flbm, @Param("swbm") String swbm, @Param("zbqkbm") String zbqkbm);

    // 查询全省奖惩的列表
    @TargetDataSource("datasourceDwgl")
    List<Map<String,Object>> queryJc(@Param("jcbm") String jcbm, @Param("bmbm") String bmbm, @Param("dwbm") String dwbm, @Param("xm") String xm, @Param("start") String start, @Param("end") String end);
    @TargetDataSource("datasourceDwgl")
    List<Map<String,Object>> dwglLogin(@Param("cardId") String cardId);
}
