package com.bmsoft.analysis.zlfxwzpj.controller;

import com.bmsoft.analysis.common.controller.BaseController;
import com.bmsoft.analysis.common.model.BasicResponse;
import com.bmsoft.analysis.zlfxwzpj.model.ZlfxWzpjReq;
import com.bmsoft.analysis.zlfxwzpj.service.ZlfxWzpjService;
import com.github.pagehelper.PageInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

/**
 * 质量分析-无罪判决controller
 */

@Slf4j
@RestController
@RequestMapping("/zlfxWzpj")
public class ZlfxWzpjController extends BaseController{
	/**
	 * 质量分析-无罪判决service
	 */
	@Autowired
	private ZlfxWzpjService zlfxWzpjService;


	/**
	 * 无罪判决人数对比（地图）
	 * @param zr
	 * @return
	 */
	@RequestMapping(value = "/getWzpjrsdb", method = RequestMethod.POST)
	public 	BasicResponse getWzpjrsdb(@RequestBody ZlfxWzpjReq zr) {
		List<LinkedHashMap<String, Object>> result = new ArrayList<>();

		try {

			result = zlfxWzpjService.getWzpjrsdb(zr);

		} catch (Exception e) {
			e.printStackTrace();
			log.error("无罪判决人数对比（地图）-异常：", e);
			return toResponseMsgFail("无罪判决人数对比（地图）-异常：" + e.getMessage());
		}

		return toResponseSuccess(result);
	}

	/**
	 * 无罪判决流转图（返回下开始时间、结束时间）
	 * @param zr
	 * @return
	 */
	@RequestMapping(value = "/getWzpjlzt", method = RequestMethod.POST)
	public BasicResponse getWzpjlzt(@RequestBody ZlfxWzpjReq zr) {

		LinkedHashMap<String, Object> result = new LinkedHashMap<>();

		try {

			result = zlfxWzpjService.getWzpjlzt(zr);

		} catch (Exception e) {
			e.printStackTrace();
			log.error("无罪判决流转图-异常：", e);
			return toResponseMsgFail("无罪判决流转图-异常：" + e.getMessage());
		}

		return toResponseSuccess(result);
	}

	/**
	 * 无罪判决情况-数字部分 (一审、二审、再审 )
	 * @param zr
	 * @return
	 */
	@RequestMapping(value = "/getWjpjqkSz", method = RequestMethod.POST)
	public BasicResponse getWjpjqkSz(@RequestBody ZlfxWzpjReq zr) {

		LinkedHashMap<String, Object> result = new LinkedHashMap<>();

		try {

			result = zlfxWzpjService.getWjpjqkSz(zr);

		} catch (Exception e) {
			e.printStackTrace();
			log.error("无罪判决情况-数字部分-异常：", e);
			return toResponseMsgFail("无罪判决情况-数字部分-异常：" + e.getMessage());
		}

		return toResponseSuccess(result);
	}


	/**
	 * 无罪判决省份排名（一审、二审、再审）
	 * @param zr
	 * @return
	 */
	@RequestMapping(value = "/getWjpjsfpm", method = RequestMethod.POST)
	public BasicResponse getWjpjsfpm(@RequestBody ZlfxWzpjReq zr) {

		PageInfo<Map<String, Object>> result ;

		try {

			result =  zlfxWzpjService.getWjpjsfpm(zr);

		} catch (Exception e) {
			e.printStackTrace();
			log.error("无罪判决省份排名-异常：", e);
			return toResponseMsgFail("无罪判决省份排名-异常：" + e.getMessage());
		}

		return toResponseSuccess(result);
	}

	/**
	 * 无罪判决案由排名（一审、二审、再审）
	 * @param zr
	 * @return
	 */
	@RequestMapping(value = "/getWjpjaypm", method = RequestMethod.POST)
	public BasicResponse getWjpjaypm(@RequestBody ZlfxWzpjReq zr) {

		PageInfo<Map<String, Object>> result ;

		try {

			result =  zlfxWzpjService.getWjpjaypm(zr);

		} catch (Exception e) {
			e.printStackTrace();
			log.error("无罪判决案由排名-异常：", e);
			return toResponseMsgFail("无罪判决案由排名-异常：" + e.getMessage());
		}

		return toResponseSuccess(result);
	}

