package com.bmsoft.analysis.sdAnalysisserver.service.impl;

import com.bmsoft.analysis.sdAnalysisserver.mapper.TyyhDao;
import com.bmsoft.analysis.sdAnalysisserver.mapper.tsfxScdb194Dao;
import com.bmsoft.analysis.sdAnalysisserver.service.TsfxWjService;
import com.bmsoft.analysis.utils.DateUtil;
import com.bmsoft.analysis.utils.DwmcUtil;
import com.bmsoft.analysis.utils.OracleUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.sql.Clob;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.stream.Collectors;

@Service
public class TsfxWjServiceImpl implements TsfxWjService {

    @Autowired
    private tsfxScdb194Dao testDao;

    @Autowired
    private TyyhDao tyyhDao;


    volatile Map<String,Object> wjallDataMap = new HashMap<>();

    List<Map<String,Object>> allList = new ArrayList<>();


    @Override
    public Map<String, Object> wcnrbb(String startDate,String endDate,String bmid,String dwbm,String fdwbm) {
        Map<String,Object> resultMap = new HashMap<>();
        //全省展示数据
        List<String> list = new ArrayList<>();
        list.add("S00163");//审结审查逮捕犯罪人数
        list.add("S00159");//不批捕未成年人数
        //将获取的未成年人不捕情况全省展示数据（人数《件数》，同比）以及 各地市不捕率放到返回的Map中
        queryAll(list,resultMap,startDate,endDate,bmid,dwbm,fdwbm);
        return resultMap;
    }

    @Override
    public Map<String, Object> wcnrbqs(String startDate,String endDate,String bmid,String dwbm,String fdwbm) {
        Map<String,Object> resultMap = new HashMap<>();
        //全省展示数据
        List<String> list = new ArrayList<>();
        list.add("S00172");//相对不起诉人数
        list.add("S00176");//审查起诉审结数（未检）（人）
        //将获取的未成年人相对不起诉情况全省展示数据（人数《件数》，同比）以及 各地市不捕率放到返回的Map中
        queryAll(list,resultMap,startDate,endDate,bmid,dwbm,fdwbm);
        return resultMap;
    }

    @Override
    public Map<String, Object> wcnrftjbqs(String startDate,String endDate,String bmid,String dwbm,String fdwbm) {
        Map<String,Object> resultMap = new HashMap<>();
        //全省展示数据
        List<String> list = new ArrayList<>();
        list.add("S00235");//附条件不起诉人数
        list.add("S00176");//审查起诉审结数（未检）（人）
        //将获取的未成年人附条件不起诉情况全省展示数据（人数《件数》，同比）以及 各地市不捕率放到返回的Map中
        queryAll(list,resultMap,startDate,endDate,bmid,dwbm,fdwbm);
        List<Map<String,Object>> jsList = new ArrayList<>();
        jsZmBtBybm("09","S00235","01",jsList,startDate,endDate,dwbm,fdwbm);
        resultMap.put("zmfx",jsList);
        return resultMap;
    }

    @Override
    public Map<String, Object> wcnrpbs(String startDate,String endDate,String bmid,String dwbm,String fdwbm) {
        Map<String,Object> resultMap = new HashMap<>();
        //全省展示数据
        List<String> list = new ArrayList<>();
        list.add("S00158");//批捕人数
        list.add("S00157");//审查逮捕受理数（未检）（人）
        //将获取的未成年人批捕、起诉侵害未成年人权益犯罪中批捕情况全省展示数据（人数《件数》，同比）以及 各地市不捕率放到返回的Map中
        queryAll(list,resultMap,startDate,endDate,bmid,dwbm,fdwbm);
        //嫌疑人身份饼图
        List<Map<String,Object>> jsList = new ArrayList<>();
        jsZmBtBybm("09","S00158","03",jsList,startDate,endDate,dwbm,fdwbm);
        resultMap.put("xyr",jsList);
        return resultMap;
    }



