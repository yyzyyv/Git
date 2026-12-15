package com.main;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import com.jdbc.CommPool;
import com.model.DMB_DATA;

public class TablePre2 {

	public static Map<String, List<DMB_DATA>> tree1;
	public static List<Map<String, String>> DIM_AJLB;

	//质量分析 + 数据比对
	public void ZLFX_SJBD() {

		String table = Thread.currentThread().getStackTrace()[1].getMethodName();
		System.err.println("批量处理前，准备条件数据      "+table);
		
		
		CommPool conn = TableMain.odb.getConn();
		
		List<Map<String, String>> TJFX_DMB = conn.queryListMap("SELECT LB,MARK,BM,MC,LVL,VALUE1 FROM A_DMB");

		tree1 = new HashMap<>();
		for (Map<String, String> map : TJFX_DMB) {
			String LB = map.get("LB");
			String BM = map.get("BM");
			String MC = map.get("MC");
			
			DMB_DATA bm_mc = new DMB_DATA();
			bm_mc.setBM(BM);
			bm_mc.setMC(MC);

			if(tree1.containsKey(LB)) {
				List<DMB_DATA> lbNew = tree1.get(LB);
				lbNew.add(bm_mc);
				tree1.put(LB, lbNew);
			}else {
				List<DMB_DATA> lb = new ArrayList<>();
				lb.add(bm_mc);
				tree1.put(LB, lb);
			}
		}
		DIM_AJLB = conn.queryListMap("SELECT YWBM,YWMC,AJLBBM,AJLBMC FROM DIM_AJLB");

		conn.close();
	}

}
