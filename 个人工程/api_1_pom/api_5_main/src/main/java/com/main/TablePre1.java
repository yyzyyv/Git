package com.main;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import com.jdbc.CommPool;
import com.util.DataRandom;

public class TablePre1 {
	
	DataRandom dr;
	Map<String, String> map = new HashMap<String, String>();
	public static List<Map<String, String>> rsAy;
	public static List<Map<String, String>> rsQg4;
	public static List<Map<String, String>> rsAjlb;
	public static List<Map<String, String>> rsSjqk;
	public static List<Map<String, String>> rsZzmm;
	public static List<Map<String, String>> rsZw;
	public static List<Map<String, String>> rsZy;
	public static List<Map<String, String>> rsSjyzk;
	public static List<Map<String, String>> rsYsxgx;
	public static List<Map<String, String>> rsCpgbqsqx;
	public static List<Map<String, String>> rsKpi_type;
	public static List<Map<String, String>> rsSjcljg;
	public static List<Map<String, String>> rsYsdw;
	
	public static Map<String, String> qyjc = new HashMap<String, String>();
	public static String insertBatch;
	public static String fields;


	public void BASE_TYYW_BQS_AJXX() throws Exception {

		String table = Thread.currentThread().getStackTrace()[1].getMethodName();
		System.err.println("批量处理前，准备条件数据      "+table);
		
		StringBuffer sql = new StringBuffer();
		sql.append("INSERT INTO "+table)
		.append("( BMSAH,SAJE,YCYCRQ,YCTCRQ,YCCBRQ,ECYCRQ,ECTCRQ,ECCBRQ,SCPYRQ,SJRQ,SJQK_DM,SJQK_MC,SDAY_AYDM,SDAY_AYMC,")
		.append("SDSE,XSHJLB_MC,THGAJGJYCXZCRQ,THZZBMJYCARQ,YSDWCHRQ,GBSSRDFZSS,SFGBQSDX,BYTQKSRQ,YSPJRQ,YSPJSXRQ,BQSJDRQ,")
		.append("TQKSRQ,ESCPRQ,ESCPJG_MC,ESCPJG_DM,KSTCKSRQ,ZCKSRQ,CHKSRQ,KSESCPRQ,KSESCPJG_DM,KSESCPJG_MC,FYTYCHKSRQ,")
		.append("ZSTQKSRQ,SCJG_DM,SCJG_MC,ZSCPRQ,ZSCPJG_DM,ZSCPJG_MC,TQFYFHRQ,FYFHRQ,FYFHJG_DM,FYFHJG_MC,YSCPSWH,SFFDMSSS,")
		.append("CPGBQSQX_DMS,CPGBQSQX_MCS,CXTQHYRQ,CTRQ,WHJJSS,SPJDCXKS_SJRQ,TSCX_DM,TSCX_MC,SOURCE,UPDATE_TIME,SFYWCNBHR,")
		.append("ZHXGSJ,CJSJ,CPWSSDRQ,SFSYMSWFSDAJ,TCKSRQ,CDFHCSRQ,FHCSLX_DM,FHCSLX_MC,TQKSLYY_MC,TQKSLYY_DM,TQKSLY_DM,TQKSLY_MC,")
		.append("ZCTQKSRQ,AJLY_DM,AJLY_MC,ZCTCKSRQ,ZCTCKSLIY_DM,ZCTCKSLIY_MC,ZCTCKSLAY_DM,ZCTCKSLAY_MC,YSFY,TCKSJCY_DWDM,TCKSJCY_DWMC,")
		.append("ESFY,ZCSXCPFY,TQKSJCY_DWMC,BYCHKSRQ,ZCTCKSLY_DM,ZCTCKSLY_MC,ZSCDQK_MC,ZSCDQK_DM,SFSJYYQCHKS,JSKSFYZJCXSLRQ ) ")
		.append("VALUES ( ?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,")
		.append("?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,? )");
		insertBatch = sql.toString();
		
		CommPool conn = TableMain.odb.getConn();
		sql.setLength(0);
		sql.append("SELECT BM,MC FROM TJFX_DMB WHERE LB='SJCLJG'");
		rsSjcljg = conn.queryListMap(sql.toString());

		conn.close();
	}
	
