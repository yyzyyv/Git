package com.bmsoft.analysis.utils;


import org.apache.commons.lang.StringUtils;

import java.io.UnsupportedEncodingException;
import java.util.Base64;

/**
 * @Description: TODO
 * @author: renkun
 * @date: 2018年12月17日上午8:40:36
 */
public class SafeUrlBase64 {
	public static String encode(String srcData){
		String safeBase64Str = "";
		if (null == srcData) {
			return safeBase64Str;
		}
		if (srcData.length() == 0) {
			return safeBase64Str;
		}
		byte byPayload[] = null;
		try {
			byPayload = Base64.getEncoder().encode(srcData.getBytes("utf-8"));
		} catch (UnsupportedEncodingException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		try {
			String encodeBase64 = new String(byPayload, "utf-8");
			safeBase64Str = encodeBase64.replace('+', '-');
			safeBase64Str = safeBase64Str.replace('/', '_');
			safeBase64Str = safeBase64Str.replaceAll("=", "");
		} catch (Exception e) {}
		
		return safeBase64Str;
	}
	
	public static String decode(final String srcData){
		String data = "";
		if (StringUtils.isBlank(srcData)) {
			return data;
		}
		String base64Str = srcData.replace('-', '+');
		base64Str = base64Str.replace('_', '/');
		int mod4 = base64Str.length()%4;
		if(mod4 != 0){
			base64Str += "====".substring(mod4);
		}
		
		byte byData[] = Base64.getDecoder().decode(base64Str);
		try {
			data = new String(byData, "utf-8");
		}catch (Exception e) {}
		
		return data;
	}
}
