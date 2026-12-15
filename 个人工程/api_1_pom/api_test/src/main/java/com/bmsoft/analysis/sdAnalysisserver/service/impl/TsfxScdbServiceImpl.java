package com.bmsoft.analysis.sdAnalysisserver.service.impl;

import com.bmsoft.analysis.sdAnalysisserver.mapper.TyyhDao;
import com.bmsoft.analysis.sdAnalysisserver.mapper.tsfxScdb194Dao;
import com.bmsoft.analysis.sdAnalysisserver.model.pieModel;
import com.bmsoft.analysis.sdAnalysisserver.service.TsfxScdbService;
import com.bmsoft.analysis.sdAnalysisserver.service.TsfxScqsService;
import com.bmsoft.analysis.utils.DateUtil;
import com.bmsoft.analysis.utils.DwmcUtil;
import com.bmsoft.analysis.utils.OracleUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.sql.Clob;
import java.sql.SQLException;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.stream.Collectors;

@Service
public class TsfxScdbServiceImpl implements TsfxScdbService {

    @Autowired
    private tsfxScdb194Dao testDao;

    @Autowired
    private TyyhDao tyyhDao;

    @Autowired
    private TsfxScqsService qsService;

    volatile Map<String,Object> pballDataMap = new HashMap<>();

    List<Map<String,Object>> allList = new ArrayList<>();

    @Override
    public  List<Map<String, Object>> queryDituData(String bmId,String dwbm,String fdwbm,String dituType,String startDate,String endDate) {

        String newbmId = "";
        if(bmId.indexOf(",") != -1){
            String[] split = bmId.split(",");
            StringBuffer sb  =  new StringBuffer();
            sb.append("'");
            for (String s : split){
                sb.append(s).append("'").append(",'");
            }
            newbmId = sb.substring(0,sb.length()-2);
        }else{
            StringBuffer sb  =  new StringBuffer();
            sb.append("'").append(bmId).append("'");
            newbmId = sb.toString();
        }
        //查询配置表数据
        List<Map<String, Object>> pzList = tyyhDao.queryPzb(newbmId,"01");
        allList = new ArrayList<>();
        runable runable = new runable();
        runable.setBmId(bmId);
        runable.setDwbm(dwbm);
        runable.setFdwbm(fdwbm);
        runable.setEndDate(endDate);
        runable.setPzList(pzList);
        runable.setStartDate(startDate);

        List<Thread> works = new ArrayList<>();
        //判断线程数，每5个一个线程
        int threadCount = pzList.size()%1==0 ? pzList.size()/1 : pzList.size()/1+1;
        for (int i=0;i<threadCount;i++){
            Thread t = new Thread(runable,String.valueOf(i));
            t.start();
            works.add(t);
        }

       // 审查逮捕地图，编码为S0058 pb，审查起诉地图，编码为S0060 qs
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        if("pb".equals(dituType)){
            if("00".equals(bmId)){
                dituType = "S00136";
            }else{
                dituType = "S0058";
            }
        }else if("qs".equals(dituType)){
            if("00".equals(bmId)){
                dituType = "S00138";
            }else{
                dituType = "S0060";
            }
        }
        if ("370000".equals(dwbm)){
            fdwbm = "100000";
        }else if (dwbm.endsWith("00")&&dwbm.equals(fdwbm)){
            fdwbm = "370000";
        }
        Map<String,Object> sqlMap = tyyhDao.querySql(bmId,dwbm,fdwbm,dituType,startDate,endDate);
        String sql = oracleClob2Str((Clob)sqlMap.get("SQL"));
        List<Map<String, Object>> dituDataList =tyyhDao.queryDituData(sql);
        List<Map<String, Object>> resultList = new ArrayList<>();
        List<Map> newDituData = getNewDituData(dwbm, fdwbm, dituDataList, dituType);
        for (Map<String,Object> map : newDituData){
            Map<String,Object> resultMap = new HashMap<>();
            Map<String, Object> dwmcMap = new HashMap<>();
            if (map.get("DWBM").equals(map.get("FDWBM"))){
                List<Map<String, Object>> dwmcList = testDao.queryDwbm(map.get("DWBM").toString(), map.get("FDWBM").toString());
                dwmcMap = dwmcList.get(0);
            } else {

                dwmcMap = testDao.queryDwmc(map.get("DWBM").toString(), map.get("FDWBM").toString());
            }
            String dwmc = "";
            if (dwmcMap.get("DWMC").toString().endsWith("院")){
                dwmc =  dwmcMap.get("DWMC").toString().substring(0, dwmcMap.get("DWMC").toString().length()-1);
            }else {
                dwmc =  dwmcMap.get("DWMC").toString();
            }

            String bq = map.get("BQ").toString();
            resultMap.put("name",dwmc);
            resultMap.put("value",bq);
            resultMap.put("dwbm",map.get("DWBM"));
            resultMap.put("fdwbm",dwbm);
            resultList.add(resultMap);

        }
        for (int i=0;i<threadCount;i++){
            try {
                works.get(i).join();
            }catch (Exception e){
                e.printStackTrace();
            }
        }


        for(Map<String,Object> map : pzList){
            List<Map<String,Object>> newlist = new ArrayList<>();
            for(Map<String,Object> item : allList){
                if(map.get("SQLPZBM").equals(item.get("TJBM").toString())){
                    if("00".equals(bmId)){
                        newlist.add(item);
                    }else{
                        List<Map<String, Object>> maps = tyyhDao.queryTjbmMapper();
                        maps.forEach((x) ->{
                            String prebm = x.get("PRETJBM").toString();
                            String nowbm = x.get("NOWTJBM").toString();
                            if(item.get("TJBM").toString().equals(prebm)){
                                item.put("TJBM",nowbm);
                                newlist.add(item);
                            }
                        });
                    }
                }
            }
            if("00".equals(bmId)){
                pballDataMap.put(map.get("SQLPZBM").toString(),newlist);
            }else{
                List<Map<String, Object>> maps = tyyhDao.queryTjbmMapper();
                maps.forEach((x) ->{
                    String pretjbm = x.get("PRETJBM").toString();
                    if(map.get("SQLPZBM").toString().equals(pretjbm)){
                        pballDataMap.put(x.get("NOWTJBM").toString(),newlist);
                    }
                });
            }

        }
        return resultList;
    }

