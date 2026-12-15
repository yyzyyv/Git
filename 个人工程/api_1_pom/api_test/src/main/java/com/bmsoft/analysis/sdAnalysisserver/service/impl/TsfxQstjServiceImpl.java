package com.bmsoft.analysis.sdAnalysisserver.service.impl;

import com.bmsoft.analysis.sdAnalysisserver.mapper.TyyhDao;
import com.bmsoft.analysis.sdAnalysisserver.mapper.tsfxScdb194Dao;
import com.bmsoft.analysis.sdAnalysisserver.service.TsfxQstjService;
import com.bmsoft.analysis.utils.DwmcUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.Clob;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.stream.Collectors;

import static com.bmsoft.analysis.utils.OracleUtil.oracleClob2Str;


@Service
public class TsfxQstjServiceImpl implements TsfxQstjService {
    @Autowired
    private tsfxScdb194Dao testDao;

    @Autowired
    private TyyhDao tyyhDao;

    volatile Map<String,Object> pballDataMap = new HashMap<>();


    List<Map<String,Object>> allList = new ArrayList<>();
    @Override
    public Map<String, Object> queryQstj(String dwbm, String fdwbm, String startDate, String endDate) {
        Map resultmap = new HashMap();
        allList = new ArrayList<>();
        pballDataMap = new HashMap<>();
        List<Map<String, Object>> pzList = tyyhDao.queryPzbQs( "99");
        int threadCount = pzList.size()%4==0 ? pzList.size()/4 : pzList.size()/4+1;
        List<Thread> works = new ArrayList<>();

        for (int i=0;i<threadCount;i++){
            List<Map<String, Object>> newpzList = new ArrayList<Map<String, Object>>();
            if((4*i+4)<= pzList.size()){
                newpzList = pzList.subList(4*i,4*i+4);
            }else{
                newpzList = pzList.subList(4*i,pzList.size());
            }
            runable runable = new runable(dwbm, fdwbm, startDate, endDate, newpzList);
            Thread t = new Thread(runable,String.valueOf(i));
            t.start();
            works.add(t);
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
                    newlist.add(item);
                }

            }

