package com.bmsoft.analysis.sdAnalysisserver.service.impl;

import com.bmsoft.analysis.sdAnalysisserver.mapper.TsfxDwglDao;
import com.bmsoft.analysis.sdAnalysisserver.mapper.TyyhDao;
import com.bmsoft.analysis.sdAnalysisserver.service.TsfxDjdjService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


@Service
public class TsfxDjdjServiceImpl implements TsfxDjdjService {

    @Autowired
    TsfxDwglDao tsfxDwglDao;
    @Autowired
    TyyhDao tyyhDao;

    public List<Map<String, Object>> getZzjgTree(String dwbmStr) {
        String type="";
        //根据现在的情况，当首次进入的时候是空，就按照全省的计算。后期会根据登录人的取值的单位编码，如果截取单位编码是6位的时候判定是该数据
        if(dwbmStr.equals("")||dwbmStr.length()==6){
             type="1";
        }else{
            type="2";
        }
        List<Map<String, Object>> zjjgTree = tsfxDwglDao.getZjjgTree(dwbmStr,type);
        List<Map<String, Object>> list = new ArrayList<>();
        for (Map map1 : zjjgTree) {
            String dwbm = map1.get("DWBM").toString();
            String dwmc = map1.get("DWMC").toString();
            Map<String, Object> map2 = new HashMap<>();
            //返回的数据单位名称都是从省到院的全称，所有需要进行截取
            if (dwmc.contains("山东省") && dwmc.length() > 4) {
                dwmc = dwmc.substring(3, 6);
            }
            if (map1.get("FDWBM") != null) {
                map2.put("pId", map1.get("FDWBM").toString());
                map2.put("id", dwbm);
                map2.put("name", dwmc);

                //这里返回的数据父级节点的数据都是地区，以济南为例，济南市-济南市院-历下区院，前者是父级后两者是子级
                if (map1.get("TYPEID").toString().equals("C008")) {
                    map2.put("type", 2);
                    map2.put("open", false);
                } else {
                    map2.put("type", 3);
                    map2.put("open", false);
                }
                list.add(map2);
            } else {
                map2.put("id", dwbm);
                map2.put("name", dwmc);
                map2.put("open", true);
                map2.put("type", 1);
                list.add(map2);
            }
        }
            return list;
    }

    @Override
    public Map<String, Object> queryData(String dwbm, String type) {
        Map<String, Object> dataMap = new HashMap<>();

        Map<String, Object> dwCountList = tsfxDwglDao.dwCount(dwbm, type);
        Map<String, Object> dwyeCountList = tsfxDwglDao.dwyeCount(dwbm, type);
        List<Map<String, Object>> list1 = tsfxDwglDao.queryP1(dwbm, type);
        List<Map<String, Object>> list2 = tsfxDwglDao.queryP2(dwbm, type);
        List<Map<String, Object>> list3 = tsfxDwglDao.queryP3(dwbm, type);
        List p4name = new ArrayList<>();
        List<Map<String, Object>> list4 = tsfxDwglDao.queryP4(dwbm, type);
        for (Map map : list4) {
            // 如果是等于9 这说明是省院和市院，所以要排除省院
            if(map.get("dwbm").toString().length()==9&&!map.get("dwbm").toString().equals("00103702T")){
                p4name.add(map.get("name").toString().substring(3));
            }else{
                p4name.add(map.get("name"));
            }
        }
        Map<String, Object> p4Map = new HashMap<>();
        p4Map.put("name", p4name);
        p4Map.put("data", list4);

        List<Map<String, Object>> list5 = tsfxDwglDao.queryP5(dwbm, type);
        List<Map<String, Object>> list6 = tsfxDwglDao.queryP6(dwbm, type);
        List<Map<String, Object>> list7 = tsfxDwglDao.queryP7(dwbm, type);
        //奖励信息
        List<Map<String, Object>> list8 = tsfxDwglDao.queryP8(dwbm, type);
        List<Map<String, Object>> list9 = tsfxDwglDao.queryP9(dwbm, type);
        List p9name = new ArrayList<>();
        new ArrayList<>();
        for (Map map : list9) {
            p9name.add(map.get("name"));
        }
        Map<String, Object> p9Map = new HashMap<>();
        p9Map.put("name", p9name);
        p9Map.put("data", list9);
        dataMap.put("dwCount", dwCountList);
        dataMap.put("dwyeCount", dwyeCountList);
        dataMap.put("p1", list1);
        dataMap.put("p2", list2);
        dataMap.put("p3", list3);
        dataMap.put("p4", p4Map);
        dataMap.put("p5", list5);
        dataMap.put("p6", list6);
        dataMap.put("p7", list7);
        dataMap.put("p8", list8);
        dataMap.put("p9", p9Map);
        return dataMap;
    }

