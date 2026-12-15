package com.bmsoft.analysis.sdAnalysisserver.controller;

import com.alibaba.fastjson.JSONObject;
import com.bmsoft.analysis.sdAnalysisserver.mapper.TyyhDao;
import com.bmsoft.analysis.sdAnalysisserver.mapper.tsfxScdb194Dao;
import com.bmsoft.analysis.utils.SignUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;


@Controller
@RequestMapping("sign")
@CrossOrigin("*")
public class SignController {

    //base64加密key
    @Value("${jwt.secret}")
    private String key;
    @Autowired
    private TyyhDao tyyhDao;
    @Autowired
    private tsfxScdb194Dao fxsc;


    @RequestMapping("cardInfoSign")
    @ResponseBody
    public String cardInfoSign(String sfzh, String bmsah) {
        JSONObject json = new JSONObject();
        json.put("sfzh", sfzh);
        json.put("bmsah", bmsah);
        String sign = SignUtil.getInstance().encode(json, key);
        return sign;
    }
    /**
     * 检察官画像加密接口{"type":"other","code":orgLeve3Code,"jobNo":gh,"id":sfzh}
     */
    @RequestMapping("procuratorPortSign")
    @ResponseBody
    public String procuratorPortSign(String type, String code,String jobNo,String id) {
        JSONObject json = new JSONObject();
        json.put("type", type);
        json.put("code", code);
        json.put("jobNo", jobNo);
        String sfzh = tyyhDao.querySfzh(code, jobNo);
        json.put("id", sfzh);//身份证号
        String sign = SignUtil.getInstance().encode(json, key);
        return sign;
    }
    @RequestMapping("procuratorPort")
    public void procuratorPort(String type, String code, String jobNo, String id, HttpServletResponse response) {
        try {
            JSONObject json = new JSONObject();
            json.put("type", "other");
            json.put("code", "371427");
            json.put("jobNo", "0046");
            String sfzh = tyyhDao.querySfzh(code, jobNo);
            json.put("id", sfzh);//身份证号
            String sign = SignUtil.getInstance().encode(json, key);
            response.sendRedirect("http://10.37.0.199:8807/procuratorPort/index.do?params="+sign);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
