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
//  等于  BASE_ZTFX_WJ_AJXX ，年龄 NL 范围不同
//	UPDATE BASE_ZTFX_WJ_AJXX SET SJQK_DM='0'+SJQK_DM
public class BASE_ZTFX_AJXX implements Callable<String>{

	String table = Thread.currentThread().getStackTrace()[1].getFileName().replace(".java", "");
	CommSql cs = new CommSql(TableMain.odb.getConn());
	DataRandom dr = new DataRandom();
	List<List<String>> dataLi = new ArrayList<>();
	
	String beginTime = "2015-01-01";
	int insertStep = 100001;
	
	public String call() throws Exception {

		System.out.println(Thread.currentThread().getName()+"  ------   开始");
		
		cs.truncate(table);	// 清空表
		batchInsert();		// 批量记录数
		System.out.println(Thread.currentThread().getName()+"  ------   结束");
		return table;
	}
//	批量插入
	public void batchInsert() throws SQLException {
	
		String qyjc="";
		Map<String, String> ajlb,sjqk,zzmm,zw,zy,sjyzk,ysxgx,cpgbqsqx,ysdw;
		
		int num=25;
		int residue = (int)Math.ceil(TablePre1.rsAy.size()*TablePre1.rsQg4.size()*num/insertStep);
		for (Map<String, String> ay : TablePre1.rsAy) {
			for (Map<String, String> rsQg4 : TablePre1.rsQg4) {
				
				int i=num;
				while (i-->0) {
					if(Integer.parseInt(rsQg4.get("BM").substring(0, 2))>39) continue;
					qyjc = TablePre1.qyjc.get(rsQg4.get("BM").substring(0, 2));
					ajlb = dr.randomMapByList(TablePre1.rsAjlb);
					sjqk = dr.randomMapByList(TablePre1.rsSjqk);
					zzmm = dr.randomMapByList(TablePre1.rsZzmm);
					zw = dr.randomMapByList(TablePre1.rsZw);
					zy = dr.randomMapByList(TablePre1.rsZy);
					sjyzk = dr.randomMapByList(TablePre1.rsSjyzk);
					ysxgx = dr.randomMapByList(TablePre1.rsYsxgx);
					cpgbqsqx = dr.randomMapByList(TablePre1.rsCpgbqsqx);
					ysdw = dr.randomMapByList(TablePre1.rsYsdw);
							
					
					
					List<String> data = new ArrayList<String>();
					data.add(dr.bmsahByBm(qyjc,rsQg4.get("BM")));
					data.add(rsQg4.get("BM"));
					data.add(rsQg4.get("MC"));
					data.add(dr.randomInt(10, 120)+"");
					data.add(ay.get("BM"));
					data.add(ay.get("MC"));
					data.add(ajlb.get("BM"));
					data.add(ajlb.get("MC"));
					data.add(dr.randomDate2Dday(beginTime));
					data.add(dr.randomDate2DdayYN(beginTime));
					data.add(sjqk.get("BM"));
					data.add(sjqk.get("MC"));
					data.add(dr.randomDate2DdayYN(beginTime));
					data.add(zzmm.get("BM"));
					data.add(zzmm.get("MC"));
					data.add(zw.get("MC"));
					data.add(zy.get("BM"));
					data.add(zy.get("MC"));
					data.add(sjyzk.get("BM"));
					data.add(sjyzk.get("MC"));
					data.add(ysxgx.get("BM"));
					data.add(ysxgx.get("MC"));
					data.add(dr.randomDate2DdayYN(beginTime));
					data.add(dr.randomDate2DdayYN(beginTime));
					data.add(cpgbqsqx.get("BM"));
					data.add(cpgbqsqx.get("MC"));
					data.add(dr.randomDate2DdayYN(beginTime));
					data.add(dr.randomDate2DdayYN(beginTime));
					data.add(dr.randomDate2DdayYN(beginTime));
					data.add(dr.randomDate2DdayYN(beginTime));
					data.add(dr.randomDate2DdayYN(beginTime));
					data.add(ysdw.get("BM"));
					data.add(ysdw.get("MC"));
					
					dataLi.add(data);
					if(dataLi.size() >= insertStep) {
						cs.inBatch(TablePre1.insertBatch, dataLi);
						dataLi.clear();
						System.err.println("剩余批次 --------------------- ：   "+ --residue);
					}
				}
			}
		}
		cs.inBatch(TablePre1.insertBatch, dataLi);
		cs.close();
	}
}








