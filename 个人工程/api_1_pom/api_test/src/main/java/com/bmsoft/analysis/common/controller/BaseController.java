package com.bmsoft.analysis.common.controller;

import com.bmsoft.analysis.common.model.BasicResponse;
import java.util.LinkedHashMap;
import java.util.Map;

public class BaseController {

  /**
   * @param data 返回数据
   * @描述：执行成功并且返回body数据
   */
  public BasicResponse toResponseSuccess(Object data) {
    return BasicResponse.builder().reCode(0).reMsg("执行成功").data(data != null ? data : "").build();
  }
  public BasicResponse toResponseSuccess(Object data,Object req) {
	    return BasicResponse.builder().reCode(0).reMsg("执行成功").data(data != null ? data : "").req(req).build();
	  }
  /**
   * @param data 返回数据
   * @描述：执行失败并且返回body数据
   */
  public BasicResponse toResponseFail(Object data) {
    return BasicResponse.builder().reCode(1).reMsg("执行失败").data(data != null ? data : "").build();

  }

  /**
   * @param msg 返回信息
   * @描述：执行成功无body数据。可返回特定文字信息
   */
  public BasicResponse toResponseMsgSuccess(String msg) {
    return BasicResponse.builder().reCode(0).reMsg(msg).data(null).build();
  }

  /**
   * @param msg 返回信息
   * @描述：执行失败无body数据。可返回特定文字信息
   */
  public BasicResponse toResponseMsgFail(String msg) {
    return BasicResponse.builder().reCode(1).reMsg(msg).data(null).build();
  }

  /**
   * @param requestCode 返回状态：1：失败，0:成功
   * @param msg 返回信息
   * @param data 返回数据
   * @描述：构建统一格式返回对象
   */
  public Map<String, Object> toResponseObject(int requestCode, String msg, Object data) {
    Map<String, Object> obj = new LinkedHashMap<String, Object>();
    obj.put("reCode", requestCode);
    obj.put("reMsg", msg);
    obj.put("data", data != null ? data : "");
    return obj;
  }
}