	public void BASE_TYYW_BB_AJXX() throws Exception {

		String table = Thread.currentThread().getStackTrace()[1].getMethodName();
		System.err.println("批量处理前，准备条件数据      "+table);
		
		StringBuffer sql = new StringBuffer();
		sql.append("INSERT INTO "+table)
		.append("( BMSAH,TYSAH,SJRQ,SJCLJG_DM,SJCLJG_MC,SDAY_AYDM,SDAY_AYMC,JDLX_MC,YQGAJGSMLALYRQ,GAJGZDLARQ,TZGAJGLARQ,LAGAJGZDCARQ,")
		.append("LATZGACARQ,JYYSRQ,XZZFJGYSRQ,TCJYRQ,ZZBMCLRQ,ZZBMCLQK_MC,FYRQ,FYJG_DM,FYJG_MC,FHRQ,FHJG_DM,FHJG_MC,ZCHDWFQX_MCS,YQZCJGSMLYRQ,")
		.append("SMTCJZRQ,HFRQ,ZCRQ,AJLY_MC,SFYWCNBHR,CJSJ,ZHXGSJ,SCDBJDBGJG_DM,SCDBJDBGJG_MC,SJJG_MC,SJJG_DM,SCDBJDBGYY_MC,SCDBJDBGYY_DM ) ")
		.append("VALUES ")
		.append("( ?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,? )");
		insertBatch = sql.toString();
		
		CommPool conn = TableMain.odb.getConn();
		sql.setLength(0);
		sql.append("SELECT BM,MC FROM TJFX_DMB WHERE LB='SJCLJG'");
		rsSjcljg = conn.queryListMap(sql.toString());

		conn.close();
	}
	
	public void BASE_TYYW_AS_AJXX() throws Exception {

		String table = Thread.currentThread().getStackTrace()[1].getMethodName();
		System.err.println("批量处理前，准备条件数据      "+table);
		
		StringBuffer sql = new StringBuffer();
		sql.append("INSERT INTO "+table)
		.append("( BMSAH,SLRQ,SJQK_DM,SJQK_MC,AJLB_BM,AJLB_MC,YSAY_AYDM,YSAY_AYMC,CBDW_BM,CBDW_MC,CBR,CBBM_BM,CBBM_MC,BMMC,ZCJG_DWMC,YSDW_DWMC ) ")
		.append("VALUES ")
		.append("( ?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,? )");
		insertBatch = sql.toString();
	}
	
	public void SAS_ZTFX_AJXX() throws Exception {

		String table = Thread.currentThread().getStackTrace()[1].getMethodName();
		System.err.println("批量处理前，准备条件数据      "+table);
		
		CommPool conn = TableMain.odb.getConn();
		StringBuffer sql = new StringBuffer();
		sql.append("INSERT INTO "+table)
		.append("( BMSAH,CBDW_BM,NL,CBDW_MC,YSAY_AYDM,YSAY_AYMC,SLRQ,KPI_TYPE,SJQK_DM,SJQK_MC,ZZMM_DM,ZZMM_MC,")
		.append("ZW,ZY_DM,ZY_MC,SJYZK_DM,SJYZK_MC,YSXGX_DM,YSXGX_MC,YSXGXXQ,YSPJRQ,CPGBQSQX_DMS,CPGBQSQX_MCS,")
		.append("YSPJSXRQ,LATZGACARQ,LAGAJGZDCARQ,GAJGZDLARQ,TZGAJGLARQ ) ")
		.append("VALUES ")
		.append("( ?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,? )");
		insertBatch = sql.toString();
		
		sql.setLength(0);
		sql.append("SELECT BM,MC FROM TJFX_DMB WHERE LB='KPI_TYPE'");
		rsKpi_type = conn.queryListMap(sql.toString());
		conn.close();
	}
	
