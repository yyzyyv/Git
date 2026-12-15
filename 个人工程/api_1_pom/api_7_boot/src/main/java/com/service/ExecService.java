package com.service;

import lombok.extern.slf4j.Slf4j;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mapper.dao.CommDao;
import com.req_res.Exec_Req;
import com.util.DataRandom;

@Slf4j
@Service
public class ExecService {

	@Autowired
	CommDao cm;
	@Autowired
	DataRandom dr;
	@Autowired
	Table_Colums tc1;
	@Autowired
	Table_Datas td;
	@Autowired
	Table_In tk;
	
	Map<String, String> inSql = new HashMap<>();
	Map<String, List<String>> trees1 = new HashMap<>();
	Map<String, List<Map<String, String>>> trees2 = new HashMap<>();
	
	int flag,inStep,num=1;
	volatile int nest;
	public void in_batch(Exec_Req er) {

		init(er);
		/**               预备数据                                       */
		List<Map<String, String>> A_DMB_1 = cm.liMap2_ds1("SELECT LB,MARK,LVL,VALUE FROM A_DMB_1");
		// LB - data ,逐级 - 关联代码表
		A_DMB_1.forEach( item->{
			
			String LB =  item.get("LB");

			if(!trees1.containsKey(LB)) {
				List<String> lb1 = new ArrayList<>();
				lb1.add(item.get("VALUE"));
				trees1.put(LB, lb1);
			}else {
				List<String> lb2 = trees1.get(LB);
				lb2.add(item.get("VALUE"));
				trees1.put(LB, lb2);
			}
		});
		List<Map<String, String>> A_DMB_2 = cm.liMap2_ds1("SELECT LB,MARK,DM,MC,LVL FROM A_DMB_2");
		// LB - data ,逐级 - 关联代码表
		A_DMB_2.forEach( item->{
			
			String LB =  item.get("LB");
			Map<String, String> data = new HashMap<>();
			data.put("LB", LB);
			data.put("DM", item.get("DM"));
			data.put("MC", item.get("MC"));

			if(!trees2.containsKey(LB)) {
				List<Map<String, String>> lb1 = new ArrayList<>();
				lb1.add(data);
				trees2.put(LB, lb1);
			}else {
				List<Map<String, String>> lb2 = trees2.get(LB);
				lb2.add(data);
				trees2.put(LB, lb2);
			}
		});
		// 案件类别
		List<Map<String, String>> DIM_AJLB = cm.liMap2_ds1("SELECT YWBM,YWMC,AJLBBM DM,AJLBMC MC FROM DIM_AJLB");
		trees2.put("AJLB", DIM_AJLB);
		
		//获取更新表 + 字段
		Map<String, List<Map<String, String>>> tables = get_tables(er);
		/**               数据生成        -----       全国代码+案由，唯一                                */

		List<Map<String, String>> DIM_ORGNAZITION_QG = cm.liMap2_ds1("SELECT ORG_LEV2_CODE DM2,ORG_LEV3_CODE DM3,ORG_LEV4_CODE DM4,ORG_LEV2_NAME MC2,ORG_LEV3_NAME MC3,ORG_LEV4_NAME MC4,ORG_LEV2_BM BM2,ORG_LEV3_BM BM3,ORG_LEV4_BM BM4 FROM DIM_ORGNAZITION_QG WHERE ORG_LEV2_CODE='370000'");
		List<Map<String, String>> DIM_AY = cm.liMap2_ds1("SELECT DISTINCT DM3 DM,MC3 MC FROM DIM_AY");
		
		//第一层
		int count = er.getCount();
		nest = DIM_ORGNAZITION_QG.size()*DIM_AY.size()*tables.size()*count/inStep;
		List<String> datas = new ArrayList<>();
		while (count-- > 0) {
			for (Map<String, String> QG : DIM_ORGNAZITION_QG) {

//				if(! QG.get("DM2").equals("370000")) continue;
				DIM_AY.forEach( AY ->{

					if(flag==2) return;
					if(flag==1) cm.exec_ds1("UPDATE A_TYYW_COLUMN SET REMARKS=null");
					Map<String, String> random = td.ins(QG, AY);
					tables.forEach( (TABLE_NAME,COLUMNS) -> {
//						List<Map<String, String>> COLUMNS = es.tables.get(TABLE_NAME);
						String RANK = inSql.get(TABLE_NAME+"_RANK");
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
							datas.add(st.substring(0, st.length()-1)+");");
						}
//						flag= flag==1?2:0;
						if(++num> inStep) {
							cm.in_ds2(datas);	
							log.info("剩余批量插入次数   ******     "+ nest-- +"     *******");
							datas.clear();
							num = 1;
						}
					});
					flag= flag==1?2:0;
				});
//				for (Map<String, String> AY : DIM_AY) {}
			}
		}
		cm.in_ds2(datas);	
		