    @Override
    public Map<String, Object> queryKtfx(String bmId,String dwbm,String fdwbm,String type,String startDate,String endDate,Map<String,Object> newpballDataMap) {
        Map<String,Object> resultMap = new HashMap<>();
        //审查逮捕 S0002  pb  审查起诉 S0015 客体分析数据 qs   dwbm 默认370000  fdwbm 10000
        List<Map<String, Object>> ktfxList = null;
        /*String startDate = DateUtil.getStartDate();
        String endDate = DateUtil.getEndDate();*/
        String[] lxArr = {"01","02","03"};
        StringBuffer sb = new StringBuffer();
        for (int a = 0;a < lxArr.length;a++) {
            if ("pb".equals(type)) {
                if("00".equals(bmId)){
                    type = "S00080";
                }else{
                    type = "S0002";
                }

            } else if ("qs".equals(type)) {
                if("00".equals(bmId)){
                    type = "S00093";
                }else{
                    type = "S0015";
                }

            }
            if (a == 0) {
                sb.append("select ");
            }
            sb.append("f_tyyw_tj_fxyp_sqlpz_tjpxsql(").append("'").append(bmId).append("','").append(dwbm).append("','").append(fdwbm).append("','','").append(type)
                    .append("','").append(lxArr[a]).append("','").append(startDate).append("','").append(endDate).append("')");
            if (a != lxArr.length - 1) {
                sb.append("|| ' union all ' || ");
            } else {
                sb.append(" as sql from dual");
            }
        }
        List<Map<String, Object>> sqlList = tyyhDao.queryDituData(sb.toString());
        List<List<pieModel>> groupList = new ArrayList<>();
        List<pieModel> pieData = tyyhDao.queryPieData(oracleClob2Str((Clob)sqlList.get(0).get("SQL")));
        pieData.stream().
                collect(Collectors.groupingBy(pieModel::getTjid,Collectors.toList())).
                forEach((name,pieDataByName)->{
                    groupList.add(pieDataByName);
                });
        String bqPart ="";
        String tq ="";
        String lx ="";
        String bq = "";
        if("00".equals(bmId)){
            if("S00080".equals(type)){
                Map<String, Object> map1 = tyyhDao.querySql(bmId,dwbm,fdwbm,type, startDate, endDate);
                String tbSql = oracleClob2Str((Clob)map1.get("SQL"));
                List<Map<String, Object>> tbData = tyyhDao.queryDituData(tbSql);
                for(Map<String,Object> map : tbData){
                    if(fdwbm.equals(map.get("FDWBM"))){
                        bq = map.get("BQ").toString();
                    }
                }
//                            for(Map<String,Object> map1 : (List<Map<String,Object>>)pballDataMap.get(type)){
//                                if(fdwbm.equals(map1.get("FDWBM"))){
//                                    bq = map1.get("BQ").toString();
//                                }
//                            }
            }else{
                Map<String, Object> map2 = tyyhDao.querySql(bmId,dwbm,fdwbm,type, startDate, endDate);
                String tbSql = oracleClob2Str((Clob)map2.get("SQL"));
                List<Map<String, Object>> tbData = tyyhDao.queryDituData(tbSql);
                for(Map<String,Object> map1 : tbData){
                    if(fdwbm.equals(map1.get("FDWBM"))){
                        bq = map1.get("BQ").toString();
                    }
                }
            }
        }else{
            if("S0002".equals(type)){
                Map<String, Object> map1 = tyyhDao.querySql(bmId,dwbm,fdwbm,type, startDate, endDate);
                String tbSql = oracleClob2Str((Clob)map1.get("SQL"));
                List<Map<String, Object>> tbData = tyyhDao.queryDituData(tbSql);
                for(Map<String,Object> map : tbData){
                    if(fdwbm.equals(map.get("FDWBM"))){
                        bq = map.get("BQ").toString();
                    }
                }
//                            for(Map<String,Object> map1 : (List<Map<String,Object>>)pballDataMap.get("S00080")){
//                                if(fdwbm.equals(map1.get("FDWBM"))){
//                                    bq = map1.get("BQ").toString();
//                                }
//                            }
            }else{
                Map<String, Object> map2 = tyyhDao.querySql(bmId,dwbm,fdwbm,type, startDate, endDate);
                String tbSql = oracleClob2Str((Clob)map2.get("SQL"));
                List<Map<String, Object>> tbData = tyyhDao.queryDituData(tbSql);
                for(Map<String,Object> map1 : tbData){
                    if(fdwbm.equals(map1.get("FDWBM"))){
                        bq = map1.get("BQ").toString();
                    }
                }
            }
        }
        for (int i=0;i<groupList.size();i++){
            if (groupList.get(i).get(0).getTjid().endsWith("01")){
                lx = "ktfx";
                ktfxList = new ArrayList<>();
                //其他
                StringBuffer dmsb = new StringBuffer();
                for (pieModel pieModel : groupList.get(i)){
                    String dm = pieModel.getDm();
                    if (StringUtils.isEmpty(dm)){
                        continue;
                    }
                    dmsb.append(dm).append(",");
                }
                for (pieModel pieModel : groupList.get(i)){
                    Map<String,Object> ktfxMap = new HashMap<>();
                    String mc = pieModel.getMc();
                    bqPart = pieModel.getBq();
                    tq = pieModel.getTq();
                    //11111
                    String tjbm = pieModel.getTjbm();
                    String dm = pieModel.getDm();
                    if (StringUtils.isEmpty(dm)){
                        dm = dmsb.toString().substring(0,dmsb.length()-1);
                    }
                    ktfxMap.put("name",mc);
                    ktfxMap.put("value",bqPart);
                    ktfxMap.put("dm",dm);
                    ktfxMap.put("lx","01");
                    ktfxMap.put("tjbm",tjbm);
                    String jstb = jstb(tq, bqPart);
                    ktfxMap.put("jstb",jstb);
                    ktfxList.add(ktfxMap);
                }
            }else if (groupList.get(i).get(0).getTjid().endsWith("02")){
                lx = "zmfx";
                ktfxList = new ArrayList<>();
                StringBuffer dmsb = new StringBuffer();
                for (pieModel pieModel : groupList.get(i)){
                    String dm = pieModel.getDm();
                    if (StringUtils.isEmpty(dm)){
                        continue;
                    }
                    dmsb.append(dm).append(",");
                }
                for (pieModel pieModel : groupList.get(i)){
                    Map<String,Object> ktfxMap = new HashMap<>();
                    String mc = pieModel.getMc();
                    bqPart = pieModel.getBq();
                    String dm = pieModel.getDm();
                    if (StringUtils.isEmpty(dm)){
                        dm = dmsb.toString().substring(0,dmsb.length()-1);
                    }
                    String tjbm = pieModel.getTjbm();
                    tq = pieModel.getTq();
                    ktfxMap.put("name",mc);
                    ktfxMap.put("value",bqPart);
                    ktfxMap.put("dm",dm);
                    ktfxMap.put("lx","02");
                    ktfxMap.put("tjbm",tjbm);
                    String jstb = jstb(tq, bqPart);
                    ktfxMap.put("jstb",jstb);
                    ktfxList.add(ktfxMap);
                }
            }else {
                lx = "sfqk";
                ktfxList = new ArrayList<>();
                StringBuffer dmsb = new StringBuffer();
                for (pieModel pieModel : groupList.get(i)){
                    String dm = pieModel.getDm();
                    if (StringUtils.isEmpty(dm)){
                        continue;
                    }
                    dmsb.append(dm).append(",");
                }
                List<pieModel> pieModels = groupList.get(i).stream()
                                                            .sorted(Comparator.comparing(pieModel::getXh))
                                                            .collect(Collectors.toList());
                for (pieModel pieModel : pieModels){
                    Map<String,Object> ktfxMap = new HashMap<>();
                    String mc = pieModel.getMc();
                    bqPart = pieModel.getBq();
                    tq = pieModel.getTq();
                    String dm = pieModel.getDm();
                    if (StringUtils.isEmpty(dm)){
                        dm = dmsb.toString().substring(0,dmsb.length()-1);
                    }
                    String tjbm = pieModel.getTjbm();
                    ktfxMap.put("name",mc);
                    ktfxMap.put("value",bqPart);
                    ktfxMap.put("dm",dm);
                    ktfxMap.put("lx","03");
                    ktfxMap.put("tjbm",tjbm);


                    String jszb = jszb(bq, bqPart);
                    ktfxMap.put("jszb",jszb);
                    ktfxList.add(ktfxMap);
                }
            }
            resultMap.put(lx,ktfxList);
        }
        return resultMap;
    }

    @Override
    public Map<String, Object> queryZmfx(String bmId,String dwbm,String fdwbm,String type,String startDate,String endDate,Map<String,Object> newpballDataMap) {
        Map<String,Object> resultMap = new HashMap<>();
        //审查逮捕，S0003  pb，审查起诉，S0016  qs
        if(!"00".equals(bmId)){
            if("qs".equals(type)){
                type = "S0016";
            }else if("pb".equals(type)){
                type = "S0003";
            }
        }else{
            if("qs".equals(type)){
                type = "S00094";
            }else if("pb".equals(type)){
                type = "S00081";
            }
        }

        List<Map<String, Object>> ktfxList = null;
        String[] lxArr = {"01","02","03"};
        for(String lx:lxArr){
            ktfxList = new ArrayList<>();
            List<String> bmList = new ArrayList<>();
            if("02".equals(lx)){
                if (!bmId.equals("00")){
                    if("S0016".equals(type)){
                        bmList.add("S0017") ;
                        bmList.add("S0018") ;
                        bmList.add("S0019") ;
                    }else if("S0003".equals(type)){
                        bmList.add("S0004") ;
                        bmList.add("S0005") ;
                        bmList.add("S0006") ;
                    }
                }else {
                    if("S00094".equals(type)){
                        bmList.add("S00095") ;
                        bmList.add("S00096") ;
                        bmList.add("S00097") ;
                    }else if("S00081".equals(type)){
                        bmList.add("S00082") ;
                        bmList.add("S00083") ;
                        bmList.add("S00084") ;
                    }
                }
                for(String bm:bmList){
                    Map<String,Object> qxfxMap = new HashMap<>();
                    Map<String, Object> map2 = tyyhDao.querySql(bmId,dwbm,fdwbm,bm, startDate, endDate);
                    String tbSql = oracleClob2Str((Clob)map2.get("SQL"));
                    List<Map<String, Object>> Data = tyyhDao.queryDituData(tbSql);
                  //  List<Map<String, Object>> Data =  (List<Map<String, Object>>)newpballDataMap.get(bm);
                    String bq ="";
                    String tq ="";
                    String tjmc = "";
                    String jstb ="";
                    String tjbm = "";
                    for(Map<String,Object> map1 : Data){
                        if(fdwbm.equals(map1.get("FDWBM"))){
                            bq = map1.get("BQ").toString();
                            tq = map1.get("TQ").toString();
                            tjmc = map1.get("TJMC").toString();
                            tjbm = map1.get("TJBM").toString();
                            jstb = jstb(tq, bq);
                        }
                        qxfxMap.put("name",tjmc);
                        qxfxMap.put("value",bq);
                        qxfxMap.put("jstb",jstb);
                        qxfxMap.put("tjbm",tjbm);
                    }
                    if (!CollectionUtils.isEmpty(qxfxMap)){
                        ktfxList.add(qxfxMap);
                    }
                }
            }else {
                if (!bmId.equals("00")){
                    if("S00094".equals(type)){
                        type = "S0016";
                    }
                    if("S00081".equals(type)){
                        type = "S0003";
                    }
                }
                Map<String,Object> sqlMap = tyyhDao.newquerySqlBybm(bmId,dwbm,fdwbm,type,lx,startDate,endDate);
                String sql = oracleClob2Str((Clob)sqlMap.get("SQL"));
                List<pieModel> dituDataList =tyyhDao.queryPieData(sql);
                List<pieModel> pieModels = dituDataList.stream().sorted(Comparator.comparing(pieModel::getXh)).collect(Collectors.toList());
                ktfxList = new ArrayList<>();
                String bqPart ="";
                String tq = "";
                StringBuffer dmsb = new StringBuffer();
                for (pieModel pieModel : pieModels){
                    String dm = pieModel.getDm();
                    if (StringUtils.isEmpty(dm)){
                        continue;
                    }
                    dmsb.append(dm).append(",");
                }
                for(pieModel pieModel : pieModels){
                    Map<String,Object> ktfxMap = new HashMap<>();
                    String mc = pieModel.getMc();
                    String dm = pieModel.getDm();
                    if (StringUtils.isEmpty(dm)){
                        dm = dmsb.toString().substring(0,dmsb.length()-1);
                    }
                    bqPart = pieModel.getBq();
                    String tjbm = pieModel.getTjbm();
                    tq = pieModel.getTq();
                    ktfxMap.put("name",mc);
                    ktfxMap.put("value",bqPart);
                    String jstb = jstb(tq, bqPart);
                    ktfxMap.put("jstb",jstb);
                    ktfxMap.put("dm",dm);
                    ktfxMap.put("lx",lx);
                    ktfxMap.put("tjbm",tjbm);
                    if("03".equals(lx)){
                        Map<String, Object> map2 = tyyhDao.querySql(bmId,dwbm,fdwbm,type, startDate, endDate);
                        String tbSql = oracleClob2Str((Clob)map2.get("SQL"));
                        List<Map<String, Object>> tbData = tyyhDao.queryDituData(tbSql);
                        String bq ="";
                        for(Map<String,Object> map1 : tbData){
                            if(fdwbm.equals(map1.get("FDWBM"))){
                                bq = map1.get("BQ").toString();
                            }
                        }
                        String jszb = jszb(bq, bqPart);
                        ktfxMap.put("jszb",jszb);
                    }
                    ktfxList.add(ktfxMap);
                }
            }
            if("01".equals(lx)){
                lx = "bzmfx";
            }else if("03".equals(lx)){
                lx = "bsfqk";
            }else {
                lx = "qxfx";
            }
            resultMap.put(lx,ktfxList);
        }
        return resultMap;
    }