    @Override
    public Map<String, Object> wcnrqss(String startDate,String endDate,String bmid,String dwbm,String fdwbm) {
        Map<String,Object> resultMap = new HashMap<>();
        //全省展示数据
        List<String> list = new ArrayList<>();
        list.add("S00171");//审查起诉起诉数（未检）（人）
        list.add("S00176");//审查起诉审结数（未检）（人）
        //将获取的未成年人批捕、起诉侵害未成年人权益犯罪中起诉情况全省展示数据（人数《件数》，同比）以及 各地市不捕率放到返回的Map中
        queryAll(list,resultMap,startDate,endDate,bmid,dwbm,fdwbm);
        //嫌疑人身份饼图
        List<Map<String,Object>> jsList = new ArrayList<>();
        jsZmBtBybm("09","S00171","03",jsList,startDate,endDate,dwbm,fdwbm);
        resultMap.put("xyr",jsList);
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
            //System.out.println("index+++++++++++++"+index);
            StringBuffer sb = new StringBuffer();
            sb.append("select (");
            int end = pzList.size()-1 < 2*(index+1) ? pzList.size() : 2*(index+1);
            //System.out.println("end+++++++++++++"+end);
            for (int j=index*2;j<end;j++) {
                if (j != end - 1) {
                    sb.append("f_tyyw_tj_fxyp_sqlpz_tjsql('" + bmId + "','" + dwbm + "','" + fdwbm + "','','" + pzList.get(j).get("SQLPZBM") + "','" + startDate + "','" + endDate + "') || ' union all ' ||");
                } else {
                    sb.append("f_tyyw_tj_fxyp_sqlpz_tjsql('" + bmId + "','" + dwbm + "','" + fdwbm + "','','" + pzList.get(j).get("SQLPZBM") + "','" + startDate + "','" + endDate + "')");
                }

            }
            sb.append(")as sql from dual");
            //System.out.println(sb.toString()+"___________________________");
            Map<String, Object> sqlMap = tyyhDao.queryDituData(sb.toString()).get(0);
            String sql = OracleUtil.oracleClob2Str((Clob)sqlMap.get("SQL"));
            List<Map<String, Object>> list = tyyhDao.queryDituData(sql);
            for (Map<String,Object> map : list){
                allList.add(map);
            }
        }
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

    @Override
    public Map<String,Object> wcnrxyr(String startDate,String endDate,String bmid,String dwbm,String fdwbm){
        Map<String,Object> resultMap = new HashMap<>();
        //未成年人相对不起诉饼图//sql为空
        List<Map<String,Object>> jsList = new ArrayList<>();
        jsZmBtBybm("09","S00174","02",jsList,startDate,endDate,dwbm,fdwbm);
        resultMap.put("xdbqs",jsList);
        return resultMap;
    }

    @Override
    public Map<String,Object> wcnrqhkt(String startDate,String endDate,String bmid,String dwbm,String fdwbm){
        Map<String,Object> resultMap = new HashMap<>();
        //不捕未成年人涉及侵害客体分析饼图
        List<Map<String,Object>> jsList = new ArrayList<>();
        jsZmBtBybm("09","S00159","02",jsList,startDate,endDate,dwbm,fdwbm);
        resultMap.put("ktfx",jsList);
        return resultMap;
    }


    @Override
    public Map<String,Object> queryScheduledTask(String bmId,String dwbm,String fdwbm,String type,String startDate,String endDate){
        Map<String,Object> resultMap = new HashMap<>();
        Map<String, Object> wcnrqss = wcnrqhkt(startDate, endDate, bmId, dwbm, fdwbm);
        resultMap.putAll(wcnrqss);
        Map<String, Object> wcnrxyr = wcnrxyr(startDate, endDate, bmId, dwbm, fdwbm);
        resultMap.putAll(wcnrxyr);
        Map<String, Object> map = queryWjAll(type, startDate, endDate, bmId, dwbm, fdwbm);
        resultMap.putAll(map);
        return resultMap;

    }

