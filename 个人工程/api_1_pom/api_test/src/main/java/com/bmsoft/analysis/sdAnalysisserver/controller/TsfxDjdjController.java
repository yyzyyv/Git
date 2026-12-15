package com.bmsoft.analysis.sdAnalysisserver.controller;


import com.alibaba.fastjson.JSONObject;
import com.bmsoft.analysis.common.annotations.PageHelperAnn;
import com.bmsoft.analysis.common.controller.BaseController;
import com.bmsoft.analysis.common.model.BasicResponse;
import com.bmsoft.analysis.sdAnalysisserver.service.TsfxDjdjService;
import org.apache.commons.lang.StringUtils;
import org.apache.ibatis.annotations.Param;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@CrossOrigin("*")
@RequestMapping("/djdj")
public class TsfxDjdjController extends BaseController {
    @Autowired
    private TsfxDjdjService tsfxDjdjService;

    @GetMapping("/tree")
    public BasicResponse getTree(String dwbm) {
        List<Map<String, Object>> zzjgTree = tsfxDjdjService.getZzjgTree(dwbm);
        if (zzjgTree.size() > 0) {
            return toResponseSuccess(zzjgTree);
        } else {
            return toResponseMsgFail("获取组织机构的接口出现异常");
        }
    }

    @GetMapping("/data")
    public BasicResponse getData(@Param("dwbm") String dwbm, @Param("type") String type) {
        if(StringUtils.isEmpty(dwbm)&&StringUtils.isEmpty(type)){
            return toResponseMsgFail("请选择数据接口");
        }
        Map<String, Object> map = tsfxDjdjService.queryData(dwbm, type);
        return toResponseSuccess(map);
    }

        @GetMapping("/dydata")
        public BasicResponse getdyData(@Param("dwbm")String dwbm, @Param("type")String type){
            if(StringUtils.isEmpty(dwbm)&&StringUtils.isEmpty(type)){
                return toResponseMsgFail("请选择数据接口");
            }
            Map<String, Object> map= tsfxDjdjService.querydyData(dwbm,type);
            return toResponseSuccess(map);
    }

    @RequestMapping("/query")
    @PageHelperAnn
    public JSONObject queryJcg(String xm, String dwbm, String zzmmbm, String sfye, String nlbm, String zgxlbm, String flbm, String swbm, String zbqkbm) {
        List<Map<String, Object>> list = tsfxDjdjService.QueryJcg(xm,dwbm, zzmmbm, sfye, nlbm, zgxlbm, flbm, swbm, zbqkbm);
        JSONObject jo = new JSONObject();
        jo.put("data",list);
        return jo;
    }

    @GetMapping("/queryJc")
    @PageHelperAnn
    public JSONObject queryJc(String jcbm, String bmbm, String dwbm, String xm, String start, String end){
        List<Map<String, Object>> list = tsfxDjdjService.queryJc(jcbm, bmbm, dwbm,xm,start,end);
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("data",list);
        return jsonObject;
    }

    @GetMapping("/queryCriteria")
    public BasicResponse criteria() {
        Map<String, List> map = tsfxDjdjService.getCriteriaList();
        return toResponseSuccess(map);
    }

    @GetMapping("/queryJclb")
    public BasicResponse queryJclb() {
        List<Map<String, Object>> list = tsfxDjdjService.queryJclb();
        return toResponseSuccess(list);
    }

    @GetMapping("/queryTyyw")
    public BasicResponse queryXx(String sfzh){
        List<Map<String,Object>> list=tsfxDjdjService.queryXx(sfzh);
        if(list.size()==1){
           return toResponseSuccess(list);
        }else{
            return toResponseMsgFail("该身份证无法在统一业务系统查询相关信息,请核实此人身份证信息");
        }
    }
}
