package com;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.controller.Es2_3Controller;
import com.entity.BaseTerms;

public class Main {


	public static void main(String[] args) {
		
//		String reason="走私、贩卖、运输、制造毒品罪";
//		String reason="非法持有毒品罪";
//		String reason="包庇毒品犯罪分子罪";
//		String reason="窝藏、转移、隐瞒毒品、毒脏罪";
//		String reason="非法生产、买卖、运输制毒物品、走私制毒物品罪";
//		String reason="非法种植毒品原植物罪";
//		String reason="非法买卖、运输、携带、持有毒品原植物种子、幼苗罪";
//		String reason="引诱、教唆、欺骗他人吸毒罪";
//		String reason="强迫他人吸毒罪";
//		String reason="容留他人吸毒罪";
//		String reason="非法提供麻醉药品、精神药品罪";
		String reason="贩卖毒品罪";
		
		BaseTerms bt = new BaseTerms();
		bt.setEsIp("141.3.119.45");
		bt.setEsPort("9387");
		bt.setClusterName("elasticsearchZgy");
		bt.setIndex("jwwj3");
		bt.setType("jwwj");
		bt.setToPath("C:\\Users\\acer_jc5\\Desktop\\123\\"+reason);
		
		new Es2_3Controller(bt).esCheck2Txt(reason);		// html转txt，根据条件过滤
	}

	public static Logger logger = LoggerFactory.getLogger(Main.class);
}