	/**
	 * 一审无罪判决情况-  饼图
	 * @param zr
	 * @return
	 */
	@RequestMapping(value = "/getYswjpjqkBt", method = RequestMethod.POST)
	public BasicResponse getYswjpjqkBt(@RequestBody ZlfxWzpjReq zr) {

		Map<String, Object> result = new HashMap<>();

		try {

			result = zlfxWzpjService.getYswjpjqkBt(zr);

		} catch (Exception e) {
			e.printStackTrace();
			log.error("一审无罪判决情况 饼图-异常：", e);
			return toResponseMsgFail("一审无罪判决情况 饼图-异常：" + e.getMessage());
		}

		return toResponseSuccess(result);
	}
	/**
	 * 一审无罪判决趋势-折线图
	 * @param zr
	 * @return
	 */
	@RequestMapping(value = "/getYswjpjqs", method = RequestMethod.POST)
	public BasicResponse getYswjpjqs(@RequestBody ZlfxWzpjReq zr) {

		Map<String, Object> result = new HashMap<>();

		try {

			result = zlfxWzpjService.getYswjpjqs(zr);

		} catch (Exception e) {
			e.printStackTrace();
			log.error("一审无罪判决趋势-折线图-异常：", e);
			return toResponseMsgFail("一审无罪判决趋势-折线图-异常：" + e.getMessage());
		}

		return toResponseSuccess(result);
	}

	/**
	 * 二审无罪判决情况-  饼图
	 * @param zr
	 * @return
	 */
	@RequestMapping(value = "/getEswjpjqkBt", method = RequestMethod.POST)
	public BasicResponse getEswjpjqkBt(@RequestBody ZlfxWzpjReq zr) {

		Map<String, Object> result = new HashMap<>();

		try {

			result = zlfxWzpjService.getEswjpjqkBt(zr);

		} catch (Exception e) {
			e.printStackTrace();
			log.error("二审无罪判决情况 饼图-异常：", e);
			return toResponseMsgFail("二审无罪判决情况 饼图-异常：" + e.getMessage());
		}

		return toResponseSuccess(result);
	}
	/**
	 * 二审无罪判决趋势-折线图
	 * @param zr
	 * @return
	 */
	@RequestMapping(value = "/getEswjpjqs", method = RequestMethod.POST)
	public BasicResponse getEswjpjqs(@RequestBody ZlfxWzpjReq zr) {

		Map<String, Object> result = new HashMap<>();

		try {

			result = zlfxWzpjService.getEswjpjqs(zr);

		} catch (Exception e) {
			e.printStackTrace();
			log.error("一审无罪判决趋势-折线图-异常：", e);
			return toResponseMsgFail("一审无罪判决趋势-折线图-异常：" + e.getMessage());
		}

		return toResponseSuccess(result);
	}

	/**
	 * 再审无罪判决情况-  饼图
	 * @param zr
	 * @return
	 */
	@RequestMapping(value = "/getZswjpjqkBt", method = RequestMethod.POST)
	public BasicResponse getZswjpjqkBt(@RequestBody ZlfxWzpjReq zr) {

		Map<String, Object> result = new HashMap<>();

		try {

			result = zlfxWzpjService.getZswjpjqkBt(zr);

		} catch (Exception e) {
			e.printStackTrace();
			log.error("再审无罪判决情况 饼图-异常：", e);
			return toResponseMsgFail("再审无罪判决情况 饼图-异常：" + e.getMessage());
		}

		return toResponseSuccess(result);
	}
	/**
	 * 再审无罪判决趋势-折线图
	 * @param zr
	 * @return
	 */
	@RequestMapping(value = "/getZswjpjqs", method = RequestMethod.POST)
	public BasicResponse getZswjpjqs(@RequestBody ZlfxWzpjReq zr) {

		Map<String, Object> result = new HashMap<>();

		try {

			result = zlfxWzpjService.getZswjpjqs(zr);

		} catch (Exception e) {
			e.printStackTrace();
			log.error("再审无罪判决趋势-折线图-异常：", e);
			return toResponseMsgFail("再审无罪判决趋势-折线图-异常：" + e.getMessage());
		}

		return toResponseSuccess(result);
	}

	/**
	 * 无罪判决人员列表（一审、二审、再审）
	 * @param zr
	 * @return
	 */
	@RequestMapping(value = "/getWjpjryList", method = RequestMethod.POST)
	public BasicResponse getWjpjryList(@RequestBody ZlfxWzpjReq zr) {

		PageInfo<Map<String, Object>> result ;

		try {

			result =  zlfxWzpjService.getWjpjryList(zr);

		} catch (Exception e) {
			e.printStackTrace();
			log.error("无罪判决人员列表-异常：", e);
			return toResponseMsgFail("无罪判决人员列表-异常：" + e.getMessage());
		}

		return toResponseSuccess(result);
	}


}









