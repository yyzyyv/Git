package com.main;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;
import com.jdbc.OracleDB;
import com.tables.*;
import com.tables.owner.ZLFX_SJBD;

public class TableMain {
	
	public static OracleDB odb = new OracleDB();
	public static void main(String[] args) throws Exception{
		
		TableMain tm = new TableMain();
//		tm.t1();
//		tm.t2();
		tm.t3();
	}
	
	public void t1() throws Exception {

		TablePre1 tp = new TablePre1();
		
		tp.BASE_ZTFX_AJXX();	new BASE_ZTFX_AJXX().call(); 
		tp.BASE_ZTFX_WJ_AJXX();	new BASE_ZTFX_WJ_AJXX().call(); 
//		tp.TYYW_GG_AJJBXX();	new TYYW_GG_AJJBXX().call();  
//		tp.DM_ZTFX_AJXX();		new DM_ZTFX_AJXX().call(); 
//		tp.SAS_ZTFX_AJXX();		new SAS_ZTFX_AJXX().call(); 
//		tp.SAS_ZTFX_AJXX();		new SAS_ZTFX_AJXX().call(); 
		odb.connFree();
	}
	public void t2() throws Exception {

		TablePre1 tp = new TablePre1();
		ExecutorService executorService = Executors.newFixedThreadPool(10);
		List<FutureTask<String>> taskList = new ArrayList<FutureTask<String>>();
		FutureTask<String> futureTask;
		
		//TODO table代码表初始化 + table 多线程
		tp.BASE_ZTFX_AJXX();	futureTask = new FutureTask<String>(new BASE_ZTFX_AJXX()); 
//		tp.TYYW_GG_AJJBXX();	futureTask = new FutureTask<String>(new TYYW_GG_AJJBXX()); 
//		tp.DM_ZTFX_AJXX();		futureTask = new FutureTask<String>(new DM_ZTFX_AJXX()); 
//		tp.SAS_ZTFX_AJXX();		futureTask = new FutureTask<String>(new SAS_ZTFX_AJXX()); 
//		tp.SAS_ZTFX_AJXX();		futureTask = new FutureTask<String>(new SAS_ZTFX_AJXX()); 
		
		taskList.add(futureTask);
		executorService.submit(futureTask);
		
		String tableName = null;
		for (FutureTask<String> task : taskList) {
			tableName = task.get();
		}
		executorService.shutdown();
		odb.connFree();
		System.out.println("****  "+tableName+"    ******  OK  ****");
	}
	public void t3() throws Exception {

		TablePre2 tp = new TablePre2();
		
		tp.ZLFX_SJBD(); new ZLFX_SJBD().call(); 
		
		odb.connFree();
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}





