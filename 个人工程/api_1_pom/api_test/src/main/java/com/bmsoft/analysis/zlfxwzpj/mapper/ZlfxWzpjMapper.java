package com.bmsoft.analysis.zlfxwzpj.mapper;

import com.bmsoft.analysis.common.annotations.TargetDataSource;
import com.bmsoft.analysis.zlfxwzpj.model.ZlfxWzpjReq;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Mapper;

@Mapper
@TargetDataSource("datasourcegjtjfx")
public interface ZlfxWzpjMapper {


	/**
	 * 无罪判决人数对比
	 * @param zr
	 * @return
	 */
	List<LinkedHashMap<String, Object>> getWzpjrsdb(ZlfxWzpjReq zr);

	/**
	 * 无罪判决流转图
	 * @param zr
	 * @return
	 */
	LinkedHashMap<String, Object> getWzpjlzt(ZlfxWzpjReq zr);

	/**
	 * 一审无罪判决情况-数字
	 * @param zr
	 * @return
	 */
	LinkedHashMap<String, Object> getYswjpjqkSz(ZlfxWzpjReq zr);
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
	List<Map<String, Object>> getYswjpjqs(ZlfxWzpjReq zr);
	/**
	 * 一审无罪判决省份排名-全部
	 * @param zr
	 * @return
	 */
	List<Map<String, Object>> getYswjpjsfpm(ZlfxWzpjReq zr);
	/**
	 * 一审无罪判决案由排名（Top 10）
	 * @param zr
	 * @return
	 */
	List<Map<String, Object>> getYswjpjaypm(ZlfxWzpjReq zr);


  /**
   * 二审无罪判决情况-数字
   * @param zr
   * @return
   */
  LinkedHashMap<String, Object> getEswjpjqkSz(ZlfxWzpjReq zr);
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
  List<Map<String, Object>> getEswjpjqs(ZlfxWzpjReq zr);

  /**
   * 二审无罪判决省份排名-全部
   * @param zr
   * @return
   */
  List<Map<String, Object>> getEswjpjsfpm(ZlfxWzpjReq zr);

  /**
   * 二审无罪判决案由排名（Top 10）
   * @param zr
   * @return
   */
  List<Map<String, Object>> getEswjpjaypm(ZlfxWzpjReq zr);


  /**
   * 再审无罪判决情况-数字
   * @param zr
   * @return
   */
  LinkedHashMap<String, Object> getZswjpjqkSz(ZlfxWzpjReq zr);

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
  List<Map<String, Object>> getZswjpjqs(ZlfxWzpjReq zr);

  /**
   * 再审无罪判决省份排名-全部
   * @param zr
   * @return
   */
  List<Map<String, Object>> getZswjpjsfpm(ZlfxWzpjReq zr);

  /**
   * 再审无罪判决案由排名（Top 10）
   * @param zr
   * @return
   */
  List<Map<String, Object>> getZswjpjaypm(ZlfxWzpjReq zr);

	/**
	 * 一审无罪判决人员表
	 * @param zr
	 * @return
	 */
	List<Map<String, Object>> getYswjpjryList(ZlfxWzpjReq zr);

	/**
	 * 二审无罪判决人员表
	 * @param zr
	 * @return
	 */
	List<Map<String, Object>> getEswjpjryList(ZlfxWzpjReq zr);
	/**
	 * 再审无罪判决人员表
	 * @param zr
	 * @return
	 */
	List<Map<String, Object>> getZswjpjryList(ZlfxWzpjReq zr);
}