    @Override
    public Map<String, Object> queryBhbqs(String bmId,String dwbm,String fdwbm,String startDate,String endDate) {
        Map<String,Object> resultMap = new HashMap<>();
        List<Map<String, Object>> ktfxList = new ArrayList<>();
        Map<String, Object> map2  = new HashMap<String, Object>();
        //犯罪嫌疑人情况
        if("00".equals(bmId)){
            map2 = tyyhDao.newquerySqlBybm(bmId,dwbm,fdwbm,"S00120", "03",startDate,endDate);
        }else{
            map2 = tyyhDao.newquerySqlBybm(bmId,dwbm,fdwbm,"S0042", "03",startDate,endDate);
        }

        String tbSql = oracleClob2Str((Clob)map2.get("SQL"));
        List<pieModel> xyrData = tyyhDao.queryPieData(tbSql);
        List<pieModel> pieModels = xyrData.stream().sorted(Comparator.comparing(pieModel::getXh)).collect(Collectors.toList());
        String bqPart ="";
        String tq = "";
        StringBuffer dmsb = new StringBuffer();
        for (pieModel pieModel : pieModels){
            String dm = pieModel.getDm();
            if (StringUtils.isEmpty(dm)){
                continue;
            }
            dmsb.append(dm).append(",");
        }
        Map<String, Object> map3 = new HashMap<String, Object>();
        if("00".equals(bmId)){
            map3 = tyyhDao.querySql(bmId,dwbm,fdwbm,"S00120", startDate, endDate);
        }else{
            map3 = tyyhDao.querySql(bmId,dwbm,fdwbm,"S0042", startDate, endDate);
        }
        String sql2 = oracleClob2Str((Clob)map3.get("SQL"));
        List<Map<String, Object>> Data = tyyhDao.queryDituData(sql2);
        for(pieModel piemodel : pieModels){
            Map<String,Object> xyrMap = new HashMap<>();
            String mc = piemodel.getMc();
            bqPart = piemodel.getBq();
            String dm = piemodel.getDm();
            if (StringUtils.isEmpty(dm)){
                dm = dmsb.toString().substring(0,dmsb.length()-1);
            }
            String tjbm = piemodel.getTjbm();
            tq = piemodel.getTq();
            xyrMap.put("name",mc);
            xyrMap.put("value",bqPart);
            xyrMap.put("dm",dm);
            xyrMap.put("lx","03");
            xyrMap.put("tjbm",tjbm);
          //  String jstb = jstb(tq, bqPart);
           // xyrMap.put("jstb",jstb);
            String bq ="";
            for(Map<String,Object> map1 : Data){
                if(fdwbm.equals(map1.get("FDWBM"))){
                    bq = map1.get("BQ").toString();
                }
            }
            String jszb = jszb(bq, bqPart);
            xyrMap.put("jszb",jszb);
            ktfxList.add(xyrMap);
        }
        resultMap.put("xyr",ktfxList);
        //捕后处理情况  S00121 S00122 S00123
        String[] bmArr = new String[3];
        if("00".equals(bmId)){
            bmArr[0]="S00121";
            bmArr[1]="S00122";
            bmArr[2]="S00123";

        }else{
            bmArr[0]="S0043";
            bmArr[1]="S0044";
            bmArr[2]="S0045";
        }
        ktfxList = new ArrayList<>();
        for(String bm : bmArr){
            Map<String,Object> bhclMap = new HashMap<>();
            Map<String, Object> querySql = tyyhDao.querySql(bmId,dwbm,fdwbm,bm, startDate, endDate);
            String sql = oracleClob2Str((Clob)querySql.get("SQL"));
            List<Map<String, Object>> DataList = tyyhDao.queryDituData(sql);
            String bq ="";
            String tjmc = "";
            String tq1 = "";
            String jstb ="";
            String tjbm ="";
            if (!CollectionUtils.isEmpty(DataList)){
                for(Map<String,Object> map : DataList){
                    if(fdwbm.equals(map.get("FDWBM"))){
                        bq = map.get("BQ").toString();
                        tjmc = map.get("TJMC").toString();
                        tq1 = map.get("TQ").toString();
                        tjbm = map.get("TJBM").toString();
                        jstb = jstb(tq1, bq);
                    }
                }
                bhclMap.put("name",tjmc);
                bhclMap.put("value",bq);
                bhclMap.put("jstb",jstb);
                bhclMap.put("tjbm",tjbm);
                ktfxList.add(bhclMap);
            }
        }
        resultMap.put("bhcl",ktfxList);
        //捕后不起诉罪名分析
        ktfxList = new ArrayList<>();
        String re ="";
        if("00".equals(bmId)){
            re ="S00120";
        }else{
            re ="S0042";
        }
        Map<String, Object> zmfxMap = tyyhDao.newquerySqlBybm(bmId,dwbm,fdwbm,re, "01", startDate, endDate);
        String zmfxSql = oracleClob2Str((Clob)zmfxMap.get("SQL"));
        List<Map<String, Object>> zmfxData = tyyhDao.queryDituData(zmfxSql);
        StringBuffer dmsb1 = new StringBuffer();
        for (Map<String,Object> map : zmfxData){
            if (null == map.get("DM")){
                continue;
            }
            String  dm = map.get("DM").toString();
            dmsb1.append(dm).append(",");
        }
        for(Map<String,Object> map : zmfxData) {
            Map<String, Object> zmMap = new HashMap<>();
            String mc = map.get("MC").toString();
            String dm = "";
            if(null == map.get("DM")){
                dm = dmsb1.toString().substring(0,dmsb1.length()-1);
            }else {
                dm = map.get("DM").toString();
            }
            String tjbm = map.get("TJBM").toString();
            bqPart = map.get("BQ").toString();
            tq = map.get("TQ").toString();
            zmMap.put("name", mc);
            zmMap.put("dm", dm);
            zmMap.put("lx", "01");
            zmMap.put("tjbm", tjbm);
            zmMap.put("value", bqPart);
            String jstb = jstb(tq, bqPart);
            zmMap.put("jstb",jstb);
            ktfxList.add(zmMap);
        }
        resultMap.put("zmfx",ktfxList);
        ktfxList = new ArrayList<>();
        return resultMap;
    }