    @Override
    public Map<String, Object> queryWjAll(String type, String startDate, String endDate,String bmid,String dwbm,String fdwbm) {
        //查询配置表数据
        List<Map<String, Object>> pzList = tyyhDao.queryPzb(bmid,"08");
        allList = new ArrayList<>();
        runable runable = new runable();
        runable.setBmId(bmid);
        runable.setDwbm(dwbm);
        runable.setFdwbm(fdwbm);
        runable.setEndDate(endDate);
        runable.setPzList(pzList);
        runable.setStartDate(startDate);

        List<Thread> works = new ArrayList<>();
        //判断线程数，每5个一个线程
        int threadCount = pzList.size()%2==0 ? pzList.size()/2 : pzList.size()/2+1;
        for (int i=0;i<threadCount;i++){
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
            wjallDataMap.put(map.get("SQLPZBM").toString(),newlist);
        }


        Map<String,Object> resultMap = new HashMap<>();
        //未成年人不捕情况
        Map<String, Object> wcnrbbMap =  wcnrbb(startDate,endDate,bmid,dwbm,fdwbm);
        resultMap.put("wj_bbqk",wcnrbbMap);
        //未成年人相对不起诉情况
        Map<String, Object> wjxdbqsMap = wcnrbqs(startDate,endDate,bmid,dwbm,fdwbm);
        resultMap.put("wj_xdbqs",wjxdbqsMap);
        //未成年人附条件不起诉情况
        Map<String, Object> wjftjbqs = wcnrftjbqs(startDate,endDate,bmid,dwbm,fdwbm);
        resultMap.put("wj_ftjbqs",wjftjbqs);
        //批捕、起诉侵害未成年人权益犯罪(批捕)
        Map<String, Object> wjpbMap = wcnrpbs(startDate,endDate,bmid,dwbm,fdwbm);
        resultMap.put("wj_pb",wjpbMap);
        //批捕、起诉侵害未成年人权益犯罪(起诉)
        Map<String, Object>wjqsMap =  wcnrqss(startDate,endDate,bmid,dwbm,fdwbm);
        resultMap.put("wj_qs",wjqsMap);
        resultMap.put("type",type);
        return resultMap;
    }

