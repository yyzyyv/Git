package com.tables.owner;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;

import com.jdbc.CommSql;
import com.main.TableMain;
import com.main.TablePre2;
import com.model.DMB_DATA;
import com.util.DataRandom;

public class ZLFX_SJBD implements Callable<String>{

	String table = Thread.currentThread().getStackTrace()[1].getFileName().replace(".java", "");
	CommSql cs = new CommSql(TableMain.odb.getConn());
	DataRandom dr = new DataRandom();
	List<List<String>> li1 = new ArrayList<>(),
					   li2 = new ArrayList<>(),
					   li3 = new ArrayList<>(),
					   li4 = new ArrayList<>(),
					   li5 = new ArrayList<>(),
					   li6 = new ArrayList<>(),
					   li7 = new ArrayList<>(),
					   li8 = new ArrayList<>(),
					   li9 = new ArrayList<>(),
					   li10 = new ArrayList<>(),
					   li11 = new ArrayList<>(),
					   li12 = new ArrayList<>(),
					   li13 = new ArrayList<>(),
					   li14 = new ArrayList<>(),
					   li15 = new ArrayList<>(),
					   li16 = new ArrayList<>();
	
	int insertStep = 100001;
	
	public String call() throws Exception {

		System.out.println(Thread.currentThread().getName()+"  ------   开始");
		
		List<String> tb = new ArrayList<String>();
		tb.add("TYYW_ZJ_LAJD");		//2
		tb.add("TYYW_ZJ_FZXYR");		//2
		tb.add("TYYW_GS_SCQS");		//2
		tb.add("TYYW_GS_XYRQK");		//2
		tb.add("TYYW_ZJ_SCDB");		
		tb.add("TYYW_ZJ_FY");			
		tb.add("TYYW_ZJ_FH");			
		tb.add("TYYW_ZJ_BPZDBSSSC");
		tb.add("TYYW_GG_XYRJBXX");     //10
		tb.add("TYYW_GG_AJJBXX");		//10
		tb.add("TYYW_GS_SPHDJD");
		tb.add("TYYW_GS_ESSS");
		tb.add("TYYW_GS_ESKS");
		tb.add("TYYW_GS_FYJDZS");
		tb.add("TYYW_ZJ_ZCHDJD");
		tb.add("TYYW_ZJ_ZCJYQXYC");

		
		// 清空表
		for (String table : tb) {
			cs.truncate(table);	
		}

		t1();	
		
		// BMSAH 去重
		for (String table : tb) {
			cs.rmDup(table,"BMSAH");	
		}
		
		System.out.println(Thread.currentThread().getName()+"  ------   结束");
		return table;
	}
	private void t1() {
		
		String s1 = "INSERT INTO TYYW_ZJ_LAJD(BMSAH,GAJGZDLARQ,JDLX_DM,JDLX_MC,SFSC) VALUES (?,?,?,?,?)";   
		String s2 = "INSERT INTO TYYW_ZJ_FZXYR(XYRBH,BMSAH,FYRQ,FHRQ,SJRQ,FYJG_DM,FYJG_MC,FHJG_DM,FHJG_MC,SJCLJG_DM,SJCLJG_MC,SFLAJDDX,YDDBQX_DMS,YDDBQX_MCS,BBQX_DM,BBQX_MC,SCDB_ZXQK_DM,SCDB_ZXQK_MC,SCDBJDBGRQ,SCDBJDBGJG_DM,SCDBJDBGJG_MC,SCDBJDBGYY_DM,SCDBJDBGYY_MC,SFWJYTQDBDFZXYR,SFSC) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
		String s3 = "INSERT INTO TYYW_GS_SCQS(BMSAH,YSPJRQ,FYZZSLRQ,FYZZSCRQ,SJQK_DM,SJQK_MC,SJRQ,YSPJSXRQ,YCTCRQ,YCTCLY_DMS,YCTCLY_MCS,YCCBRQ,ECTCRQ,ECTCLY_DMS,ECTCLY_MCS,ECCBRQ,SFSC) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
		String s4 = "INSERT INTO TYYW_GS_XYRQK(SCQSZSFJZYLZX,SFLAJDDX,BMSAH,SJRQ,SJCLQK_DM,SJCLQK_MC,XYRBH,YSPJZM_AYDM,YSPJZM_AYMC,YSXGX_DM,YSXGX_MC,FTJBQSHJDQSRQ,CHQSRQ,CHQSYY_DM,CHQSYY_MC,CHQSHCLRQ,CHQSHCLJG_DM,CHQSHCLJG_MC,SXPJRQ,ESCPJG_DM,ESCPJG_MC,ESXGX_DM,ESXGX_MC,FHCSXGX_DM,FHCSXGX_MC,YSXGXXQ,SFSC) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
		String s5 = "INSERT INTO TYYW_ZJ_SCDB(BMSAH,SJRQ,SJCLJG_DM,SJCLJG_MC,SFBCCB,SFSC) VALUES (?,?,?,?,?,?)";
		String s6 = "INSERT INTO TYYW_ZJ_FY(BMSAH,FYRQ,FYJG_DM,FYJG_MC,SFSC) VALUES (?,?,?,?,?)";
		String s7 = "INSERT INTO TYYW_ZJ_FH(BMSAH,FHRQ,FHJG_DM,FHJG_MC,SFSC) VALUES (?,?,?,?,?)";
		String s8 = "INSERT INTO TYYW_ZJ_BPZDBSSSC(BMSAH,SJRQ,SJJG_DM,SJJG_MC,SFSC) VALUES (?,?,?,?,?)";
		String s9 = "INSERT INTO TYYW_GG_XYRJBXX(BMSAH,TYSAH,XYRBH,XM,XB_DM,XB_MC,ZASNL,CSRQ,CSD_MC,ZJLX_MC,ZJHM,MZ_DM,MZ_MC,GJ_DM,GJ_MC,HJSZD_MC,ZSD_MC,ZSDXXDZ,GZDWSZD_MC,GZDW,SF_MC,SJYZK_DM,SJYZK_MC,ZZMM_DM,ZZMM_MC,ZW,ZJ_MC,ZY_DM,ZY_MC,SFSC) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
		String s10 = "INSERT INTO TYYW_GG_AJJBXX(BMSAH,TYSAH,CBDW_BM,CBDW_MC,SLRQ,AJMC,AJLB_BM ,AJLB_MC,YSDW_DWDM,YSDW_DWMC,YSAY_AYDM,YSAY_AYMC,CBRGH,CBR,CBBM_BM,CBBM_MC,YJZT,CJSJ,ZHXGSJ,ZCJG_DWDM,ZCJG_DWMC,SFSC) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
		String s11 = "INSERT INTO TYYW_GS_SPHDJD(BMSAH,SMTCJZRQ,SPHDWFQX_DMS,SPHDWFQX_MCS,JZRQ,SFSC) VALUES (?,?,?,?,?,?)";
		String s12 = "INSERT INTO TYYW_GS_ESSS(BMSAH,ESCPSWHSDRQ,ESCPJG_DM,ESCPJG_MC,CTRQ,SFSC) VALUES (?,?,?,?,?,?)";
		String s13 = "INSERT INTO TYYW_GS_ESKS(BMSAH,ESCPSWSSDRQ,ESCPJG_DM,ESCPJG_MC,SFSC) VALUES (?,?,?,?,?)";
		String s14 = "INSERT INTO TYYW_GS_FYJDZS(BMSAH,CPWSSDRQ,SFSC) VALUES (?,?,?)";
		String s15 = "INSERT INTO TYYW_ZJ_ZCHDJD(BMSAH,SMTCJZRQ,ZCHDWFQX_DMS,ZCHDWFQX_MCS,ZCRQ,SFSC) VALUES (?,?,?,?,?,?)";
		String s16 = "INSERT INTO TYYW_ZJ_ZCJYQXYC(BMSAH,YCJYQXSPRQ,YCJYQXSPQK_DM,YCJYQXSPQK_MC,TQYQLX_DM,TQYQLX_MC,SFSC) VALUES (?,?,?,?,?,?,?)";
		
		List<DMB_DATA> QYBM_ = TablePre2.tree1.get("QYBM");
		List<DMB_DATA> AY_ = TablePre2.tree1.get("AY");
		int count = 1;
		int residue = (int)Math.ceil(QYBM_.size()*AY_.size()*count/insertStep);
		System.err.println("剩余批次 --------------------- ：   "+ --residue);
		int i=0;
		while (i++ <count) {
			for (DMB_DATA QYBM : QYBM_) {
				
				for (DMB_DATA AY : AY_) {
					
					toData(QYBM,AY);
					if(li10.size() >= insertStep) {
						cs.inBatch(s1, li1); li1.clear();
						cs.inBatch(s2, li2); li2.clear();
						cs.inBatch(s3, li3); li3.clear();
						cs.inBatch(s4, li4); li4.clear();
						cs.inBatch(s5, li5); li5.clear();
						cs.inBatch(s6, li6); li6.clear();
						cs.inBatch(s7, li7); li7.clear();
						cs.inBatch(s8, li8); li8.clear();
						cs.inBatch(s9, li9); li9.clear();
						cs.inBatch(s10, li10); li10.clear();
						cs.inBatch(s11, li11); li11.clear();
						cs.inBatch(s12, li12); li12.clear();
						cs.inBatch(s13, li13); li13.clear();
						cs.inBatch(s14, li14); li14.clear();
						cs.inBatch(s15, li15); li15.clear();
						cs.inBatch(s16, li16); li16.clear();
						System.err.println("剩余批次 --------------------- ：   "+ --residue);
					}
				}
			}
		}
		cs.inBatch(s1, li1); li1.clear();
		cs.inBatch(s2, li2); li2.clear();
		cs.inBatch(s3, li3); li3.clear();
		cs.inBatch(s4, li4); li4.clear();
		cs.inBatch(s5, li5); li5.clear();
		cs.inBatch(s6, li6); li6.clear();
		cs.inBatch(s7, li7); li7.clear();
		cs.inBatch(s8, li8); li8.clear();
		cs.inBatch(s9, li9); li9.clear();
		cs.inBatch(s10, li10); li10.clear();
		cs.inBatch(s11, li11); li11.clear();
		cs.inBatch(s12, li12); li12.clear();
		cs.inBatch(s13, li13); li13.clear();
		cs.inBatch(s14, li14); li14.clear();
		cs.inBatch(s15, li15); li15.clear();
		cs.inBatch(s16, li16); li16.clear();
		cs.close();
	}
	private void toData(DMB_DATA QYBM,DMB_DATA AY) {

		// 1、获取分类代码表
		List<DMB_DATA> SCDBJDBGYY_ = TablePre2.tree1.get("SCDBJDBGYY");
		List<DMB_DATA> SJYZK_ = TablePre2.tree1.get("SJYZK");
		List<DMB_DATA> YCTCLY_ = TablePre2.tree1.get("YCTCLY");
		List<DMB_DATA> ZCHDWFQX_ = TablePre2.tree1.get("ZCHDWFQX");
		List<DMB_DATA> BBQX_ = TablePre2.tree1.get("BBQX");
		List<DMB_DATA> CHQSYY_ = TablePre2.tree1.get("CHQSYY");
		List<DMB_DATA> ECTCLY_ = TablePre2.tree1.get("ECTCLY");
		List<DMB_DATA> SJJG_ = TablePre2.tree1.get("SJJG");
		List<DMB_DATA> SCDB_ZXQK_ = TablePre2.tree1.get("SCDB_ZXQK");
		List<DMB_DATA> TQYQLX_ = TablePre2.tree1.get("TQYQLX");
		List<DMB_DATA> CHQSHCLJG_ = TablePre2.tree1.get("CHQSHCLJG");
		List<DMB_DATA> ESXGX_ = TablePre2.tree1.get("ESXGX");
		List<DMB_DATA> ZY_ = TablePre2.tree1.get("ZY");
		List<DMB_DATA> ZZMM_ = TablePre2.tree1.get("ZZMM");
		List<DMB_DATA> ZCJG_ = TablePre2.tree1.get("ZCJG");
		List<DMB_DATA> FYJG_ = TablePre2.tree1.get("FYJG");
		List<DMB_DATA> SJCLJG_ = TablePre2.tree1.get("SJCLJG");
		List<DMB_DATA> SJQK_ = TablePre2.tree1.get("SJQK");
		List<DMB_DATA> YSXGX_ = TablePre2.tree1.get("YSXGX");
		List<DMB_DATA> FHCSXGX_ = TablePre2.tree1.get("FHCSXGX");
		List<DMB_DATA> JDLX_ = TablePre2.tree1.get("JDLX");
		List<DMB_DATA> SCDBJDBGJG_ = TablePre2.tree1.get("SCDBJDBGJG");
		List<DMB_DATA> FHJG_ = TablePre2.tree1.get("FHJG");
		List<DMB_DATA> ZW_ = TablePre2.tree1.get("ZW");
		List<DMB_DATA> SPHDWFQX_ = TablePre2.tree1.get("SPHDWFQX");
		List<DMB_DATA> ESCPJG_ = TablePre2.tree1.get("ESCPJG");
		
		
		// 2、获取随机对象代码
		DMB_DATA SCDBJDBGYY = dr.random(SCDBJDBGYY_);
		DMB_DATA SJYZK = dr.random(SJYZK_);
		DMB_DATA YCTCLY = dr.random(YCTCLY_);
		DMB_DATA ZCHDWFQX = dr.random(ZCHDWFQX_);
		DMB_DATA BBQX = dr.random(BBQX_);
		DMB_DATA CHQSYY = dr.random(CHQSYY_);
		DMB_DATA ECTCLY = dr.random(ECTCLY_);
		DMB_DATA SJJG = dr.random(SJJG_);
		DMB_DATA SCDB_ZXQK = dr.random(SCDB_ZXQK_);
		DMB_DATA TQYQLX = dr.random(TQYQLX_);
		DMB_DATA CHQSHCLJG = dr.random(CHQSHCLJG_);
		DMB_DATA ESXGX = dr.random(ESXGX_);
		DMB_DATA ZY = dr.random(ZY_);
		DMB_DATA ZZMM = dr.random(ZZMM_);
		DMB_DATA ZCJG = dr.random(ZCJG_);
		DMB_DATA FYJG = dr.random(FYJG_);
		DMB_DATA SJCLJG = dr.random(SJCLJG_);
		DMB_DATA SJQK = dr.random(SJQK_);
		DMB_DATA YSXGX = dr.random(YSXGX_);
		DMB_DATA FHCSXGX = dr.random(FHCSXGX_);
		DMB_DATA JDLX = dr.random(JDLX_);
		DMB_DATA SCDBJDBGJG = dr.random(SCDBJDBGJG_);
		DMB_DATA FHJG = dr.random(FHJG_);
		DMB_DATA ZW = dr.random(ZW_);
		DMB_DATA SPHDWFQX = dr.random(SPHDWFQX_);
		DMB_DATA ESCPJG = dr.random(ESCPJG_);
		
		Map<String, String> AJLB = dr.randomMapByList(TablePre2.DIM_AJLB);
		
		// 统一 key
		int xbbh = dr.randomInt(100, 999);
		String BMSAH = dr.bmsahByBm("鲁", QYBM.getBM());
		String TYSAH = "鲁"+QYBM.getBM()+"TYSAH"+dr.randomBh(3, 1, 1000);
		String XYRBH = dr.randomBh(4, 1, 9999);
		String XYRBH1 = dr.randomBh(15, 1, 999999999);
		String XM = dr.name();
		String ZJHM = dr.zjhm(QYBM.getBM(),xbbh);
		boolean xyrbh_df = dr.tf();
		
		List<String> l1 = new ArrayList<String>();
		l1.add(BMSAH);
		l1.add(dr.rq());
		l1.add(JDLX.getBM());
		l1.add(JDLX.getMC());
		l1.add(dr.yn());
		if(dr.tf()) 
			li1.add(l1);
		
		List<String> l2 = new ArrayList<String>();
		if(xyrbh_df) l2.add(XYRBH1); else l2.add("");
		l2.add(BMSAH);
		l2.add(dr.rq());
		l2.add(dr.rq());
		l2.add(dr.rq());
		l2.add(FYJG.getBM() );
		l2.add(FYJG.getMC());
		l2.add(FHJG.getBM() );
		l2.add(FHJG.getMC());
		l2.add(SJCLJG.getBM());
		l2.add(SJCLJG.getMC());
		l2.add(dr.yn());
		l2.add(BBQX.getBM());
		l2.add(BBQX.getMC());
		l2.add(BBQX.getBM());
		l2.add(BBQX.getMC());
		l2.add(SCDB_ZXQK.getBM());
		l2.add(SCDB_ZXQK.getMC());
		l2.add(dr.rq());
		l2.add(SCDBJDBGJG.getBM());
		l2.add(SCDBJDBGJG.getMC());
		l2.add(SCDBJDBGYY.getBM());
		l2.add(SCDBJDBGYY.getMC());
		l2.add(dr.yn());
		l2.add(dr.yn());
		if(dr.tf()) 
			li2.add(l2);
		
		List<String> l3 = new ArrayList<String>();
		l3.add(BMSAH);
		l3.add(dr.rq());
		l3.add(dr.rq());
		l3.add(dr.rq());
		l3.add(SJQK.getBM());
		l3.add(SJQK.getMC());
		l3.add(dr.rq());
		l3.add(dr.rq());
		l3.add(dr.rq());
		l3.add(YCTCLY.getBM());
		l3.add(YCTCLY.getMC());
		l3.add(dr.rq());
		l3.add(dr.rq());
		l3.add(ECTCLY.getBM());
		l3.add(ECTCLY.getMC());
		l3.add(dr.rq());
		l3.add(dr.yn());
		if(dr.tf()) 
			li3.add(l3);
		
		List<String> l4 = new ArrayList<String>();
		l4.add("Y");
		l4.add(dr.yn());
		l4.add(BMSAH);
		l4.add(dr.rq());
		l4.add(SJQK.getBM());
		l4.add(SJQK.getMC());
		if(!xyrbh_df) l4.add(XYRBH1); else l4.add("");
		l4.add(AY.getBM());
		l4.add(AY.getMC());
		l4.add(YSXGX.getBM());
		l4.add(YSXGX.getMC());
		l4.add(dr.rq());
		l4.add(dr.rq());
		l4.add(CHQSYY.getBM());
		l4.add(CHQSYY.getMC());
		l4.add(dr.rq());
		l4.add(CHQSHCLJG.getBM());
		l4.add(CHQSHCLJG.getMC());
		l4.add(dr.rq());
		l4.add(ESCPJG.getBM());
		l4.add(ESCPJG.getMC());
		l4.add(ESXGX.getBM());
		l4.add(ESXGX.getMC());
		l4.add(FHCSXGX.getBM());
		l4.add(FHCSXGX.getMC());
		l4.add(dr.rq());
		l4.add(dr.yn());
		if(dr.tf()) 
			li4.add(l4);
		
		List<String> l5 = new ArrayList<String>();
		l5.add(BMSAH);
		l5.add(dr.rq());
		l5.add(SJCLJG.getBM());
		l5.add(SJCLJG.getMC());
		l5.add(dr.yn());
		l5.add(dr.yn());
		if(dr.tf() && dr.tf()) 
			li5.add(l5);
		
		List<String> l6 = new ArrayList<String>();
		l6.add(BMSAH);
		l6.add(dr.rq());
		l6.add(FYJG.getBM() );
		l6.add(FYJG.getMC());
		l6.add(dr.yn());
		if(dr.tf() && dr.tf()) 
			li6.add(l6);
		
		List<String> l7 = new ArrayList<String>();
		l7.add(BMSAH);
		l7.add(dr.rq());
		l7.add(FHJG.getBM());
		l7.add(FHJG.getMC());
		l7.add(dr.yn());
		if(dr.tf() && dr.tf()) 
			li7.add(l7);
		
		List<String> l8 = new ArrayList<String>();
		l8.add(BMSAH);
		l8.add(dr.rq());
		l8.add(SJJG.getBM() );
		l8.add(SJJG.getMC());
		l8.add(dr.yn());
		if(dr.tf() && dr.tf()) 
			li8.add(l8);

		List<String> l9 = new ArrayList<String>();
		l9.add(BMSAH);
		l9.add(TYSAH);
		l9.add(XYRBH1);
		l9.add(XM);
		l9.add(xbbh%2+"");
		l9.add(dr.xbmc(xbbh));
		l9.add(dr.randomInt2Str(13, 120));
		l9.add(dr.rq());
		l9.add("");
		l9.add("");
		l9.add(ZJHM);
		l9.add("");
		l9.add("");
		l9.add("");
		l9.add("");
		l9.add("");
		l9.add("");
		l9.add("");
		l9.add("");
		l9.add("");
		l9.add("");
		l9.add(SJYZK.getBM());
		l9.add(SJYZK.getMC());
		l9.add(ZZMM.getBM());
		l9.add(ZZMM.getMC());
		l9.add(ZW.getMC());
		l9.add("");
		l9.add(ZY.getBM());
		l9.add(ZY.getMC());
		l9.add(dr.yn());
		li9.add(l9);
		
		List<String> l10 = new ArrayList<String>();
		l10.add(BMSAH);
		l10.add(TYSAH);
		l10.add(QYBM.getBM());
		l10.add(QYBM.getMC());
		l10.add(dr.rq());
		l10.add(XM+"犯"+AY.getMC());
		l10.add(AJLB.get("AJLBBM"));
		l10.add(AJLB.get("AJLBMC"));
		l10.add(QYBM.getBM());
		l10.add(QYBM.getMC());
		l10.add(AY.getBM());
		l10.add(AY.getMC());
		l10.add(XYRBH);
		l10.add(XM);
		l10.add(QYBM.getBM().substring(0, 4));
		l10.add(QYBM.getMC());
		l10.add(dr.randomInt2Str(0, 2));
		l10.add(dr.rq());
		l10.add(dr.rq());
		l10.add(ZCJG.getBM());
		l10.add(ZCJG.getMC());
		l10.add(dr.yn());
		li10.add(l10);
		
		List<String> l11 = new ArrayList<String>();
		l11.add(BMSAH);
		l11.add(dr.rq());
		l11.add(SPHDWFQX.getBM());
		l11.add(SPHDWFQX.getMC());
		l11.add(dr.rq());
		l11.add(dr.yn());
		if(dr.tf() && dr.tf()) 
			li11.add(l11);
		
		List<String> l12 = new ArrayList<String>();
		l12.add(BMSAH);
		l12.add(dr.rq());
		l12.add(ESCPJG.getBM());
		l12.add(ESCPJG.getMC());
		l12.add(dr.rq());
		l12.add(dr.yn());
		if(dr.tf() && dr.tf()) 
			li12.add(l12);
		
		List<String> l13 = new ArrayList<String>();
		l13.add(BMSAH);
		l13.add(dr.rq());
		l13.add(ESCPJG.getBM());
		l13.add(ESCPJG.getMC());
		l13.add(dr.yn());
		if(dr.tf() && dr.tf()) 
			li13.add(l13);
		
		List<String> l14 = new ArrayList<String>();
		l14.add(BMSAH);
		l14.add(dr.rq());
		l14.add(dr.yn());
		if(dr.tf() && dr.tf()) 
			li14.add(l14);
		
		List<String> l15 = new ArrayList<String>();
		l15.add(BMSAH);
		l15.add(dr.rq());
		l15.add(ZCHDWFQX.getBM());
		l15.add(ZCHDWFQX.getMC());
		l15.add(dr.rq());
		l15.add(dr.yn());
		if(dr.tf() && dr.tf()) 
			li15.add(l15);
		
		List<String> l16 = new ArrayList<String>();
		l16.add(BMSAH);
		l16.add(dr.rq());
		l16.add("");
		l16.add("");
		l16.add(TQYQLX.getBM());
		l16.add(TQYQLX.getMC());
		l16.add(dr.yn());
		if(dr.tf() && dr.tf()) 
			li16.add(l16);
	}
}








