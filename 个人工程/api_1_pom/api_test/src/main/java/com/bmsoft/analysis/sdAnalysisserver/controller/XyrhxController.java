package com.bmsoft.analysis.sdAnalysisserver.controller;


import com.alibaba.fastjson.JSONObject;
import com.bmsoft.analysis.common.annotations.PageHelperAnn;
import com.bmsoft.analysis.common.controller.BaseController;
import com.bmsoft.analysis.common.model.BasicResponse;
import com.bmsoft.analysis.sdAnalysisserver.service.XyrhxService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.List;
import java.util.Map;

@RestController
@CrossOrigin("*")
@RequestMapping("/xyr")
public class XyrhxController extends BaseController {
    @Autowired
    private XyrhxService xyrhxService;

    @RequestMapping("xyrxx")
    public BasicResponse xyrhx(String bmsah, String xyrbh){
        List<Map<String, Object>> list = xyrhxService.ajjbQk(bmsah,xyrbh);
        if(list.size()>0){
            return toResponseSuccess(list);
        }else{
            return toResponseMsgFail("此人暂时没有数据");
        }
    }
    @PageHelperAnn
    @RequestMapping("tafList")
    public JSONObject tafList(String bmsah, String sfzh){
        try {
            bmsah= URLDecoder.decode(bmsah,"utf-8");
            List<Map<String, Object>> list =   xyrhxService.tafList(bmsah,sfzh);
            JSONObject jsonObject = new JSONObject();
            jsonObject.put("data",list);
            return jsonObject;
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            return null;
        }
    }
}