    @Override
    public Map<String, List> getCriteriaList() {
        Map<String, List> map = new HashMap<>();
        List<Map<String, Object>> list = tsfxDwglDao.queryZzmm();
        List<Map<String, Object>> list1 = tsfxDwglDao.querySzbz();
        List<Map<String, Object>> list2 = tsfxDwglDao.queryZgxl();
        List<Map<String, Object>> list3 = tsfxDwglDao.queryFl();
        map.put("zzmm", list);
        map.put("szbz", list1);
        map.put("zgxl", list2);
        map.put("fl", list3);
        return map;
    }

    @Override
    public List<Map<String, Object>> QueryJcg(String xm, String dwbm, String zzmmbm, String sfye, String nlbm, String zgxlbm, String flbm, String swbm, String zbqkbm) {
        List<Map<String, Object>> list = tsfxDwglDao.QueryJcg(xm, dwbm, zzmmbm, sfye, nlbm, zgxlbm, flbm, swbm, zbqkbm);
        return list;
    }

    @Override
    public Map<String, Object> querydyData(String dwbm, String type) {
        Map<String, Object> dataMap = new HashMap<>();
        Map<String, Object> map = tsfxDwglDao.dyCount(dwbm, type);
        Map<String, Object> map1 = tsfxDwglDao.dyCount1(dwbm, type);
        Map<String, Object> map2 = tsfxDwglDao.dyCount2(dwbm, type);
        Map<String, Object> map3 = tsfxDwglDao.dyCount3(dwbm, type);
        String dycount1 = String.format("%.2f", Double.parseDouble(map1.get("dycount1").toString()) * 100 / Double.parseDouble(map.get("dycount").toString()));
        map1.put("dycount1", dycount1);
        String dycount2 = String.format("%.2f", Double.parseDouble(map2.get("dycount2").toString()) * 100 / Double.parseDouble(map.get("dycount").toString()));
        map2.put("dycount2", dycount2);
        String dycount3 = String.format("%.2f", Double.parseDouble(map3.get("dycount3").toString()) * 100 / Double.parseDouble(map.get("dycount").toString()));
        map3.put("dycount3", dycount3);
        dataMap.put("dycount", map);
        dataMap.put("dycount1", map1);
        dataMap.put("dycount2", map2);
        dataMap.put("dycount3", map3);
        //查询下属各地市
        List<Map<String, Object>> list10 = tsfxDwglDao.queryP10(dwbm, type);
        List p10name = new ArrayList();
        for (Map map10 : list10) {
            if(map10.get("dwbm").toString().length()==9&&!map10.get("dwbm").toString().equals("00103702T")){
                p10name.add(map10.get("name").toString().substring(3));
            }else{
                p10name.add(map10.get("name"));
            }
        }
        Map<String, Object> p10map = new HashMap<>();
        p10map.put("name", p10name);
        p10map.put("data", list10);
        dataMap.put("p10", p10map);
        List<Map<String, Object>> list11 = tsfxDwglDao.queryP11(dwbm, type);
        dataMap.put("p11", list11);
        List<Map<String, Object>> list12 = tsfxDwglDao.queryP12(dwbm, type);
        dataMap.put("p12", list12);
        List<Map<String, Object>> list13 = tsfxDwglDao.queryP13(dwbm, type);
        dataMap.put("p13", list13);
        return dataMap;
    }

    @Override
    public List<Map<String, Object>> queryJc(String jcbm,String bmbm,String dwbm,String xm,String start,String end) {
        List<Map<String, Object>> list = tsfxDwglDao.queryJc(jcbm, bmbm, dwbm,xm,start,end);
        return list;
    }

    @Override
    public List<Map<String, Object>> queryJclb() {
        List<Map<String, Object>> list = tsfxDwglDao.queryJclb();
        return list;
    }

    @Override
    public List<Map<String, Object>> queryXx(String sfzh) {
        return tyyhDao.queryDwbmAndGh(sfzh);
    }

    @Override
    public List<Map<String, Object>> dwglLogin(String cardId) {
        return tsfxDwglDao.dwglLogin(cardId);
    }


}
