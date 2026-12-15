package com.bmsoft.analysis.zlfxchqs.service.impl;

import com.bmsoft.analysis.common.model.ZlfxRequstDto;
import com.bmsoft.analysis.zlfxchqs.mapper.ChqsMapper;
import com.bmsoft.analysis.zlfxchqs.service.ChqsService;
import com.bmsoft.analysis.utils.DataMachUtil;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.omg.CORBA.OBJ_ADAPTER;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;


@Service
public class ChqsServiceImpl implements ChqsService {

    @Autowired
   private ChqsMapper  chqsmapper;

    DataMachUtil dmu = new DataMachUtil();
    @Override
    public Map<String, Object> queryChqsajqk(ZlfxRequstDto zr) {
        initReq(zr);
        return chqsmapper.queryChqsajqk(zr);
    }

    @Override
    public List<Map<String, Object>> queryChqsqxfb(ZlfxRequstDto zr) {
        initReq(zr);
        List<Map<String, Object>> list = new ArrayList<Map<String, Object>>();
        List<Map<String, Object>> alllist = chqsmapper.queryChqsqxfb(zr);
        if(alllist.size()>0){
            Map<String, Object> allmap = alllist.get(0);
            //Iterator<Map.Entry<String,Object>> iterator = allmap.entrySet().iterator();
            Map<String,Object> Map1 = new HashMap<>();
            Map<String,Object> Map2 = new HashMap<>();
            Map<String,Object> Map3 = new HashMap<>();
            Map<String,Object> Map4 = new HashMap<>();
            Map<String,Object> Map5 = new HashMap<>();
            Map<String,Object> Map6 = new HashMap<>();
            if("0".equals(allmap.get("BCZFZSSRS").toString())&& "0".equals(allmap.get("FZSSBFBGRSWRS").toString())&&"0".equals(allmap.get("QJXZQWWHBDRS").toString())&&
            "0".equals(allmap.get("ZJBZHZZJFSBHRS").toString())&&"0".equals(allmap.get("FLHSFJSGBRS").toString())&&"0".equals(allmap.get("QTYYRS").toString())){
                Map1.put("name","不存在犯罪事实撤回起诉人数");
                Map1.put("value","");
                Map1.put("bfb","");
                Map2.put("name","犯罪事实并非被告人所为撤回起诉人数");
                Map2.put("value","");
                Map2.put("bfb","");
                Map3.put("name","情节显著轻微危害不大撤回起诉人数");
                Map3.put("value","");
                Map3.put("bfb","");
                Map4.put("name","证据不足或者证据发生变化撤回起诉人数");
                Map4.put("value","");
                Map4.put("bfb","");
                Map5.put("name","法律和司法解释改变撤回起诉人数");
                Map5.put("value","");
                Map5.put("bfb","");
                Map6.put("name","其他原因撤回起诉人数");
                Map6.put("value","");
                Map6.put("bfb","");
            }else{
                Map1.put("name","不存在犯罪事实撤回起诉人数");
                Map1.put("value",allmap.get("BCZFZSSRS").toString());
                Map1.put("bfb",allmap.get("BCZFZSSRSL").toString());
                Map2.put("name","犯罪事实并非被告人所为撤回起诉人数");
                Map2.put("value",allmap.get("FZSSBFBGRSWRS").toString());
                Map2.put("bfb",allmap.get("FZSSBFBGRSWRSL").toString());
                Map3.put("name","情节显著轻微危害不大撤回起诉人数");
                Map3.put("value",allmap.get("QJXZQWWHBDRS").toString());
                Map3.put("bfb",allmap.get("QJXZQWWHBDRSL").toString());
                Map4.put("name","证据不足或者证据发生变化撤回起诉人数");
                Map4.put("value",allmap.get("ZJBZHZZJFSBHRS").toString());
                Map4.put("bfb",allmap.get("ZJBZHZZJFSBHRSL").toString());
                Map5.put("name","法律和司法解释改变撤回起诉人数");
                Map5.put("value",allmap.get("FLHSFJSGBRS").toString());
                Map5.put("bfb",allmap.get("FLHSFJSGBRSL").toString());
                Map6.put("name","其他原因撤回起诉人数");
                Map6.put("value",allmap.get("QTYYRS").toString());
                Map6.put("bfb",allmap.get("QTYYRSL").toString());
            }
            list.add(Map1);
            list.add(Map2);
            list.add(Map3);
            list.add(Map4);
            list.add(Map5);
            list.add(Map6);
            /*while (iterator.hasNext())
            {

                Map.Entry<String, Object> entry = iterator.next();
                String key = entry.getKey();
                String value = entry.getValue().toString();
                if("BCZFZSSRS".equals(key) || "BCZFZSSRSL".equals(key)){
                    Map<String,Object> qxfbMap = new HashMap<>();
                    qxfbMap.put("name","不存在犯罪事实撤回起诉人数");
                    qxfbMap.put("value",value);
                    list.add(qxfbMap);
                }
                if("FZSSBFBGRSWRSL".equals(key)){
                    qxfbMap.put("name","犯罪事实并非被告人所为撤回起诉人数");
                    qxfbMap.put("value",value);
                    list.add(qxfbMap);
                }
                if("QJXZQWWHBDRSL".equals(key)){
                    qxfbMap.put("name","情节显著轻微危害不大撤回起诉人数");
                    qxfbMap.put("value",value);
                    list.add(qxfbMap);
                }
                if("ZJBZHZZJFSBHRSL".equals(key)){
                    qxfbMap.put("name","证据不足或者证据发生变化撤回起诉人数");
                    qxfbMap.put("value",value);
                    list.add(qxfbMap);
                }
                if("FLHSFJSGBRSL".equals(key)){
                    qxfbMap.put("name","法律和司法解释改变撤回起诉人数");
                    qxfbMap.put("value",value);
                    list.add(qxfbMap);
                }
                if("QTYYRSL".equals(key)){
                    qxfbMap.put("name","其他原因撤回起诉人数");
                    qxfbMap.put("value",value);
                    list.add(qxfbMap);
                }
            }*/
        }

        return list;
    }

