package com.bmsoft.analysis.zlfxchqs.controller;


import com.bmsoft.analysis.common.controller.BaseController;
import com.bmsoft.analysis.common.model.BasicResponse;
import com.bmsoft.analysis.common.model.ZlfxRequstDto;
import com.bmsoft.analysis.zlfxchqs.service.ChqsService;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/qgchqs")
@CrossOrigin(value = "*")
public class ChqsController extends BaseController {

    @Autowired
    private ChqsService chqsservice;

   //全国撤回起诉情况
    @RequestMapping("chqsajqk")
    public BasicResponse queryChqsajqk(@RequestBody ZlfxRequstDto zr){
        Map<String, Object> resultMap = new HashMap<>();
        resultMap = chqsservice.queryChqsajqk(zr);
        return toResponseSuccess(resultMap);
    }
    //全国撤回起诉情形分布
    @RequestMapping("chqsqxfb")
    public BasicResponse queryChqsqxfb(@RequestBody ZlfxRequstDto zr){
        Map<String, Object> resultMap = new HashMap<>();
        List<Map<String, Object>> qsqxfbList =  chqsservice.queryChqsqxfb(zr);
        resultMap.put("qsqxfb",qsqxfbList);
        return toResponseSuccess(resultMap);
    }
    //全国撤回起诉对比
    @RequestMapping("chqsdb")
    public BasicResponse queryChqsdb(@RequestBody ZlfxRequstDto zr){
        Map<String, Object> resultMap = new HashMap<>();
        List<Map<String, Object>> chqsdbList =  chqsservice.queryChqsdb(zr);
        resultMap.put("qsdb",chqsdbList);
        return toResponseSuccess(resultMap);
    }
    //全国撤回起诉趋势
    @RequestMapping("chqsqs")
    public BasicResponse queryChqsqs(@RequestBody ZlfxRequstDto zr){
        Map<String, Object> resultMap = new HashMap<>();
        resultMap  =  chqsservice.queryChqsqs(zr);
        return toResponseSuccess(resultMap);
    }
    //撤回起诉省份排名（全部）
    @RequestMapping("chqssfpm")
    public  BasicResponse queryChqssfpm(@RequestBody ZlfxRequstDto zr){

        PageInfo<Map<String, Object>> result = chqsservice.queryChqssfpm(zr);
        return toResponseSuccess(result);
    }
    //撤回起诉案由排名（Top 10）
    @RequestMapping("chqsaypm")
    public BasicResponse queryChqsaypm(@RequestBody ZlfxRequstDto zr){

        PageInfo<Map<String, Object>> result = chqsservice.queryChqsaypm(zr);
        return toResponseSuccess(result);
    }
    //撤回起诉案件后续处理情况
    @RequestMapping("chqshxcl")
    public BasicResponse queryChqshxcl(@RequestBody ZlfxRequstDto zr){
        Map<String, Object> resultMap = new HashMap<>();
        resultMap = chqsservice.queryChqshxcl(zr);
        return toResponseSuccess(resultMap);
    }
    //撤回起诉后处理趋势
    @RequestMapping("chqshclqs")
    public BasicResponse queryChqshclqs(@RequestBody ZlfxRequstDto zr){
        Map<String, Object> resultMap = new HashMap<>();
        Map<String, Object> maps = chqsservice.queryChqshclqs(zr);
        return toResponseSuccess(maps);
    }

    //撤回起诉后处理省份排名（全部）
    @RequestMapping("chqshclsfpm")
    public BasicResponse queryChqsHclsfpm(@RequestBody ZlfxRequstDto zr){

        PageInfo<Map<String, Object>> result = chqsservice.queryChqsHclsfpm(zr);
        return toResponseSuccess(result);
    }
    //撤回起诉后处理案由排名（Top 10）
    @RequestMapping("chqshclaypm")
    public BasicResponse queryChqsHclaypm(@RequestBody ZlfxRequstDto zr){

        PageInfo<Map<String, Object>> result = chqsservice.queryChqsHclaypm(zr);
        return toResponseSuccess(result);
    }
    //撤回起诉案件办理列表
    @RequestMapping("chqsajlist")
    public BasicResponse queryChqsajlist(@RequestBody ZlfxRequstDto zr){

        PageInfo<Map<String, Object>> result = chqsservice.queryChqsajlist(zr);
        return toResponseSuccess(result);
    }
    //撤回起诉后处理案件办理列表
    @RequestMapping("chqsajhcllist")
    public BasicResponse queryChqsajhcllist(@RequestBody ZlfxRequstDto zr){
        PageInfo<Map<String, Object>> result = chqsservice.queryChqsajhcllist(zr);
        return toResponseSuccess(result);
    }
    //撤回起诉案件人员列表
    @RequestMapping("chqsrylist")
    public BasicResponse queryChqsrylist(@RequestBody ZlfxRequstDto zr){
        PageInfo<Map<String, Object>> result = chqsservice.queryChqsrylist(zr);
        return toResponseSuccess(result);
    }
    //撤回起诉后处理案件人员列表
    @RequestMapping("chqshclrylist")
    public BasicResponse queryChqshclrylist(@RequestBody ZlfxRequstDto zr){
        PageInfo<Map<String, Object>> result = chqsservice.queryChqshclrylist(zr);
        return toResponseSuccess(result);
    }

    //撤回起诉起诉案件人员列表
    @RequestMapping("chqsqsrylist")
    public BasicResponse queryChqsqsrylist(@RequestBody ZlfxRequstDto zr){
        PageInfo<Map<String, Object>> result = chqsservice.queryChqsqsrylist(zr);
        return toResponseSuccess(result);
    }

    //人员列表
    @RequestMapping("chqsallrylist")
    public Map<String, Object> queryChqsallrylist(@RequestBody ZlfxRequstDto zr){
        Map<String, Object> result = chqsservice.queryChqsallrylist(zr);
        return result;
    }
  //案件列表
    @RequestMapping("chqsallajlist")
    public BasicResponse queryChqsallAjlist(@RequestBody ZlfxRequstDto zr){
        Map<String, Object> result = chqsservice.queryChqsallAjlist(zr);
        return toResponseSuccess(result);
    }
    
}