    /**
     * 根据类型来查询对应的受理数和决定数
     * @param list
     * @param
     * @return
     */
    private Map getQsData(List<String> list,String bmid,String dwbm,String fdwbm ){
        HashMap<String, Object> resultMap = new HashMap<>();
        String startDate = DateUtil.getStartDate();
        String endDate = DateUtil.getEndDate();
        if(!CollectionUtils.isEmpty(list)){
            for(String str : list){
                Map<String,Object> map = tyyhDao.querySql(bmid,dwbm,fdwbm,str ,startDate ,endDate);
                if(CollectionUtils.isEmpty(map)){
                    resultMap.put(str,0);
                    resultMap.put(str+'1',"0");
                }else {
                    Clob cajly =(Clob)map.get("SQL");
                    String sql= OracleUtil.oracleClob2Str(cajly);
                    List<Map> resultlist = tyyhDao.getTyyhList(sql);
                    for(Map<String,Object> sqlMap :resultlist){
                        if("100000".equals(sqlMap.get("FDWBM"))){
                            String bq = sqlMap.get("BQ").toString();
                            String tq = sqlMap.get("TQ").toString();
                            String tb = DwmcUtil.jstb(tq,bq);
                            resultMap.put(str,bq);
                            resultMap.put(str+"1",tb);
                        }
                    }
                }

            }
        }
        return  resultMap;
    }
    /**
     *查询监督立案判决情况中全省各地市相关信息
     * @param list
     * @param
     * @return
     */
    public void queryAll(List<String> list,Map<String,Object> resultMap,String startDate,String endDate,String bmid,String dwbm,String fdwbm){
        Map qsdata = new HashMap();
        List<String> dslist = new ArrayList<>();//地市
        List<String> tblist = new ArrayList<>();//同比
        List<String> pjllist = new ArrayList<>();//不捕率
        List<Map> firstmap =  new ArrayList<Map>();
        List<Map> newfirstmap =  new ArrayList<Map>();
        List<Map> secondmap = new ArrayList<Map>();
        List<Map> newsecondmap = new ArrayList<Map>();
        //Map map = getBqsData(list,startDate,endDate,bmid,dwbm,fdwbm);
        for(String str : list){
            if("S00159".equals(str)){
                firstmap = (List<Map>) wjallDataMap.get("S00159");//不批捕未成年人人数
                newfirstmap  = getNewData(dwbm,fdwbm,firstmap,"S00159");
            }
            if("S00163".equals(str)){
                secondmap = (List<Map>) wjallDataMap.get("S00163");//审结审查逮捕犯罪人数
                newsecondmap = getNewData(dwbm,fdwbm,secondmap,"S00163");
            }
            if("S00172".equals(str)){
                firstmap = (List<Map>) wjallDataMap.get("S00172");//相对不起诉人数
                newfirstmap  = getNewData(dwbm,fdwbm,firstmap,"S00172");
            }
            if("S00176".equals(str)){
                secondmap = (List<Map>) wjallDataMap.get("S00176");//审查起诉审结数（未检）（人）
                newsecondmap = getNewData(dwbm,fdwbm,secondmap,"S00176");
            }
            if("S00235".equals(str)){
                firstmap = (List<Map>) wjallDataMap.get("S00235");//附条件不起诉人数
                newfirstmap  = getNewData(dwbm,fdwbm,firstmap,"S00235");
            }
            if("S00157".equals(str)){
                secondmap = (List<Map>) wjallDataMap.get("S00157");//  批捕数数（未检）（人）
                newsecondmap = getNewData(dwbm,fdwbm,secondmap,"S00157");
            }
            if("S00158".equals(str)){
                firstmap = (List<Map>) wjallDataMap.get("S00158");//审查逮捕受理数（未检）（人）人数
                newfirstmap  = getNewData(dwbm,fdwbm,firstmap,"S00158");
            }
            if("S00171".equals(str)){
                firstmap = (List<Map>) wjallDataMap.get("S00171");//审查起诉起诉数（未检）（人
                newfirstmap  = getNewData(dwbm,fdwbm,firstmap,"S00171");
            }
        }
        for(Map map1:newfirstmap ){
            for(Map map2 : newsecondmap){
                if ((map1.get("DWBM").toString()).equals(map2.get("DWBM").toString()) && (map1.get("FDWBM").toString()).equals(map2.get("FDWBM").toString())) {
                    String bqsbq = map1.get("BQ").toString();//分子本期
                    String bqstq = map1.get("TQ").toString();//分子同期
                    String sjbq = map2.get("BQ").toString();//分母本期
                    String sjtq = map2.get("TQ").toString();//分母同期
                    String fztb = DwmcUtil.jstb(bqstq,bqsbq);//分子同比
                    String fmtb = DwmcUtil.jstb(sjtq,sjbq);//分母同比
                    //占比率 = 分子本期/分母本期
                    String bqbbl = DwmcUtil.jszb(sjbq,bqsbq);
                    //比去年同期高（低）的百分比数
                    double tqbbldb = DwmcUtil.jsbfd(sjtq,bqstq);//同期率
                    double bqbbldb = DwmcUtil.jsbfd(sjbq,bqsbq);//本期率
                    double result = bqbbldb- tqbbldb;
                    double result1 = (double)Math.round(result*1000)/1000*100;
                    String endresult = String.valueOf((double)Math.round(result1*1000)/1000);

                    if (dwbm.endsWith("00")) {
                        if (!(fdwbm.equals(dwbm))) {
                            if (fdwbm.equals(map1.get("FDWBM").toString())) {
                                if("S00159".equals(map1.get("TJBM"))){
                                    qsdata.put("S00159",bqsbq);//不批捕未成年人数
                                    qsdata.put("S00163",sjbq);//审结审查逮捕犯罪数
                                    qsdata.put("S001591",fztb);//不批捕未成年人同比
                                    qsdata.put("S001631",fmtb);//审结审查逮捕犯罪数同比
                                    qsdata.put(map1.get("TJBM")+"11",bqbbl);//不捕率
                                    qsdata.put(map1.get("TJBM")+"111",endresult);//不捕率同比上升或者下降
                                }
                                if("S00172".equals(map1.get("TJBM"))){
                                    qsdata.put(map1.get("TJBM"),bqsbq);//相对不起诉人数
                                    qsdata.put(map1.get("TJBM")+"1",fztb);//相对不起诉人数同比
                                    //qsdata.put(map1.get("TJBM")+"11",bqbbl);//相对不起诉率
                                    //qsdata.put(map1.get("TJBM")+"111",endresult);//相对不起诉率同比上升或者下降
                                }
                                if("S00235".equals(map1.get("TJBM"))){
                                    qsdata.put(map1.get("TJBM"),bqsbq);//相对不起诉人数
                                    qsdata.put(map1.get("TJBM")+"1",fztb);//相对不起诉人数同比
                                    //qsdata.put(map1.get("TJBM")+"11",bqbbl);//相对不起诉率
                                    //qsdata.put(map1.get("TJBM")+"111",endresult);//相对不起诉率同比上升或者下降
                                }
                                if("S00158".equals(map1.get("TJBM"))){
                                    qsdata.put(map1.get("TJBM"),bqsbq);//相对不起诉人数
                                    qsdata.put(map1.get("TJBM")+"1",fztb);//相对不起诉人数同比
                                    //qsdata.put(map1.get("TJBM")+"11",bqbbl);//相对不起诉率
                                    //qsdata.put(map1.get("TJBM")+"111",endresult);//相对不起诉率同比上升或者下降
                                }
                                if("S00171".equals(map1.get("TJBM"))){
                                    qsdata.put(map1.get("TJBM"),bqsbq);//相对不起诉人数
                                    qsdata.put(map1.get("TJBM")+"1",fztb);//相对不起诉人数同比
                                    //qsdata.put(map1.get("TJBM")+"11",bqbbl);//相对不起诉率
                                    //qsdata.put(map1.get("TJBM")+"111",endresult);//相对不起诉率同比上升或者下降
                                }
                            }
                        } else {
                            if (dwbm.equals(map1.get("FDWBM").toString())) {
                                if("S00159".equals(map1.get("TJBM"))){
                                    qsdata.put("S00159",bqsbq);//不批捕未成年人数
                                    qsdata.put("S00163",sjbq);//审结审查逮捕犯罪数
                                    qsdata.put("S001591",fztb);//不批捕未成年人同比
                                    qsdata.put("S001631",fmtb);//审结审查逮捕犯罪数同比
                                    qsdata.put(map1.get("TJBM")+"11",bqbbl);//不捕率
                                    qsdata.put(map1.get("TJBM")+"111",endresult);//不捕率同比上升或者下降
                                }
                                if("S00172".equals(map1.get("TJBM"))){
                                    qsdata.put(map1.get("TJBM"),bqsbq);//相对不起诉人数
                                    qsdata.put(map1.get("TJBM")+"1",fztb);//相对不起诉人数同比
                                    //qsdata.put(map1.get("TJBM")+"11",bqbbl);//相对不起诉率
                                    //qsdata.put(map1.get("TJBM")+"111",endresult);//相对不起诉率同比上升或者下降
                                }
                                if("S00235".equals(map1.get("TJBM"))){
                                    qsdata.put(map1.get("TJBM"),bqsbq);//相对不起诉人数
                                    qsdata.put(map1.get("TJBM")+"1",fztb);//相对不起诉人数同比
                                    //qsdata.put(map1.get("TJBM")+"11",bqbbl);//相对不起诉率
                                    //qsdata.put(map1.get("TJBM")+"111",endresult);//相对不起诉率同比上升或者下降
                                }
                                if("S00158".equals(map1.get("TJBM"))){
                                    qsdata.put(map1.get("TJBM"),bqsbq);//相对不起诉人数
                                    qsdata.put(map1.get("TJBM")+"1",fztb);//相对不起诉人数同比
                                    //qsdata.put(map1.get("TJBM")+"11",bqbbl);//相对不起诉率
                                    //qsdata.put(map1.get("TJBM")+"111",endresult);//相对不起诉率同比上升或者下降
                                }
                                if("S00171".equals(map1.get("TJBM"))){
                                    qsdata.put(map1.get("TJBM"),bqsbq);//相对不起诉人数
                                    qsdata.put(map1.get("TJBM")+"1",fztb);//相对不起诉人数同比
                                    //qsdata.put(map1.get("TJBM")+"11",bqbbl);//相对不起诉率
                                    //qsdata.put(map1.get("TJBM")+"111",endresult);//相对不起诉率同比上升或者下降
                                }
                            }
                        }
                    } else {
                        if("S00159".equals(map1.get("TJBM"))){
                            qsdata.put("S00159",bqsbq);//不批捕未成年人数
                            qsdata.put("S00163",sjbq);//审结审查逮捕犯罪数
                            qsdata.put("S001591",fztb);//不批捕未成年人同比
                            qsdata.put("S001631",fmtb);//审结审查逮捕犯罪数同比
                            qsdata.put(map1.get("TJBM")+"11",bqbbl);//不捕率
                            qsdata.put(map1.get("TJBM")+"111",endresult);//不捕率同比上升或者下降
                        }
                        if("S00172".equals(map1.get("TJBM"))){
                            qsdata.put(map1.get("TJBM"),bqsbq);//相对不起诉人数
                            qsdata.put(map1.get("TJBM")+"1",fztb);//相对不起诉人数同比
                            //qsdata.put(map1.get("TJBM")+"11",bqbbl);//相对不起诉率
                            //qsdata.put(map1.get("TJBM")+"111",endresult);//相对不起诉率同比上升或者下降
                        }
                        if("S00235".equals(map1.get("TJBM"))){
                            qsdata.put(map1.get("TJBM"),bqsbq);//相对不起诉人数
                            qsdata.put(map1.get("TJBM")+"1",fztb);//相对不起诉人数同比
                            //qsdata.put(map1.get("TJBM")+"11",bqbbl);//相对不起诉率
                            //qsdata.put(map1.get("TJBM")+"111",endresult);//相对不起诉率同比上升或者下降
                        }
                        if("S00158".equals(map1.get("TJBM"))){
                            qsdata.put(map1.get("TJBM"),bqsbq);//相对不起诉人数
                            qsdata.put(map1.get("TJBM")+"1",fztb);//相对不起诉人数同比
                            //qsdata.put(map1.get("TJBM")+"11",bqbbl);//相对不起诉率
                            //qsdata.put(map1.get("TJBM")+"111",endresult);//相对不起诉率同比上升或者下降
                        }
                        if("S00171".equals(map1.get("TJBM"))){
                            qsdata.put(map1.get("TJBM"),bqsbq);//相对不起诉人数
                            qsdata.put(map1.get("TJBM")+"1",fztb);//相对不起诉人数同比
                            //qsdata.put(map1.get("TJBM")+"11",bqbbl);//相对不起诉率
                            //qsdata.put(map1.get("TJBM")+"111",endresult);//相对不起诉率同比上升或者下降
                        }
                    }

                    //各地市数据：
                    if (!"379200".equals(map1.get("DWBM").toString())) {
                        String dsbm = "";
                        if (!(dwbm.endsWith("00"))) {
                            dsbm = testDao.queryDwmc(map1.get("DWBM").toString(), fdwbm).get("DWMC").toString();
                        } else {
                            dsbm = testDao.queryDwmc(map1.get("DWBM").toString(), map1.get("FDWBM").toString()).get("DWMC").toString();
                        }
                        if("S00159".equals(map1.get("TJBM"))){
                            //String dsbm = DwmcUtil.queryDwmc(map1.get("DWBM").toString());
                            dslist.add(dsbm);
                            pjllist.add(bqbbl);
                        }
                        if("S00172".equals(map1.get("TJBM"))){
                            //String dsbm = DwmcUtil.queryDwmc(map1.get("DWBM").toString());
                            dslist.add(dsbm);
                            pjllist.add(bqbbl);//相对不起诉率
                        }
                        if("S00235".equals(map1.get("TJBM"))){
                            //String dsbm = DwmcUtil.queryDwmc(map1.get("DWBM").toString());
                            dslist.add(dsbm);
                            pjllist.add(bqbbl);//相对不起诉率
                        }
                        if("S00158".equals(map1.get("TJBM"))){
                            //String dsbm = DwmcUtil.queryDwmc(map1.get("DWBM").toString());
                            dslist.add(dsbm);
                            pjllist.add(bqbbl);//逮捕率
                        }
                        if("S00171".equals(map1.get("TJBM"))){
                            //String dsbm = DwmcUtil.queryDwmc(map1.get("DWBM").toString());
                            dslist.add(dsbm);
                            pjllist.add(bqbbl);//起诉率
                        }
                    }
                }
            }
        }
        resultMap.put("data",qsdata);//全省数据
        resultMap.put("dsdata",dslist);//地市编码
        resultMap.put("pjllist",pjllist);//各地市（逮捕，起诉）率
        resultMap.put("tblist",tblist);//各地市同比
    }

