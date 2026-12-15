package com.bmsoft.analysis.zlfx.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.bmsoft.analysis.zlfx.model.ZlfxReq;
import com.bmsoft.analysis.zlfx.model.ZlfxResDto;
import com.github.pagehelper.PageInfo;

public interface ZlfxBqsqkService {

	//不起诉情况（不起诉、复议、复核、申诉）
	HashMap<String, Object> getBqsQkAnalysis(ZlfxReq zr);
	//不起诉地区排名（复议、复核、申诉）
	PageInfo<HashMap<String, Object>> getBqsDqPmAnalysis(ZlfxReq zr);
	//不起诉案件流转
	Map<String, ZlfxResDto> getBqsAjlzAnalysis(ZlfxReq zr);
	//不起诉情形（况）分布（复议、复核、申诉）
	Map<String, ZlfxResDto> getBqsQkFbAnalysis(ZlfxReq zr);
	//不起诉趋势
	List<HashMap<String, Object>> getBqsQsAnalysis(ZlfxReq zr);
	//不起诉案由排名
	PageInfo<HashMap<String, Object>> getBqsAyPmAnalysis(ZlfxReq zr);
	//不起诉案件列表
	PageInfo<HashMap<String, Object>> getBqsAjLbAnalysis(ZlfxReq zr);
	//不起诉嫌疑人列表
	PageInfo<HashMap<String, Object>> getBqsXyrLbAnalysis(ZlfxReq zr);
}
