package com.bmsoft.analysis.zlfxwzpj.service;

import com.bmsoft.analysis.zlfxwzpj.model.ZlfxWzpjReq;
import com.github.pagehelper.PageInfo;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public interface ZlfxWzpjService {

	/**
	 * 无罪判决人数对比
	 * @param zr
	 * @return
	 */
	List<LinkedHashMap<String,Object>> getWzpjrsdb(ZlfxWzpjReq zr);

	/**
	 * 无罪判决流转图
	 * @param zr
	 * @return
	 */
	LinkedHashMap<String, Object> getWzpjlzt(ZlfxWzpjReq zr);

  /**
   * 无罪判决情况-数字部分 (一审、二审、再审 )
   * @param zr
   * @return
   */
  LinkedHashMap<String, Object> getWjpjqkSz(ZlfxWzpjReq zr);

  /**
   * 无罪判决省份-排名  (一审、二审、再审 )
   * @param zr
   * @return
   */
  PageInfo<Map<String, Object>> getWjpjsfpm(ZlfxWzpjReq zr);

  /**
   * 无罪判决案由-排名 (一审、二审、再审 )
   * @param zr
   * @return
   */
  PageInfo<Map<String, Object>> getWjpjaypm(ZlfxWzpjReq zr);

  /**
	 * 一审无罪判决情况-饼图
	 * @param zr
	 * @return
	 */
	Map<String, Object> getYswjpjqkBt(ZlfxWzpjReq zr);

	/**
	 * 一审无罪判决趋势-折线图
	 * @param zr
	 * @return
	 */
	Map<String, Object> getYswjpjqs(ZlfxWzpjReq zr);

  /**
   * 二审无罪判决情况-饼图
   * @param zr
   * @return
   */
  Map<String, Object> getEswjpjqkBt(ZlfxWzpjReq zr);

  /**
   * 二审无罪判决趋势-折线图
   * @param zr
   * @return
   */
  Map<String, Object> getEswjpjqs(ZlfxWzpjReq zr);


  /**
   * 再审无罪判决情况-饼图
   * @param zr
   * @return
   */
  Map<String, Object> getZswjpjqkBt(ZlfxWzpjReq zr);

  /**
   * 再审无罪判决趋势-折线图
   * @param zr
   * @return
   */
  Map<String, Object> getZswjpjqs(ZlfxWzpjReq zr);


	/**
	 * 无罪判决情况人员列表（一审、二审、再审）
	 * @param zr
	 * @return
	 */
	PageInfo<Map<String, Object>> getWjpjryList(ZlfxWzpjReq zr);
}