	public void DM_ZTFX_AJXX() throws Exception {

		String table = Thread.currentThread().getStackTrace()[1].getMethodName();
		System.err.println("批量处理前，准备条件数据      "+table);
		
		CommPool conn = TableMain.odb.getConn();
		StringBuffer sql = new StringBuffer();
		sql.append("INSERT INTO "+table);
		sql.append("( SLRQ,CBDW_BM,YSAY_AYDM,PBRS,QSRS,BBRS,BQSRS,SLAJS,QSAJS,BQSAJS,TQJRAJS,JDLAJS,JDCAJS ) ");
		sql.append("VALUES ");
		sql.append("( ?,?,?,?,?,?,?,?,?,?,?,?,? )");
		insertBatch = sql.toString();
		
		sql.setLength(0);
		sql.append("SELECT DISTINCT ORG_LEV4_CODE BM,ORG_LEV4_NAME MC FROM DIM_ORGNAZITION_QG ");
		rsQg4 = conn.queryListMap(sql.toString());
		
		sql.setLength(0);
		sql.append("SELECT DISTINCT DM3 BM,MC3 MC FROM DIM_AY");
		rsAy = conn.queryListMap(sql.toString());
		conn.close();
	}
	public void BASE_ZTFX_WJ_AJXX() throws Exception {

		BASE_ZTFX_AJXX();

		String table = Thread.currentThread().getStackTrace()[1].getMethodName();
		System.err.println("批量处理前，准备条件数据      "+table);
		
		StringBuffer sql = new StringBuffer();
		sql.append("INSERT INTO "+table+" ( ");
		sql.append("BMSAH,CBDW_BM,CBDW_MC,NL,YSAY_AYDM,YSAY_AYMC,AJLB_BM,AJLB_MC,SLRQ,SJRQ,SJQK_DM,SJQK_MC,JRZCRQ, ");
		sql.append("ZZMM_DM,ZZMM_MC,ZW,ZY_DM,ZY_MC,SJYZK_DM,SJYZK_MC,YSXGX_DM,YSXGX_MC,YSXGXXQ,YSPJRQ,CPGBQSQX_DMS, ");
		sql.append("CPGBQSQX_MCS,YSPJSXRQ,LATZGACARQ,LAGAJGZDCARQ,GAJGZDLARQ,TZGAJGLARQ,YSDW_DWDM,YSDW_DWMC ");
		sql.append(") VALUES ( ");
		sql.append("?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,? ");
		sql.append(")");
		insertBatch = sql.toString();
		
		
	}
	public void BASE_ZTFX_AJXX() throws Exception {

		String table = Thread.currentThread().getStackTrace()[1].getMethodName();
		System.err.println("批量处理前，准备条件数据      "+table);
		
		CommPool conn = TableMain.odb.getConn();
		StringBuffer sql = new StringBuffer();
		sql.append("INSERT INTO "+table+" ( ");
		sql.append("BMSAH,CBDW_BM,CBDW_MC,NL,YSAY_AYDM,YSAY_AYMC,AJLB_BM,AJLB_MC,SLRQ,SJRQ,SJQK_DM,SJQK_MC,JRZCRQ, ");
		sql.append("ZZMM_DM,ZZMM_MC,ZW,ZY_DM,ZY_MC,SJYZK_DM,SJYZK_MC,YSXGX_DM,YSXGX_MC,YSXGXXQ,YSPJRQ,CPGBQSQX_DMS, ");
		sql.append("CPGBQSQX_MCS,YSPJSXRQ,LATZGACARQ,LAGAJGZDCARQ,GAJGZDLARQ,TZGAJGLARQ,YSDW_DWDM,YSDW_DWMC ");
		sql.append(") VALUES ( ");
		sql.append("?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,? ");
		sql.append(")");
		insertBatch = sql.toString();
		
//		sql.append("SELECT DISTINCT ORG_LEV2_CODE BM,ORG_LEV2_NAME MC FROM DIM_ORGNAZITION_QG ");
//		sql.append("UNION ALL	SELECT DISTINCT ORG_LEV3_CODE BM,ORG_LEV3_NAME MC FROM DIM_ORGNAZITION_QG ");
//		sql.append("UNION ALL	SELECT DISTINCT ORG_LEV4_CODE BM,ORG_LEV4_NAME MC FROM DIM_ORGNAZITION_QG ");
		sql.setLength(0);
		sql.append("SELECT DISTINCT ORG_LEV4_CODE BM,ORG_LEV4_NAME MC FROM DIM_ORGNAZITION_QG WHERE ORG_LEV4_CODE LIKE '37%' ");
		rsQg4 = conn.queryListMap(sql.toString());
		
		sql.setLength(0);
		sql.append("SELECT DISTINCT DM3 BM,MC3 MC FROM DIM_AY");
		rsAy = conn.queryListMap(sql.toString());
		
		sql.setLength(0);
		sql.append("SELECT DISTINCT AJLBBM BM,AJLBMC MC FROM DIM_AJLB");
		rsAjlb = conn.queryListMap(sql.toString());
		
		sql.setLength(0);
		sql.append("SELECT BM,MC FROM TJFX_DMB WHERE LB='QYJC'");
		
		sql.setLength(0);
		sql.append("SELECT BM,MC FROM TJFX_DMB WHERE LB IN('SJQK','SJCLJG')");
		rsSjqk = conn.queryListMap(sql.toString());
		
		sql.setLength(0);
		sql.append("SELECT BM,MC FROM TJFX_DMB WHERE LB='ZZMM'");
		rsZzmm = conn.queryListMap(sql.toString());
		
		sql.setLength(0);
		sql.append("SELECT BM,MC FROM TJFX_DMB WHERE LB='ZW'");
		rsZw = conn.queryListMap(sql.toString());
		
		sql.setLength(0);
		sql.append("SELECT BM,MC FROM TJFX_DMB WHERE LB='ZY'");
		rsZy = conn.queryListMap(sql.toString());
		
		sql.setLength(0);
		sql.append("SELECT BM,MC FROM TJFX_DMB WHERE LB='SJYZK'");
		rsSjyzk = conn.queryListMap(sql.toString());
		
		sql.setLength(0);
		sql.append("SELECT BM,MC FROM TJFX_DMB WHERE LB='YSXGX'");
		rsYsxgx = conn.queryListMap(sql.toString());
		
		sql.setLength(0);
		sql.append("SELECT BM,MC FROM TJFX_DMB WHERE LB='KPI_TYPE'");
		rsKpi_type = conn.queryListMap(sql.toString());

		sql.setLength(0);
		sql.append("SELECT BM,MC FROM TJFX_DMB WHERE LB='QYJC'");
		List<Map<String, String>> li = conn.queryListMap(sql.toString());
		qyjc.clear();
		for (Map<String, String> record : li) {
			qyjc.put(record.get("BM"), record.get("MC"));
		}
		
		sql.setLength(0);
		sql.append("SELECT BM,MC FROM TJFX_DMB WHERE LB='CPGBQSQX'");
		rsCpgbqsqx = conn.queryListMap(sql.toString());
		
		sql.setLength(0);
		sql.append("SELECT BM,MC FROM TJFX_YSDW");
		rsYsdw = conn.queryListMap(sql.toString());
		
		conn.close();
	}
	