    @Override
    public Map<String, Object> queryBhqpx(String bmId,String dwbm,String fdwbm,String startDate,String endDate) {
        Map<String,Object> resultMap = new HashMap<>();
        //捕后判轻刑罪名 S00125判决轻刑人数  S0046 判决人数
        Map<String, Object> qpxmap = new HashMap<String, Object>();
        if("00".equals(bmId)){
            qpxmap = tyyhDao.newquerySqlBybm(bmId,dwbm,fdwbm,"S00125", "01", startDate, endDate);
        }else{
            qpxmap = tyyhDao.newquerySqlBybm(bmId,dwbm,fdwbm,"S0047", "01", startDate, endDate);
        }
        String qpxSql = oracleClob2Str((Clob)qpxmap.get("SQL"));
        List<pieModel> qpxData = tyyhDao.queryPieData(qpxSql);
        List<pieModel> pieModels = qpxData.stream().sorted(Comparator.comparing(pieModel::getXh)).collect(Collectors.toList());
        String bqPart = "";
        String jszb = "";
        String mc = "";
        String dm = "";
        String tjbm = "";
        String bq ="";
        List<Map<String,Object>> qpxresultList = new ArrayList<>();
        StringBuffer dmsb = new StringBuffer();
        for (pieModel pieModel : pieModels){
            String dm1 = pieModel.getDm();
            if (StringUtils.isEmpty(dm1)){
                continue;
            }
            dmsb.append(dm1).append(",");
        }

        String zbtype = "S00124";
        if(!"00".equals(bmId)){
            zbtype ="S0046";
        }
        Map<String, Object> map1 = tyyhDao.querySql(bmId,dwbm,fdwbm,zbtype, startDate, endDate);
        String pjrssql = oracleClob2Str((Clob) map1.get("SQL"));
        List<Map<String, Object>> pjrsData = tyyhDao.queryDituData(pjrssql);
        // List<Map<String, Object>> pjrsData =  (List<Map<String, Object>>)pballDataMap.get("S00125");
        for(Map<String,Object> map2 : pjrsData){
            if(fdwbm.equals(map2.get("FDWBM"))){
                 bq = map2.get("BQ").toString();
            }
        }
        for(pieModel pieModel : pieModels) {
            Map<String, Object> qpxresultMap = new HashMap<>();
            mc = pieModel.getMc();
            dm = pieModel.getDm();
            if (StringUtils.isEmpty(dm)){
                dm = dmsb.toString().substring(0,dmsb.length()-1);
            }
            tjbm = pieModel.getTjbm();
            bqPart = pieModel.getBq();
            jszb = jszb(bq,bqPart);
            qpxresultMap.put("name",mc);
            qpxresultMap.put("dm",dm);
            qpxresultMap.put("lx","01");
            qpxresultMap.put("tjbm",tjbm);
            qpxresultMap.put("value",bqPart);
            qpxresultMap.put("jszb",jszb);
            qpxresultList.add(qpxresultMap);
        }
        resultMap.put("qpx",qpxresultList);
        return resultMap;
    }


    class runable implements Runnable{
        private ReentrantReadWriteLock lock = new ReentrantReadWriteLock();
        private String bmId;
        private String dwbm;
        private String fdwbm;
        private String startDate;
        private String endDate;
        private List<Map<String,Object>> pzList;
        private int count ;
        private boolean flag;

        public int getCount() {
            return count;
        }

        public void setCount(int count) {
            this.count = count;
        }

        public String getBmId() {
            return bmId;
        }

        public void setBmId(String bmId) {
            this.bmId = bmId;
        }

        public String getDwbm() {
            return dwbm;
        }

        public void setDwbm(String dwbm) {
            this.dwbm = dwbm;
        }

        public String getFdwbm() {
            return fdwbm;
        }

        public void setFdwbm(String fdwbm) {
            this.fdwbm = fdwbm;
        }

        public String getStartDate() {
            return startDate;
        }

        public void setStartDate(String startDate) {
            this.startDate = startDate;
        }

        public String getEndDate() {
            return endDate;
        }

        public void setEndDate(String endDate) {
            this.endDate = endDate;
        }

        public List<Map<String, Object>> getPzList() {
            return pzList;
        }

        public void setPzList(List<Map<String, Object>> pzList) {
            this.pzList = pzList;
        }
        @Override
        public void run() {
            int index = Integer.parseInt(Thread.currentThread().getName());
            StringBuffer sb = new StringBuffer();
            sb.append("select (");
            int end = pzList.size()-1 < 1*(index+1) ? pzList.size() : 1*(index+1);
            for (int j=index*1;j<end;j++) {
                if (j != end - 1) {
                    sb.append("f_tyyw_tj_fxyp_sqlpz_tjsql('" + bmId + "','" + dwbm + "','" + fdwbm + "','','" + pzList.get(j).get("SQLPZBM") + "','" + startDate + "','" + endDate + "') || ' union all ' ||");
                } else {
                    sb.append("f_tyyw_tj_fxyp_sqlpz_tjsql('" + bmId + "','" + dwbm + "','" + fdwbm + "','','" + pzList.get(j).get("SQLPZBM") + "','" + startDate + "','" + endDate + "')");
                }

            }
            sb.append(")as sql from dual");
            Map<String, Object> sqlMap = tyyhDao.queryDituData(sb.toString()).get(0);
            String sql = OracleUtil.oracleClob2Str((Clob)sqlMap.get("SQL"));
            List<Map<String, Object>> list = tyyhDao.queryDituData(sql);
            for (Map<String,Object> map : list){
                allList.add(map);
            }
        }
    }

    @Override
    public Map<String, Object> queryAll(String bmId,String dwbm,String fdwbm,String type, String startDate, String endDate) {

        Map<String,Object> resultMap = new HashMap<>();
       /* Map<String, Object> bhbqsmap = queryBhbqs(bmId,dwbm,fdwbm,startDate,endDate);
        Map<String, Object> bbfyfhmap = queryBbfyfh(bmId,dwbm,fdwbm,startDate,endDate);//不捕复议复核饼形图数据*/
        Map<String, Object> bhbqsmap = new HashMap<>();
        Map<String, Object> bbfyfhmap = new HashMap<>();

        //捕后不起诉各地市情况
        bhbsqData(bmId,dwbm,fdwbm,bhbqsmap,startDate,endDate);
        resultMap.put("bhbqsmap",bhbqsmap);//捕后不起诉嫌疑人情况  捕后案件处理情况  捕后罪名分析+捕后不起诉各地市情况

         /*Map<String, Object> ktfxmap = queryKtfx(bmId,dwbm,fdwbm,type,startDate,endDate);
        resultMap.put("ktfxmap",ktfxmap);//客体分析  罪名分析 嫌疑人身份分析*/

       /* Map getqsajdata = qsService.getqsajdata(bmId,dwbm,fdwbm,type,startDate,endDate);
        resultMap.put("qsfxmap",getqsajdata);//地图右边*/

        Map getqsbqsdata = qsService.getqsbqsdata(bmId,dwbm,fdwbm,type,startDate,endDate,pballDataMap);
        resultMap.put("gdbqsl",getqsbqsdata);//不批捕上方

      //  Map<String, Object> bzmfxmap = queryZmfx(bmId,dwbm,fdwbm,type,startDate,endDate,pballDataMap);
      //  resultMap.put("bzmfxmap",bzmfxmap);//不批捕（起诉）涉及罪名分析

        Map getqsbjdata = qsService.getqsbjdata(bmId,dwbm,fdwbm,type,startDate,endDate,pballDataMap);
        resultMap.put("bjqksf",getqsbjdata);//办结情况上方
      //  Map<String, Object> qpxmap = queryBhqpx(bmId,dwbm,fdwbm,startDate,endDate);//捕后轻判刑表格数据
        Map<String, Object> qpxmap = new HashMap<>();
        getqsbqsdata(bmId,dwbm,fdwbm,qpxmap,startDate,endDate);//捕后轻判刑柱状图+总体数据
        resultMap.put("qpxmap",qpxmap);//捕后轻判刑模块所有数据

        //查询不捕复议复核 数据
        queryBbfyfhdata(bmId,dwbm,fdwbm,bbfyfhmap,startDate,endDate,pballDataMap);//不捕复议复核总体数据
        //不捕复议复核改变原决定地市情况
        queryBpbfyfhCity(bmId,dwbm,fdwbm,bbfyfhmap,startDate,endDate,pballDataMap);
        resultMap.put("bbfyfhmap",bbfyfhmap);//不捕复议复核数据
        resultMap.put("type",type);
        //resultMap.put("type2",pballDataMap);
        return resultMap;
    }

    //逮捕：不捕复议复核(复议复核罪名分析未完成)
    @Override
    public Map<String, Object>  queryBbfyfh(String bmId,String dwbm,String fdwbm,String startDate,String endDate) {
        Map<String,Object> resultMap = new HashMap<>();
        //涉及罪名分析 S0011 复议  S0008 复核
        List<Map<String,Object>> fyList = new ArrayList<>();
        if("00".equals(bmId)){
            jsZmBt(bmId,dwbm,fdwbm,"S00089", "01",fyList,startDate,endDate);
        }else{
            jsZmBt(bmId,dwbm,fdwbm,"S0011", "01",fyList,startDate,endDate);
        }
        resultMap.put("fybt",fyList);//复议饼图
        fyList = new ArrayList<>();
        if("00".equals(bmId)){
            jsZmBt(bmId,dwbm,fdwbm,"S00086", "01",fyList,startDate,endDate);
        }else{
            jsZmBt(bmId,dwbm,fdwbm,"S0008", "01",fyList,startDate,endDate);
        }
        resultMap.put("fhbt",fyList);//复核饼图


        return resultMap;
    }


    /**
     * 定时任务执行方法
     *
     */
    @Override
    public Map<String,Object> queryScheduledTask(String bmId,String dwbm,String fdwbm,String type,String startDate,String endDate){
        Map<String,Object> resultMap = new HashMap<>();

        List<Map<String, Object>> dituData = queryDituData(bmId, dwbm, fdwbm, type, startDate, endDate);
        resultMap.put("ditudata",dituData);
        Map getqsajdata = qsService.getqsajdata(bmId, dwbm, fdwbm, type, startDate, endDate);
        resultMap.put("qsfxmap",getqsajdata);
        Map<String, Object> ktfxmap = queryKtfx(bmId, dwbm, fdwbm, type, startDate, endDate,null);
        resultMap.put("ktfxmap",ktfxmap);
        Map<String, Object> queryAll = queryAll(bmId, dwbm, fdwbm, type, startDate, endDate);

        Map<String, Object> map = queryPie(bmId, dwbm, fdwbm, type, startDate, endDate);

        resultMap.putAll(queryAll);
        resultMap.putAll(map);
        return resultMap;
    }

