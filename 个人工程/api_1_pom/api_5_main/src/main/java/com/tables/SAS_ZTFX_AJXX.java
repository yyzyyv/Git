package com.tables;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;

import com.jdbc.CommSql;
import com.main.TableMain;
import com.main.TablePre1;
import com.util.DataRandom;

public class SAS_ZTFX_AJXX implements Callable<String>{

	String table = Thread.currentThread().getStackTrace()[1].getFileName().replace(".java", "");
	CommSql cs = new CommSql(TableMain.odb.getConn());
	DataRandom dr = new DataRandom();
	List<List<String>> dataLi = new ArrayList<>();
	
	String beginTime = "2018-01-01";	// 起始时间范围
	int insertStep = 100001;
	int selectStep = 100000;
	
	public String call() throws Exception {

		System.out.println(Thread.currentThread().getName()+"  ------   开始");
		
		cs.truncate(table);	// 清空表
		batchInsertByBmsah();	
		
		System.out.println(Thread.currentThread().getName()+"  ------   结束");
		return table;
	}
//	根据  BASE_ZTFX_AJXX 部门受案号批量插入
	public void batchInsertByBmsah() throws SQLException {
	
		int size = cs.countTable("BASE_ZTFX_AJXX");
		System.out.println("------------          共   "+size+"  条数据      --------------");
		int start=1; // 2
		int residue = (int)Math.ceil(size/insertStep);
		while (start < size) {
		
			StringBuffer sql = new StringBuffer();
			sql.append("SELECT * FROM ")
			.append("(SELECT ROWNUM ID ,BMSAH,CBDW_BM,CBDW_MC,YSAY_AYDM,YSAY_AYMC,SLRQ,SJQK_DM,SJQK_MC,ZZMM_DM,ZZMM_MC,")
			.append("ZW,ZY_DM,ZY_MC,SJYZK_DM,SJYZK_MC,YSXGX_DM,YSXGX_MC,YSXGXXQ,YSPJRQ,CPGBQSQX_DMS,CPGBQSQX_MCS,")
			.append("YSPJSXRQ,LATZGACARQ,LAGAJGZDCARQ,GAJGZDLARQ,TZGAJGLARQ FROM BASE_ZTFX_AJXX) ")
			.append("WHERE ID BETWEEN "+start+" AND "+(start+selectStep));	// 2
			start += selectStep+1;
			List<Map<String, String>> rsLi = cs.queryListMap(sql.toString());
			
			Map<String, String> kpi_type;
			
			for (Map<String, String> rs : rsLi) {
				
				kpi_type = dr.randomMapByList(TablePre1.rsKpi_type);
				
				List<String> data = new ArrayList<String>();
				data.add(rs.get("BMSAH"));
				data.add(rs.get("CBDW_BM"));
				data.add(dr.randomBh(10, 0, 100));
				data.add(rs.get("CBDW_MC"));
				data.add(rs.get("YSAY_AYDM"));
				data.add(rs.get("YSAY_AYMC"));
				data.add(rs.get("SLRQ"));
				data.add(kpi_type.get("MC"));
				data.add(rs.get("SJQK_DM"));
				data.add(rs.get("SJQK_MC"));
				data.add(rs.get("ZZMM_DM"));
				data.add(rs.get("ZZMM_MC"));
				data.add(rs.get("ZW"));
				data.add(rs.get("ZY_DM"));
				data.add(rs.get("ZY_MC"));
				data.add(rs.get("SJYZK_DM"));
				data.add(rs.get("SJYZK_MC"));
				data.add(rs.get("YSXGX_DM"));
				data.add(rs.get("YSXGX_MC"));
				data.add(rs.get("YSXGXXQ"));
				data.add(rs.get("YSPJRQ"));
				data.add(rs.get("CPGBQSQX_DMS"));
				data.add(rs.get("CPGBQSQX_MCS"));
				data.add(rs.get("YSPJSXRQ"));
				data.add(rs.get("LATZGACARQ"));
				data.add(rs.get("LAGAJGZDCARQ"));
				data.add(rs.get("GAJGZDLARQ"));
				data.add(rs.get("TZGAJGLARQ"));
				
				dataLi.add(data);
				if(dataLi.size() >= insertStep) {
					cs.inBatch(TablePre1.insertBatch, dataLi);
					dataLi.clear();
					System.err.println("剩余批次 --------------------- ：   "+ --residue);
				}
			}
		}
		cs.inBatch(TablePre1.insertBatch, dataLi);
		cs.close();
	}
}








