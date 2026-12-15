package com.service;

import lombok.extern.slf4j.Slf4j;

import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.mapper.dao.CommDao;
import com.util.DataRandom;

@Slf4j
@Service
public class Table_In2 {
	
	@Autowired
	CommDao cm;
	@Autowired
	ExecService2 es;
	@Autowired
	DataRandom dr;
	// 表名   字段名+数据    数据库连接
	public boolean exist_keys(String table, Map<String, String> r,int i) {
		
		log.info("");
		
		String sql = exist_sql(table, r);

		switch (sql) {
			case "0":
				return false;
			case "1":
				return true;
			default:
				if(i==1)
					return cm.exist_ds1(sql);
				else
					return cm.exist_ds2(sql);
		}
	}
	// 0 无主键   1 无table
	private String exist_sql(String table, Map<String, String> r) {
		
		switch (table) {
			case "TYYW_GS_SCQS":
				return "0";
		}
		String where = "1";
		switch (table) {
			case "TYYW_GG_AJJBXX":
			case "TYYW_GS_ESKS":
			case "TYYW_ZJ_ZCHDJD":
			case "TYYW_GS_ESSS":
			case "TYYW_ZJ_FH":
			case "TYYW_ZJ_FY":
			case "TYYW_GS_FYJDZS":
			case "TYYW_GS_SPHDJD":
			case "TYYW_ZJ_SCDB":
			case "TYYW_ZJ_ZCJYQXYC":
			case "TYYW_ZJ_LAJD":
			case "TYYW_ZJ_BPZDBSSSC":
				where = table+" WHERE BMSAH='"+r.get("BMSAH")+"'"; break;
			case "TYYW_ZJ_FZXYR":
			case "TYYW_GG_XYRJBXX":
			case "TYYW_GS_XYRQK":
				where = table+" WHERE BMSAH='"+r.get("BMSAH")+"' AND XYRBH='"+r.get("XYRBH")+"'"; break;
		}
		return where;
	}
	
	//更新主键
	public String up_key(String TABLE_NAME, List<Map<String, String>> columns, Map<String, String> random,Map<String, String> QG, Map<String, String> AY) {
		
		String merge = "",k="",on="",where="",COLUMN_NAME="";

		//无主键
		COLUMN_NAME = columns.get(0).get("COLUMN_NAME");
		switch (TABLE_NAME) {
			case "TYYW_GS_SCQS":
				return 	"MERGE INTO "+TABLE_NAME+
						" A USING ( SELECT "+COLUMN_NAME+" FROM "+TABLE_NAME+
						") S ON ( A."+COLUMN_NAME+" = S."+COLUMN_NAME+" ) 		WHEN NOT MATCHED THEN ";
		}
		//有主键
		switch (TABLE_NAME) {
			case "TYYW_GG_AJJBXX":
			case "TYYW_GS_ESKS":
			case "TYYW_ZJ_ZCHDJD":
			case "TYYW_GS_ESSS":
			case "TYYW_ZJ_FH":
			case "TYYW_ZJ_FY":
			case "TYYW_GS_FYJDZS":
			case "TYYW_GS_SPHDJD":
			case "TYYW_ZJ_SCDB":
			case "TYYW_ZJ_ZCJYQXYC":
			case "TYYW_ZJ_LAJD":
			case "TYYW_ZJ_BPZDBSSSC":
				k = " BMSAH ";
				on = " A.BMSAH=S.BMSAH ";
				where= " BMSAH='"+random.get("BMSAH")+"'";
				for (Map<String, String> column : columns) {
					COLUMN_NAME = column.get("COLUMN_NAME");
					if(!COLUMN_NAME.equals("BMSAH")) break;
				}
				break;
			case "TYYW_ZJ_FZXYR":
			case "TYYW_GG_XYRJBXX":
			case "TYYW_GS_XYRQK":
				k = " BMSAH, TYSAH ";
				on = " A.BMSAH=S.BMSAH ";
				where= 	" BMSAH='"+random.get("BMSAH")+"'"+
						" AND TYSAH='"+random.get("TYSAH")+"'";
				for (Map<String, String> column : columns) {
					COLUMN_NAME = column.get("COLUMN_NAME");
					if(!COLUMN_NAME.equals("BMSAH") && !COLUMN_NAME.equals("TYSAH") ) break;
				}
				break;
		}
		
		merge = "MERGE INTO "+TABLE_NAME+" A USING ( SELECT "+k+","+COLUMN_NAME+" FROM "+TABLE_NAME+
				" WHERE "+where+" ) S ON ( "+on+" ) WHEN MATCHED THEN UPDATE SET "+
				"A."+COLUMN_NAME+"=S."+COLUMN_NAME+
				" WHEN NOT MATCHED THEN ";
		return merge;
	}
	