    /**
     * 查询饼图数据
     * @param bmId
     * @param dwbm
     * @param fdwbm
     * @param type
     * @param startDate
     * @param endDate
     * @return
     */
    @Override
    public Map<String,Object> queryPie(String bmId, String dwbm, String fdwbm, String type, String startDate, String endDate){
        Map<String,Object> resultMap = new HashMap<>();
        ExecutorService executorService = Executors.newCachedThreadPool();
        executorService.submit(()->{
            Map<String, Object> bzmfxmap = queryZmfx(bmId,dwbm,fdwbm,type,startDate,endDate,pballDataMap);
            resultMap.put("bzmfxmap",bzmfxmap);
        });
        executorService.submit(()->{
            Map<String, Object> qpxmap = queryBhqpx(bmId,dwbm,fdwbm,startDate,endDate);
            resultMap.put("qpxmappie",qpxmap);
        });
        executorService.submit(()->{
            Map<String, Object> bhbqsmap = queryBhbqs(bmId,dwbm,fdwbm,startDate,endDate);
            resultMap.put("bhbqsmappie",bhbqsmap);
        });
        executorService.submit(()->{
            Map<String, Object> bbfyfhmap = queryBbfyfh(bmId,dwbm,fdwbm,startDate,endDate);//不捕复议复核饼形图数据
            resultMap.put("bbfyfhmappie",bbfyfhmap);
        });
        Map<String, Object> ktfxmap = queryKtfx(bmId, dwbm, fdwbm, type, startDate, endDate,null);
        resultMap.put("ktfxmap",ktfxmap);
        executorService.shutdown();
        while (true){
            if(executorService.isTerminated()){
                break;
            }
        }
        return resultMap;
    }


    /**
     * 计算饼图 罪名  身份  客体
     *
     */
    public void jsZmBt(String bmId,String dwbm,String fdwbm,String type,String lx,List<Map<String,Object>> ktfxList,String startDate,String endDate){
        Map<String, Object> zmfxMap = tyyhDao.newquerySqlBybm(bmId,dwbm,fdwbm,type, lx, startDate, endDate);
        String zmfxSql = oracleClob2Str((Clob)zmfxMap.get("SQL"));
        List<Map<String, Object>> zmfxData = tyyhDao.queryDituData(zmfxSql);
        StringBuffer dmsb = new StringBuffer();
        for (Map<String,Object> map : zmfxData){
            if (null == map.get("DM")){
                continue;
            }
            String dm = map.get("DM").toString();
            dmsb.append(dm).append(",");
        }
        for(Map<String,Object> map : zmfxData) {
            Map<String, Object> zmMap = new HashMap<>();
            String mc = map.get("MC").toString();
            String tjbm = map.get("TJBM").toString();
            String dm = "";
            if(null == map.get("DM")){
                dm = dmsb.toString().substring(0,dmsb.length()-1);
            }else {
                dm = map.get("DM").toString();
            }
            String bqPart = map.get("BQ").toString();
            String tq = map.get("TQ").toString();
            zmMap.put("name", mc);
            zmMap.put("tjbm", tjbm);
            zmMap.put("dm", dm);
            zmMap.put("lx", lx);
            zmMap.put("value", bqPart);
            String jstb = jstb(tq, bqPart);
            zmMap.put("jstb",jstb);
            ktfxList.add(zmMap);
        }
    }
    /**
     * 计算饼图  各个指标饼图
     */
    public void jszbBt(String bmId,String dwbm,String fdwbm,String[] bmArr,List<Map<String,Object>> ktfxList){
        String startDate = DateUtil.getStartDate();
        String endDate = DateUtil.getEndDate();
        for(String bm : bmArr) {
            Map<String, Object> bhclMap = new HashMap<>();
            Map<String, Object> querySql = tyyhDao.querySql(bmId,dwbm,fdwbm,bm, startDate, endDate);
            String sql = oracleClob2Str((Clob) querySql.get("SQL"));
            List<Map<String, Object>> DataList = tyyhDao.queryDituData(sql);
            String bq = "";
            String tjmc = "";
            String tq1 = "";
            String jstb = "";
            for (Map<String, Object> map : DataList) {
                if (fdwbm.equals(map.get("FDWBM"))) {
                    bq = map.get("BQ").toString();
                    tjmc = map.get("TJMC").toString();
                    tq1 = map.get("TQ").toString();
                    jstb = jstb(tq1, bq);
                }
            }
            bhclMap.put("name", tjmc);
            bhclMap.put("value", bq);
            bhclMap.put("jstb", jstb);
            ktfxList.add(bhclMap);
        }
    }
    /**
     * layui表格数据加载
     */
    public void jsTable(String bmId,String dwbm,String fdwbm,List<Map<String,Object>> ktfxList,String type,String lx){
        String startDate = DateUtil.getStartDate();
        String endDate = DateUtil.getEndDate();
        Map<String, Object> map2 = tyyhDao.newquerySqlBybm(bmId,dwbm,fdwbm,type, lx,startDate,endDate);
        String tbSql = oracleClob2Str((Clob)map2.get("SQL"));
        List<Map<String, Object>> xyrData = tyyhDao.queryDituData(tbSql);
        String bqPart ="";
        String tq = "";
        StringBuffer dmsb = new StringBuffer();
        for (Map<String,Object> map : xyrData){
            if (null == map.get("DM")){
                continue;
            }
            String  dm = map.get("DM").toString();
            dmsb.append(dm).append(",");
        }
        for(Map<String,Object> map : xyrData) {
            Map<String, Object> xyrMap = new HashMap<>();
            String mc = map.get("MC").toString();
            String tjbm = map.get("TJBM").toString();
            String dm = "";
            if(null == map.get("DM")){
                dm = dmsb.toString().substring(0,dmsb.length()-1);
            }else {
                dm = map.get("DM").toString();
            }
            bqPart = map.get("BQ").toString();
            tq = map.get("TQ").toString();
            xyrMap.put("name", mc);
            xyrMap.put("value", bqPart);
            xyrMap.put("tjbm", tjbm);
            xyrMap.put("dm", dm);
            xyrMap.put("lx", lx);
            //  String jstb = jstb(tq, bqPart);
            // xyrMap.put("jstb",jstb);
            Map<String, Object> map3 = tyyhDao.querySql(bmId,dwbm,fdwbm,type, startDate, endDate);
            String sql = oracleClob2Str((Clob) map3.get("SQL"));
            List<Map<String, Object>> Data = tyyhDao.queryDituData(sql);
            String bq = "";
            for (Map<String, Object> map1 : Data) {
                if (fdwbm.equals(map1.get("FDWBM"))) {
                    bq = map1.get("BQ").toString();
                }
            }
            String jszb = jszb(bq, bqPart);
            xyrMap.put("jszb", jszb);
            ktfxList.add(xyrMap);
        }
    }