            pballDataMap.put(map.get("SQLPZBM").toString(),newlist);
        }

        for(Map<String,Object> map : allList){
            if (dwbm.equals(fdwbm) || (!dwbm.endsWith("00"))) {
                if (dwbm.equals(map.get("FDWBM"))) {
                    String bq = map.get("BQ").toString() == null ? "0" : map.get("BQ").toString();
                    String tq = map.get("TQ").toString() == null ? "0" : map.get("TQ").toString();
                    String bm = map.get("TJBM").toString();
                    String tb = DwmcUtil.jstb(tq, bq);
                    resultmap.put(bm, bq);
                    resultmap.put(bm + "tb", tb);
                }
            } else {
                if (fdwbm.equals(map.get("FDWBM"))) {
                    String bq = map.get("BQ").toString()== null ? "0" : map.get("BQ").toString();
                    String tq = map.get("TQ").toString()== null ? "0" : map.get("TQ").toString();
                    String bm = map.get("TJBM").toString();
                    String tb = DwmcUtil.jstb(tq, bq);
                    resultmap.put(bm, bq);
                    resultmap.put(bm + "tb", tb);
                }
            }
        }
        queryDataTb("S00250",resultmap,dwbm,fdwbm);
        return resultmap;
    }

    @Override
    public List<Map<String, Object>> queryDituData(String bmId, String dwbm, String fdwbm, String dituType, String startDate, String endDate) {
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
        return resultList;
    }


    //查询特别展示数据的查询
    public void queryDataTb(String str,Map resultmap,String dwbm,String fdwbm){
        if("S00250".equals(str)) {
            List<Map<String, Object>> list00250 = (List<Map<String, Object>>) pballDataMap.get("S00250");
            List<Map<String, Object>> list00248 = (List<Map<String, Object>>) pballDataMap.get("S00248");
            List<Map<String, Object>> list00252 = (List<Map<String, Object>>) pballDataMap.get("S00252");
            Map map250 = queryBqTq(list00250, dwbm, fdwbm);
            String bq250 = "";
            String tq250 ="";
            if(map250.size() > 0 ){
                bq250 = map250.get("BQ").toString();
                tq250 = map250.get("TQ").toString();
            }else{
                bq250 = "0";
                tq250 = "0";
            }
            Map map248 = queryBqTq(list00248, dwbm, fdwbm);
            String bq248 = "";
            String tq248 ="";
            if(map248.size()>0){
                bq248 = map248.get("BQ").toString();
                tq248 = map248.get("TQ").toString();
            }else{
                bq248 = "0";
                tq248 = "0";
            }
            Map map252 = queryBqTq(list00252, dwbm, fdwbm);
            String bq252 = "";
            String tq252 ="";
            if(map252.size()>0){
                bq252 = map252.get("BQ").toString();
                tq252 = map252.get("TQ").toString();
            }else{
                bq252 = "0";
                tq252 = "0";
            }

            String bq250248 = calCulate(bq250, bq248);
            String tq250248 = calCulate(tq250, tq248);

            String bq250248252 = calCulate(bq252, bq250248);
            String tq250248252 = calCulate(tq252, tq250248);

            String jstb = DwmcUtil.jstb(tq250248252, bq250248252);
            resultmap.put("S00250S00248S00252",bq250248252);
            resultmap.put("S00250S00248S00252tb",jstb);

        }

    }
    //查询出与父单位编码相同的本期与同期数据
    public Map queryBqTq(List<Map<String, Object>> list,String dwbm,String fdwbm){
        Map returnmap = new HashMap();
        for(Map<String, Object> map:list ){
            if (dwbm.equals(fdwbm) || (!dwbm.endsWith("00"))) {
                if (dwbm.equals(map.get("FDWBM"))) {
                    String bq = map.get("BQ").toString() == null ? "0" : map.get("BQ").toString();
                    String tq = map.get("TQ").toString() == null ? "0" : map.get("TQ").toString();
                    returnmap.put("BQ",bq);
                    returnmap.put("TQ",tq);
                }
            } else {
                if (fdwbm.equals(map.get("FDWBM"))) {
                    String bq = map.get("BQ").toString() == null ? "0" : map.get("BQ").toString();
                    String tq = map.get("TQ").toString() == null ? "0" : map.get("TQ").toString();
                    returnmap.put("BQ",bq);
                    returnmap.put("TQ",tq);
                }
            }
        }
        return returnmap;
    }

    //求两个String字符串的和
    public String calCulate(String str1,String str2){
        String endstr1 = str1== null ?"0":str1;
        String endstr2 = str1== null ?"0":str2;

        int i1 = Integer.parseInt(endstr1);
        int i2 = Integer.parseInt(endstr2);

        String endAllStr = String.valueOf(i1+i2);

        return endAllStr;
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

    class runable implements Runnable{
        private ReentrantReadWriteLock lock = new ReentrantReadWriteLock();
        private String bmId;
        private String dwbm;
        private String fdwbm;
        private String startDate;
        private String endDate;
        private List<Map<String,Object>> jbpzList;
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
            return jbpzList;
        }

        public void setPzList(List<Map<String, Object>> pzList) {
            this.jbpzList = jbpzList;
        }

        public runable(String dwbm, String fdwbm, String startDate, String endDate, List<Map<String, Object>> pzList) {
            this.dwbm = dwbm;
            this.fdwbm = fdwbm;
            this.startDate = startDate;
            this.endDate = endDate;
            this.jbpzList = pzList;
        }

        @Override
        public void run() {
            int index = Integer.parseInt(Thread.currentThread().getName());
            StringBuffer sb = new StringBuffer();
            sb.append("select (");
           for(int i = 0;i<jbpzList.size();i++){
               if((i+1) == jbpzList.size()){
                   sb.append("f_tyyw_tj_fxyp_sqlpz_tjsql('" + jbpzList.get(i).get("BMDM") + "','" + dwbm + "','" + fdwbm + "','','" + jbpzList.get(i).get("SQLPZBM") + "','" + startDate + "','" + endDate + "')");
               }else{
                   sb.append("f_tyyw_tj_fxyp_sqlpz_tjsql('" + jbpzList.get(i).get("BMDM") + "','" + dwbm + "','" + fdwbm + "','','" + jbpzList.get(i).get("SQLPZBM") + "','" + startDate + "','" + endDate + "') || ' union all ' ||");
               }
           }
            sb.append(")as sql from dual");
            Map<String, Object> sqlMap = tyyhDao.queryDituData(sb.toString()).get(0);
            String sql = oracleClob2Str((Clob)sqlMap.get("SQL"));
            List<Map<String, Object>> list = tyyhDao.queryDituData(sql);
            for (Map<String,Object> map : list){
                allList.add(map);
            }
        }
    }

}

