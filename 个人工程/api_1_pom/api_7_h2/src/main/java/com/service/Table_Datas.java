package com.service;

import lombok.extern.slf4j.Slf4j;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mapper.dao.CommDao;
import com.util.DataRandom;

@Slf4j
@Service
public class Table_Datas {
	
	@Autowired
	CommDao cm;
	@Autowired
	ExecService es;
	@Autowired
	DataRandom dr;
	@Autowired
	Table_In tk;
	
public void ins(Map<String, String> QG, Map<String, String> AY) {
		
		String QG_DM4= QG.get("DM4");
		String QG_MC4= QG.get("MC4");
		
		String AY_BM= AY.get("DM");
		String AY_MC= AY.get("MC");
		//TODO 数据表
//		CHQSHCLJG 、 CPGBQSQX 、 FYJG 、 SCDB_ZXQK 、 ECTCLY 、 QYJC 、 ESCPJG 、 ZY 、 YSXGX 、 
//		SCDBJDBGJG 、 SJQK 、 FHJG 、 JDLX 、 SCDBJDBGYY 、 SJYZK 、 ESXGX 、 FHCSXGX 、 QYBM 、 
//		ZW 、 CHQSYY 、 SJCLJG 、 TQYQLX 、 ZCHDWFQX 、 ZCJG 、 BBQX 、 SJJG 、 SPHDWFQX 、 ZZMM 、 YCTCLY 、 AY
//		LB_BM 、 LB_MC
		
		//随机数数据生成     _BM  _DM _BMS _DMS -> _DM  ,  _MC _MCS -> _MC 
		Map<String, String> random = new HashMap<>();
		random.put("DWBM", QG_DM4);							//单位
		random.put("DWMC", QG_MC4);							
		random.put("BMBM", QG_DM4.substring(0,4));			//部门
		random.put("BMMC", QG_MC4);							
		random.put("AYBM", AY_BM);							//案由
		random.put("AYMC", AY_MC);			
		random.put("CSD_DM", QG_DM4);						//出生地
		random.put("CSD_MC", dr.csd(QG));
		random.put("ADDRESS", dr.address(random.get("CSD_MC")));
		random.put("GJ_DM", "CHN");							//国籍
		random.put("GJ_MC", "中国");
		es.trees1.forEach( (k,v) -> {
			random.put(k,  v.get(dr.randInt(v.size())));	
		});
		es.trees2.forEach( (k,v) -> {
			Map<String, String> value = v.get(dr.randInt(v.size()));
			random.put(k+"_DM", value.get("DM"));	
			random.put(k+"_MC", value.get("MC"));	
		});
		
		random.put("RQ", dr.rq());							//日期
		random.put("BMSAH", dr.bmsahByBm("鲁", QG_DM4));		//部门受案号
		random.put("TYSAH", "TYSAH"+dr.randomBh(3, 1, 1000));	//统一受案号
		random.put("XM", dr.name());						//姓名
		random.put("LEN_4", dr.randomBh(4, 1, 9999));		//嫌疑人编号，长度4位	   XYRBH
		random.put("ZJHM",  dr.zjhm(QG_DM4,dr.fixLen(random.get("XB_DM"), 3))); //证件号码
		random.put("YN", dr.yn());							//Y、N
		random.put("NL", dr.randStr(130));
		random.put("AJMC", random.get("XM")+"犯"+random.get("AYMC"));	//预警状态
		random.put("YJZT", dr.randStr(3));	//预警状态
		
		repeat(random); //复用字段

		es.tables.forEach( (TABLE_NAME,COLUMNS) -> {
//			List<Map<String, String>> COLUMNS = es.tables.get(TABLE_NAME);
			String RANK = es.inSql.get(TABLE_NAME+"_RANK");
			boolean tf = false;
			if(RANK!=null) {
				for (int i = 0; i < Integer.parseInt(RANK); i++) {
					if(!dr.tf()) {
						tf=false;
						break;
					}else {
						tf=true;
					}
				}
			}
			if(!tf) {
				String st = tk.up_key(TABLE_NAME, random,QG, AY);
				for (Map<String, String> column : COLUMNS) {
					st += tk.get_data(TABLE_NAME, column, random, QG, AY)+",";
				}
				es.datas.add(st.substring(0, st.length()-1)+");");
			}
//			flag= flag==1?2:0;
			if(++es.num> es.inStep) {
				cm.in_ds2(es.datas);	
				log.info("剩余批量插入次数   ******     "+ es.nest-- +"     *******");
				es.datas.clear();
				es.num = 1;
			}
		});
	}
	private Map<String, String> repeat(Map<String, String> random) {

		random.put("CBBM_BM", 		random.get("BMBM"));
		random.put("CBBM_MC", 		random.get("BMMC"));
		random.put("CBDW_BM", 		random.get("DWBM"));
		random.put("CBDW_MC", 		random.get("DWMC"));
		random.put("GZDW", 			random.get("DWMC"));
		random.put("HJSZD_MC", 		random.get("CSD_MC"));
		random.put("SFLAJDDX", 		random.get("YN"));
		random.put("SFWJYTQDBDFZXYR",	random.get("YN"));
		random.put("SFBCCB", 		random.get("YN"));
		random.put("GZDWSZD_MC", 	random.get("CSD_MC"));
		random.put("YSAY_AYDM", 	random.get("AY_DM"));
		random.put("YSAY_AYMC", 	random.get("AY_MC"));
		random.put("YSDW_DWDM", 	random.get("DWBM"));
		random.put("CBR", 			random.get("XM"));
		random.put("XYRBH", 		random.get("LEN_4"));
		random.put("ZASNL", 		random.get("NL"));
		random.put("ZJ_MC", 		random.get("ZY_MC"));
		random.put("ZSDXXDZ", 		random.get("ADDRESS"));
		random.put("YSDW_DWMC", 	random.get("DWMC"));
		random.put("SF_MC", 		random.get("ZW"));
		random.put("ZSD_MC", 		random.get("ADDRESS"));
		random.put("CBRGH", 		random.get("LEN_4"));
		return random;
	}
	public static void main(String[] args) {
		log.info("begin");
	}
}

















