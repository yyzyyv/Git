package com.mapper.dao;

import com.annotations.DS;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface CommDao {

	@DS("h2")
	int count_ds2(String sql);
	
	@DS("h2")
	void exec_h2(String sql);
	
	@DS("ds1")
	void exec_ds1(String sql);
	@DS("ds2")
	void exec_ds2(String sql);

	@DS("ds1")
	List<Map<String, Object>> liMap1_ds1(String sql);	
	@DS("ds2")
	List<Map<String, Object>> liMap1_ds2(String sql);	
	
	@DS("ds1")
	List<Map<String, String>> liMap2_ds1(String sql);	
	@DS("ds2")
	List<Map<String, String>> liMap2_ds2(String sql);	
	
	@DS("ds1")
	List<String> li_ds1(String sql);
	@DS("ds2")
	List<String> li_ds2(String sql);	
	
	@DS("ds1")
	List<String> inBatch_ds1(String sql);
	@DS("ds2")
	List<String> inBatch_ds2(String sql);	
	
	@DS("ds2")
	void in_ds2(List<String> list);	
	
	@DS("ds1")
	boolean exist_ds1(String sql);
	@DS("ds2")
	boolean exist_ds2(String sql);	

}
