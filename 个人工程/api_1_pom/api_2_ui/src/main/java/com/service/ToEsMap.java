package com.service;

import java.util.*;
import org.apache.commons.lang.StringUtils;
import org.elasticsearch.action.bulk.BulkRequestBuilder;
import org.elasticsearch.action.bulk.BulkResponse;
import org.elasticsearch.action.search.SearchRequestBuilder;
import org.elasticsearch.action.search.SearchResponse;
import org.elasticsearch.client.Client;

import net.sf.json.JSONArray;
import net.sf.json.JSONObject;

import org.elasticsearch.index.query.BoolQueryBuilder;
import org.elasticsearch.index.query.QueryBuilders;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.util.DateUtil;
import com.util.Es2_3_4Pool;

public class ToEsMap{

	public Logger logger = LoggerFactory.getLogger(ToEsMap.class);

	DateUtil dc = new DateUtil();
	BaseService esService = new BaseService();
    /**
     * 批量插入使用
     * @param indexName
     * @param typeName
     * @param datas
     */
    @SuppressWarnings("unused")
	public static void addBatch(Client client, String indexName, String typeName, List<Map<String, Object>> datas) throws Exception{
        BulkRequestBuilder prepareBulk = client.prepareBulk();
        for (Map<String, Object> data : datas) {
            prepareBulk.add(client.prepareIndex(indexName, typeName).setSource(data));
        }
        BulkResponse actionGet = prepareBulk.execute().actionGet();
    }
    /**
     * 判断是否存在
     * @param indexName
     * @param typeName
     * @param data
     * @return
     */
    public boolean isExist(Es2_3_4Pool ep, String indexName, String typeName, Map<String, Object> data){
		Client client = ep.getClient();
        long hits= 1;
        SearchRequestBuilder srb = client.prepareSearch(indexName, typeName);
        BoolQueryBuilder bqb_must = QueryBuilders.boolQuery();
        for (Map.Entry<String, Object> entry : data.entrySet()) {
            bqb_must.must(QueryBuilders.matchPhraseQuery(entry.getKey(), entry.getValue()));
        }
        SearchResponse response = srb.setQuery(QueryBuilders.boolQuery().must(bqb_must)).execute().actionGet();
        hits = response.getHits().getTotalHits();
        return hits > 0 ? true : false;
    }
    
