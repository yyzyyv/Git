package com.bmsoft.analysis.utils;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.bmsoft.analysis.constants.ErrorConstants;

public class SignUtil {
	private static SignUtil singleton = null;
	
	public static void main(String[] args) {
		
		JSONObject json = new JSONObject();
		json.put("sfzh", "372428197003140312");
		json.put("bmsah", "济历下检起诉受[2018]37010200109号");
		SignUtil signUtil = SignUtil.getInstance();
		String  aa = signUtil.encode(json, "9057d566cc064386bb75f83609fe10a0");
		System.out.println(aa);
		// 解析验证
		json = SignUtil.getInstance().decode(aa, "9057d566cc064386bb75f83609fe10a0");
		System.out.println(json.toJSONString());
	}
	
	public static SignUtil getInstance() {
		if (null == singleton) {
			singleton = new SignUtil();
		}
		return singleton;
	}
	
	private SignUtil(){
	}

	/**
	 * @Description:将json中所有的value MD5加密，并生成sign，返回base64加密后的参数
	 * @author:张宝金
	 * @date:2019年7月19日 下午3:58:08 
	 * @param params 
	 * @return
	 */
	public String encode(Object params, String keys) {
		String src = SafeUrlBase64.encode(JSON.toJSONString(params));
		long ts = System.currentTimeMillis();
		String sign = EncryptUtil.md5(src+ts+keys);
		
		return src+"."+ts+"."+sign;
	}
	/**
	 * @Description: 解析数据
	 * @author:张宝金
	 * @date:2019年7月22日 下午2:04:05 
	 * @param params
	 * @param keys
	 * @return
	 */
	public JSONObject decode(String params, String keys) throws RuntimeException {
		String[] data = params.split("\\.");
		if (null == data) {
			throw new RuntimeException(ErrorConstants.SE_REQ_PARAMS.getMsg());
		}
		if (data.length != 3) {
			throw new RuntimeException(ErrorConstants.SE_REQ_PARAMS.getMsg());
		}
		
		long ts = System.currentTimeMillis();
		// 允许时钟误差5分钟
		if(Math.abs(System.currentTimeMillis()-ts) > 300000){
			throw new RuntimeException(ErrorConstants.SE_TOKEN_TIMEOUT.getMsg());
		}
		
		String sign = EncryptUtil.md5(data[0]+data[1]+keys);
		if (!sign.equals(data[2])) {
			throw new RuntimeException(ErrorConstants.SE_TOKEN_SIGN.getMsg());
		}
		
		return JSONObject.parseObject(SafeUrlBase64.decode(data[0]));
	}
}
