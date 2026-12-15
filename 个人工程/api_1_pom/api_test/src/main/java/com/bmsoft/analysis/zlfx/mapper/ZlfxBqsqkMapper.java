package com.bmsoft.analysis.zlfx.mapper;

import com.bmsoft.analysis.common.annotations.TargetDataSource;
import com.bmsoft.analysis.zlfx.model.ZlfxReq;
import org.apache.ibatis.annotations.Mapper;

import java.util.HashMap;
import java.util.List;

@Mapper
@TargetDataSource("datasourcegjtjfx")
public interface ZlfxBqsqkMapper {

	//不起诉情况
	List<HashMap<String, Object>> getBqsQk(ZlfxReq zr);
	//不起诉地区排名
	List<HashMap<String, Object>> getBqsDqPm(ZlfxReq zr);
	//不起诉案件流转图
	List<HashMap<String, Object>> getBqsAjlzt(ZlfxReq zr);
	//不起诉情形（况）分布
	List<HashMap<String, Object>> getBqsQkFb(ZlfxReq zr);
	//不起诉趋势
	List<HashMap<String, Object>> getBqsQs(ZlfxReq zr);
	//不起诉案由排名
	List<HashMap<String, Object>> getBqsAyPm(ZlfxReq zr);
	//不起诉对比
	List<HashMap<String, Object>> getBqsDb(ZlfxReq zr);

	//不起诉复核情况
	List<HashMap<String, Object>> getBqsFhQk(ZlfxReq zr);
	//不起诉复核地区排名
	List<HashMap<String, Object>> getBqsFhDqPm(ZlfxReq zr);
	//不起诉复核案由排名
	List<HashMap<String, Object>> getBqsFhAyPm(ZlfxReq zr);
	//不起诉复核情形分布
	List<HashMap<String, Object>> getBqsFhQxFb(ZlfxReq zr);
	//不起诉复核趋势
	List<HashMap<String, Object>> getBqsFhQs(ZlfxReq zr);
	
	//不起诉复议情况
	List<HashMap<String, Object>> getBqsFyQk(ZlfxReq zr);
	//不起诉复议地区排名
	List<HashMap<String, Object>> getBqsFyDqPm(ZlfxReq zr);
	//不起诉复议案由排名
	List<HashMap<String, Object>> getBqsFyAyPm(ZlfxReq zr);
	//不起诉复议结果分布
	List<HashMap<String, Object>> getBqsFyJgFb(ZlfxReq zr);
	//不起诉复议情形分布 
	List<HashMap<String, Object>> getBqsFyQxFb(ZlfxReq zr);
	//不起诉复议趋势
	List<HashMap<String, Object>> getBqsFyQs(ZlfxReq zr);
	
	//不起诉嫌疑人列表
	List<HashMap<String, Object>> getBqsXyrLb(ZlfxReq zr);
	//不起诉复议嫌疑人列表
	List<HashMap<String, Object>> getBqsFyXyrLb(ZlfxReq zr);
	//不起诉复核嫌疑人列表
	List<HashMap<String, Object>> getBqsFhXyrLb(ZlfxReq zr);

	//不起诉案件列表
	List<HashMap<String, Object>> getBqsAjLb(ZlfxReq zr);
	//不起诉复议案件列表
	List<HashMap<String, Object>> getBqsFyAjLb(ZlfxReq zr);
	//不起诉复核案件列表
	List<HashMap<String, Object>> getBqsFhAjLb(ZlfxReq zr);
}
