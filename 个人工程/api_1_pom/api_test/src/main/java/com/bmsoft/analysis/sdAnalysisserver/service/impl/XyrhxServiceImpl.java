package com.bmsoft.analysis.sdAnalysisserver.service.impl;

import com.bmsoft.analysis.sdAnalysisserver.mapper.XyrDao;
import com.bmsoft.analysis.sdAnalysisserver.service.XyrhxService;
import com.bmsoft.analysis.utils.BeanUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class XyrhxServiceImpl implements XyrhxService {
    @Autowired
    private XyrDao xyrDao;

    @Override
    public List<Map<String, Object>> ajjbQk(String bmsah, String xyrbh) {
        List<Map<String, Object>> relist = new ArrayList<>();
        //根据部门受案号 查找所有嫌疑人
        List<Map<String, Object>> ajxyrlist = xyrDao.xyrTaQt(bmsah);
        if (!CollectionUtils.isEmpty(ajxyrlist)) {
            for (int i = 0; i < ajxyrlist.size(); i++) {
                String xyrbh1 = "";
                if (ajxyrlist.get(i).get("XYRBH") != null) {
                    xyrbh1 = (String) ajxyrlist.get(i).get("XYRBH");
                } else {
                    continue;
                }
                String zfzh1 = "";
                if (ajxyrlist.get(i).get("ZJHM") != null) {
                    zfzh1 = (String) ajxyrlist.get(i).get("ZJHM");
                } else {
                    continue;
                }

                Map<String,Object> reMap=new HashMap<>();
                //嫌疑人添加排序的标识
                if(xyrbh1.equals(xyrbh)){
                    reMap.put("sorted","1");
                }else {
                    reMap.put("sorted","2");
                }
                //每个嫌疑人基本信息
                List<Map<String, Object>> xyrjbXx = xyrDao.xryJbxx(bmsah, xyrbh1);
                Map<String, Object> xyrjbXxMap = xyrjbXx.get(0);

                //嫌疑人关联其他案件的信息
                List<Map<String, Object>> xyrGlaj = xyrDao.xyrGlaj(zfzh1, bmsah);

                if (xyrGlaj.size() > 0) {
                    xyrjbXxMap.put("SFLF", "是");
                    //关联信息
                    xyrjbXxMap.put("TAGL", xyrGlaj.size());
                }else{
                    xyrjbXxMap.put("SFLF", "否");
                    xyrjbXxMap.put("TAGL",0);
                }

                //强制措施
                List<Map<String, Object>> qzcsLists = xyrDao.xyrQzcs(bmsah, xyrbh1);
                List<Map<String, Object>> qzcsList = new ArrayList<>();
                for(int y=0;y<qzcsLists.size();y++){
                    qzcsList.add(BeanUtil.mapNull2Str(qzcsLists.get(y)));
                    if(y==0){
                        xyrjbXxMap.put("QZCS",qzcsList.get(0).get("QZCS_MC"));
                    }
                }
                xyrjbXxMap.put("qzcsList",qzcsList);
                reMap.put("xyrbjxx", BeanUtil.mapNull2Str(xyrjbXxMap));
                relist.add(reMap);
            }
        }
        return relist.stream().sorted((a,b)->Integer.parseInt(a.get("sorted").toString())-Integer.parseInt(b.get("sorted").toString())).collect(Collectors.toList());
    }

    @Override
    public List<Map<String, Object>> tafList(String bmsah, String sfzh) {
        return xyrDao.xyrGlajList(sfzh, bmsah);
    }
}
