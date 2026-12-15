package com.controller;

import org.elasticsearch.action.bulk.BulkRequestBuilder;
import org.elasticsearch.action.search.SearchRequestBuilder;
import org.elasticsearch.client.Client;
import org.elasticsearch.index.query.QueryBuilders;
import org.elasticsearch.search.SearchHit;
import org.elasticsearch.search.SearchHits;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.entity.BaseTerms;
import com.util.Es5_6Pool;

public class Es5_6Controller {

	// TODO es 索引 之间 复制
	public void esCopy() {

		Client client = ep.getClient();
		
		SearchRequestBuilder srb = client.prepareSearch(eat.getIndex()).setTypes(eat.getType()).setQuery(QueryBuilders.matchAllQuery());
		long totalHits = srb.execute().actionGet().getHits().getTotalHits();
		ep.releaseClient(client);

		logger.info("查询总数为：" + totalHits);

		int start = 0;
		while (start < totalHits) {

			SearchHits hits = srb.setFrom(start).setSize(1000).execute().actionGet().getHits();
			start += 5000;
			
			BulkRequestBuilder prepareBulk = client.prepareBulk();

			for (SearchHit hit : hits) {
				prepareBulk.add(client.prepareIndex(eat.getIndex2(), eat.getType2()).setSource(hit.getSource()));
			}
			logger.info("总记录数：   " + totalHits + "   ，插入结果： " + " start:  " + start+ "  "+ !prepareBulk.execute().actionGet().hasFailures());
		}
		ep.releaseClient(client);
		logger.info(eat.getIndex() + "  到   " + eat.getIndex2() + "  copy 结束");
	}

	public void clearIndex() {

		logger.info("启动 es 清除功能----------     index: " + eat.getIndex() + "   type:  " + eat.getType());
		Client client = ep.getClient();
		SearchRequestBuilder srb = client.prepareSearch(eat.getIndex()).setTypes(eat.getType());
		long size = srb.execute().actionGet().getHits().getTotalHits();
		BulkRequestBuilder bulkRequest = client.prepareBulk();
		SearchHit[] sh;
		while (size > 0) {
			
			sh = srb.setSize((int) 5000).execute().actionGet().getHits().getHits();
			size -= 5000;

			for (SearchHit hit : sh) {
				String id = hit.getId();
				bulkRequest.add(client.prepareDelete(eat.getIndex(), eat.getType(), id).request());
			}
			bulkRequest.get();
			logger.info("删除条数： 5000");
		}
		ep.releaseClient(client);
		size = srb.execute().actionGet().getHits().getTotalHits();
		if(size>0) 
			clearIndex();
	}
	public Logger logger = LoggerFactory.getLogger(Es5_6Controller.class);

	private BaseTerms eat;
	private Es5_6Pool ep;
	public Es5_6Controller(BaseTerms eat) {
		this.eat = eat;
		this.ep = eat.getEsIp().equals("")?null:new Es5_6Pool(eat.getEsIp(), eat.getEsPort(), eat.getClusterName());
	}

}