    @Override
    public List<Map<String, Object>> queryChqsdb(ZlfxRequstDto zr) {
        initReq(zr);
        return chqsmapper.queryChqsdb(zr);
    }

    @Override
    public Map queryChqsqs(ZlfxRequstDto zr) {
        Map<String,Object> resultMap = new HashMap<String,Object>();
        List<String> yflist = new ArrayList<>();//年月份
        List<String> chqsrslist = new ArrayList<>();//撤回起诉人数集合
        List<String> qsrslist = new ArrayList<>();//起诉人数集合
        List<String> chqsllist = new ArrayList<>();//撤回起诉率集合
        initReq(zr);
        List<Map<String,Object>> qsqslist =  chqsmapper.queryChqsqs(zr);
        for(Map<String,Object> map : qsqslist){
            StringBuffer buff = new StringBuffer();
            String nf = map.get("NF").toString();
            //String yf = "1".equals(map.get("YF").toString())?map.get("YF").toString().substring(0):map.get("YF").toString().substring(1);
            String yf = Integer.parseInt(map.get("YF").toString())+"";
            buff.append(nf).append("年").append(yf).append("月");
            yflist.add(buff.toString());
            String chqsrs = map.get("CHQSRS").toString();
            chqsrslist.add(chqsrs);
            String qsrs = map.get("QSRS").toString();
            qsrslist.add(qsrs);
            String chqsl =  map.get("CHQSRSZB").toString();
            chqsllist.add(chqsl);
        }
        resultMap.put("yflist",yflist);
        resultMap.put("chqsrslist",chqsrslist);
        resultMap.put("qsrslist",qsrslist);
        resultMap.put("chqsllist",chqsllist);
        return resultMap;
    }

