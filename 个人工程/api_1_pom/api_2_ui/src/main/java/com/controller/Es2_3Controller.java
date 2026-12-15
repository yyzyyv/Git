package com.controller;

import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.elasticsearch.action.bulk.BulkRequestBuilder;
import org.elasticsearch.action.index.IndexRequestBuilder;
import org.elasticsearch.action.search.SearchRequestBuilder;
import org.elasticsearch.client.Client;
import org.elasticsearch.index.query.QueryBuilders;
import org.elasticsearch.search.SearchHit;
import org.elasticsearch.search.SearchHits;
import org.jsoup.Jsoup;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.entity.BaseTerms;
import com.local.LocalSet;
import com.service.BaseService;
import com.service.ToEsMap;
import com.util.Es2_3_4Pool;
import net.sf.json.JSONObject;

public class Es2_3Controller {

	public void html2Text() {
		logger.info("html 转 txt");
		List<File> files = bs.htmlList(bt.getFilePath());
		logger.info("info   待处理的文件个数为： " + files.size());

		int i = 0, j = 0;
		Iterator<File> it = files.iterator();
		while (it.hasNext()) {
			j++;
			File entry = it.next();
			String txtContent = bs.html2Txt(entry.getPath(), bt.getErr());
			if (txtContent.equals("")) continue;

			String caseno = bs.caseNo(txtContent);
			if (caseno.equals("")) continue;

			String htmlContent = bs.txt2Html(txtContent, entry.getPath(), bt.getErr());
			if (htmlContent.equals("")) continue;

			JSONObject jsonObj = bs.yyfxRes2Json(bt.getHttpUrl(), txtContent, entry.getPath(), bt.getErr());
			if (jsonObj == null) continue;

			Map<String, Object> esMap = esComm.json2Es_jwwj(jsonObj, entry.getName(), htmlContent, bt.getErr());
			if (esMap.containsKey("error")) continue;

			bs.writeToText(bt.getToPath(),caseno, txtContent); // 过滤后的文件
			logger.info(files.size() + "  个文件，第  " + j + "文件中，完成第  " + ++i + " 个");
		}
		logger.info("html转txt结束：     " + bt.getFilePath());
	}

	public void insertTxt() {
		logger.info("将txt 数组存入 es 中 ");
		List<File> files = bs.getTxtList(bt.getFilePath());
		logger.info("info   待处理的文件个数为： " + files.size());

		int i = 0,j = 0;
		Iterator<File> it = files.iterator();
		while (it.hasNext()) {
			j++;
			File entry = it.next();

			String txt = bs.readTxt( entry.getPath(), bt.getErr());
			if (txt.equals("")) continue;

			String html = bs.txt2Html(txt, entry.getPath(), bt.getErr());
			if (html.equals("")) continue;

			JSONObject jsonObj = bs.yyfxRes2Json(bt.getHttpUrl(), txt, entry.getPath(), bt.getErr());
			if (jsonObj == null) continue;

			Map<String, Object> esMap = esComm.json2Es_jwwj(jsonObj, entry.getName(), html, bt.getErr());
			if (esMap.containsKey("error")) continue;

			Client client = ep.getClient();
			IndexRequestBuilder irb = client.prepareIndex(bt.getIndex(), bt.getType()).setSource(esMap);
			if (ls.isCreated(irb.get()))
				bs.txtAppend("errorRecord", "error----   Map<String, Object> data 插入  es 失败：   " + entry.getPath(), bt.getErr());
			ep.releaseClient(client);

			logger.info(files.size() + "  个文件，第  " + j + "文件中，完成第  " + ++i + " 个");
		}
		logger.info("txt插入ES结束：     " + bt.getFilePath());
	}
	public void insertHtml() {
		logger.info("将html 数组存入 es 中 ");
		List<File> files = bs.htmlList(bt.getFilePath());
		logger.info("info   待处理的文件个数为： " + files.size());

		int i = 0, j = 0;
		Iterator<File> it = files.iterator();
		while (it.hasNext()) {
			j++;
			File entry = it.next();
			String txtContent = bs.html2Txt(entry.getPath(), bt.getErr());
			if (txtContent.equals("")) continue;

			String caseno = bs.caseNo(txtContent);
			if (caseno.equals("")) continue;

			String htmlContent = bs.txt2Html(txtContent, entry.getPath(), bt.getErr());
			if (htmlContent.equals("")) continue;

			JSONObject jsonObj = bs.yyfxRes2Json(bt.getHttpUrl(), txtContent, entry.getPath(), bt.getErr());
			if (jsonObj == null) continue;

			Map<String, Object> esMap = esComm.json2Es_jwwj(jsonObj, entry.getName(), htmlContent, bt.getErr());
			if (esMap.containsKey("error")) continue;

			Client client = ep.getClient();
			IndexRequestBuilder irb = client.prepareIndex(bt.getIndex(), bt.getType()).setSource(esMap);
			if (ls.isCreated(irb.get()))
				bs.txtAppend("errorRecord", "error----   Map<String, Object> data 插入  es 失败：   " + entry.getPath(), bt.getErr());
			ep.releaseClient(client);
			
			logger.info(files.size() + "  个文件，第  " + j + "文件中，完成第  " + ++i + " 个");
		}
		logger.info("html转txt结束：     " + bt.getFilePath());
	}
	public void esCopy() {

		Client client = ep.getClient();
		
		SearchRequestBuilder srb = client.prepareSearch(bt.getIndex()).setTypes(bt.getType()).setQuery(QueryBuilders.matchAllQuery());
		long totalHits = srb.execute().actionGet().getHits().getTotalHits();
		ep.releaseClient(client);

		logger.info("需要复制的记录数为：" + totalHits);

		int start = 0;
		while (start < totalHits) {

			SearchHits hits = srb.setFrom(start).setSize(1000).execute().actionGet().getHits();
			start += 5000;
			
			BulkRequestBuilder prepareBulk = client.prepareBulk();

			for (SearchHit hit : hits) {
				prepareBulk.add(client.prepareIndex(bt.getIndex2(), bt.getType2()).setSource(hit.getSource()));
			}
			logger.info("总记录数：   " + totalHits + "   ，插入结果： " + " start:  " + start+ "  "+ !prepareBulk.execute().actionGet().hasFailures());
		}
		ep.releaseClient(client);
		logger.info(bt.getIndex() + "  到   " + bt.getIndex2() + "  copy 结束");
	}

