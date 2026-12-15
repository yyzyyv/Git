package com.util;

import java.io.IOException;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.client.ClientProtocolException;
import org.apache.http.client.ResponseHandler;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 发送请求进行语音分析
 */
public class HttpUtil {

    public String yyfxPost(String postUrl,String txt) throws Exception{

    	String json ="{\"projectName\":\"检务test\",\"txt\":\""+txt+"\"}";	//拼接json数据
        CloseableHttpClient httpclient = HttpClients.createDefault();
        HttpPost httpPost = new HttpPost(postUrl);
        httpPost.addHeader("Content-Type", "application/json;charset=UTF-8");
        StringEntity stringEntity = new StringEntity(json, "UTF-8");
        stringEntity.setContentEncoding("UTF-8");
        httpPost.setEntity(stringEntity);
        ResponseHandler<String> responseHandler = new ResponseHandler<String>() {
           
        	public String handleResponse(final HttpResponse response) throws ClientProtocolException, IOException {
                int status = response.getStatusLine().getStatusCode();
                if (status >= 200 && status < 300) {
                    HttpEntity entity = response.getEntity();
                    return entity != null ? EntityUtils.toString(entity) : null;
                } else throw new ClientProtocolException("Unexpected response status: " + status);
            }
        };
        return httpclient.execute(httpPost, responseHandler);
    }

    public String post(String postUrl,String json) throws Exception{

        CloseableHttpClient httpclient = HttpClients.createDefault();
        HttpPost httpPost = new HttpPost(postUrl);
        httpPost.addHeader("Content-Type", "application/json;charset=UTF-8");
        StringEntity stringEntity = new StringEntity(json, "UTF-8");
        stringEntity.setContentEncoding("UTF-8");
        httpPost.setEntity(stringEntity);
        ResponseHandler<String> responseHandler = new ResponseHandler<String>() {
           
        	public String handleResponse(final HttpResponse response) throws ClientProtocolException, IOException {
                int status = response.getStatusLine().getStatusCode();
                if (status >= 200 && status < 300) {
                    HttpEntity entity = response.getEntity();
                    return entity != null ? EntityUtils.toString(entity) : null;
                } else throw new ClientProtocolException("Unexpected response status: " + status);
            }
        };
        return httpclient.execute(httpPost, responseHandler);
    }
	public Logger logger = LoggerFactory.getLogger(HttpUtil.class);
}