    @Override
    public Map<String, Object> queryChqshxcl(ZlfxRequstDto zr) {
        Map<String,Object> resultMap = new HashMap<String,Object>();
        List<Map<String, Object>> list = new ArrayList<Map<String, Object>>();
        initReq(zr);
        //后续处理基本数据
        Map<String,Object> hxcldata = chqsmapper.queryChqshxcl(zr);
        //撤回起诉结果分布
        Map<String,Object> hxclqsjgdata = chqsmapper.queryChqshxcl2(zr);
        if(hxclqsjgdata != null){
            Map<String,Object> map1= new HashMap<String, Object>();
            Map<String,Object> map2= new HashMap<String, Object>();
            Map<String,Object> map3= new HashMap<String, Object>();
            if("0".equals(hxclqsjgdata.get("CHQSHBQSRS").toString())&& "0".equals(hxclqsjgdata.get("CHQSHJYZZBMCARS").toString())&&"0".equals(hxclqsjgdata.get("CHQSHTYYSDWCHAJRS").toString())){
                map1.put("name","撤回起诉后不起诉人数");
                map1.put("value","");
                map1.put("bfb","");
                map2.put("name","撤回后建议自侦部门撤案人数");
                map2.put("value","");
                map2.put("bfb","");
                map3.put("name","撤回后同意移送单位撤回人数");
                map3.put("value","");
                map3.put("bfb","");
            }else{
                map1.put("name","撤回起诉后不起诉人数");
                map1.put("value",hxclqsjgdata.get("CHQSHBQSRS").toString());
                map1.put("bfb",hxclqsjgdata.get("CHQSHTYYSDWCHAJRSL").toString());
                map2.put("name","撤回后建议自侦部门撤案人数");
                map2.put("value",hxclqsjgdata.get("CHQSHJYZZBMCARS").toString());
                map2.put("bfb",hxclqsjgdata.get("CHQSHJYZZBMCARSL").toString());
                map3.put("name","撤回后同意移送单位撤回人数");
                map3.put("value",hxclqsjgdata.get("CHQSHTYYSDWCHAJRS").toString());
                map3.put("bfb",hxclqsjgdata.get("CHQSHTYYSDWCHAJRSL").toString());
            }
            list.add(map1);
            list.add(map2);
            list.add(map3);
           /* Iterator<Map.Entry<String,Object>> iterator = hxclqsjgdata.entrySet().iterator();
            while (iterator.hasNext())
            {
                Map<String,Object> qsjgdbMap = new HashMap<>();
                Map.Entry<String, Object> entry = iterator.next();
                String key = entry.getKey();
                String value = entry.getValue().toString();
                if("CHQSHBQSRS".equals(key)){
                    qsjgdbMap.put("name","撤回起诉后不起诉人数");
                    qsjgdbMap.put("value",value);
                    list.add(qsjgdbMap);
                }
                if("CHQSHJYZZBMCARS".equals(key)){
                    qsjgdbMap.put("name","撤回后建议自侦部门撤案人数");
                    qsjgdbMap.put("value",value);
                    list.add(qsjgdbMap);
                }
                if("CHQSHTYYSDWCHAJRS".equals(key)){
                    qsjgdbMap.put("name","撤回后同意移送单位撤回人数");
                    qsjgdbMap.put("value",value);
                    list.add(qsjgdbMap);
                }
            }*/
        }
        resultMap.put("hxcldata",hxcldata);
        resultMap.put("hxclqsjgdata",list);
        return resultMap;
    }

    @Override
    public PageInfo<Map<String, Object>> queryChqssfpm(ZlfxRequstDto zr) {
        initReq(zr);
        PageHelper.startPage(zr.getPageNum(), zr.getPageSize());
        List<Map<String, Object>> list  = chqsmapper.queryChqssfpm(zr);
        PageInfo<Map<String, Object>> pageInfo = new PageInfo<Map<String, Object>>(list);
        return pageInfo;
    }

    @Override
    public PageInfo<Map<String, Object>> queryChqsaypm(ZlfxRequstDto zr) {
        initReq(zr);
        PageHelper.startPage(zr.getPageNum(), zr.getPageSize());
        List<Map<String, Object>> list  = chqsmapper.queryChqsaypm(zr);
        PageInfo<Map<String, Object>> pageInfo = new PageInfo<Map<String, Object>>(list);
        return pageInfo;
    }

    @Override
    public PageInfo<Map<String, Object>> queryChqsHclsfpm(ZlfxRequstDto zr) {
        initReq(zr);
        PageHelper.startPage(zr.getPageNum(), zr.getPageSize());
        List<Map<String, Object>> list  = chqsmapper.queryChqsHclsfpm(zr);
        PageInfo<Map<String, Object>> pageInfo = new PageInfo<Map<String, Object>>(list);
        return pageInfo;
    }

    @Override
    public PageInfo<Map<String, Object>> queryChqsHclaypm(ZlfxRequstDto zr) {
        initReq(zr);
        PageHelper.startPage(zr.getPageNum(), zr.getPageSize());
        List<Map<String, Object>> list  = chqsmapper.queryChqsHclaypm(zr);
        PageInfo<Map<String, Object>> pageInfo = new PageInfo<Map<String, Object>>(list);
        return pageInfo;
    }

