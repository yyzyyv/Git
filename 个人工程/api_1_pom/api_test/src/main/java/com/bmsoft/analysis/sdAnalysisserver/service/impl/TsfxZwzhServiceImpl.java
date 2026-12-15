package com.bmsoft.analysis.sdAnalysisserver.service.impl;

import com.bmsoft.analysis.sdAnalysisserver.mapper.OaDao;
import com.bmsoft.analysis.sdAnalysisserver.service.TsfxZwzhService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class TsfxZwzhServiceImpl implements TsfxZwzhService {
    @Autowired
    private OaDao oaDao;

    @Override
    public Map<String, Object> queryAll() {
        Map<String, Object> map=new HashMap<>();

        List<Map<String, Object>> listFwCount = oaDao.queryFwCount();
        map.put("fwCount",listFwCount.get(0).get("FWCOUNT"));
        List<Map<String, Object>> list1SwCount = oaDao.querySwCount();
        map.put("swCount",list1SwCount.get(0).get("SWCOUNT"));
        List<Map<String, Object>> list1 = oaDao.queryFwQk();
        map.put("p1",list1);
        List<Map<String, Object>> list2 = oaDao.queryFwMj();
        map.put("p2",list2);
        List<Map<String, Object>> list3 = oaDao.queryFwDw();
        if(list3.size()>10){
            List list3fz = new ArrayList<>();
            int count=0;
            for(int i=0;i<list3.size();i++){
                if(i<10){
                    list3fz.add(list3.get(i));
                }else{
                    count+=Integer.parseInt(list3.get(i).get("value").toString());
                }
            }
            Map fwqtMap=new HashMap<>();
            fwqtMap.put("name","其它");
            fwqtMap.put("value",count);
            list3fz.add(fwqtMap);
            map.put("p3",list3fz);
        }else{
            map.put("p3",list3);
        }
        List<Map<String, Object>> list4 = oaDao.querySwQk();
        map.put("p4",list4);
        List<Map<String, Object>> list5 = oaDao.querySwMj();
        map.put("p5",list5);
        List<Map<String, Object>> list6 = oaDao.querySwDw();
        if(list6.size()>10){
            List list6Sz = new ArrayList<>();
            int count=0;
            for(int i=0;i<list6.size();i++){
                if(i<10){
                    list6Sz.add(list6.get(i));
                }else{
                    count+=Integer.parseInt(list6.get(i).get("value").toString());
                }
            }
            Map SwqtMap=new HashMap<>();
            SwqtMap.put("name","其它");
            SwqtMap.put("value",count);
            list6Sz.add(SwqtMap);
            map.put("p6",list6Sz);
        }else{
            map.put("p6",list6);
        }
        return map;
    }
}
