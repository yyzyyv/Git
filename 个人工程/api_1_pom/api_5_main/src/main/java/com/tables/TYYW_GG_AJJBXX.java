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

public class TYYW_GG_AJJBXX implements Callable<String>{

	String table = Thread.currentThread().getStackTrace()[1].getFileName().replace(".java", "");
	CommSql cs = new CommSql(TableMain.odb.getConn());
	DataRandom dr = new DataRandom();
	List<List<String>> dataLi = new ArrayList<>();
	StringBuffer insertAll = new StringBuffer("INSERT ALL ");
	
	String beginTime = "2020-01-01";	// 起始时间范围
	int insertStep = 50;
	int selectStep = 10000;

	public String call() throws Exception {

		System.out.println(Thread.currentThread().getName()+"  ------   开始");
		
		cs.truncate(table);	// 清空表
//		batchInsert();		
		batchInsertByBmsah();	// 根据  BASE_ZTFX_AJXX  部门受案号，批量插入
		
		System.out.println(Thread.currentThread().getName()+"  ------   结束");
		return table;
	}
	
// 根据  BASE_ZTFX_AJXX 部门受案号批量插入
	public void batchInsertByBmsah() throws SQLException {
	
		int size = cs.countTable("BASE_ZTFX_AJXX");
		System.out.println("------------          共   "+size+"  条数据      --------------");
		int start=1; // 2
		int residue = (int)Math.ceil(size/insertStep);
		int count=0;
		while (start < size) {
		
			StringBuffer sql = new StringBuffer();
			sql.append("SELECT * FROM (SELECT ROWNUM ID ,BMSAH,CBDW_BM,CBDW_MC FROM BASE_ZTFX_AJXX) ");
			sql.append("WHERE ID BETWEEN "+start+" AND "+(start+selectStep));	// 2
			start += selectStep+1;
			List<Map<String, String>> rsLi = cs.queryListMap(sql.toString());
			
			String bmsah,bm,mc;
			Map<String, String> ay,ajlb;
			
			for (Map<String, String> rs : rsLi) {
				
				bmsah = rs.get("BMSAH");
				bm = rs.get("CBDW_BM");
				mc = rs.get("CBDW_MC");
				ay = dr.randomMapByList(TablePre1.rsAy);
				ajlb = dr.randomMapByList(TablePre1.rsAjlb);
				
				insertAll.append(" INTO "+table+TablePre1.fields+" VALUES ( ")
				.append(" '"+bmsah+"'")
				.append(" ,'"+dr.randomBh(10, 0, 100)+"'")
				.append(" ,'"+dr.randomYN()+"'")
				.append(" ,'"+dr.randomYN()+"'")
				.append(" ,'"+bm+"'")
				.append(" ,'"+mc+"'")
				.append(" ,'"+bm+"'")
				.append(" ,'"+bm+"'")
				.append(" ,TO_DATE('"+dr.randomDate2Dday(beginTime)+"','yyyy-MM-dd')")
				.append(" ,TO_DATE('"+dr.randomDate2Dday(beginTime)+"','yyyy-MM-dd')")
				.append(" ,TO_DATE('"+dr.randomDate2Dday(beginTime)+"','yyyy-MM-dd')")
				.append(" ,'"+ay.get("MC")+"'")
				.append(" ,'"+ajlb.get("BM")+"'")
				.append(" ,'"+ajlb.get("MC")+"'")
				.append(" ,'"+bm+"'")
				.append(" ,'"+mc+"'")
				.append(" ,'"+bm+"'")
				.append(" ,'"+mc+"'")
				.append(" ,'"+bmsah+"'")
				.append(" ,'"+ay.get("BM")+"'")
				.append(" ,'"+ay.get("MC")+"'")
				.append(" ,'"+ay.get("MC")+"'")
				.append(" ,'"+dr.randomBh(4,0, 100)+"'")
				.append(" ,'"+dr.name()+"'")
				.append(" ,'"+dr.randomBh(4,0, 100)+"'")
				.append(" ,'"+mc+"'")
				.append(" ,'"+dr.randomInt(0, 3)+"'")
				.append(" ,'"+dr.randomYN()+"'")
				.append(" ,'"+dr.randomYN()+"'")
				.append(" ,'"+ay.get("MC")+"'")
				.append(" ,TO_DATE('"+dr.randomDate2Dday(beginTime)+"','yyyy-MM-dd')")
				.append(" ,TO_DATE('"+dr.randomDate2Dday(beginTime)+"','yyyy-MM-dd')")
				.append(" ,'"+dr.randomBh(4,0, 100)+"'")
				.append(" ,'"+dr.name()+"'")
				.append(" ,'"+ay.get("MC")+"'")
				.append(" ,'"+ay.get("MC")+"'")
				.append(" ,TO_DATE('"+dr.randomDate2Dday(beginTime)+"','yyyy-MM-dd')")
				.append(" ,'"+dr.randomInt(0, 100)+"'")
				.append(" ,TO_DATE('"+dr.randomDate2Dday(beginTime)+"','yyyy-MM-dd')")
				.append(" ,TO_DATE('"+dr.randomDate2Dday(beginTime)+"','yyyy-MM-dd')")
				.append(" ,'"+dr.randomInt(0, 2)+"'")
				.append(" ,'"+dr.randomInt(0, 2)+"'")
				.append(" ,'"+dr.randomInt(0, 9)+"'")
				.append(" ,'"+dr.randomInt(1, 99)+"'")
				.append(" ,'"+dr.randomInt(1, 9)+"'")
				.append(" ,'"+dr.randomYN()+"'")
				.append(" ,'"+dr.randomYN()+"'")
				.append(" ,'"+ay.get("BM")+"'")
				.append(" ,'"+ay.get("MC")+"'")
				.append(" ,'"+dr.randomYN()+"'")
				.append(" ,'"+ay.get("BM")+"'")
				.append(" ,'"+ay.get("MC")+"'")
				.append(" ,'"+ay.get("BM")+"'")
				.append(" ,'"+ay.get("MC")+"'")
				.append(" ,'"+ay.get("MC")+"'")
				.append(" ,'"+ajlb.get("BM")+"'")
				.append(" ,'"+ajlb.get("MC")+"'")
				.append(" ,'"+dr.randomYN()+"'")
				.append(" ,'"+ay.get("MC")+"'")
				.append(" ,'"+ay.get("BM")+"'")
				.append(" ,'"+ay.get("BM")+"'")
				.append(" ,'"+ay.get("MC")+"'")
				.append(" ,'"+dr.randomInt(0, 9)+"'")
				.append(" ,'"+dr.randomInt(0, 9)+"'")
				.append(" ,'"+dr.randomInt(0, 9)+"'")
				.append(" ,'"+dr.randomInt(0, 9)+"'")
				.append(" ,'"+dr.randomInt(0, 9)+"'")
				.append(" ,'"+dr.randomInt(0, 9)+"'")
				.append(" ,'"+ay.get("MC")+"'")
				.append(" ,'"+ay.get("BM")+"'");
				insertAll.append(") ");

				if(count++ >= insertStep) {
					insertAll.append(" SELECT 1 FROM DUAL ");
					cs.execute(insertAll.toString());
					insertAll.setLength(0);
					insertAll.append("INSERT ALL ");
					System.err.println("剩余批次 --------------------- ：   "+ --residue);
					count=0;
				}
			}
		}
		cs.execute(insertAll.toString());
		cs.close();
	}
	
//	批量插入
	public void batchInsert() throws SQLException {
	
		String qyjc="";
		String bmsah="";
		Map<String, String> ajlb;
		
		int residue = (int)Math.ceil(TablePre1.rsAy.size()/insertStep);
		for (Map<String, String> ay : TablePre1.rsAy) {
			for (Map<String, String> rsQg4 : TablePre1.rsQg4) {
				
				bmsah= dr.bmsahByBm(qyjc,rsQg4.get("BM"));
				qyjc = TablePre1.qyjc.get(rsQg4.get("BM").substring(0, 2));
				ajlb = dr.randomMapByList(TablePre1.rsAjlb);
				
				List<String> data = new ArrayList<String>();
				data.add(bmsah);
				data.add(bmsah);
				data.add(dr.randomYN());
				data.add(dr.randomYN());
				data.add(rsQg4.get("BM"));
				data.add(rsQg4.get("MC"));
				data.add(rsQg4.get("BM"));
				data.add(rsQg4.get("BM"));
				data.add(dr.randomDate2Dday(beginTime));
				data.add(dr.randomDate2Dday(beginTime));
				data.add(dr.randomDate2Dday(beginTime));
				data.add(ay.get("MC"));
				data.add(ajlb.get("BM"));
				data.add(ajlb.get("MC"));
				data.add(rsQg4.get("BM"));
				data.add(rsQg4.get("MC"));
				data.add(rsQg4.get("BM"));
				data.add(rsQg4.get("MC"));
				data.add(bmsah);
				data.add(ay.get("BM"));
				data.add(ay.get("MC"));
				data.add(ay.get("MC"));
				data.add(dr.randomBh(10,0, 100));
				data.add(dr.name());
				data.add(rsQg4.get("BM"));
				data.add(rsQg4.get("MC"));
				data.add(dr.randomInt(0, 3)+"");
				data.add(dr.randomYN());
				data.add(dr.randomYN());
				data.add(ay.get("MC"));
				data.add(dr.randomDate2Dday(beginTime));
				data.add(dr.randomDate2Dday(beginTime));
				data.add(dr.randomBh(10,0, 100));
				data.add(dr.name());
				data.add(ay.get("MC"));
				data.add(ay.get("MC"));
				data.add(dr.randomDate2Dday(beginTime));
				data.add(dr.randomInt(0, 100)+"");
				data.add(dr.randomDate2Dday(beginTime));
				data.add(dr.randomDate2Dday(beginTime));
				data.add(dr.randomInt(0, 2)+"");
				data.add(dr.randomInt(0, 2)+"");
				data.add(dr.randomInt(0, 10)+"");
				data.add(dr.randomInt(1, 99)+"");
				data.add(dr.randomInt(1, 10)+"");
				data.add(ay.get("BM"));
				data.add(dr.randomYN());
				data.add(ay.get("BM"));
				data.add(ay.get("MC"));
				data.add(dr.randomYN());
				data.add(ay.get("BM"));
				data.add(ay.get("MC"));
				data.add(ay.get("MC"));
				data.add(ay.get("MC"));
				data.add(ay.get("MC"));
				data.add(ajlb.get("BM"));
				data.add(ajlb.get("MC"));
				data.add(dr.randomYN());
				data.add(ay.get("MC"));
				data.add(ay.get("BM"));
				data.add(ay.get("BM"));
				data.add(ay.get("MC"));
				data.add(ay.get("BM"));
				data.add(ay.get("BM"));
				data.add(ay.get("BM"));
				data.add(ay.get("BM"));
				data.add(ay.get("BM"));
				data.add(ay.get("BM"));
				data.add(ay.get("MC"));
				data.add(ay.get("BM"));

				dataLi.add(data);
				if(dataLi.size() >= insertStep) {
					cs.inBatch(TablePre1.insertBatch, dataLi);
					dataLi.clear();
				}
			}
			System.err.println("剩余批次 --------------------- ：   "+ --residue);
		}
		cs.inBatch(TablePre1.insertBatch, dataLi);
		cs.close();
	}
}