    /**
     * 根据类型来查询对应的受理数和决定数
     * @param list
     * @param
     * @return
     */
    private Map  getBqsData(List<String> list,String startDate,String endDate,String bmid,String dwbm,String fdwbm){
        HashMap<String, Object> resultMap = new HashMap<>();
        if(!CollectionUtils.isEmpty(list)){
            for(String str : list){
                Map<String,Object> map = tyyhDao.querySql(bmid,dwbm,fdwbm,str ,startDate ,endDate);
                if(CollectionUtils.isEmpty(map)){
                    resultMap.put(str,null);
                }else {
                    Clob cajly =(Clob)map.get("SQL");
                    String sql= OracleUtil.oracleClob2Str(cajly);
                    List<Map> resultlist = tyyhDao.getTyyhList(sql);
                    resultMap.put(str,resultlist);
                }
            }
        }
        return  resultMap;
    }
    /**
     * 计算饼图 罪名  身份  客体
     *
     */
    public void jsZmBtBybm(String bm,String type,String lx,List<Map<String,Object>> ktfxList,String startDate,String endDate,String dwbm,String fdwbm){
       // String startDate = DateUtil.getStartDate();
       // String endDate = DateUtil.getEndDate();
        Map<String, Object> zmfxMap = tyyhDao.querySqlBybm(bm, dwbm,fdwbm,type, lx, startDate, endDate);
        String zmfxSql = OracleUtil.oracleClob2Str((Clob)zmfxMap.get("SQL"));
        List<Map<String, Object>> zmfxData = tyyhDao.queryDituData(zmfxSql);
        StringBuffer dmsb = new StringBuffer();
        for(Map<String,Object> map : zmfxData) {
            if (null == map.get("DM")){
                continue;
            }
            String dm = map.get("DM").toString();
            dmsb.append(dm).append(",");
        }
        for(Map<String,Object> map : zmfxData) {
            Map<String, Object> zmMap = new HashMap<>();
            String mc = map.get("MC").toString();
            String dm = "";
            if (null == map.get("DM")){
                dm = dmsb.toString().substring(0,dmsb.length()-1);
            }else {
                dm = map.get("DM").toString();
            }

            String bqPart = map.get("BQ").toString();
            String tq = map.get("TQ").toString();
            String tjbm = map.get("TJBM").toString();
            zmMap.put("name", mc);
            zmMap.put("value", bqPart);
            zmMap.put("dm",dm);
            zmMap.put("lx",lx);
            zmMap.put("tjbm",tjbm);
            String jstb = jstb(tq, bqPart);
            zmMap.put("jstb",jstb);
            ktfxList.add(zmMap);
        }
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
}