    @Override
    public Map<String, Object> queryChqshclqs(ZlfxRequstDto zr) {
        Map<String, Object> resultMap = new HashMap<String, Object>();
        List<String> yflist = new ArrayList<>();//年月份
        List<String> chqsrslist = new ArrayList<>();//撤回起诉人数集合
        List<String> chqshclrslist = new ArrayList<>();//撤回起诉后处理人数集合
        List<String> chhcllist = new ArrayList<>();//撤回后处理(人)率集合
        initReq(zr);
        List<Map<String,Object>> list = chqsmapper.queryChqshclqs(zr);
        for(Map<String,Object> map : list){
            StringBuffer buff = new StringBuffer();
            String nf = map.get("NF").toString();
            /*String yf = "1".equals(map.get("YF").toString())?map.get("YF").toString().substring(0):map.get("YF").toString().substring(1);
            buff.append(nf).append("年").append(yf).append("月");*/
            String yf = Integer.parseInt(map.get("YF").toString())+"";
            buff.append(nf).append("年").append(yf).append("月");
            yflist.add(buff.toString());
            String chqsrs = map.get("CHQSRS").toString();
            chqsrslist.add(chqsrs);
            String chqshclrs = map.get("CHQSHCLRS").toString();
            chqshclrslist.add(chqshclrs);
            String chqsl =  map.get("CHQSHCLRSL").toString();
            chhcllist.add(chqsl);
        }
        resultMap.put("yflist",yflist);
        resultMap.put("chqsrslist",chqsrslist);
        resultMap.put("chqshclrslist",chqshclrslist);
        resultMap.put("chhcllist",chhcllist);
        return resultMap;
    }

    @Override
    public PageInfo<Map<String, Object>> queryChqsajlist(ZlfxRequstDto zr) {
        initReq(zr);
        PageHelper.startPage(zr.getPageNum(), zr.getPageSize());
        List<Map<String,Object>> list = chqsmapper.queryChqsajlist(zr);
        PageInfo<Map<String, Object>> pageInfo = new PageInfo<Map<String, Object>>(list);
        return pageInfo;
    }

    @Override
    public PageInfo<Map<String, Object>> queryChqsajhcllist(ZlfxRequstDto zr) {
        initReq(zr);
        PageHelper.startPage(zr.getPageNum(), zr.getPageSize());
        List<Map<String,Object>> list = chqsmapper.queryChqsajhcllist(zr);
        PageInfo<Map<String, Object>> pageInfo = new PageInfo<Map<String, Object>>(list);
        return pageInfo;
    }

    @Override
    public PageInfo<Map<String, Object>> queryChqsrylist(ZlfxRequstDto zr) {
        initReq(zr);
        PageHelper.startPage(zr.getPageNum(), zr.getPageSize());
        List<Map<String,Object>> list = chqsmapper.queryChqsrylist(zr);
        PageInfo<Map<String, Object>> pageInfo = new PageInfo<Map<String, Object>>(list);
        return pageInfo;
    }

    @Override
    public PageInfo<Map<String, Object>> queryChqshclrylist(ZlfxRequstDto zr) {
        initReq(zr);
        PageHelper.startPage(zr.getPageNum(), zr.getPageSize());
        List<Map<String,Object>> list = chqsmapper.queryChqshclrylist(zr);
        PageInfo<Map<String, Object>> pageInfo = new PageInfo<Map<String, Object>>(list);
        return pageInfo;
    }

    @Override
    public PageInfo<Map<String, Object>> queryChqsqsrylist(ZlfxRequstDto zr) {
        initReq(zr);
        PageHelper.startPage(zr.getPageNum(), zr.getPageSize());
        List<Map<String,Object>> list = chqsmapper.queryChqsqsrylist(zr);
        PageInfo<Map<String, Object>> pageInfo = new PageInfo<Map<String, Object>>(list);
        return pageInfo;
    }
    //人员列表(根据传递的从查询人员标识，查询相应人员列表)
    @Override
    public Map<String, Object> queryChqsallrylist(ZlfxRequstDto zr) {
        Map<String,Object> resultmap = new HashMap<String,Object>();
        initReq(zr);
        PageHelper.startPage(zr.getPageNum(), zr.getPageSize());
        List<Map<String,Object>> list = new ArrayList<Map<String,Object>>();
        switch (zr.getRybs()) {
            case "qsry": 	 list = chqsmapper.queryChqsqsrylist(zr); break;
            case "chqshclry": list = chqsmapper.queryChqshclrylist(zr); break;
            case "chqsry": list = chqsmapper.queryChqsrylist(zr); break;
        }
        List<Map<String,Object>> title = queryAllRylist(list, zr.getRybs());
        PageInfo<Map<String, Object>> pageInfo = new PageInfo<Map<String, Object>>(list);
        resultmap.put("total",pageInfo.getTotal());
        resultmap.put("tablehead",title);
        resultmap.put("tablebody",list);
        return resultmap;
    }