	/**  data格式转换  将之前查出来的数据转换成mapping中的格式 	*/
	public Map<String, Object> json2Es_jwwj(JSONObject jsonObject, String fileName,String htmlContent,String errPath) {
		
		JSONArray jsonArray = jsonObject.getJSONObject("msg").getJSONArray("test.txt");
		Map<String, Object> esMap = new HashMap<>();// 将解析的json数据封装到map集合中
		esMap.put("created_time",dc.getDateTime());
		esMap.put("neirong",StringUtils.trim(htmlContent));// 加入内容
		esMap.put("yspjjg", "");// 一审判决结果
		esMap.put("relevant_cpws_count", "");
		esMap.put("has_relevant_cpws", "未关联");
		
		JSONObject every_result = null;
		for (int i = 0; i < jsonArray.size(); i++) {
			
			every_result = jsonArray.getJSONObject(i).getJSONObject("result");
			String rulename = every_result.get("rulename").toString().trim();
			String size = every_result.get("size").toString().trim();
			JSONArray tags = every_result.getJSONArray("tags");
			switch (rulename) {
			
				case "延长审查次数":	esMap.put("cus_ycrq_count",(tags.size() == 0 ? "0" : tags.getJSONObject(0).get("tag").toString().replace("\"", ""))+"次"); break;
				case "前科劣迹次数":	if(!"0".equalsIgnoreCase(size))	esMap.put("qklj_count", tags.getJSONObject(0).get("tag").toString().replace("\"", ""));
									else esMap.put("qklj_count", "");	break;
				case "是否累犯":	String has_criminal_record = tags.getJSONObject(0).get("tag").toString().replaceAll("\"","");
								if("".equals(has_criminal_record))	esMap.put("has_criminal_record","非累犯");
								else	esMap.put("has_criminal_record","累犯"); break;
				case "检察院_级别_省_市_区/县":	String court_level = StringUtils.trim(tags.size() == 0 ? "" : tags.getJSONObject(1).get("tag").toString().replace("\"", ""));
												switch (court_level) {
													case "县级院":	esMap.put("court_level","基层院");		break;
													case "地级院":	esMap.put("court_level","市/州检");	break;
													case "省级院":	
													case "高检院":
													case "市辖区检察院":	esMap.put("court_level","省/直辖市/自治区检");	break;
												}
												esMap.put("procuratorate", tags.size() == 0 ? "" : tags.getJSONObject(0).get("tag").toString().replace("\"", ""));
												esMap.put("prov", tags.size() == 0 ? "" : tags.getJSONObject(2).get("tag").toString().replace("\"", "").replace("省", ""));
												esMap.put("city", tags.size() == 0 ? "" : tags.getJSONObject(3).get("tag").toString().replace("\"", ""));
												esMap.put("county", tags.size() == 0 ? "" : tags.getJSONObject(4).get("tag").toString().replace("\"", "")); break;
				case "职业": 	esMap.put("career", tags.size() == 0 ? "" : tags.getJSONObject(0).get("tag").toString().replace("\"", "")); break;
				case "退补次数":	esMap.put("cus_tbrq_count", tags.size() == 0 ? "0次" :(tags.getJSONObject(0).get("tag").toString().replace("\"", "")+"次")); break;
				case "起诉年度":	esMap.put("date", tags.size() == 0 ? "" : tags.getJSONObject(0).get("tag").toString().replace("\"", ""));
								esMap.put("publish_year", tags.size() == 0 ? "" : tags.getJSONObject(0).get("tag").toString().replace("\"", "")); break;
				case "案号":	String caseno = StringUtils.trim(tags.size() == 0 ? "" : tags.getJSONObject(0).get("tag").toString().replace("\"", ""));
							if(!"".equals(caseno)) {
								esMap.put("caseno",caseno.replaceAll("〔|\\(|\\[|【", "（").replaceAll("〕|\\)|\\]|】", "）"));
								break;
							}else {
								esMap.put("caseno", caseno);								
								break;					
							} 
			case "文化":	esMap.put("cultural_lv", tags.size() == 0 ? "" : tags.getJSONObject(0).get("tag").toString().replace("\"", "")); break;
				case "强制措施类型": 	esMap.put("enforce", tags.size() == 0 ? "" : tags.getJSONObject(0).get("tag").toString().replace("\"", "")); break;
				case "户籍省": 	esMap.put("huji_prov",tags.size() == 0 ? "" : tags.getJSONObject(0).get("tag").toString().replace("\"", ""));break;
				case "罪名":// 是否考虑去重
								ArrayList<Object> reasons_array = new ArrayList<>();
								for (int j = 0; j < tags.size(); j++) reasons_array.add(tags.getJSONObject(j).get("tag").toString().replace("\"", ""));
								esMap.put("reasons_array", reasons_array);	break;
				case "户籍市": 	esMap.put("huji_city", tags.size() == 0 ? "" : tags.getJSONObject(0).get("tag").toString().replace("\"", ""));break;
				case "检察员": 	ArrayList<Object> inspectors_array = new ArrayList<>();
								for (int j = 0; j < tags.size(); j++)	inspectors_array.add(tags.getJSONObject(j).get("tag").toString().replace("\"", ""));
								esMap.put("inspectors_array", inspectors_array);	break;
				case "法律依据":	esMap.put("law", tags.size() == 0 ? "" : tags.getJSONObject(0).get("tag").toString().replace("\"", "")); 	break;
				case "性别": 	esMap.put("gender", tags.size() == 0 ? "" : tags.getJSONObject(0).get("tag").toString().replace("\"", "")); 	break;
				case "涉案金额":	esMap.put("rmb_num",""); break;
				case "法律条文":	esMap.put("law_detail", tags.size() == 0 ? "" : tags.getJSONObject(0).get("tag").toString().replace("\"", "")); break;
				case "被告人":	// 可能会有多个被告人 现在取第一个
								esMap.put("defendant", tags.size() == 0 ? "" : tags.getJSONObject(0).get("tag").toString().replace("\"", ""));
								// 被告人人数
								int suspect_str = Integer.valueOf(size == "" ? "0" : size);	
								if(suspect_str>=3 && suspect_str<=5)	esMap.put("suspect_str","3-5人");
								else if(suspect_str>5) esMap.put("suspect_str","5人以上");
								esMap.put("suspect_num", (size == "" ? 0 : size)); 	break;
				case "民族": 	esMap.put("nation", tags.size() == 0 ? "" : tags.getJSONObject(0).get("tag").toString().replace("\"", "")); break;
				case "文书类型":	String type = tags.size() == 0 ? "" : tags.getJSONObject(0).get("tag").toString().replace("\"", "").replace(" ","");
								if(!"".equals(type) && type.contains("不")) esMap.put("type","不起诉书"); 	break;
				// 检察院之前已经存过
				case "出生日期":	esMap.put("birth", tags.size() == 0 ? "" : tags.getJSONObject(0).get("tag").toString().replace("\"", "")); break;
				case "起诉时间":	String jwwj_end_time = tags.size() == 0 ? "" : tags.getJSONObject(0).get("tag").toString().replace("\"", "").replace("年", "-").replace("月", "-").replace("日", "");
								if(jwwj_end_time.equals("")) {
									esMap.put("error", "empty");
									esService.txtAppend("errorRecord", "data is empty          " + fileName, errPath);
									return esMap;
								}else if(jwwj_end_time.contains("*")) {
									logger.info("error   日期格式异常           "+ jwwj_end_time);
									esMap.put("error", "exception");
									esService.txtAppend("errorRecord", "data conver date exception          " + jwwj_end_time, errPath);
									return esMap;
								}
						    	String[] dates = jwwj_end_time.split("-");
						    	if(dates.length!=3) {
						    		logger.info("error   日期格式异常           "+ jwwj_end_time);
									esMap.put("error", "exception");
									esService.txtAppend("errorRecord", "data conver date exception          " + jwwj_end_time, errPath);
									return esMap;
						    	}
								String date = dc.strTo_yyyy_MM_dd(dates, errPath);
								if(!dc.isDate(date)) {
									logger.info("error   日期格式转换失败           "+ jwwj_end_time);
									esMap.put("error", "converError");
									esService.txtAppend("errorRecord", "data conver date exception          " + jwwj_end_time, errPath);
									return esMap;
								} 
								esMap.put("jwwj_end_time", date); 	break;
				case "住址": 	esMap.put("home", tags.size() == 0 ? "" : tags.getJSONObject(0).get("tag").toString().replace("\"", "")); break;
				case "月份": 	String month = tags.size() == 0 ? "" : tags.getJSONObject(0).get("tag").toString().replace("\"", "").replace("＊", "").replace("月", "");
								if(dc.isMonth(dc.toNumMonth1(month)))
									esMap.put("month", month+"月"); 
								else {
									esMap.put("error", "converError");
									esService.txtAppend("errorRecord", "data conver month exception          " + month, errPath);
									return esMap;									
								}
				case "身份证号":	esMap.put("idno", tags.size() == 0 ? "" : tags.getJSONObject(0).get("tag").toString().replace("\"", "")); break;
				case "起诉罪名":	esMap.put("reason", tags.size() == 0 ? "" : tags.getJSONObject(0).get("tag").toString().replace("\"", "")); break;
			}
		}
		return esMap;
	}
	
	/** 提取-起诉罪名
	 * @param neirong
	 */
	public Map<String, Object> converDataReason(JSONObject jsonObject, String fileName,String neirong) {
		
		JSONArray jsonArray = jsonObject.getJSONObject("msg").getJSONArray("test.txt");
		Map<String, Object> dataMap = new HashMap<>();// 将解析的json数据封装到map集合中
		
		JSONObject every_result = null;
		for (int i = 0; i < jsonArray.size(); i++) {
			
			every_result = jsonArray.getJSONObject(i).getJSONObject("result");
			String rulename = every_result.get("rulename").toString().trim();
			JSONArray tags = every_result.getJSONArray("tags");
			switch (rulename) {
				case "起诉罪名":	dataMap.put("reason", tags.size() == 0 ? "" : tags.getJSONObject(0).get("tag").toString().replace("\"", "")); return dataMap;
			}
		}
		return dataMap;
	}
}