	public void TYYW_GG_AJJBXX() throws Exception {

		String table = Thread.currentThread().getStackTrace()[1].getMethodName();
		System.err.println("批量处理前，准备条件数据      "+table);
		CommPool conn = TableMain.odb.getConn();
		StringBuffer sql = new StringBuffer();
		sql.append("INSERT INTO "+table+" ( ");
		sql.append("BMSAH,TYSAH,SFSC,SFYGXTSJ,CBDW_BM,CBDW_MC,FQDWBM,FQL,CJSJ,ZHXGSJ,SLRQ,AJMC,AJLB_BM,AJLB_MC,");
		sql.append("ZCJG_DWDM,ZCJG_DWMC,YSDW_DWDM,YSDW_DWMC,YSWSWH,YSAY_AYDM,YSAY_AYMC,YSQTAY_AYMCS,CBRGH,CBR,");
		sql.append("CBBM_BM,CBBM_MC,AJZT,SFSWAJ,SFDBAJ,ZXHD_MC,WCRQ,GDRQ,GDRGH,GDR,AQZY,DQJD,BLKSRQ,BLTS,DQRQ,");
		sql.append("BJRQ,YJZT,JYYJZT,JYYJHCQXYRGS,LCSLBH,FXDJ,SFGZAJ,FZ,YSYJ_DM,YSYJ_MC,SFJBAJ,ZXHD_DM,DQYJJD,");
		sql.append("YASCSSJD_DM,YASCSSJD_MC,YSRJDH,AJLY_DM,AJLY_MC,SFZXHD,ZXHDMC,FZRSFZHM,BADYBM,BADYMC,SHJDZT,");
		sql.append("LCJKZT,ZCJGSFJYSYRZRF,DQWL,SJLY,CBJCGSFQK_DM,CBJCGSFQK_MC,YSQTAY_AYDMS ");
		sql.append(") VALUES ( ");
		sql.append("?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,");
		sql.append("?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,? ");
		sql.append(")");
		insertBatch = sql.toString();
		
		sql.setLength(0);
		sql.append("( ")
		.append("BMSAH,")
		.append("TYSAH,")
		.append("SFSC,")
		.append("SFYGXTSJ,")
		.append("CBDW_BM,")
		.append("CBDW_MC,")
		.append("FQDWBM,")
		.append("FQL,")
		.append("CJSJ,")
		.append("ZHXGSJ,")
		.append("SLRQ,")
		.append("AJMC,")
		.append("AJLB_BM,")
		.append("AJLB_MC,")
		.append("ZCJG_DWDM,")
		.append("ZCJG_DWMC,")
		.append("YSDW_DWDM,")
		.append("YSDW_DWMC,")
		.append("YSWSWH,")
		.append("YSAY_AYDM,")
		.append("YSAY_AYMC,")
		.append("YSQTAY_AYMCS,")
		.append("CBRGH,")
		.append("CBR,")
		.append("CBBM_BM,")
		.append("CBBM_MC,")
		.append("AJZT,")
		.append("SFSWAJ,")
		.append("SFDBAJ,")
		.append("ZXHD_MC,")
		.append("WCRQ,")
		.append("GDRQ,")
		.append("GDRGH,")
		.append("GDR,")
		.append("AQZY,")
		.append("DQJD,")
		.append("BLKSRQ,")
		.append("BLTS,")
		.append("DQRQ,")
		.append("BJRQ,")
		.append("YJZT,")
		.append("JYYJZT,")
		.append("JYYJHCQXYRGS,")
		.append("LCSLBH,")
		.append("FXDJ,")
		.append("SFGZAJ,")
		.append("FZ,")
		.append("YSYJ_DM,")
		.append("YSYJ_MC,")
		.append("SFJBAJ,")
		.append("ZXHD_DM,")
		.append("DQYJJD,")
		.append("YASCSSJD_DM,")
		.append("YASCSSJD_MC,")
		.append("YSRJDH,")
		.append("AJLY_DM,")
		.append("AJLY_MC,")
		.append("SFZXHD,")
		.append("ZXHDMC,")
		.append("FZRSFZHM,")
		.append("BADYBM,")
		.append("BADYMC,")
		.append("SHJDZT,")
		.append("LCJKZT,")
		.append("ZCJGSFJYSYRZRF,")
		.append("DQWL,")
		.append("SJLY,")
		.append("CBJCGSFQK_DM,")
		.append("CBJCGSFQK_MC,")
		.append("YSQTAY_AYDMS").append(" ) ");
		fields = sql.toString();
		
		sql.setLength(0);
		sql.append("SELECT DISTINCT DM3 BM,MC3 MC FROM DIM_AY");
		rsAy = conn.queryListMap(sql.toString());
		
		sql.setLength(0);
		sql.append("SELECT DISTINCT AJLBBM BM,AJLBMC MC FROM DIM_AJLB");
		rsAjlb = conn.queryListMap(sql.toString());
		
		conn.close();
	}

}
