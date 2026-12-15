package com.bmsoft.analysis.zlfx.mapper;

import com.bmsoft.analysis.common.annotations.TargetDataSource;
import org.apache.ibatis.annotations.Mapper;

import java.util.HashMap;
import java.util.List;

@Mapper
public interface ZlfxBbqkMapper {

	@TargetDataSource("datasourcegjtjfx")
	List<HashMap<String, Object>> test();
	
	@TargetDataSource("datasourcegjtjfx")
	List<HashMap<String, Object>> test2();
}
