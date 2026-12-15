package com.bmsoft.analysis.zlfx.controller;

import com.bmsoft.analysis.common.controller.BaseController;
import com.bmsoft.analysis.common.model.BasicResponse;
import com.bmsoft.analysis.zlfx.model.ZlfxReq;
import com.bmsoft.analysis.zlfx.model.ZlfxResDto;
import com.bmsoft.analysis.zlfx.service.ZlfxBqsqkService;
import com.github.pagehelper.PageInfo;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/zlfxBqsqk")
public class ZlfxBqsqkController extends BaseController{

	@Autowired
	private ZlfxBqsqkService zlfxBqsqkService;
	
	/**
	 * 不起诉情况（不起诉、复议、复核）
	 */
	@RequestMapping(value = "/getBqsQk", method = RequestMethod.POST)
	public BasicResponse getBqsQk(@RequestBody ZlfxReq zr) {
	
		HashMap<String, Object> result = zlfxBqsqkService.getBqsQkAnalysis(zr);
		return toResponseSuccess(result,zr);
	}
	
	/**
	 * 不起诉地区排名（不起诉、复议、复核）
	 */
	@RequestMapping(value = "/getBqsDqPm", method = RequestMethod.POST)
	public BasicResponse getBqsDqPm(@RequestBody ZlfxReq zr) {
	
		PageInfo<HashMap<String, Object>> result = zlfxBqsqkService.getBqsDqPmAnalysis(zr);
		return toResponseSuccess(result,zr);
	}
	
	/**
	 * 不起诉案件流转图
	 */
	@RequestMapping(value = "/getBqsAjlz", method = RequestMethod.POST)
	public BasicResponse getBqsAjlz(@RequestBody ZlfxReq zr) {
	
		Map<String, ZlfxResDto> result = zlfxBqsqkService.getBqsAjlzAnalysis(zr);
		return toResponseSuccess(result,zr);
	}
	
	/**
	 * 不起诉情形(况)分布（不起诉、复议、复核）
	 */
	@RequestMapping(value = "/getBqsQxFb", method = RequestMethod.POST)
	public BasicResponse getBqsQxFb(@RequestBody ZlfxReq zr) {
	
		Map<String, ZlfxResDto> result = zlfxBqsqkService.getBqsQkFbAnalysis(zr);
		return toResponseSuccess(result,zr);
	}
	
	/**
	 * 不起诉趋势（不起诉、复议、复核）
	 */
	@RequestMapping(value = "/getBqsQs", method = RequestMethod.POST)
	public BasicResponse getBqsQs(@RequestBody ZlfxReq zr) {
	
		List<HashMap<String, Object>> result = zlfxBqsqkService.getBqsQsAnalysis(zr);
		return toResponseSuccess(result,zr);
	}
	
	/**
	 * 不起诉案由排名（不起诉、复议、复核）
	 */
	@RequestMapping(value = "/getBqsAyPm", method = RequestMethod.POST)
	public BasicResponse getBqsAyPm(@RequestBody ZlfxReq zr) {
	
		PageInfo<HashMap<String, Object>> result = zlfxBqsqkService.getBqsAyPmAnalysis(zr);
		return toResponseSuccess(result,zr);
	}
	/**
	 * 不起诉案案件列表（不起诉、复议、复核）
	 */
	@RequestMapping(value = "/getBqsAjlb", method = RequestMethod.POST)
	public BasicResponse getBqsAjlb(@RequestBody ZlfxReq zr) {
	
		PageInfo<HashMap<String, Object>> result = zlfxBqsqkService.getBqsAjLbAnalysis(zr);
		return toResponseSuccess(result,zr);
	}
	/**
	 * 不起诉嫌疑人列表（不捕、复议、复核）
	 */
	@RequestMapping(value = "/getBqsXyrLb", method = RequestMethod.POST)
	public BasicResponse getBqsXyrLb(@RequestBody ZlfxReq zr) {
	
		PageInfo<HashMap<String, Object>> result = zlfxBqsqkService.getBqsXyrLbAnalysis(zr);
		return toResponseSuccess(result,zr);
	}
}