	public void clearIndex() {

		logger.info("启动 es 清除功能----------     index: " + bt.getIndex() + "   type:  " + bt.getType());
		Client client = ep.getClient();
		SearchRequestBuilder srb = client.prepareSearch(bt.getIndex()).setTypes(bt.getType());
		long size = srb.execute().actionGet().getHits().getTotalHits();
		BulkRequestBuilder bulkRequest = client.prepareBulk();
		SearchHit[] sh;
		while (size > 0) {
			
			sh = srb.setSize((int) 5000).execute().actionGet().getHits().getHits();
			size -= 5000;

			for (SearchHit hit : sh) {
				String id = hit.getId();
				bulkRequest.add(client.prepareDelete(bt.getIndex(), bt.getType(), id).request());
			}
			bulkRequest.get();
			logger.info("删除条数： 5000");
		}
		ep.releaseClient(client);
		size = srb.execute().actionGet().getHits().getTotalHits();
		if(size>0) 
			clearIndex();
	}
	public void esCheck2Txt(String reason) {
		logger.info("es提取符合条件数据至本地txt文件");
		Client client = ep.getClient();

		SearchRequestBuilder srb = client.prepareSearch(bt.getIndex()).setTypes(bt.getType()).setQuery(QueryBuilders.boolQuery()
									.must(QueryBuilders.matchPhrasePrefixQuery("neirong", reason))
//									.must(QueryBuilders.matchQuery("reason",reason))
									);
		long totalHits = srb.execute().actionGet().getHits().getTotalHits();
		ep.releaseClient(client);
		logger.info("查询总数为：" + totalHits);
		int start = 0, i=0 , limit = 5000;
		while (start < totalHits) {

			SearchHits shs = srb.setFrom(start).setSize(limit).execute().actionGet().getHits();
			start +=limit;
			for (SearchHit searchHit : shs) {
				
				Map<String, Object> map = searchHit.getSource();
				String neirong = map.get("neirong").toString();
				String res = Jsoup.parse(neirong.replace("</p>", "~jx~</p>")).text().replaceAll("~jx~", "\n");
				bs.writeToText(bt.getToPath(), map.get("caseno").toString(), res); // 过滤后的文件
				logger.info(totalHits + "  个文件，第  " + ++i + "文件 ");
			}
		}
		ep.releaseClient(client);
		logger.info("条件过滤查询结束");
	}
	public Logger logger = LoggerFactory.getLogger(Es2_3Controller.class);

	private BaseService bs = new BaseService();
	private ToEsMap esComm = new ToEsMap();
	private LocalSet ls = new LocalSet();
	
	private BaseTerms bt;
	private Es2_3_4Pool ep;
	public Es2_3Controller(BaseTerms eat) {
		this.bt = eat;
		this.ep = bt.getEsIp().equals("")?null:new Es2_3_4Pool(bt.getEsIp(), bt.getEsPort(), bt.getClusterName());
	}

}
