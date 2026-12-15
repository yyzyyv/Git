package com.bmsoft.analysis.zlfxchqs.mapper;

import com.bmsoft.analysis.common.annotations.TargetDataSource;
import com.bmsoft.analysis.common.model.ZlfxRequstDto;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;
import java.util.Map;

@Mapper
public interface ChqsMapper {
  @TargetDataSource("datasourcegjtjfx")
  Map<String, Object> queryChqsajqk(ZlfxRequstDto zr);
  @TargetDataSource("datasourcegjtjfx")
  List<Map<String, Object>> queryChqsqxfb(ZlfxRequstDto zr);
  @TargetDataSource("datasourcegjtjfx")
  List<Map<String, Object>> queryChqsdb(ZlfxRequstDto zr);
  @TargetDataSource("datasourcegjtjfx")
  List<Map<String, Object>> queryChqsqs(ZlfxRequstDto zr);
  @TargetDataSource("datasourcegjtjfx")
  Map<String, Object> queryChqshxcl(ZlfxRequstDto zr);
  @TargetDataSource("datasourcegjtjfx")
  Map<String, Object> queryChqshxcl2(ZlfxRequstDto zr);
  @TargetDataSource("datasourcegjtjfx")
  List<Map<String,Object>> queryChqssfpm(ZlfxRequstDto zr);
  @TargetDataSource("datasourcegjtjfx")
  List<Map<String,Object>> queryChqsaypm(ZlfxRequstDto zr);
  @TargetDataSource("datasourcegjtjfx")
  List<Map<String,Object>> queryChqsHclsfpm(ZlfxRequstDto zr);
  @TargetDataSource("datasourcegjtjfx")
  List<Map<String,Object>> queryChqsHclaypm(ZlfxRequstDto zr);
  @TargetDataSource("datasourcegjtjfx")
  List<Map<String, Object>> queryChqshclqs(ZlfxRequstDto zr);
  @TargetDataSource("datasourcegjtjfx")
  List<Map<String, Object>> queryChqsajlist(ZlfxRequstDto zr);
  @TargetDataSource("datasourcegjtjfx")
  List<Map<String, Object>> queryChqsajhcllist(ZlfxRequstDto zr);
  @TargetDataSource("datasourcegjtjfx")
  List<Map<String, Object>> queryChqsrylist(ZlfxRequstDto zr);
  @TargetDataSource("datasourcegjtjfx")
  List<Map<String, Object>> queryChqshclrylist(ZlfxRequstDto zr);
  @TargetDataSource("datasourcegjtjfx")
  //List<Map<String, Object>> queryChqsqsrylist(ZlfxRequstDto zr);
  List<Map<String, Object>> queryChqsqsrylist(ZlfxRequstDto zr);
}