    /**
     * clob转string
     * @param clob
     * @return
     */
    public static String oracleClob2Str(Clob clob)  {
        try {
            return (clob != null ? clob.getSubString(1, (int) clob.length()) : "");
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return "";
    }

    /**
     * 计算同比
     */
    private String jstb(String tq,String bq){
        //判断同期是否为0，为0则同比上升或下降为0
        if("0".equals(tq)){
            return "持平";
        }
        double tqDouble = Double.parseDouble(tq);//
        double bqDouble = Double.parseDouble(bq);
        double result = (bqDouble - tqDouble)/tqDouble*100;
        NumberFormat nf = NumberFormat.getNumberInstance();
        nf.setMaximumFractionDigits(1);
        String upOrDown = getUpOrDown(nf.format(result));
        return upOrDown+"%";
    }
    /**
     * 上升还是下降
     */
    private String getUpOrDown(String aa){
        if(aa.contains("-")){
            aa = "下降"+aa.substring(1);
        }else {
            aa = "上升"+aa;
        }
        return aa;
    }
    /**
     * 计算占比
     */
    public String jszb(String all,String part){
        if("0".equals(all)|| StringUtils.isEmpty(all)){
            return "--";
        }
        //总共
        double a = Double.parseDouble(all);

        //部分
        double b = Double.parseDouble(part);
        //比值
        double c = b/a*100;
        NumberFormat nf = NumberFormat.getNumberInstance();
        // 保留两位小数
        nf.setMaximumFractionDigits(1);
        String result  = nf.format(c);
        return  result+"%";
    }
    /**
     * 单位编码与单位名称对应
     * @param dwbm
     * @return
     */
    public static String queryDwmc(String dwbm){
        String dwmc = "";
        switch (dwbm) {
            case "370000":
                dwmc = "山东省";
                break;
            case "370100":
                dwmc = "济南市";
                break;
            case "370200":
                dwmc = "青岛市";
                break;
            case "370300":
                dwmc = "淄博市";
                break;
            case "370400":
                dwmc = "枣庄市";
                break;
            case "370500":
                dwmc = "东营市";
                break;
            case "370600":
                dwmc = "烟台市";
                break;
            case "370700":
                dwmc = "潍坊市";
                break;
            case "370800":
                dwmc = "济宁市";
                break;
            case "370900":
                dwmc = "泰安市";
                break;
            case "371000":
                dwmc = "威海市";
                break;
            case "371100":
                dwmc = "日照市";
                break;
            case "371300":
                dwmc = "临沂市";
                break;
            case "371400":
                dwmc = "德州市";
                break;
            case "371500":
                dwmc = "聊城市";
                break;
            case "371600":
                dwmc = "滨州市";
                break;
            case "371700":
                dwmc = "菏泽市";
        }
        return dwmc;
    }
    //捕后不起诉情况
    public Map<String,Object> bhbsqData(String bmId,String dwbm,String fdwbm,Map<String,Object> resultMap,String startDate,String endDate){
       // Map<String,Object> resultMap = new HashMap<>();
        Map qsdata = new HashMap();
        List<String> dslist = new ArrayList<>();//地市
        List<String> bqsllist = new ArrayList<>();//不起诉率
        List<String> bqstblist = new ArrayList<>();//不起诉同比

        List<Map> bsqmap = new ArrayList<>();
        List<Map> sjmap = new ArrayList<>();
        List<Map> newMap1 = new ArrayList<Map>();
        List<Map> newMap2 = new ArrayList<Map>();

        bsqmap = (List<Map>) pballDataMap.get("S00120");//捕后不起诉人数
        sjmap = (List<Map>) pballDataMap.get("S00085");//审结人数
        //对查询数据不足的数据进行修改
        newMap1 = getNewData(dwbm, fdwbm, bsqmap, "S00120");
        newMap2 = getNewData(dwbm, fdwbm, sjmap, "S00085");

        for(Map map1:newMap1 ){
            for(Map map2 : newMap2 ){
                if((map1.get("DWBM").toString()).equals(map2.get("DWBM").toString()) && (map1.get("FDWBM").toString()).equals(map2.get("FDWBM").toString())){
                    String bqsbq = map1.get("BQ").toString();//本期捕后不起诉人数
                    String bqstq = map1.get("TQ").toString();//同期捕后不起诉人数
                    String sjbq = map2.get("BQ").toString();//本期审结人数
                    String sjtq = map2.get("TQ").toString();//同期审结人数
                    String tb = DwmcUtil.jstb(bqstq,bqsbq);//同比
                    String bqbbl = DwmcUtil.jszb(sjbq,bqsbq);//捕后比起诉率
                    /*if(!dwbm.equals(map1.get("DWBM").toString())){
                        String dsbm = testDao.queryDwmc(map1.get("DWBM").toString(),map1.get("FDWBM").toString()).get("DWMC").toString();
                        dslist.add(dsbm);
                        bqsllist.add(bqbbl);
                        bqstblist.add(tb);
                    }*/
                    if(!"379200".equals(map1.get("DWBM").toString())){
                        String dsbm="";
                        if(!(dwbm.endsWith("00"))){
                            dsbm = testDao.queryDwmc(map1.get("DWBM").toString(),fdwbm).get("DWMC").toString();
                        }else{
                            dsbm = testDao.queryDwmc(map1.get("DWBM").toString(),map1.get("FDWBM").toString()).get("DWMC").toString();
                        }
                        dslist.add(dsbm);
                        bqsllist.add(bqbbl);
                        bqstblist.add(tb);
                    }
                }
            }
        }
        resultMap.put("dsdata",dslist);//地市编码
        resultMap.put("dsbqsl",bqsllist);//各地市（捕后不起诉率）率
        resultMap.put("bqstb",bqstblist);//各地市（捕后不起诉率）同比
        return resultMap;
    }

    /**
     * 根据类型来查询对应的受理数和决定数
     * @param list
     * @param
     * @return
     */
    private Map  getBqsData(String bmId,String dwbm,String fdwbm,List<String> list,String startDate,String endDate){
        HashMap<String, Object> resultMap = new HashMap<>();
        List<Map> resultlist  = new ArrayList<>();

        StringBuffer buff = new StringBuffer();
        buff.append("select (");
        if(!CollectionUtils.isEmpty(list)) {
            for (String str : list) {
                if (!(list.get(list.size() - 1).equals(str))) {
                    buff.append("f_tyyw_tj_fxyp_sqlpz_tjsql('" + bmId + "','" + dwbm + "','" + fdwbm + "','','" + str + "','" + startDate + "','" + endDate + "') || ' union all ' ||");
                } else {
                    buff.append("f_tyyw_tj_fxyp_sqlpz_tjsql('" + bmId + "','" + dwbm + "','" + fdwbm + "','','" + str + "','" + startDate + "','" + endDate + "')");
                }

            }
        }
        buff.append(")as sql from dual");
        String sql = buff.toString();
        Map map = tyyhDao.queryDituData(sql).get(0);
        //
        if(CollectionUtils.isEmpty(map)){
            //resultMap.put(str,resultlist);
        }else {
            Clob cajly =(Clob)map.get("SQL");
            String endSql= OracleUtil.oracleClob2Str(cajly);
            List<Map> resultlist2 = tyyhDao.getTyyhList(endSql);
            for(String it : list){
                List<Map> newlist = new ArrayList<Map>();
                for(Map item : resultlist2){
                    if(it.equals(item.get("TJBM").toString())){
                        newlist.add(item);
                    }
                }
                resultMap.put(it,newlist);
            }

        }

        return  resultMap;
    }
    //捕后判轻刑
    public void getqsbqsdata(String bmId,String dwbm,String fdwbm,Map<String,Object> resultMap,String startDate,String endDate){
        //HashMap<String, Object> resultMap = new HashMap<>();
        Map qsdata = new HashMap();
        List<String> dslist = new ArrayList<>();//地市
        List<String> bqsllist = new ArrayList<>();//判轻刑率
        List<String> bqstblist = new ArrayList<>();//不判轻刑同比

       /* List<String> list = new ArrayList<>();
        list.add("S00125");//判轻刑人数
        list.add("S00124");//判决人数*/

        //Map map = getBqsData(bmId,dwbm,fdwbm,list,startDate,endDate);
        List<Map> bsqmap = new ArrayList<>();
        List<Map> sjmap = new ArrayList<>();
        bsqmap = (List<Map>) pballDataMap.get("S00125");
        sjmap = (List<Map>) pballDataMap.get("S00124");
        List<Map> newbsqmap = getNewData(dwbm, fdwbm, bsqmap, "S00125");
        List<Map> newsjmap = getNewData(dwbm, fdwbm, sjmap, "S00124");

        for(Map map2 : newsjmap){
        for(Map map1:newbsqmap ){
                if((map1.get("DWBM").toString()).equals(map2.get("DWBM").toString()) && (map1.get("FDWBM").toString()).equals(map2.get("FDWBM").toString())){
                    String bqsbq = map1.get("BQ").toString();//本期判轻刑人数
                    String bqstq = map1.get("TQ").toString();//同期判轻刑人数
                    String sjbq = map2.get("BQ").toString();//本期判决人数
                    String sjtq = map2.get("TQ").toString();//同期判决人数
                    String tb = DwmcUtil.jstb(bqstq,bqsbq);//同比
                    //判轻刑决率 = 本期判轻刑人数/本期判决人数
                    String bqbbl = DwmcUtil.jszb(sjbq,bqsbq);
                    //比去年同期高（低）的百分比数
                    double tqbbldb = DwmcUtil.jsbfd(sjtq,bqstq);//同期判轻刑决率
                    double bqbbldb = DwmcUtil.jsbfd(sjbq,bqsbq);//本期判轻刑决率
                    double result = bqbbldb- tqbbldb;
                    double result1 = (double)Math.round(result*1000)/1000*100;
                    String endresult = String.valueOf((double)Math.round(result1*1000)/1000);

                    if(dwbm.endsWith("00")){
                        if(!(fdwbm.equals(dwbm))){
                            if(fdwbm.equals(map1.get("FDWBM").toString()) ){
                                qsdata.put("S00125",bqsbq);
                                qsdata.put("S001251",tb);
                                qsdata.put("S0012511",bqbbl);
                                qsdata.put("S00125111",endresult);
                            }
                        }else{
                            if(dwbm.equals(map1.get("FDWBM").toString()) ){
                                qsdata.put("S00125",bqsbq);
                                qsdata.put("S001251",tb);
                                qsdata.put("S0012511",bqbbl);
                                qsdata.put("S00125111",endresult);
                            }
                        }
                    }else{
                        qsdata.put("S00125",bqsbq);
                        qsdata.put("S001251",tb);
                        qsdata.put("S0012511",bqbbl);
                        qsdata.put("S00125111",endresult);
                    }
                    //现在方式：全省数据，包括省院，针对山东省院的只是省院
                    if(!"379200".equals(map1.get("DWBM").toString())){
                        String dsbm="";
                        if(!(dwbm.endsWith("00"))){
                            dsbm = testDao.queryDwmc(map1.get("DWBM").toString(),fdwbm).get("DWMC").toString();
                        }else{
                            dsbm = testDao.queryDwmc(map1.get("DWBM").toString(),map1.get("FDWBM").toString()).get("DWMC").toString();
                        }
                        dslist.add(dsbm);
                        bqsllist.add(bqbbl);
                        bqstblist.add(tb);
                    }

                }
            }
        }
        resultMap.put("data",qsdata);//全省数据
        resultMap.put("dsdata",dslist);//地市编码
        resultMap.put("dsbqsl",bqsllist);//各地市（逮捕，起诉）率
        resultMap.put("bqstb",bqstblist);//各地市同比
    }

    //逮捕：不捕复议复核
    public void queryBbfyfhdata(String bmId,String dwbm,String fdwbm,Map<String,Object> resultMap,String startDate,String endDate,Map<String,Object> pballDataMap){
        Map qsdata = new HashMap();
        List<String> dslist = new ArrayList<>();//地市
        List<String> bqsllist = new ArrayList<>();//不起诉率
        List<String> bqstblist = new ArrayList<>();//不起诉同比

       /* List<String> list = new ArrayList<>();
        list.add("S00089");//复核数
        list.add("S00086");//复议数
        list.add("S00088");//改变原决定复议数
        list.add("S00091");//改变原决定复核数*/

        //Map map = getBqsData(bmId,dwbm,fdwbm,list,startDate,endDate);
        List<Map> fylist = new ArrayList<>();
        List<Map> fhlist = new ArrayList<>();
        List<Map> gbfylist = new ArrayList<>();
        List<Map> gbfhlist = new ArrayList<>();
        List<Map> newfylist = new ArrayList<>();
        List<Map> newfhlist = new ArrayList<>();
        List<Map> newgbfylist = new ArrayList<>();
        List<Map> newgbfhlist = new ArrayList<>();
        List<Map> fyfhlist = new ArrayList<>();
        List<Map> gbfyfhlist = new ArrayList<>();

        fylist = (List<Map>) pballDataMap.get("S00086");
        fhlist = (List<Map>) pballDataMap.get("S00089");
        gbfylist = (List<Map>) pballDataMap.get("S00088");
        gbfhlist = (List<Map>) pballDataMap.get("S00091");

        newfylist = getNewData( dwbm,fdwbm,fylist,"S00086");
        newfhlist = getNewData( dwbm,fdwbm,fhlist,"S00089");
        newgbfylist = getNewData( dwbm,fdwbm,gbfylist,"S00088");
        newgbfhlist = getNewData( dwbm,fdwbm,gbfhlist,"S00091");


        fyfhlist = queryHb(newfylist,newfhlist);
        gbfyfhlist = queryHb(newgbfylist,newgbfhlist);
        if(fyfhlist.size()>0){
            for(Map map1:fyfhlist ){
                for(Map map2 : gbfyfhlist){
                    if((map1.get("DWBM").toString()).equals(map2.get("DWBM").toString()) && (map1.get("FDWBM").toString().equals(map2.get("FDWBM").toString()))){
                        String bjbq = map1.get("BQ").toString();//本期复核复议数
                        String bjtq = map1.get("TQ").toString();//同期复核复议数
                        String sljcbq = map2.get("BQ").toString();//本期改变原决定复核复议
                        String sljctq = map2.get("TQ").toString();//同期改变原决定复核复议
                        String tb = DwmcUtil.jstb(bjtq,bjbq);//本期复核复议数同比
                        String gbtb = DwmcUtil.jstb(sljctq,sljcbq);//本期改变复核复议数同比
                        String gbzb = DwmcUtil.jszb(bjbq,sljcbq);//本期改变复核复议数占比

                        //本期（复议复核率 = 本期改变原决定复核复议/本期复核复议数）
                        String bqbbl = DwmcUtil.jszb(bjbq,sljcbq);
                        //同期（复议复核率 = 本期改变原决定复核复议/本期复核复议数）
                        String tqbbl = DwmcUtil.jszb(bjtq,sljctq);

                        //比去年同期高（低）的百分比数
                        double tqbbldb = DwmcUtil.jsbfd(bjbq,sljcbq);//同期复议复核率
                        double bqbbldb = DwmcUtil.jsbfd(bjtq,sljctq);//本期复议复核率
                        double result = bqbbldb- tqbbldb;
                        double result1 = (double)Math.round(tqbbldb*1000)/1000*100;
                        String endresult = String.valueOf((double)Math.round(result1*1000)/1000);

                        if(dwbm.endsWith("00")){
                            if(!(fdwbm.equals(dwbm))){
                                if(fdwbm.equals(map1.get("FDWBM").toString()) ){
                                    qsdata.put("S00089S00086",bjbq);
                                    qsdata.put("S00089S000861",tb);
                                    qsdata.put("S00088S00091",sljcbq);
                                    qsdata.put("S00088S000911",gbtb);
                                    qsdata.put("S00088S0009111",gbzb);
                                }
                            }else{
                                if(dwbm.equals(map1.get("FDWBM").toString()) ){
                                    qsdata.put("S00089S00086",bjbq);
                                    qsdata.put("S00089S000861",tb);
                                    qsdata.put("S00088S00091",sljcbq);
                                    qsdata.put("S00088S000911",gbtb);
                                    qsdata.put("S00088S0009111",gbzb);
                                }
                            }
                        }else{
                            qsdata.put("S00089S00086",bjbq);
                            qsdata.put("S00089S000861",tb);
                            qsdata.put("S00088S00091",sljcbq);
                            qsdata.put("S00088S000911",gbtb);
                            qsdata.put("S00088S0009111",gbzb);
                        }
                    }

                }
            }
        }else{
            qsdata.put("S00089S00086",0);
            qsdata.put("S00089S000861",0);
            qsdata.put("S00088S00091",0);
            qsdata.put("S00088S000911",0);
            qsdata.put("S00088S0009111",0);
        }

        resultMap.put("data",qsdata);//全省数据
    };


    /**
     * 相对去年同期高（低）的百分点(方法一)： 求占据的百分比
     */
    private double jsbfd(String tq,String bq){
        //总共
        double a = Double.parseDouble(tq);
        //部分
        double b = Double.parseDouble(bq);
        //比值
        double c = b/a;
        return (double)Math.round(c*1000)/1000;
    }



    /**
     * 数据的合并，求一些利率
     */
    public List<Map> queryHb(List<Map> slmap ,List<Map> jcmap){
        List<Map> list = new ArrayList<>();
        if(slmap.size() > 0 ){
            if(jcmap.size() > 0){

            }else{
                for(Map map1 : slmap){
                    String tjbm = map1.get("TJBM").toString();
                    String tjmc = map1.get("TJMC").toString();
                    String dwbm = map1.get("DWBM").toString();
                    String fdwbm = map1.get("FDWBM").toString();
                    Map map2 = new HashMap();
                    map2.put("TJBM",tjbm);
                    map2.put("TJMC",tjmc);
                    map2.put("DWBM",dwbm);
                    map2.put("FDWBM",fdwbm);
                    map2.put("BQ","0");
                    map2.put("TQ","0");
                    jcmap.add(map2);
                }

            }
        }else{
            if(jcmap.size()>0){
                for(Map map1 : jcmap){
                    String tjbm = map1.get("TJBM").toString();
                    String tjmc = map1.get("TJMC").toString();
                    String dwbm = map1.get("DWBM").toString();
                    String fdwbm = map1.get("FDWBM").toString();
                    Map map2 = new HashMap();
                    map2.put("TJBM",tjbm);
                    map2.put("TJMC",tjmc);
                    map2.put("DWBM",dwbm);
                    map2.put("FDWBM",fdwbm);
                    map2.put("BQ","0");
                    map2.put("TQ","0");
                    slmap.add(map2);
                }
            }else{

            }
        }

        for(Map slmap1 :slmap){
            for(Map jcmap1 :jcmap){
                if((slmap1.get("DWBM").toString()).equals(jcmap1.get("DWBM").toString())&& (slmap1.get("FDWBM").toString()).equals(jcmap1.get("FDWBM").toString())){
                    Map sljcmap = new HashMap();
                    String dsbm = slmap1.get("DWBM").toString();//地市编码
                    String fdsbm = slmap1.get("FDWBM").toString();//父地市编码
                    String slbq = slmap1.get("BQ").toString();//受理本期
                    int slbq1 = Integer.parseInt(slbq);//
                    String sltq = slmap1.get("TQ").toString();//受理同期
                    int sltq1 = Integer.parseInt(sltq);//
                    String jcbq = jcmap1.get("BQ").toString();//积存本期
                    int jcbq1 = Integer.parseInt(jcbq);//
                    String jctq = jcmap1.get("TQ").toString();//积存同期
                    int jctq1 = Integer.parseInt(jctq);//
                    //本期（受理+积存）
                    String sljcbq = String.valueOf(slbq1+jcbq1);
                    //本期（受理+积存）
                    String sljctq = String.valueOf(sltq1+jctq1);
                    sljcmap.put("DWBM",dsbm);
                    sljcmap.put("FDWBM",fdsbm);
                    sljcmap.put("BQ",sljcbq);
                    sljcmap.put("TQ",sljctq);
                    list.add(sljcmap);
                }

            }

        }
        return list;
    }
    //不捕复议复核改变原决定地市情况
    public  void queryBpbfyfhCity(String bmId,String dwbm,String fdwbm,Map<String,Object> resultMap,String startDate,String endDate,Map<String,Object> pballDataMap){
        /*List<String> list = new ArrayList<>();
        list.add("S00088");//改变原决定复议数
        list.add("S00091");//改变原决定复核数*/

        //Map map = getBqsData(bmId,dwbm,fdwbm,list,startDate,endDate);
       /* List<Map> fylist = null;
        List<Map> fhlist = null;*/
        List<Map<String,Object>> gbfylist = new ArrayList<>();
        List<Map<String,Object>> gbfhlist = new ArrayList<>();
        /*List<Map> fyfhlist = null;*/
        List<Map<String,Object>> gbfyfhlist = new ArrayList<>();

        //fylist = (List<Map>) map.get("S0011");
        //fhlist = (List<Map>) map.get("S0008");
        gbfylist = (List<Map<String,Object>>) pballDataMap.get("S00088");
        gbfhlist = (List<Map<String,Object>>) pballDataMap.get("S00091");

        Set<String> set1  = new HashSet();
        Set<String> set2  = new HashSet();
        Set<String> set3  = new HashSet();

        //fyfhlist = queryHb(fylist,fhlist);
        //gbfyfhlist = queryHb(gbfylist,gbfhlist);
       for(Map slmap1 :gbfylist){
            for(Map jcmap1 :gbfhlist){
                if((!fdwbm.equals(slmap1.get("FDWBM").toString())) && (!fdwbm.equals(jcmap1.get("FDWBM").toString()))){
                    if((slmap1.get("DWBM").toString()).equals(jcmap1.get("DWBM").toString())&& (slmap1.get("FDWBM").toString()).equals(jcmap1.get("FDWBM").toString())){
                        Map sljcmap = new HashMap();
                        String dsbm = slmap1.get("DWBM").toString();//地市编码
                        String fdsbm = slmap1.get("FDWBM").toString();//父地市编码
                        String slbq = slmap1.get("BQ").toString();//受理本期
                        int slbq1 = Integer.parseInt(slbq);//
                        String sltq = slmap1.get("TQ").toString();//受理同期
                        int sltq1 = Integer.parseInt(sltq);//
                        String jcbq = jcmap1.get("BQ").toString();//积存本期
                        int jcbq1 = Integer.parseInt(jcbq);//
                        String jctq = jcmap1.get("TQ").toString();//积存同期
                        int jctq1 = Integer.parseInt(jctq);//
                        //本期（受理+积存）
                        String sljcbq = String.valueOf(slbq1+jcbq1);
                        //本期（受理+积存）
                        String sljctq = String.valueOf(sltq1+jctq1);
                        String dsbm2 = DwmcUtil.queryDwmc(dsbm);
                        sljcmap.put("DWBM",dsbm2);
                        //sljcmap.put("FDWBM",fdsbm);
                        sljcmap.put("BQ",sljcbq);
                        //sljcmap.put("TQ",sljctq);
                        gbfyfhlist.add(sljcmap);
                        set3.add(jcmap1.get("DWBM").toString());

                    }else{
                        set1.add(slmap1.get("DWBM").toString());
                        set2.add(jcmap1.get("DWBM").toString());
                    }
                }
            }
        }

        if(set1.size()>0){
            if (set3.size()>0) {
                set1.removeAll(set3);
            }
        }
        if(set2.size()>0){
            if (set3.size()>0) {
                set2.removeAll(set3);
            }
        }
        if(set1.size()>0){
            for(String str : set1){
                for(Map slmap1 :gbfylist){
                    if((str).equals(slmap1.get("DWBM").toString())){
                        Map sljcmap = new HashMap();
                        String dsbm = slmap1.get("DWBM").toString();
                        String bq = slmap1.get("BQ").toString();
                        String dsbm2 = DwmcUtil.queryDwmc(dsbm);
                        sljcmap.put("DWBM",dsbm2);
                        sljcmap.put("BQ",bq);
                        gbfyfhlist.add(sljcmap);
                    }
                }
            }
        }

        if(set2.size()>0){
            for(String str : set2){
                for(Map jcmap1 :gbfhlist){
                    if((str).equals(jcmap1.get("DWBM").toString())){
                        Map sljcmap = new HashMap();
                        String dsbm = jcmap1.get("DWBM").toString();
                        String bq = jcmap1.get("BQ").toString();
                        String dsbm2 = DwmcUtil.queryDwmc(dsbm);
                        sljcmap.put("DWBM",dsbm2);
                        sljcmap.put("BQ",bq);
                        gbfyfhlist.add(sljcmap);
                    }                }
            }
        }
        Collections.sort(gbfyfhlist, new Comparator<Map<String, Object>>(){
            public int compare(Map<String, Object> o1, Map<String, Object> o2) {
                String name1 =(String)o1.get("BQ");//name1是从你list里面拿出来的一个
                String name2= (String)o2.get("BQ"); //name1是从你list里面拿出来的第二个name
                return name1.compareTo(name2);
            }

        });
        List<Map<String,Object>> newgbfyfhlist = new ArrayList<>();
        if(gbfyfhlist.size()> 5 ){
            newgbfyfhlist.add(gbfyfhlist.get(gbfyfhlist.size()-1));
            newgbfyfhlist.add(gbfyfhlist.get(gbfyfhlist.size()-2));
            newgbfyfhlist.add(gbfyfhlist.get(gbfyfhlist.size()-3));
            newgbfyfhlist.add(gbfyfhlist.get(gbfyfhlist.size()-4));
            newgbfyfhlist.add(gbfyfhlist.get(gbfyfhlist.size()-5));
        }else{
            for(int i = gbfyfhlist.size()-1;i>=0;i--){
                newgbfyfhlist.add(gbfyfhlist.get(i));
            }
        }
        //newgbfyfhlist = gbfyfhlist;
        resultMap.put("bpbfyfhCity",newgbfyfhlist);
    }


    public List<Map> getNewData( String dwbm,String fdwbm,List<Map> dataList,String tjbm){
        List<Map> aa = new ArrayList<>();
        List<Map<String,Object>> dsList = new ArrayList<Map<String,Object>>();
        if(dwbm.equals(fdwbm) || (!dwbm.endsWith("00"))){
            dsList = testDao.queryDwbm2(dwbm, fdwbm);
        }else{
            dsList = testDao.queryDwbm(dwbm, fdwbm);
        }

        for(Map<String,Object> mapds: dsList){
            String newdwbm =mapds.get("DWDM").toString();
            String newfdwbm =mapds.get("FDWDM").toString();
            if(dwbm.endsWith("00")){
                if(dataList.stream().anyMatch(p -> (p.get("DWBM").toString().equals(newdwbm))&& p.get("FDWBM").toString().equals(newfdwbm))){

                    List<Map> dwbm1 = dataList.stream().filter(p -> (p.get("DWBM").equals(newdwbm))&&p.get("FDWBM").equals(newfdwbm)).collect(
                            Collectors.toList());
                    dwbm1.stream().forEach(k -> aa.add(k));

                }else{
                    Map<String,Object> map=new HashMap();
                    map.put("TJBM",tjbm);
                    map.put("DWBM", newdwbm);
                    map.put("FDWBM", newfdwbm);
                    map.put("TQ", 0);
                    map.put("BQ", 0);
                    aa.add(map);
                }
            }else{
                if(dataList.stream().anyMatch(p -> (p.get("DWBM").toString().equals(newdwbm))&& p.get("FDWBM").toString().equals(newdwbm))){

                    List<Map> dwbm1 = dataList.stream().filter(p -> (p.get("DWBM").equals(newdwbm))&&p.get("FDWBM").equals(newdwbm)).collect(
                            Collectors.toList());
                    dwbm1.stream().forEach(k -> aa.add(k));

                }else{
                    Map<String,Object> map=new HashMap();
                    map.put("TJBM",tjbm);
                    map.put("DWBM", newdwbm);
                    map.put("FDWBM", newdwbm);
                    map.put("TQ", 0);
                    map.put("BQ", 0);
                    aa.add(map);
                }
            }


        }

        return aa;
    }

    public List<Map> getNewDituData( String dwbm,String fdwbm,List<Map<String, Object>> dataList,String tjbm){
        List<Map> aa = new ArrayList<>();
        List<Map<String,Object>> dsList = new ArrayList<Map<String,Object>>();
        if(!dwbm.endsWith("00") || dwbm.equals(fdwbm)){
            dsList = testDao.queryDwbm4(dwbm, fdwbm);
        }else{
            dsList = testDao.queryDwbm3(dwbm, fdwbm);
        }

        for(Map<String,Object> mapds: dsList){
            String newdwbm =mapds.get("DWDM").toString();
            String newfdwbm =mapds.get("FDWDM").toString();
            if(!dwbm.endsWith("00")){
                if(dataList.stream().anyMatch(p -> (p.get("DWBM").toString().equals(newdwbm))&& p.get("FDWBM").toString().equals(newdwbm))){

                    List<Map> dwbm1 = dataList.stream().filter(p -> (p.get("DWBM").equals(newdwbm))&&p.get("FDWBM").equals(newdwbm)).collect(
                            Collectors.toList());
                    dwbm1.stream().forEach(k -> aa.add(k));

                }else{
                    Map<String,Object> map=new HashMap();
                    map.put("TJBM",tjbm);
                    map.put("DWBM", newdwbm);
                    map.put("FDWBM", newdwbm);
                    map.put("TQ", 0);
                    map.put("BQ", 0);
                    aa.add(map);
                }
            }else{
                if(dataList.stream().anyMatch(p -> (p.get("DWBM").toString().equals(newdwbm))&& p.get("FDWBM").toString().equals(newfdwbm))){

                    List<Map> dwbm1 = dataList.stream().filter(p -> (p.get("DWBM").equals(newdwbm))&&p.get("FDWBM").equals(newfdwbm)).collect(
                            Collectors.toList());
                    dwbm1.stream().forEach(k -> aa.add(k));

                }else{
                    Map<String,Object> map=new HashMap();
                    map.put("TJBM",tjbm);
                    map.put("DWBM", newdwbm);
                    map.put("FDWBM", newfdwbm);
                    map.put("TQ", 0);
                    map.put("BQ", 0);
                    aa.add(map);
                }
            }


        }

        return aa;
    }

}
