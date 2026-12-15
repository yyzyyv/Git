package com;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

import org.apache.commons.httpclient.HttpClient;
import org.apache.commons.httpclient.methods.PostMethod;
import org.apache.commons.httpclient.methods.RequestEntity;
import org.apache.commons.httpclient.methods.StringRequestEntity;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@SpringBootApplication(exclude = { DataSourceAutoConfiguration.class })
public class Api7H2Application {

	
	private void exec() {
		
		String url = null, req = null;
//		url = "http://127.0.0.1:8080/update_COMMENTS";
//		req = "\"{\\\"beginDate\\\":\\\"2017-11-01\\\"}\"";
		
		res1(url, req);
	}
	
	private String res1(String url, String req) {
		
		InputStream in = res2(url, req);
		if(in==null) return "";
		//将stream转换为String
		StringBuffer sb = new StringBuffer("");
		InputStreamReader isr;
		try {
			isr = new InputStreamReader(in, "UTF-8");
			char[] b = new char[4096];
			for(int n; (n = isr.read(b)) != -1;) {
	    		sb.append(new String(b, 0, n));
	    	}
		} catch (IOException e) {
			e.printStackTrace();
		}
		return sb.toString();
	}
	private InputStream res2(String url, String req) {
		InputStream in = null;
		try {
			PostMethod method = http(url, req);
			in = method.getResponseBodyAsStream();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return in;
	}
	private PostMethod http(String url, String req) throws Exception {
		
		HttpClient httpClient = new HttpClient();
		httpClient.getParams().setContentCharset("UTF-8");
		PostMethod method = new PostMethod(url);
		if(url==null || url.equals("")) return method;
		
		RequestEntity entity;
		entity = new StringRequestEntity(req,"application/json","UTF-8");
		method.setRequestEntity(entity);
		httpClient.executeMethod(method);
		
		return method;
	}
	public static void main(String[] args) {
		
		SpringApplication.run(Api7H2Application.class, args);
		
		log.info("系统启动完成      ----------           OK");
		
		Api7H2Application ap = new Api7H2Application();
		try {
			ap.exec();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
