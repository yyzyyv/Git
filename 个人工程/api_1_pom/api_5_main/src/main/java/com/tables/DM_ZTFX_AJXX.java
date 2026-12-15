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

public class DM_ZTFX_AJXX implements Callable<String>{

	String table = Thread.currentThread().getStackTrace()[1].getFileName().replace(".java", "");
	CommSql cs = new CommSql(TableMain.odb.getConn());
	DataRandom dr = new DataRandom();
	List<List<String>> dataLi = new ArrayList<>();
	
	String beginTime = "2018-01-01";	// 起始时间范围
	int insertStep = 100001;
	
	public String call() throws Exception {

		System.out.println(Thread.currentThread().getName()+"  ------   开始");
		
		cs.truncate(table);	// 清空表
		batchInsert();		
		
		System.out.println(Thread.currentThread().getName()+"  ------   结束");
		return table;
	}
//	批量插入
	public void batchInsert() throws SQLException {
	
		int residue = (int)Math.ceil(TablePre1.rsAy.size()*TablePre1.rsQg4.size()*5/insertStep);
		for (Map<String, String> ay : TablePre1.rsAy) {
			for (Map<String, String> rsQg4 : TablePre1.rsQg4) {
				int i=5;
				while (i-- >0) {
					List<String> data = new ArrayList<String>();
					data.add(dr.randomDate2Dday(beginTime));
					data.add(rsQg4.get("BM"));
					data.add(ay.get("BM"));
					data.add(dr.randomInt2Str(0, 1000));
					data.add(dr.randomInt2Str(0, 1000));
					data.add(dr.randomInt2Str(0, 1000));
					data.add(dr.randomInt2Str(0, 1000));
					data.add(dr.randomInt2Str(0, 1000));
					data.add(dr.randomInt2Str(0, 1000));
					data.add(dr.randomInt2Str(0, 1000));
					data.add(dr.randomInt2Str(0, 1000));
					data.add(dr.randomInt2Str(0, 1000));
					data.add(dr.randomInt2Str(0, 1000));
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








