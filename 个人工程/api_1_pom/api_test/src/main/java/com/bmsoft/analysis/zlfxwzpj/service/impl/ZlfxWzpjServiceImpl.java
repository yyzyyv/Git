package com.bmsoft.analysis.zlfxwzpj.service.impl;

import com.bmsoft.analysis.utils.DataMachUtil;
import com.bmsoft.analysis.zlfxwzpj.mapper.ZlfxWzpjMapper;
import com.bmsoft.analysis.zlfxwzpj.model.ZlfxWzpjReq;
import com.bmsoft.analysis.zlfxwzpj.service.ZlfxWzpjService;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ZlfxWzpjServiceImpl implements ZlfxWzpjService {

    @Autowired
    private ZlfxWzpjMapper zlfxWzpjMapper;

    DataMachUtil dmu = new DataMachUtil();


	/**
	 * 无罪判决人数对比
	 * @param zr
	 * @return
	 */
	@Override
	public List<LinkedHashMap<String, Object>> getWzpjrsdb(ZlfxWzpjReq zr) {
		
		initReq(zr);

		List<LinkedHashMap<String, Object>> li=zlfxWzpjMapper.getWzpjrsdb(zr);

		return li;
	}

	/**
	 * 无罪判决流转图
	 * @param zr
	 * @return
	 */
	@Override
	public LinkedHashMap<String, Object> getWzpjlzt(ZlfxWzpjReq zr) {

		initReq(zr);

		LinkedHashMap<String, Object> li=zlfxWzpjMapper.getWzpjlzt(zr);

		return li;
	}

	/**
	 * 无罪判决情况-数字部分 (一审、二审、再审 )
	 * @param zr
	 * @return
	 */
	@Override
	public LinkedHashMap<String, Object> getWjpjqkSz(ZlfxWzpjReq zr) {
		initReq(zr);

		LinkedHashMap<String, Object> mapRes = new LinkedHashMap<>();

		switch (zr.getFlagWzpjSz().toLowerCase()) {
			case "ys": mapRes = zlfxWzpjMapper.getYswjpjqkSz(zr); break;
			case "es": mapRes = zlfxWzpjMapper.getEswjpjqkSz(zr); break;
			case "zs": mapRes = zlfxWzpjMapper.getZswjpjqkSz(zr); break;
		}

		return mapRes;
	}

	/**
	 * 无罪判决省份-排名  (一审、二审、再审 )
	 * @param zr
	 * @return
	 */
	@Override
	public PageInfo<Map<String, Object>> getWjpjsfpm(ZlfxWzpjReq zr) {

		initReq(zr);

		PageHelper.startPage(zr.getPageNum(), zr.getPageSize());

		List<Map<String, Object>> li = new ArrayList<>();
		switch (zr.getFlagWzpjSfPm().toLowerCase()) {
			case "ys": li = zlfxWzpjMapper.getYswjpjsfpm(zr); break;
			case "es": li = zlfxWzpjMapper.getEswjpjsfpm(zr); break;
			case "zs": li = zlfxWzpjMapper.getZswjpjsfpm(zr); break;
		}

		PageInfo<Map<String, Object>> pageInfo = new PageInfo<>(li);
		return pageInfo;
	}

	/**
	 * 无罪判决案由-排名 (一审、二审、再审 )
	 * @param zr
	 * @return
	 */
	@Override
	public PageInfo<Map<String, Object>> getWjpjaypm(ZlfxWzpjReq zr) {

		initReq(zr);

		PageHelper.startPage(zr.getPageNum(), zr.getPageSize());

		List<Map<String, Object>> li = new ArrayList<>();

		switch (zr.getFlagWzpjAyPm().toLowerCase()) {
			case "ys": li = zlfxWzpjMapper.getYswjpjaypm(zr); break;
			case "es": li = zlfxWzpjMapper.getEswjpjaypm(zr); break;
			case "zs": li = zlfxWzpjMapper.getZswjpjaypm(zr); break;
		}

		PageInfo<Map<String, Object>> pageInfo = new PageInfo<>(li);
		return pageInfo;
	}


	/**
	 * 一审无罪判决情况-饼图
	 * @param zr
	 * @return
	 */
	@Override
	public Map<String, Object> getYswjpjqkBt(ZlfxWzpjReq zr) {

		initReq(zr);

		Map<String, Object> mapRes =new HashMap<>();

		//一审宣告无罪判决情况、一审生效案件无罪判决情况 饼图
		Map<String, Object> mapBt = zlfxWzpjMapper.getYswjpjqkBt(zr);

		//一审宣告无罪饼图-list
		List<Map<String, Object>> listBt_ysxg= new ArrayList<>();

		//一审宣告无罪-法定不追究
		Map<String, Object> mapResBtYsxgwz_fzbzj =new HashMap<>();

		//一审宣告无罪-证据不足
		Map<String, Object> mapResBtYsxgwz_zjbz_ =new HashMap<>();
		//判断一审宣告：法定不追究、证据不足 人数不等于0
		if (! ( "0".equals(mapBt.get("YSXGFDBZJWZRS")) && "0".equals(mapBt.get("YSXGZJBZXPWZRS")) ) ) {

			mapResBtYsxgwz_fzbzj.put("name", "法定不追究人数");
			mapResBtYsxgwz_fzbzj.put("value", mapBt.get("YSXGFDBZJWZRS"));
			mapResBtYsxgwz_fzbzj.put("zb", mapBt.get("YSXGFDBZJWZRSL"));

			mapResBtYsxgwz_zjbz_.put("name", "证据不足宣判无罪人数");
			mapResBtYsxgwz_zjbz_.put("value", mapBt.get("YSXGZJBZXPWZRS"));
			mapResBtYsxgwz_zjbz_.put("zb", mapBt.get("YSXGZJBZXPWZRSL"));
		}

		listBt_ysxg.add(mapResBtYsxgwz_fzbzj);
		listBt_ysxg.add(mapResBtYsxgwz_zjbz_);

		//一审生效案件无罪饼图-list
		List<Map<String, Object>> listBt_yssx = new ArrayList<>();

		//一审生效案件无罪-法定不追究
		Map<String, Object> mapResBtYssxwz_fzbzj = new HashMap<>();

		//一审生效案件无罪-证据不足
		Map<String, Object> mapResBtYssxwz_zjbz_ = new HashMap<>();
		//判断一审生效：法定不追究、证据不足 人数不等于0
		if (! ( "0".equals(mapBt.get("YSSXFDBZJWZPJRS")) && "0".equals(mapBt.get("YSSXZJBZXPWZPJRS")) ) ) {

			mapResBtYssxwz_fzbzj.put("name", "法定不追究人数");
			mapResBtYssxwz_fzbzj.put("value", mapBt.get("YSSXFDBZJWZPJRS"));
			mapResBtYssxwz_fzbzj.put("zb", mapBt.get("YSSXFDBZJWZPJRSL"));

			mapResBtYssxwz_zjbz_.put("name", "证据不足宣判无罪人数");
			mapResBtYssxwz_zjbz_.put("value", mapBt.get("YSSXZJBZXPWZPJRS"));
			mapResBtYssxwz_zjbz_.put("zb", mapBt.get("YSSXZJBZXPWZPJRSL"));
		}

		listBt_yssx.add(mapResBtYssxwz_fzbzj);
		listBt_yssx.add(mapResBtYssxwz_zjbz_);



		mapRes.put("BT_YSXGWZ", listBt_ysxg);
		mapRes.put("BT_YSSXWZ", listBt_yssx);
		return mapRes;
	}

	/**
	 * 一审无罪判决趋势-折线图
	 * @param zr
	 * @return
	 */
	@Override
	public Map<String, Object> getYswjpjqs(ZlfxWzpjReq zr) {

		initReq(zr);

		Map<String, Object> mapRes =new HashMap<>();
		//年月list
		List<Object> listNy = new ArrayList<>();
		//一审宣告无罪判决人数-list
		List<Object> listYsxgwzrs = new ArrayList<>();
		//一审生效无罪判决人数-list
		List<Object> listYssxwzrs = new ArrayList<>();
		//一审判决人数-list
		List<Object> listYspjrs = new ArrayList<>();
		//一审宣告无罪判决人数率-list
		List<Object> listXyr_ysxgpjl = new ArrayList<>();
		//一审生效无罪判决人数率-list
		List<Object> listXyr_yssxpjl = new ArrayList<>();

		List<Map<String, Object>> yswjpjqsList = zlfxWzpjMapper.getYswjpjqs(zr);

		for(Map<String, Object> map :yswjpjqsList ){
			listNy.add(map.get("SAS_DATE"));
			listYsxgwzrs.add(map.get("YSXGWZPJRS"));
			listYssxwzrs.add(map.get("YSSXWZPJRS"));
			listYspjrs.add(map.get("YSPJRS"));
			listXyr_ysxgpjl.add(map.get("YSXGWZPJRSL"));
			listXyr_yssxpjl.add(map.get("YSSXWZPJRSL"));
		}
		mapRes.put("NY", listNy);
		mapRes.put("YSXGWZRS", listYsxgwzrs);
		mapRes.put("YSSXWZRS", listYssxwzrs);
		mapRes.put("YSPJRS", listYspjrs);
		mapRes.put("XYR_YSXGPJL", listXyr_ysxgpjl);
		mapRes.put("XYR_YSSXPJL", listXyr_yssxpjl);
		return mapRes;
	}

	/**
	 * 二审无罪判决情况-饼图
	 * @param zr
	 * @return
	 */
	@Override
	public Map<String, Object> getEswjpjqkBt(ZlfxWzpjReq zr) {

		initReq(zr);

		Map<String, Object> mapRes =new HashMap<>();

		//二审无罪判决分布 饼图
		Map<String, Object> mapBt = zlfxWzpjMapper.getEswjpjqkBt(zr);

		//二审无罪判决分布-list
		List<Map<String, Object>> listBt_es= new ArrayList<>();

		//二审宣告无罪-法定不追究
		Map<String, Object> mapResBtEsxgwz_fzbzj =new HashMap<>();

		//二审宣告无罪-证据不足
		Map<String, Object> mapResBtEsxgwz_zjbz_ =new HashMap<>();

		//判断二审无罪判决分布：法定不追究、证据不足 人数不等于0
		if (! ( "0".equals(mapBt.get("ESFDBZJWZRS")) && "0".equals(mapBt.get("ESZJBZXPWZRS")) ) ) {

			mapResBtEsxgwz_fzbzj.put("name", "法定不追究人数");
			mapResBtEsxgwz_fzbzj.put("value", mapBt.get("ESFDBZJWZRS"));
			mapResBtEsxgwz_fzbzj.put("zb", mapBt.get("ESFDBZJWZRSl"));

			mapResBtEsxgwz_zjbz_.put("name", "证据不足宣判无罪人数");
			mapResBtEsxgwz_zjbz_.put("value", mapBt.get("ESZJBZXPWZRS"));
			mapResBtEsxgwz_zjbz_.put("zb", mapBt.get("ESZJBZXPWZRSl"));
		}

		listBt_es.add(mapResBtEsxgwz_fzbzj);
		listBt_es.add(mapResBtEsxgwz_zjbz_);

		mapRes.put("BT_ESWZPJFB", listBt_es);

		return mapRes;
	}

	/**
	 * 二审无罪判决趋势-折线图
	 * @param zr
	 * @return
	 */
	@Override
	public Map<String, Object> getEswjpjqs(ZlfxWzpjReq zr) {

		initReq(zr);

		Map<String, Object> mapRes =new HashMap<>();
		//年月list
		List<Object> listNy = new ArrayList<>();
		//二审无罪判决人数-list
		List<Object> listEswzrs = new ArrayList<>();
		//二审判决人数-list
		List<Object> listEspjrs = new ArrayList<>();
		//嫌疑人二审无罪判决率-list
		List<Object> listEswzpjl = new ArrayList<>();

		List<Map<String, Object>> yswjpjqsList = zlfxWzpjMapper.getEswjpjqs(zr);

		for(Map<String, Object> map :yswjpjqsList ){
			listNy.add(map.get("SAS_DATE"));
			listEswzrs.add(map.get("ESWZPJRS"));
			listEspjrs.add(map.get("ESPJRS"));
			listEswzpjl.add(map.get("ESWZPJRSL"));
		}

			mapRes.put("NY", listNy);
			mapRes.put("ESWZPJRS", listEswzrs);
			mapRes.put("ESPJRS", listEspjrs);
			mapRes.put("ESWZPJRSL", listEswzpjl);

			return mapRes;
	}

	/**
	 * 再审无罪判决情况-饼图
	 * @param zr
	 * @return
	 */
	@Override
	public Map<String, Object> getZswjpjqkBt(ZlfxWzpjReq zr) {

		initReq(zr);

		Map<String, Object> mapRes =new HashMap<>();

		//再审抗诉案件再审无罪判决分布、法院自行启动再审案件无罪判决分布 饼图
		Map<String, Object> mapBt = zlfxWzpjMapper.getZswjpjqkBt(zr);

		//抗诉案件再审无罪判决分布-list
		List<Map<String, Object>> listBt_zsks= new ArrayList<>();

		//抗诉案件再审无罪判决分布-法定不追究
		Map<String, Object> mapResBtZsks_fzbzj =new HashMap<>();

		//抗诉案件再审无罪判决分布-证据不足
		Map<String, Object> mapResBtZsks_zjbz =new HashMap<>();


		//判断抗诉案件再审无罪判决分布：法定不追究、证据不足 人数不等于0
		if (! ( "0".equals(mapBt.get("KSAJZSFDBZJWZRS")) && "0".equals(mapBt.get("KSAJZSZJBZXPWZRS")) ) ) {

			mapResBtZsks_fzbzj.put("name", "法定不追究人数");
			mapResBtZsks_fzbzj.put("value", mapBt.get("KSAJZSFDBZJWZRS"));
			mapResBtZsks_fzbzj.put("zb", mapBt.get("KSAJZSFDBZJWZRSL"));

			mapResBtZsks_zjbz.put("name", "证据不足宣判无罪人数");
			mapResBtZsks_zjbz.put("value", mapBt.get("KSAJZSZJBZXPWZRS"));
			mapResBtZsks_zjbz.put("zb", mapBt.get("KSAJZSZJBZXPWZRSL"));
		}

		listBt_zsks.add(mapResBtZsks_fzbzj);
		listBt_zsks.add(mapResBtZsks_zjbz);

		//法院自行启动再审案件无罪判决分布饼图-list
		List<Map<String, Object>> listBt_zsfyzxqd = new ArrayList<>();

		//法院自行启动再审案件无罪判决分布-法定不追究
		Map<String, Object> mapResBtZsfyzxqd_fzbzj = new HashMap<>();

		//法院自行启动再审案件无罪判决分布-证据不足
		Map<String, Object> mapResBtZsfyzxqd_zjbz_ = new HashMap<>();

		//判断法院自行启动再审案件无罪判决分布：法定不追究、证据不足 人数不等于0
		if (! ( "0".equals(mapBt.get("FYZXQDZSAJFDBZJWZRS")) && "0".equals(mapBt.get("FYZXQDZSAJZJBZXPWZRS")) ) ) {

			mapResBtZsfyzxqd_fzbzj.put("name", "法定不追究人数");
			mapResBtZsfyzxqd_fzbzj.put("value", mapBt.get("FYZXQDZSAJFDBZJWZRS"));
			mapResBtZsfyzxqd_fzbzj.put("zb", mapBt.get("FYZXQDZSAJFDBZJWZRSL"));

			mapResBtZsfyzxqd_zjbz_.put("name", "证据不足宣判无罪人数");
			mapResBtZsfyzxqd_zjbz_.put("value", mapBt.get("FYZXQDZSAJZJBZXPWZRS"));
			mapResBtZsfyzxqd_zjbz_.put("zb", mapBt.get("FYZXQDZSAJZJBZXPWZRSL"));
		}

		listBt_zsfyzxqd.add(mapResBtZsfyzxqd_fzbzj);
		listBt_zsfyzxqd.add(mapResBtZsfyzxqd_zjbz_);


		mapRes.put("BT_ZSKS", listBt_zsks);
		mapRes.put("BT_ZSFYZXQD", listBt_zsfyzxqd);

		return mapRes;
	}
	/**
	 * 再审无罪判决趋势-折线图
	 * @param zr
	 * @return
	 */
	@Override
	public Map<String, Object> getZswjpjqs(ZlfxWzpjReq zr) {
		initReq(zr);

		Map<String, Object> mapRes =new HashMap<>();
		//年月list
		List<Object> listNy = new ArrayList<>();
		//抗诉案件再审无罪判决人数-list
		List<Object> listZskswzrs = new ArrayList<>();
		//法院自行启动再审无罪判决人数-list
		List<Object> listZsfyzxqdwzrs = new ArrayList<>();
		//再审判决人数-list
		List<Object> listZspjrs = new ArrayList<>();
		//抗诉案件嫌疑人再审无罪判决率-list
		List<Object> listXyr_zskspjl = new ArrayList<>();
		//法院自行启动再审嫌疑人无罪判决率-list
		List<Object> listXyr_zsfyzxqdpjl = new ArrayList<>();

		List<Map<String, Object>> zswjpjqsList = zlfxWzpjMapper.getZswjpjqs(zr);

			for(Map<String, Object> map :zswjpjqsList ){
				listNy.add(map.get("SAS_DATE"));
				listZskswzrs.add(map.get("KSAJZSWZPJRS"));
				listZsfyzxqdwzrs.add(map.get("FYZXQDZSAJWZPJRS"));
				listZspjrs.add(map.get("ZSPJRS"));
				listXyr_zskspjl.add(map.get("KSAJZSWZPJRSL"));
				listXyr_zsfyzxqdpjl.add(map.get("FYZXQDZSAJWZPJRSL"));
			}

			mapRes.put("NY", listNy);
			mapRes.put("ZSKSWZRS", listZskswzrs);
			mapRes.put("ZSFYZXQDWZRS", listZsfyzxqdwzrs);
			mapRes.put("ZSPJRS", listZspjrs);
			mapRes.put("XYR_ZSKSPJL", listXyr_zskspjl);
			mapRes.put("XYR_ZSFYZXQDPJL", listXyr_zsfyzxqdpjl);

		return mapRes;

	}

	@Override
	public PageInfo<Map<String, Object>> getWjpjryList(ZlfxWzpjReq zr) {
		initReq(zr);

		PageHelper.startPage(zr.getPageNum(), zr.getPageSize());

		List<Map<String, Object>> li = new ArrayList<>();

		switch (zr.getKpiType().toLowerCase()) {
			case "一审": li = zlfxWzpjMapper.getYswjpjryList(zr); break;
			case "二审": li = zlfxWzpjMapper.getEswjpjryList(zr); break;
			case "再审": li = zlfxWzpjMapper.getZswjpjryList(zr); break;
		}

		PageInfo<Map<String, Object>> pageInfo = new PageInfo<>(li);

		return pageInfo;

	}

	private ZlfxWzpjReq initReq(ZlfxWzpjReq zr) {
	    	zr.setLvl(dmu.getCodeLvl(zr.getCode()));
	    	zr.setNextLvl(dmu.getNextLvl(zr.getLvl()));
	    	zr.setUpBeginTime(dmu.getTbDate(zr.getBeginTime()));
	    	zr.setUpEndTime(dmu.getTbDate(zr.getEndTime()));
	    	return zr;
		}
}













