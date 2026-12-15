package com.bmsoft.analysis.zlfx.service.impl;

import com.bmsoft.analysis.utils.DataMachUtil;
import com.bmsoft.analysis.zlfx.mapper.ZlfxBqsqkMapper;
import com.bmsoft.analysis.zlfx.model.ZlfxReq;
import com.bmsoft.analysis.zlfx.model.ZlfxResDto;
import com.bmsoft.analysis.zlfx.service.ZlfxBqsqkService;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class ZlfxBqsqkServiceImpl implements ZlfxBqsqkService {

    @Autowired
    private ZlfxBqsqkMapper zlfxBqsqkMapper;
    DataMachUtil dmu = new DataMachUtil();
    
	/**
	 * 不起诉情况（不起诉、复议、复核、申诉、变更为）
	 */
	@Override
	public HashMap<String, Object> getBqsQkAnalysis(ZlfxReq zr) {
		
		initReq(zr);
		
		List<HashMap<String, Object>> li = new ArrayList<HashMap<String,Object>>();
		switch (zr.getMark()) {
			case "bqs": li = zlfxBqsqkMapper.getBqsQk(zr); break;
			case "bqsfy": li = zlfxBqsqkMapper.getBqsFyQk(zr); break;
			case "bqsfh": li = zlfxBqsqkMapper.getBqsFhQk(zr); break;
		}
		HashMap<String, Object> map = new HashMap<>();
		if(!li.isEmpty()) {
			map = li.get(0);
		
			map.put("AJTB", dmu.getTb(map.get("BQAJS"), map.get("TQAJS")));
			map.put("AJL", dmu.getZbl(map.get("BQAJS"), map.get("BQAJSALL")));
			map.put("AJLTB", dmu.getZblTb(map.get("BQAJS"), map.get("BQAJSALL"), map.get("TQAJS"), map.get("TQAJSALL")));
			
			map.put("XYRTB", dmu.getTb(map.get("BQRS"), map.get("TQRS")));
			map.put("XYRL", dmu.getZbl(map.get("BQRS"), map.get("BQRSALL")));
			map.put("XYRLTB", dmu.getZblTb(map.get("BQRS"), map.get("BQRSALL"), map.get("TQRS"), map.get("TQRSALL")));
		}
		return map;
	}
	
	/**
     * 不起诉地区排名（不起诉、复议、复核、申诉、变更为）
     */
    @Override
    public PageInfo<HashMap<String, Object>> getBqsDqPmAnalysis(ZlfxReq zr) {

    	initReq(zr);
        PageHelper.startPage(zr.getPageNum(), zr.getPageSize());
        //ORG_BM 部门，LVL 当前层级， ORG_NAME 地区名称， ORG_CODE 地区编码， BBRS 不起诉人数， BBRSTBZZ 不起诉人数同比增长，
  		//BBRSL 不起诉人数率， BBRSZZB 不起诉人数占总比，BBRSTB 不起诉人数同比,BBRSTBZZ 不起诉人数同比增长
        List<HashMap<String, Object>> li = new ArrayList<HashMap<String,Object>>();
        switch (zr.getMark()) {
			case "bqs": li = zlfxBqsqkMapper.getBqsDqPm(zr); break;
			case "bqsfy": li = zlfxBqsqkMapper.getBqsFyDqPm(zr); break;
			case "bqsfh": li = zlfxBqsqkMapper.getBqsFhDqPm(zr); break;
		}
		PageInfo<HashMap<String, Object>> pageInfo = new PageInfo<>(li);
        
        return pageInfo;
    }
    
    /**
     * 不起诉案件流转
     */
	@Override
	public Map<String, ZlfxResDto> getBqsAjlzAnalysis(ZlfxReq zr) {
		
		initReq(zr);
        List<HashMap<String, Object>> li = zlfxBqsqkMapper.getBqsAjlzt(zr);
        HashMap<String, Object> values = li.get(0);
        
        Map<String, ZlfxResDto> map = new HashMap<String, ZlfxResDto>();
        
        map.put("BQSRS", ZlfxResDto.builder().name("不起诉人数").value(values.get("BQSRS").toString()).build());

        map.put("BQSFYRS", ZlfxResDto.builder().name("不起诉复议人数").flzb(dmu.getScale(values.get("BQSFYRS").toString(),values.get("BQSRS").toString())).value(values.get("BQSFYRS").toString()).build());
        
        map.put("BQSFYGBYJDRS", ZlfxResDto.builder().name("复议改变原决定").flzb(dmu.getScale(values.get("BQSFYGBYJDRS").toString(),values.get("BQSFYRS").toString())).value(values.get("BQSFYGBYJDRS").toString()).build());
        map.put("BQSFYWCYJDRS", ZlfxResDto.builder().name("复议维持原决定").flzb(dmu.getScale(values.get("BQSFYWCYJDRS").toString(),values.get("BQSFYRS").toString())).value(values.get("BQSFYWCYJDRS").toString()).build());
        
        map.put("BQSFHRS", ZlfxResDto.builder().name("不起诉复核人数").flzb(dmu.getScale(values.get("BQSFHRS").toString(),values.get("BQSFYWCYJDRS").toString())).value(values.get("BQSFHRS").toString()).build());
        map.put("BQSFHWCYJDRS", ZlfxResDto.builder().name("复核维持原决定").flzb(dmu.getScale(values.get("BQSFHWCYJDRS").toString(),values.get("BQSFHRS").toString())).value(values.get("BQSFHWCYJDRS").toString()).build());
        map.put("BQSFHGBYJDRS", ZlfxResDto.builder().name("复核改变原决定").flzb(dmu.getScale(values.get("BQSFHGBYJDRS").toString(),values.get("BQSFHRS").toString())).value(values.get("BQSFHGBYJDRS").toString()).build());
		return map;
	}

	/**
     * 不起诉情形（况）分布（不起诉、复议、复核、申诉、变更为）
     */
	@Override
	public Map<String, ZlfxResDto> getBqsQkFbAnalysis(ZlfxReq zr) {
		
		initReq(zr);
		List<HashMap<String, Object>> li = new ArrayList<HashMap<String,Object>>();
		switch (zr.getMark()) {
			case "bqs": li = zlfxBqsqkMapper.getBqsQkFb(zr); break;
			case "bqsfy": li = zlfxBqsqkMapper.getBqsFyQxFb(zr); break;
			case "bqsfh": li = zlfxBqsqkMapper.getBqsFhQxFb(zr); break;
		}
		HashMap<String, Object> values = li.get(0);
        Map<String, ZlfxResDto> map = new HashMap<String, ZlfxResDto>();
        map.put("FDBQSRS", ZlfxResDto.builder().name("法定不起诉人数").value(values.get("FDBQSRS").toString()+"人").zzb(values.get("FDBQSRSL").toString()).build());
        map.put("FZQJQWBQSRS", ZlfxResDto.builder().name("犯罪情节轻微不起诉人数").value(values.get("FZQJQWBQSRS").toString()+"人").zzb(values.get("FZQJQWBQSRSL").toString()).build());
        map.put("ZJBZBQSRS", ZlfxResDto.builder().name("证据不足不起诉人数").value(values.get("ZJBZBQSRS").toString()+"人").zzb(values.get("ZJBZBQSRSL").toString()).build());
		return map;
	}
    
	/**
     * 不起诉趋势（不起诉、复议、复核、申诉、变更为）
     */
	@Override
	public List<HashMap<String, Object>> getBqsQsAnalysis(ZlfxReq zr) {

		initReq(zr);
		//SAS_DATE 受理日期，DBRS 逮捕人数，BBRS 不起诉人数， BBRSL 不起诉人数率
		List<HashMap<String, Object>> li = new ArrayList<HashMap<String,Object>>();
		switch (zr.getMark()) {
			case "bqs": 	 li = zlfxBqsqkMapper.getBqsQs(zr); break;
			case "bqsfy": li = zlfxBqsqkMapper.getBqsFyQs(zr); break;
			case "bqsfh": li = zlfxBqsqkMapper.getBqsFhQs(zr); break;
		}
		return li;
	}
	
	/**
     * 不起诉案由排名（不起诉、复议、复核、申诉、变更为）
     */
	@Override
	public PageInfo<HashMap<String, Object>> getBqsAyPmAnalysis(ZlfxReq zr) {
		
		initReq(zr);
		
		PageHelper.startPage(zr.getPageNum(), zr.getPageSize());
		//MC3 案由， BBRS 不起诉人数，BBZZB 占不起诉总数，BBRSTB 不起诉人数同比
		List<HashMap<String, Object>> li = new ArrayList<HashMap<String,Object>>();
		switch (zr.getMark()) {
			case "bqs": 	 li = zlfxBqsqkMapper.getBqsAyPm(zr); break;
			case "bqsfy": li = zlfxBqsqkMapper.getBqsFyAyPm(zr); break;
			case "bqsfh": li = zlfxBqsqkMapper.getBqsFhAyPm(zr); break;
		}

		PageInfo<HashMap<String, Object>> pageInfo = new PageInfo<>(li);
		return pageInfo;
	}
	
	/**
     * 不起诉案件列表（不起诉、复议、复核、申诉、变更为）
     */
	@Override
	public PageInfo<HashMap<String, Object>> getBqsAjLbAnalysis(ZlfxReq zr) {
		initReq(zr);
		
		PageHelper.startPage(zr.getPageNum(), zr.getPageSize());
		//MC3 案由， BBRS 不起诉人数，BBZZB 占不起诉总数，BBRSTB 不起诉人数同比
		List<HashMap<String, Object>> li = new ArrayList<HashMap<String,Object>>();
		switch (zr.getMark()) {
			case "bqs": 	 li = zlfxBqsqkMapper.getBqsAjLb(zr); break;
			case "bqsfy": li = zlfxBqsqkMapper.getBqsFyAjLb(zr); break;
			case "bqsfh": li = zlfxBqsqkMapper.getBqsFhAjLb(zr); break;
		}

		PageInfo<HashMap<String, Object>> pageInfo = new PageInfo<>(li);
		return pageInfo;
	}
	/**
     * 不起诉嫌疑人列表（不捕、复议、复核、申诉、变更为）
     */
	@Override
	public PageInfo<HashMap<String, Object>> getBqsXyrLbAnalysis(ZlfxReq zr) {
		initReq(zr);
		
		PageHelper.startPage(zr.getPageNum(), zr.getPageSize());
		//MC3 案由， BBRS 不捕人数，BBZZB 占不捕总数，BBRSTB 不捕人数同比
		List<HashMap<String, Object>> li = new ArrayList<HashMap<String,Object>>();
		switch (zr.getMark()) {
			case "bqs": 	 li = zlfxBqsqkMapper.getBqsXyrLb(zr); break;
			case "bqsfy": li = zlfxBqsqkMapper.getBqsFyXyrLb(zr); break;
			case "bqsfh": li = zlfxBqsqkMapper.getBqsFhXyrLb(zr); break;
		}

		PageInfo<HashMap<String, Object>> pageInfo = new PageInfo<>(li);
		return pageInfo;
	}
	
	private void initReq(ZlfxReq zr) {
    	zr.setLvl(dmu.getCodeLvl(zr.getDwbm()));
    	zr.setNextLvl(dmu.getNextLvl(zr.getLvl()));
    	zr.setUpBeginTime(dmu.getTbDate(zr.getBeginTime()));
    	zr.setUpEndTime(dmu.getTbDate(zr.getEndTime()));
	}
}