    //案件列表(根据传递的查询氨案件标识《撤回起诉案件：chqsaj,撤回起诉后处理案件：chqshclaj》，查询相应案件列表)
    @Override
    public Map<String, Object> queryChqsallAjlist(ZlfxRequstDto zr) {
        Map<String,Object> resultmap = new HashMap<String,Object>();
        initReq(zr);
        PageHelper.startPage(zr.getPageNum(), zr.getPageSize());
        List<Map<String,Object>> list = new ArrayList<Map<String,Object>>();
        switch (zr.getAjbs()) {
            case "chqsaj": 	 list = chqsmapper.queryChqsajlist(zr); break;
            case "chqshclaj": list = chqsmapper.queryChqsajhcllist(zr); break;
        }
        List<Map<String,Object>> title = queryAllAjlist(list, zr.getAjbs());
        PageInfo<Map<String, Object>> pageInfo = new PageInfo<Map<String, Object>>(list);
        resultmap.put("total",pageInfo.getTotal());
        resultmap.put("tablehead",title);
        resultmap.put("tablebody",list);
        return resultmap;
    }

    private ZlfxRequstDto initReq(ZlfxRequstDto zr) {
        zr.setLvl(dmu.getCodeLvl(zr.getCode()));
        zr.setNextLvl(dmu.getNextLvl(zr.getLvl()));
        zr.setUpBeginTime(dmu.getTbDate(zr.getBeginTime()));
        zr.setUpEndTime(dmu.getTbDate(zr.getEndTime()));
        return zr;
    }
    //查询人员动态table表头
    public List<Map<String,Object>> queryAllRylist(List<Map<String,Object>> list,String type){
        List<Map<String,Object>> titlelist = new ArrayList<Map<String,Object>>();
        if(list.size()>0){
            Map<String,Object> map = list.get(0);
            Iterator<Map.Entry<String,Object>> iterator = map.entrySet().iterator();
            while (iterator.hasNext()){
                Map<String, Object> newmap = new HashMap<String, Object>();
                Map.Entry<String, Object> entry = iterator.next();
                String key = entry.getKey();
                if("qsry".equals(type)){
                    switch (key) {
                        case "XH":
                            newmap.put("title","序号");
                            newmap.put("field","XH");
                             break;
                        case "BMSAH":
                            newmap.put("title","部门受案号");
                            newmap.put("field","BMSAH");
                            break;
                        case "XYRBH":
                            newmap.put("title","嫌疑人编码");
                            newmap.put("field","XYRBH");
                            break;
                        case "XM":
                            newmap.put("title","嫌疑人姓名");
                            newmap.put("field","XM");
                            break;
                        case "ZJHM":
                            newmap.put("title","证件号码");
                            newmap.put("field","ZJHM");
                            break;
                        case "XB_MC":
                            newmap.put("title","性别");
                            newmap.put("field","XB_MC");
                            break;
                        case "SDAY_AYMC":
                            newmap.put("title","涉嫌案由");
                            newmap.put("field","SDAY_AYMC");
                            break;
                        case "AJMC":
                            newmap.put("title","案件名称");
                            newmap.put("field","AJMC");
                            break;
                        case "SJRQ":
                            newmap.put("title","审结日期");
                            newmap.put("field","SJRQ");
                            break;
                        case "SJCLJG_MC":
                            newmap.put("title","审结处理结果");
                            newmap.put("field","SJCLJG_MC");
                            break;
                        case "CBDW_MC":
                            newmap.put("title","承办单位");
                            newmap.put("field","CBDW_MC");
                            break;
                        case "CBBM_MC":
                            newmap.put("title","承办部门");
                            newmap.put("field","CBBM_MC");
                            break;
                        case "CBR":
                            newmap.put("title","承办人");
                            newmap.put("field","CBR");
                            break;
                    }
                }else if("chqshclry".equals(type)){
                    switch (key) {
                        case "XH":
                            newmap.put("title","序号");
                            newmap.put("field","XH");
                            break;
                        case "BMSAH":
                            newmap.put("title","部门受案号");
                            newmap.put("field","BMSAH");
                            break;
                        case "AJLB_MC":
                            newmap.put("title","案件类别");
                            newmap.put("field","AJLB_MC");
                            break;
                        case "CHQSHCLRQ":
                            newmap.put("title","处理日期");
                            newmap.put("field","CHQSHCLRQ");
                            break;
                        case "XM":
                            newmap.put("title","姓名");
                            newmap.put("field","XM");
                            break;
                        case "CHQSHCLJG_MC":
                            newmap.put("title","处理结果");
                            newmap.put("field","CHQSHCLJG_MC");
                            break;
                        case "CBDW_MC":
                            newmap.put("title","承办单位");
                            newmap.put("field","CBDW_MC");
                            break;
                        case "CBBM_MC":
                            newmap.put("title","承办部门");
                            newmap.put("field","CBBM_MC");
                            break;
                        case "CBR":
                            newmap.put("title","承办人");
                            newmap.put("field","CBR");
                            break;
                    }
                }else if("chqsry".equals(type)){
                    switch (key) {
                        case "XH":
                            newmap.put("title","序号");
                            newmap.put("field","XH");
                            break;
                        case "BMSAH":
                            newmap.put("title","部门受案号");
                            newmap.put("field","BMSAH");
                            break;
                        case "XYRBH":
                            newmap.put("title","嫌疑人编号");
                            newmap.put("field","XYRBH");
                            break;
                        case "XM":
                            newmap.put("title","嫌疑人姓名");
                            newmap.put("field","XM");
                            break;
                        case "ZJHM":
                            newmap.put("title","证件号码");
                            newmap.put("field","ZJHM");
                            break;
                        case "XB_MC":
                            newmap.put("title","性别");
                            newmap.put("field","XB_MC");
                            break;
                        case "YSAY_AYMC":
                            newmap.put("title","涉嫌案由");
                            newmap.put("field","YSAY_AYMC");
                            break;
                        case "AJMC":
                            newmap.put("title","案件名称");
                            newmap.put("field","AJMC");
                            break;
                        case "SJRQ":
                            newmap.put("title","审结日期");
                            newmap.put("field","SJRQ");
                            break;
                        case "SJCLJG_MC":
                            newmap.put("title","审结处理结果");
                            newmap.put("field","SJCLJG_MC");
                            break;
                        case "CBDW_MC":
                            newmap.put("title","承办单位");
                            newmap.put("field","CBDW_MC");
                            break;
                        case "CBBM_MC":
                            newmap.put("title","承办部门");
                            newmap.put("field","CBBM_MC");
                            break;
                        case "CBR":
                            newmap.put("title","承办人");
                            newmap.put("field","CBR");
                            break;
                    }
                }
                titlelist.add(newmap);
            }

        }else{
            if("qsry".equals(type)){
              for(int i = 0;i<13;i++){
                  Map<String, Object> newmap = new HashMap<String, Object>();
                  switch (i) {
                      case 0:
                          newmap.put("title","序号");
                          newmap.put("field","XH");
                          break;
                      case 1:
                          newmap.put("title","部门受案号");
                          newmap.put("field","BMSAH");
                          break;
                      case 2:
                          newmap.put("title","嫌疑人编码");
                          newmap.put("field","XYRBH");
                          break;
                      case 3:
                          newmap.put("title","嫌疑人姓名");
                          newmap.put("field","XM");
                          break;
                      case 4:
                          newmap.put("title","证件号码");
                          newmap.put("field","ZJHM");
                          break;
                      case 5:
                          newmap.put("title","性别");
                          newmap.put("field","XB_MC");
                          break;
                      case 6:
                          newmap.put("title","涉嫌案由");
                          newmap.put("field","SDAY_AYMC");
                          break;
                      case 7:
                          newmap.put("title","案件名称");
                          newmap.put("field","AJMC");
                          break;
                      case 8:
                          newmap.put("title","审结日期");
                          newmap.put("field","SJRQ");
                          break;
                      case 9:
                          newmap.put("title","审结处理结果");
                          newmap.put("field","SJCLJG_MC");
                          break;
                      case 10:
                          newmap.put("title","承办单位");
                          newmap.put("field","CBDW_MC");
                          break;
                      case 11:
                          newmap.put("title","承办部门");
                          newmap.put("field","CBBM_MC");
                          break;
                      case 12:
                          newmap.put("title","承办人");
                          newmap.put("field","CBR");
                          break;
                  }

                  titlelist.add(newmap);
              }
            }else if("chqshclry".equals(type)){
                for(int i = 0;i<9;i++){
                    Map<String, Object> newmap = new HashMap<String, Object>();
                    switch (i) {
                        case 0:
                            newmap.put("title","序号");
                            newmap.put("field","XH");
                            break;
                        case 1:
                            newmap.put("title","部门受案号");
                            newmap.put("field","BMSAH");
                            break;
                        case 2:
                            newmap.put("title","案件类别");
                            newmap.put("field","AJLB_MC");
                            break;
                        case 3:
                            newmap.put("title","处理日期");
                            newmap.put("field","CHQSHCLRQ");
                            break;
                        case 4:
                            newmap.put("title","姓名");
                            newmap.put("field","XM");
                            break;
                        case 5:
                            newmap.put("title","处理结果");
                            newmap.put("field","CHQSHCLJG_MC");
                            break;
                        case 6:
                            newmap.put("title","承办单位");
                            newmap.put("field","CBDW_MC");
                            break;
                        case 7:
                            newmap.put("title","承办部门");
                            newmap.put("field","CBBM_MC");
                            break;
                        case 8:
                            newmap.put("title","承办人");
                            newmap.put("field","CBR");
                            break;
                    }
                    titlelist.add(newmap);
            }
        }else if("chqsry".equals(type)){
                Map<String, Object> newmap = new HashMap<String, Object>();
                for(int i =0;i<13;i++){
                    switch (i) {
                        case 0:
                            newmap.put("title","序号");
                            newmap.put("field","XH");
                            break;
                        case 1:
                            newmap.put("title","部门受案号");
                            newmap.put("field","BMSAH");
                            break;
                        case 2:
                            newmap.put("title","嫌疑人编号");
                            newmap.put("field","XYRBH");
                            break;
                        case 3:
                            newmap.put("title","嫌疑人姓名");
                            newmap.put("field","XM");
                            break;
                        case 4:
                            newmap.put("title","证件号码");
                            newmap.put("field","ZJHM");
                            break;
                        case 5:
                            newmap.put("title","性别");
                            newmap.put("field","XB_MC");
                            break;
                        case 6:
                            newmap.put("title","涉嫌案由");
                            newmap.put("field","YSAY_AYMC");
                            break;
                        case 7:
                            newmap.put("title","案件名称");
                            newmap.put("field","AJMC");
                            break;
                        case 8:
                            newmap.put("title","审结日期");
                            newmap.put("field","SJRQ");
                            break;
                        case 9:
                            newmap.put("title","审结处理结果");
                            newmap.put("field","SJCLJG_MC");
                            break;
                        case 10:
                            newmap.put("title","承办单位");
                            newmap.put("field","CBDW_MC");
                            break;
                        case 11:
                            newmap.put("title","承办部门");
                            newmap.put("field","CBBM_MC");
                            break;
                        case 12:
                            newmap.put("title","承办人");
                            newmap.put("field","CBR");
                            break;
                    }
                    titlelist.add(newmap);
                }
            }
        }

        return  titlelist;
    }