	public String get_data(String TABLE_NAME, Map<String, String> column, Map<String, String> random, Map<String, String> QG, Map<String, String> AY) {
		
		String k = null;
		String COLUMN_NAME = column.get("COLUMN_NAME");
		String DATA_TYPE = column.get("DATA_TYPE");
		switch (DATA_TYPE) {
			case "DATE": 
			case "TIMESTAMP": 
				return random.get("RQ");
		}
		if(random.containsKey(COLUMN_NAME)) 
			k = COLUMN_NAME;
		else if(random.containsKey(column.get("LB"))) 
			k = column.get("LB");
		else if(COLUMN_NAME.endsWith("_BM")) 
			k = COLUMN_NAME.substring(0,COLUMN_NAME.length()-3)+"_DM"; 
		else if(COLUMN_NAME.endsWith("_BMS") || COLUMN_NAME.endsWith("_DMS")) 
			k = COLUMN_NAME.substring(0,COLUMN_NAME.length()-4)+"_DM";
		else if(COLUMN_NAME.endsWith("_MCS")) 
			k = COLUMN_NAME.substring(0,COLUMN_NAME.length()-4)+"_MC";
		else if(COLUMN_NAME.endsWith("_DWDM")) 
			k = COLUMN_NAME.substring(0,COLUMN_NAME.length()-5)+"_DM";
		else if(COLUMN_NAME.endsWith("_DWMC")) 
			k = COLUMN_NAME.substring(0,COLUMN_NAME.length()-5)+"_MC";
		
		if(es.flag==1 && random.get(k)!=null) cm.exec_ds1("UPDATE A_TYYW_COLUMN SET REMARKS='"+k+"' WHERE TABLE_NAME='"+TABLE_NAME+"' AND COLUMN_NAME='"+COLUMN_NAME+"'");
		if(random.get(k)!=null) {
			return random.get(k);
		}else {
			if(DATA_TYPE.equals("NUMBER")) 
				return "0";
			else if(DATA_TYPE.equals("BLOB"))
				return "";
//			else if(DATA_TYPE.equals("CHAR"))
//				return null;
			else
				return " ";
		}
	}
	
public String get_data1(String TABLE_NAME, Map<String, String> column, Map<String, String> random, Map<String, String> QG, Map<String, String> AY) {
		
		String k = null;
		String COLUMN_NAME = column.get("COLUMN_NAME");
		String DATA_TYPE = column.get("DATA_TYPE");
		switch (DATA_TYPE) {
			case "DATE": 
				k = "TO_DATE('"+random.get("RQ")+"' , 'YYYY-MM-DD')"; return k;
			case "TIMESTAMP": 
				k = "TO_TIMESTAMP('"+random.get("RQ")+"' , 'YYYY-MM-DD')"; return k;
		}
		if(random.containsKey(COLUMN_NAME)) 
			k = COLUMN_NAME;
		else if(random.containsKey(column.get("LB"))) 
			k = column.get("LB");
		else if(COLUMN_NAME.endsWith("_BM")) 
			k = COLUMN_NAME.substring(0,COLUMN_NAME.length()-3)+"_DM"; 
		else if(COLUMN_NAME.endsWith("_BMS") || COLUMN_NAME.endsWith("_DMS")) 
			k = COLUMN_NAME.substring(0,COLUMN_NAME.length()-4)+"_DM";
		else if(COLUMN_NAME.endsWith("_MCS")) 
			k = COLUMN_NAME.substring(0,COLUMN_NAME.length()-4)+"_MC";
		else if(COLUMN_NAME.endsWith("_DWDM")) 
			k = COLUMN_NAME.substring(0,COLUMN_NAME.length()-5)+"_DM";
		else if(COLUMN_NAME.endsWith("_DWMC")) 
			k = COLUMN_NAME.substring(0,COLUMN_NAME.length()-5)+"_MC";
		
		if(es.flag==1 && random.get(k)!=null) cm.exec_ds1("UPDATE A_TYYW_COLUMN SET REMARKS='"+k+"' WHERE TABLE_NAME='"+TABLE_NAME+"' AND COLUMN_NAME='"+COLUMN_NAME+"'");
		if(random.get(k)!=null) {
			return "'"+random.get(k)+"'";
		}else {
			if(DATA_TYPE.equals("NUMBER")) 
				return "0";
			else if(DATA_TYPE.equals("BLOB"))
				return "''";
			else
				return "' '";
		}
	}
}

















