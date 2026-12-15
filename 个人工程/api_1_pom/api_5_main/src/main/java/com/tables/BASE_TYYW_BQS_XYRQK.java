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

public class BASE_TYYW_BQS_XYRQK implements Callable<String>{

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
			.append("(SELECT ROWNUM ID ,BMSAH,SLRQ,SJQK_DM,SJQK_MC,YSAY_AYDM,YSAY_AYMC,CBDW_BM,CBDW_MC ")
			.append("FROM BASE_ZTFX_AJXX) ")
			.append("WHERE ID BETWEEN "+start+" AND "+(start+selectStep));	// 2
			start += selectStep+1;
			List<Map<String, String>> rsLi = cs.queryListMap(sql.toString());
			
			for (Map<String, String> rs : rsLi) {
				
				List<String> data = new ArrayList<String>();
				data.add(rs.get("BMSAH"));
				data.add(rs.get("BMSAH"));
				data.add(dr.randomYN());
				data.add(rs.get("CBDW_BM"));
				data.add("");
				data.add(dr.randomBh(12, 1, 1000000000));
				data.add(rs.get("CBDW_BM"));
				data.add(rs.get("CBDW_MC"));
				data.add(rs.get("SLRQ"));
				data.add(rs.get("SLRQ"));
				data.add(rs.get("YSAY_AYDM"));
				data.add(rs.get("YSAY_AYMC"));
				data.add(rs.get("YSAY_AYMC"));
				data.add(rs.get("YSAY_AYDM"));
				data.add(rs.get("YSAY_AYMC"));
				data.add(dr.randomYN());
				data.add(dr.randomYN());
				data.add(rs.get("SLRQ"));
				data.add(rs.get("SLRQ"));
				data.add(rs.get("SLRQ"));
				data.add(rs.get("SLRQ"));
				data.add(dr.randomYN());
				data.add(rs.get("CBDW_BM"));
				data.add(rs.get("CBDW_MC"));
				data.add(rs.get("CBDW_BM"));
				data.add(rs.get("CBDW_MC"));
				data.add(rs.get("SLRQ"));
				data.add(rs.get("YSAY_AYDM"));
				data.add(rs.get("YSAY_AYMC"));
				data.add(rs.get("YSAY_AYMC"));
				data.add(rs.get("YSAY_AYDM"));
				data.add(rs.get("YSAY_AYMC"));
				data.add(rs.get("SLRQ"));
				data.add(rs.get("SLRQ"));
				data.add(rs.get("SLRQ"));
				data.add(rs.get("SLRQ"));
				data.add(dr.randomYN());
				data.add(dr.randomYN());
				data.add(dr.randomYN());
				data.add(dr.randomYN());
				data.add(dr.randomYN());
				data.add(rs.get("SLRQ"));
				data.add(rs.get("CBDW_BM"));
				data.add(rs.get("CBDW_MC"));
				data.add(rs.get("SLRQ"));
				data.add(rs.get("CBDW_BM"));
				data.add(rs.get("CBDW_MC"));
				data.add(rs.get("CBDW_MC"));
				data.add(dr.randomYN());
				data.add(rs.get("YSAY_AYDM"));
				data.add(rs.get("YSAY_AYMC"));
				data.add(rs.get("YSAY_AYDM"));
				data.add(rs.get("YSAY_AYDM"));
				data.add(rs.get("SLRQ"));
				data.add(rs.get("SLRQ"));
				data.add(dr.randomYN());
				data.add(dr.randomYN());
				data.add(rs.get("SLRQ"));
				data.add(rs.get("SLRQ"));
				data.add(rs.get("YSAY_AYDM"));
				data.add(rs.get("YSAY_AYMC"));
				data.add(rs.get("SLRQ"));
				data.add(rs.get("YSAY_AYDM"));
				data.add(rs.get("YSAY_AYMC"));
				data.add(rs.get("YSAY_AYMC"));
				data.add(rs.get("YSAY_AYDM"));
				data.add(rs.get("YSAY_AYMC"));
				data.add(rs.get("SLRQ"));
				data.add(rs.get("SLRQ"));
				data.add(rs.get("SLRQ"));
				data.add(dr.randomYN());
				data.add(dr.randomYN());
				data.add(rs.get("YSAY_AYDM"));
				data.add(rs.get("YSAY_AYMC"));
				data.add(rs.get("YSAY_AYDM"));
				data.add(rs.get("YSAY_AYMC"));
				data.add(rs.get("YSAY_AYMC"));
				data.add(rs.get("YSAY_AYDM"));
				data.add(rs.get("YSAY_AYMC"));
				data.add(rs.get("SLRQ"));
				data.add(rs.get("SLRQ"));
				data.add(rs.get("SLRQ"));
				data.add(rs.get("YSAY_AYDM"));
				data.add(rs.get("YSAY_AYMC"));
				data.add(rs.get("YSAY_AYMC"));
				data.add(rs.get("YSAY_AYDM"));
				data.add(rs.get("YSAY_AYMC"));
				data.add(rs.get("SLRQ"));
				data.add(rs.get("SLRQ"));
				data.add(dr.randomYN());
				data.add(dr.randomYN());
				data.add(rs.get("YSAY_AYDM"));
				data.add(rs.get("YSAY_AYMC"));
				data.add(rs.get("YSAY_AYDM"));
				data.add(rs.get("YSAY_AYMC"));
				data.add(rs.get("YSAY_AYMC"));
				data.add(rs.get("YSAY_AYDM"));
				data.add(rs.get("YSAY_AYMC"));
				data.add(rs.get("SLRQ"));
				data.add(rs.get("SLRQ"));
				data.add(rs.get("SLRQ"));
				data.add(rs.get("CBDW_BM"));
				data.add(rs.get("CBDW_BM"));
				data.add(rs.get("CBDW_MC"));
				data.add(rs.get("SLRQ"));
				data.add(rs.get("CBDW_BM"));
				data.add(rs.get("CBDW_BM"));
				data.add(rs.get("CBDW_MC"));
				data.add(rs.get("SLRQ"));
				data.add(rs.get("SLRQ"));
				data.add(rs.get("CBDW_BM"));
				data.add(dr.randomYN());
				data.add(rs.get("SJQK_MC"));
				data.add(rs.get("SJQK_DM"));
				data.add(rs.get("SJQK_MC"));
				data.add(rs.get("SJQK_DM"));
				data.add(rs.get("SJQK_MC"));
				data.add(rs.get("SJQK_DM"));
				data.add(rs.get("YSAY_AYDM"));
				data.add(rs.get("YSAY_AYMC"));
				data.add(rs.get("YSAY_AYMC"));
				data.add(rs.get("SLRQ"));
				data.add(rs.get("SLRQ"));
				data.add(rs.get("SJQK_DM"));
				data.add(rs.get("SJQK_MC"));
				data.add(rs.get("SJQK_DM"));
				data.add(rs.get("SJQK_MC"));
				data.add(rs.get("SJQK_DM"));
				data.add(rs.get("SLRQ"));
//				data.add("");
//				data.add("");
//				data.add(rs.get("YSAY_AYMC"));
//				data.add(rs.get("YSAY_AYDM"));
//				data.add(rs.get("SJQK_MC"));
//				data.add(rs.get("SLRQ"));
//				data.add(rs.get("SLRQ"));
//				data.add(rs.get("SLRQ"));
//				data.add(rs.get("SJQK_MC"));
//				data.add(rs.get("SJQK_DM"));
//				data.add(rs.get("YSAY_AYMC"));
//				data.add(rs.get("YSAY_AYDM"));
//				data.add(rs.get("YSAY_AYMC"));
//				data.add(rs.get("YSAY_AYMC"));
//				data.add(rs.get("YSAY_AYDM"));
//				data.add(rs.get("SLRQ"));
//				data.add(rs.get("SLRQ"));
//				data.add(rs.get("SLRQ"));
//				data.add(rs.get("SLRQ"));
//				data.add(rs.get("SLRQ"));
//				data.add(rs.get("SLRQ"));
//				data.add(rs.get("SJQK_DM"));
//				data.add(rs.get("SJQK_MC"));
//				data.add(rs.get("SJQK_DM"));
//				data.add(rs.get("SJQK_MC"));
//				data.add(rs.get("SJQK_DM"));
//				data.add(rs.get("SJQK_MC"));
//				data.add(rs.get("SJQK_DM"));
//				data.add(rs.get("SJQK_MC"));
//				data.add(rs.get("SJQK_DM"));
//				data.add(rs.get("SJQK_MC"));
//				data.add(rs.get("FLYZBLRQ"));
//				data.add(rs.get("SJQK_DM"));
//				data.add("");
//				data.add("");
//				data.add("");
//				data.add(rs.get("FYJDZZSLRQ"));
//				data.add(rs.get("ZZSLHHFRQ"));
//				data.add(rs.get("FYCDZZSLRQ"));
//				data.add(rs.get("SJQK_DM"));
//				data.add(rs.get("ESCDQK_MC"));
//				data.add(rs.get("ESMSJE"));
//				data.add(rs.get("YSCDZZSLRQ"));
//				data.add(rs.get("SXZM_AYMC"));
//				data.add(rs.get("SJQK_DM"));
//				data.add(rs.get("SXQTZM_AYMCS"));
//				data.add(rs.get("SQSWH"));
//				data.add(rs.get("TCSQRQ"));
//				data.add(rs.get("CDMSJG_MC"));
//				data.add(rs.get("SJQK_DM"));
//				data.add(rs.get("MSJE"));
//				data.add(rs.get("SQMSJE"));
//				data.add(rs.get("SJQK_DM"));
//				data.add(rs.get("YSCPJG_MC"));
//				data.add(rs.get("MSWFSDSSRQ"));
//				data.add(rs.get("SJQK_DM"));
//				data.add(rs.get("FHCSCDQK_MC"));
//				data.add(rs.get("FHCSCDMSJE"));
//				data.add(rs.get("SQWSWH"));
//				data.add(rs.get("XFYTCSQRQ"));
//				data.add(rs.get("FYJDJG_MC"));
//				data.add(rs.get("SJQK_DM"));
//				data.add(rs.get("SCRQ"));
//				data.add(rs.get("XJYZXRQ"));
//				data.add(rs.get("BASCRQ"));
//				data.add(rs.get("TZJZRQ"));
//				data.add(rs.get("SFLAJDDX"));
//				data.add(rs.get("SFJDXZZFJGYSAJDX"));
//				data.add(rs.get("YSAJXZZFJGLB_MC"));
//				data.add(rs.get("SJQK_DM"));
//				data.add(rs.get("ZSWFSJYY_MC"));
//				data.add(rs.get("SJQK_DM"));
//				data.add(rs.get("NBQSBPRQ"));
//				data.add(rs.get("SJYSPJG_MC"));
//				data.add(rs.get("SJQK_DM"));
//				data.add(rs.get("FDLXQJ_MCS"));
//				data.add(rs.get("SJQK_DM"));
//				data.add(rs.get("GBYSQX_MCS"));
//				data.add(rs.get("SJQK_DM"));
//				data.add(rs.get("SFWZJQSDX"));
//				data.add(rs.get("BCQSRQ"));
//				data.add(rs.get("BQSJDXBRQ"));
//				data.add(rs.get("THGAJGBJYCXZCRQ"));
//				data.add(rs.get("GBSJJGRQ"));
//				data.add(rs.get("GBSJJGQX_MC"));
//				data.add(rs.get("SJQK_DM"));
//				data.add(rs.get("CHQSHCLJG_MC"));
//				data.add(rs.get("SJQK_DM"));
//				data.add(rs.get("CHQSHCLRQ"));
//				data.add(rs.get("AJLY_MC"));
//				data.add(rs.get("SJQK_DM"));
//				data.add(rs.get("SCFS_MC"));
//				data.add(rs.get("SJQK_DM"));
//				data.add(rs.get("CNRQ"));
//				data.add(rs.get("XKSBMFKJGRQ"));
//				data.add(rs.get("TQGSRQ"));
//				data.add(rs.get("SCJL_MC"));
//				data.add(rs.get("SJQK_DM"));
//				data.add(rs.get("CPRDFZQX_MCS"));
//				data.add(rs.get("SJQK_DM"));
//				data.add(rs.get("TCJYRQ"));
//				data.add(rs.get("YYSPJRQ"));
//				data.add(rs.get("WTDCRQ"));
//				data.add(rs.get("SHDCRQ"));
//				data.add(rs.get("YSDWCHRQ"));
//				data.add(rs.get("FYTZFCRQ"));
//				data.add(rs.get("TZGAJGFCRQ"));
//				data.add(rs.get("ZSCPFJSE"));
//				data.add(rs.get("SJQK_DM"));
//				data.add(rs.get("YSCPFJXQK_MCS"));
//				data.add(rs.get("ZWFZLARQ"));
//				data.add(rs.get("SJQK_DM"));
//				data.add(rs.get("BQSZL_MC"));
//				data.add(rs.get("SJQK_DM"));
//				data.add(rs.get("BQSAY_AYMC"));
//				data.add(rs.get("BQSQTAY_AYMCS"));
//				data.add(rs.get("BQSSSDRQ"));
//				data.add(rs.get("BQSJDRQ"));
//				data.add(rs.get("SJQK_DM"));
//				data.add(rs.get("SJYJ_MC"));
//				data.add(rs.get("SBRQ"));
//				data.add(rs.get("SDRQ"));
//				data.add(rs.get("JSJBJDYJ_MC"));
//				data.add(rs.get("SJQK_DM"));
//				data.add(rs.get("ESCPWSSDRQ"));
//				data.add(rs.get("BCYSQSSLRQ"));
//				data.add(rs.get("FYJDRQ"));
//				data.add(rs.get("YSFJXJTQK"));
//				data.add(rs.get("ESFJXJTQK"));
//				data.add(rs.get("TCHWCBSY"));
//				data.add(rs.get("FTJBQSJDXBRQ"));
//				data.add(rs.get("FTJBQSKYQX"));
//				data.add(rs.get("CXFTJBQSJDRQ"));
//				data.add(rs.get("FTJBQSKYQXBGQK"));
//				data.add(rs.get("CXFTJBQSJDSY"));
//				data.add(rs.get("YSPJSSDRQ"));
//				data.add(rs.get("YSPJSWH"));
//				data.add(rs.get("SJQK_DM"));
//				data.add(rs.get("CPGBQSQX_MCS"));
//				data.add(rs.get("ESPJSWH"));
//				data.add(rs.get("ZSCPWSSDRQ"));
//				data.add(rs.get("ZSCPRQ"));
//				data.add(rs.get("ZSCPWSWH"));
//				data.add(rs.get("FHCSCPWSSDRQ"));
//				data.add(rs.get("FHCSCPWSWH"));
//				data.add(rs.get("FHCSFJXJTQK"));
//				data.add(rs.get("ZSFJXJTQK"));
//				data.add(rs.get("ZSCPSXRQ"));
//				data.add(rs.get("SJQK_DM"));
//				data.add(rs.get("SJQK_MC"));
//				data.add(rs.get("SJQK_DM"));
//				data.add(rs.get("SJQK_MC"));
//				data.add(rs.get("SJQK_DM"));
//				data.add(rs.get("SJQK_MC"));
//				data.add(rs.get("TQBHRYJRQ"));
//				data.add(rs.get("ECTCWCBSY"));
//				data.add(rs.get("SJQK_MC"));
//				data.add(rs.get("SDFYJDRQ"));
//				data.add(rs.get("FHSDRQ"));
//				data.add(rs.get("SJQK_MC"));
//				data.add(rs.get("SJQK_DM"));
//				data.add(dr.randomYN());
//				data.add(rs.get("GKSCRQ"));
//				data.add(rs.get("SFWTBHR"));
//				data.add(rs.get("NBQSGKSCRQ"));
//				data.add(rs.get("SJQK_MC"));
//				data.add(rs.get("SJQK_DM"));
//				data.add(rs.get("FYSFCNKSYJ"));
//				data.add(rs.get("XJJJCTBSCQSQKRQ"));
//				data.add(rs.get("XJJJCYSSXWJXSRQ"));
//				data.add(rs.get("XXYRSZJGSYDWGZSCQSQKRQ"));
//				data.add(rs.get("SJQK_MC"));
//				data.add(rs.get("SJQK_DM"));
//				data.add(rs.get("ZCJGSFJYSYRZRF"));
//				data.add(rs.get("SJQK_DM"));
//				data.add(rs.get("SJQK_MC"));
//				data.add(rs.get("JCJGSFSYRZRF"));
//				data.add(rs.get("SJQK_DM"));
//				data.add(rs.get("SJQK_MC"));
//				data.add(rs.get("SFTZLXJY"));
//				data.add(rs.get("SJQK_DM"));
//				data.add(rs.get("SJQK_MC"));
//				data.add(rs.get("SJQK_DM"));
//				data.add(rs.get("SJQK_MC"));
//				data.add(rs.get("TZLXJYRQ"));
//				data.add("");
//				data.add("");
//				data.add(dr.randomInt2Str(0, 9));
//				data.add(dr.randomInt2Str(0, 9));
//				data.add("");
//				data.add(rs.get("SJLY"));
//				data.add(rs.get("SJQK_DM"));
//				data.add(rs.get("SJQK_MC"));
//				data.add(rs.get("SJQK_DM"));
//				data.add(rs.get("SJQK_MC"));
//				data.add(rs.get("RZRFBQSGQSRQ"));
//				data.add(rs.get("SJQK_DM"));
//				data.add(rs.get("SJQK_DM"));
//				data.add(rs.get("SJQK_DM"));
//				data.add(rs.get("SJQK_MC"));
//				data.add(rs.get("SJQK_MC"));
//				data.add(rs.get("SJQK_DM"));
//				data.add(rs.get("SJQK_DM"));
//				data.add(rs.get("SJQK_DM"));
//				data.add(rs.get("SJQK_DM"));
//				data.add(rs.get("SJQK_DM"));
//				data.add(rs.get("SJQK_DM"));
//				data.add(rs.get("SJQK_DM"));
				data.add(dr.name());
				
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