    //查询案件动态table表头
    public List<Map<String,Object>> queryAllAjlist(List<Map<String,Object>> list,String type){
        List<Map<String,Object>> titlelist = new ArrayList<Map<String,Object>>();
        if(list.size()>0){
            Map<String,Object> map = list.get(0);
            Iterator<Map.Entry<String,Object>> iterator = map.entrySet().iterator();
            while (iterator.hasNext()){
                Map<String, Object> newmap = new HashMap<String, Object>();
                Map.Entry<String, Object> entry = iterator.next();
                String key = entry.getKey();
                if("chqsaj".equals(type)){
                    switch (key) {
                        case "XH":
                            newmap.put("title","序号");
                            newmap.put("field","XH");
                            break;
                        case "BMSAH":
                            newmap.put("title","部门受案号");
                            newmap.put("field","BMSAH");
                            break;
                        case "AJMC":
                            newmap.put("title","案件名称");
                            newmap.put("field","AJMC");
                            break;
                        case "YSAY_AYMC":
                            newmap.put("title","移送案由");
                            newmap.put("field","YSAY_AYMC");
                            break;
                        case "SJRQ":
                            newmap.put("title","审结日期");
                            newmap.put("field","SJRQ");
                            break;
                        case "SJQK_MC":
                            newmap.put("title","审结处理结果");
                            newmap.put("field","SJQK_MC");
                            break;
                        case "CBDW_MC":
                            newmap.put("title","承办单位");
                            newmap.put("field","CBDW_MC");
                            break;
                        case "CBBM_MC":
                            newmap.put("title","承办部门");
                            newmap.put("field","CBBM_MC");
                            break;
                        case "CBR":
                            newmap.put("title","承办人");
                            newmap.put("field","CBR");
                            break;
                    }
                }else if("chqshclaj".equals(type)){
                    switch (key) {
                        case "XH":
                            newmap.put("title","序号");
                            newmap.put("field","XH");
                            break;
                        case "BMSAH":
                            newmap.put("title","部门受案号");
                            newmap.put("field","BMSAH");
                            break;
                        case "AJLB_MC":
                            newmap.put("title","案件类别");
                            newmap.put("field","AJLB_MC");
                            break;
                        case "CHQSHCLRQ":
                            newmap.put("title","处理日期");
                            newmap.put("field","CHQSHCLRQ");
                            break;
                        case "AJMC":
                            newmap.put("title","案件名称");
                            newmap.put("field","AJMC");
                            break;
                        case "CHQSHCLJG_MC":
                            newmap.put("title","处理方式");
                            newmap.put("field","CHQSHCLJG_MC");
                            break;
                        case "CBDW_MC":
                            newmap.put("title","承办单位");
                            newmap.put("field","CBDW_MC");
                            break;
                        case "CBBM_MC":
                            newmap.put("title","承办部门");
                            newmap.put("field","CBBM_MC");
                            break;
                        case "CBR":
                            newmap.put("title","承办人");
                            newmap.put("field","CBR");
                            break;
                    }
                }
                titlelist.add(newmap);
            }

        }else{
            if("chqsal".equals(type)){
                for(int i = 0;i<9;i++){
                    Map<String, Object> newmap = new HashMap<String, Object>();
                    switch (i) {
                        case 0:
                            newmap.put("title","序号");
                            newmap.put("field","XH");
                            break;
                        case 1:
                            newmap.put("title","部门受案号");
                            newmap.put("field","BMSAH");
                            break;
                        case 2:
                            newmap.put("title","案件名称");
                            newmap.put("field","AJMC");
                            break;
                        case 3:
                            newmap.put("title","移送案由");
                            newmap.put("field","YSAY_AYMC");
                            break;
                        case 4:
                            newmap.put("title","审结日期");
                            newmap.put("field","SJRQ");
                            break;
                        case 5:
                            newmap.put("title","审结处理结果");
                            newmap.put("field","SJQK_MC");
                            break;
                        case 6:
                            newmap.put("title","承办单位");
                            newmap.put("field","CBDW_MC");
                            break;
                        case 7:
                            newmap.put("title","承办部门");
                            newmap.put("field","CBBM_MC");
                            break;
                        case 8:
                            newmap.put("title","承办人");
                            newmap.put("field","CBR");
                            break;
                    }
                    titlelist.add(newmap);
                }
            }else if("chqshclal".equals(type)){
                for(int i = 0;i<9;i++){
                    Map<String, Object> newmap = new HashMap<String, Object>();
                    switch (i) {
                        case 0:
                            newmap.put("title","序号");
                            newmap.put("field","XH");
                            break;
                        case 1:
                            newmap.put("title","部门受案号");
                            newmap.put("field","BMSAH");
                            break;
                        case 2:
                            newmap.put("title","案件类别");
                            newmap.put("field","AJLB_MC");
                            break;
                        case 3:
                            newmap.put("title","处理日期");
                            newmap.put("field","CHQSHCLRQ");
                            break;
                        case 4:
                            newmap.put("title","案件名称");
                            newmap.put("field","AJMC");
                            break;
                        case 5:
                            newmap.put("title","处理方式");
                            newmap.put("field","CHQSHCLJG_MC");
                            break;
                        case 6:
                            newmap.put("title","承办单位");
                            newmap.put("field","CBDW_MC");
                            break;
                        case 7:
                            newmap.put("title","承办部门");
                            newmap.put("field","CBBM_MC");
                            break;
                        case 8:
                            newmap.put("title","承办人");
                            newmap.put("field","CBR");
                            break;
                    }
                    titlelist.add(newmap);
                }
            }
        }
        return  titlelist;
    }
}