		log.error("批量插入结束    --------------------");
		return;
	}

	public Map<String, List<Map<String, String>>> get_tables(Exec_Req er) {

		//获取更新表 + 字段
		List<Map<String, String>> A_TYYW_COLUMN = 
//				cm.liMap2_ds1("SELECT TABLE_NAME,COLUMN_NAME,DATA_TYPE,LB FROM A_TYYW_COLUMN WHERE TABLE_NAME IN(SELECT DISTINCT TABLE_NAME FROM A_TYYW_COLUMN WHERE TYPE="+er.getType()+")");
				cm.liMap2_ds1("SELECT TABLE_NAME,COLUMN_NAME,DATA_TYPE,LB FROM A_TYYW_COLUMN WHERE TABLE_TYPE="+er.getType());
//				cm.liMap2_ds1("SELECT TABLE_NAME,COLUMN_NAME,DATA_TYPE,LB FROM A_TYYW_COLUMN WHERE TYPE="+er.getType());
		
		//table - column ,逐级 - 字段表     -----  INSERT INTO (...
		Map<String, List<Map<String, String>>> tables = new HashMap<>();
		A_TYYW_COLUMN.forEach( COLUMN -> {
			
			String TABLE_NAME = COLUMN.get("TABLE_NAME");
			String COLUMN_NAME = COLUMN.get("COLUMN_NAME");
			Map<String, String> column = new HashMap<>();
			column.put("COLUMN_NAME", COLUMN_NAME);
			column.put("DATA_TYPE", COLUMN.get("DATA_TYPE"));
			column.put("LB", COLUMN.get("LB"));
			column.put("ALIAS", COLUMN.get("ALIAS"));
			
			if(COLUMN.get("RANK")!=null && !COLUMN.get("RANK").equals("")) {
				inSql.put(TABLE_NAME+"_RANK", COLUMN.get("RANK"));
			}
			
			if(!tables.containsKey(TABLE_NAME)) {
				List<Map<String, String>> columns = new ArrayList<>();
				columns.add(column);
				tables.put(TABLE_NAME, columns);
				inSql.put(TABLE_NAME, COLUMN_NAME);
			}else {
				List<Map<String, String>> columns = tables.get(TABLE_NAME);
				columns.add(column);
				tables.put(TABLE_NAME, columns);
				inSql.put(TABLE_NAME, inSql.get(TABLE_NAME)+","+COLUMN_NAME);
			}
		});
		inSql.forEach( (TABLE_NAME,columns) -> {
			inSql.put(TABLE_NAME, columns+")VALUES(");
		});
		return tables;

	}
	//	目标 table TRUNCATE
	public void truncate(Exec_Req er) {

		//获取更新表 + 字段
		List<String> TABLE_NAME = 
				cm.li_ds2("SELECT DISTINCT TABLE_NAME FROM A_TYYW_COLUMN WHERE TABLE_TYPE="+er.getType());
		TABLE_NAME.forEach( table -> {
			cm.exec_ds2("TRUNCATE TABLE "+table);
		});
	}
	//更新字段
	public void up_COLUMN() {
		
		String s_t = "A_DMB";	//源表
		String s_c = "LB";		//源字段
		String key = "BMSAH";
		
		String t_t = "A_DMB";	//目标表
		String t_c = "LB";		//目标字段
		
		int step = 1000;
		int count = cm.count_ds2("SELECT COUNT(1) FROM "+s_t);
		List<String> datas = new ArrayList<>();
		for (int i = 0; i < count;) {
			List<String> s_c_data = cm.li_ds2("SELECT *FROM (SELECT ROWNUM R,"+s_c+","+key+" FROM "+s_t+" WHERE ROWNUM<"+ (i+=step) +") WHERE R>"+step);
			
			s_c_data.forEach( data -> {
				datas.add("UPDATE "+t_t+" SET "+t_c+"='1' WHERE LB='2'");
			});
			cm.in_ds2(datas);
		}
	}
	
	public void up_COMMENTS() {
		
		log.info("字段更新");
		
		List<Map<String, String>> COLUMN_NAME = new ArrayList<>();
//		COMMENTS
		if(true) {
			COLUMN_NAME = cm.liMap2_ds2("SELECT OWNER,TABLE_NAME,COLUMN_NAME,COMMENTS FROM ALL_COL_COMMENTS A WHERE A.OWNER='TYYW' AND A.COMMENTS IS NOT NULL");
			COLUMN_NAME.forEach( UCC -> {
				cm.exec_ds1("UPDATE A_TYYW_COLUMN A SET COMMENTS='"+UCC.get("COMMENTS").replace("'", "''")+
					"' WHERE A.TABLE_NAME='"+UCC.get("TABLE_NAME")+"' AND A.COLUMN_NAME='"+UCC.get("COLUMN_NAME")+"' AND A.COMMENTS IS NULL");
			});

			COLUMN_NAME = cm.liMap2_ds2("SELECT DISTINCT COLUMN_NAME,COMMENTS FROM ALL_COL_COMMENTS A WHERE A.COMMENTS IS NOT NULL");
			COLUMN_NAME.forEach( UCC -> {
				cm.exec_ds1("UPDATE A_TYYW_COLUMN A SET COMMENTS1='"+UCC.get("COMMENTS").replace("'", "''")+
					"' WHERE A.COLUMN_NAME='"+UCC.get("COLUMN_NAME")+"' AND A.COMMENTS IS NULL");
			});
		}
	}
	
	public void up_TYPE() {
		
		log.info("TYPE  字段更新");
		int TYPE = 1;
		String TABLE = "A_TYYW_COLUMN";
		List<String> li = tc1.in_column();
		
		//数据比对
		li.forEach( s -> {
			String sql =s.toUpperCase().replace(";", "");
			String TABLE_NAME = sql.substring(sql.indexOf("FROM")+5).trim();
			List<String> columns = Arrays.asList(sql.substring(sql.indexOf("SELECT")+6, sql.indexOf("FROM")).split(","));
			cm.exec_ds1("UPDATE "+TABLE+" SET "+"TABLE_TYPE="+TYPE+" WHERE TABLE_NAME='"+TABLE_NAME+"'");
			columns.forEach( column -> {
				cm.exec_ds1("UPDATE "+TABLE+" SET "+"TYPE="+TYPE+" WHERE TABLE_NAME='"+TABLE_NAME+"' AND COLUMN_NAME='"+column.trim()+"'");
			} );
		});
	}
	
	private void init(Exec_Req er) {
		inSql.clear();
		trees1.clear();
		trees2.clear();
		
		flag=er.getFlg();
		inStep=er.getInStep();
	}
	
	public void test() {

		boolean a = cm.exist_ds1("A_DMB_1 WHERE LB='ZW1'");
		System.err.println(a);
	}
}













