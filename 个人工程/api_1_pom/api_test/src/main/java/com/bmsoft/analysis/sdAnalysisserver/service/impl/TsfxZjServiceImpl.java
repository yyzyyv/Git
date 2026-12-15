package com.bmsoft.analysis.sdAnalysisserver.service.impl;

import com.bmsoft.analysis.sdAnalysisserver.mapper.TyyhDao;
import com.bmsoft.analysis.sdAnalysisserver.mapper.tsfxScdb194Dao;
import com.bmsoft.analysis.sdAnalysisserver.service.TsfxZjService;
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
public class TsfxZjServiceImpl implements TsfxZjService {
    @Autowired
    private tsfxScdb194Dao testDao;

    @Autowired
    private TyyhDao tyyhDao;


    volatile Map<String,Object> xszjallDataMap = new HashMap<>();

    List<Map<String,Object>> allList = new ArrayList<>();
    @Override
    public Map<String, Object> xsspjd(String bmId,String dwbm,String fdwbm,String startDate,String endDate) {
        Map<String,Object> resultMap = new HashMap<>();
        //全省展示数据
        List<String> list = new ArrayList<>();
        list.add("S00236");//对羁押必要性审查立案人数
        list.add("S00237");//依职权立案 人数
        list.add("S00238");//依申请立案人数
        Map qsmap = getQsData(bmId,dwbm,fdwbm,list,startDate,endDate);
        //将获取的刑事审判监督工作全省展示数据（人数《件数》，同比）放到返回的Map中
        List<String> list2 = new ArrayList<>();
        list2.add("S00236");
        list2.add("S00237");
         Map map1 = new HashMap();
         map1 = queryAll2(bmId,dwbm,fdwbm,list2,startDate,endDate);

        List<String> list3 = new ArrayList<>();
        list3.add("S00236");
        list3.add("S00238");
        Map map2 = new HashMap();
        map2 = queryAll2(bmId,dwbm,fdwbm,list3,startDate,endDate);
        //依职权立案 人数
        List<String> dsbm1 = (List)map1.get("dsdata");
        List<String> pjllist1 = (List)map1.get("pjllist");
        List<String> tblist1 = (List)map1.get("tblist");
        List<String> zqendzb = new ArrayList<>();
        List<String> zqendtb = new ArrayList<>();

        //依申请立案人数
        List<String> dsbm2 = (List)map2.get("dsdata1");
        List<String> pjllist2 = (List)map2.get("pjllist1");
        List<String> tblist2 = (List)map2.get("tblist1");
        List<String> sqendzb = new ArrayList<>();
        List<String> sqendtb = new ArrayList<>();


        for(int i = 0 ;i<dsbm1.size();i++){
            for(int x = 0;x<dsbm2.size();x++){
                if((dsbm1.get(i)).equals(dsbm2.get(x))){
                    //依职权立案 人数
                    String zb = pjllist1.get(i);
                    String tb = tblist1.get(i);
                    zqendzb.add(zb);
                    zqendtb.add(tb);
                    //依申请立案人数
                    String zb1 = pjllist2.get(i);
                    String tb1 = tblist2.get(i);
                    sqendzb.add(zb1);
                    sqendtb.add(tb1);
                }
            }
        }
        resultMap.put("data",qsmap);
        resultMap.put("dsdata",dsbm1);
        resultMap.put("zqzb",zqendzb);
        resultMap.put("sqzb",sqendzb);
        resultMap.put("sqtb",sqendtb);
        resultMap.put("zqtb",zqendtb);
        //各地市占比等待完善;
        return resultMap;
    }

    @Override
    public Map<String, Object> jdjzjjz(String bmId,String dwbm,String fdwbm,String startDate,String endDate) {
        Map<String,Object> resultMap = new HashMap<>();
        //全省展示数据
        List<String> list = new ArrayList<>();
        list.add("S00242");//提出书面监督纠正减刑、假释、暂予监外执行不当
        list.add("S00243");//已纠正人数
        //将获取的监督纠正减、假、暂工作全省展示数据（人数《件数》，同比,占比）放到返回的Map中
        queryAll(bmId,dwbm,fdwbm,list,resultMap,startDate,endDate);
        List<Map<String,Object>> parmList = new ArrayList<>();
        //String dwbm,String fdwbm,String type,String lx,List<Map<String,Object>> ktfxList,String startDate,String endDate
        jsZmBt(dwbm,fdwbm,"S00243","04",parmList,startDate,endDate);
        resultMap.put("tcjjzBt",parmList);
        return resultMap;
    }

    @Override
    public Map<String, Object> jdjzxszxwf(String bmId,String dwbm,String fdwbm,String startDate,String endDate) {
        Map<String,Object> resultMap = new HashMap<>();
        //全省展示数据
        List<String> list = new ArrayList<>();
        list.add("S00247");//提出监督纠正刑事执行违法
        list.add("S00248");//执行活动违法、已纠正（件）
        //将获取的监督纠正刑事执行活动违法全省展示数据（人数《件数》，同比,占比）放到返回的Map中
        queryAll(bmId,dwbm,fdwbm,list,resultMap,startDate,endDate);
        return resultMap;
    }

    @Override
    public Map<String, Object> sqjzzxjd1(String bmId,String dwbm,String fdwbm,String startDate,String endDate) {
        Map<String,Object> resultMap = new HashMap<>();
        //全省展示数据
        List<String> list = new ArrayList<>();
        list.add("S00253");//监外执行和社区矫正书面提出纠正（人）
        list.add("S00254");//监外执行和社区矫正已纠正（人）
        //将获取的监督纠正刑事执行活动违法全省展示数据（人数《件数》，同比,占比）放到返回的Map中
        queryAll(bmId,dwbm,fdwbm,list,resultMap,startDate,endDate);
        return resultMap;
    }

    @Override
    public Map<String, Object> sqjzzxjd2(String bmId,String dwbm,String fdwbm,String startDate,String endDate) {
        Map<String,Object> resultMap = new HashMap<>();
        //全省展示数据
        List<String> list = new ArrayList<>();
        list.add("S00255");//监外执行和社区矫正书面提出纠正（人）
        list.add("S00256");//监外执行和社区矫正已纠正（人）
        list.add("S00257");//收监执行（人）

        //将获取的监督纠正刑事执行活动违法全省展示数据（人数《件数》，同比,占比）放到返回的Map中
        Map map =  getQsData(bmId,dwbm,fdwbm,list,startDate,endDate);
        resultMap.put("data",map);
        return resultMap;
    }

    @Override
    public Map<String, Object> ccxzjd(String bmId,String dwbm,String fdwbm,String startDate,String endDate) {
        Map<String,Object> resultMap = new HashMap<>();
        //全省展示数据
        List<String> list = new ArrayList<>();
        list.add("S00259");//执行不当提出书面纠正意见
        list.add("S00260");//已采纳数
        //将获取的财产刑执行监督工作全省展示数据（人数《件数》，同比,占比）放到返回的Map中
        queryAll(bmId,dwbm,fdwbm,list,resultMap,startDate,endDate);
        return resultMap;
    }

    @Override
    public Map blfxrycxfz(String bmId,String dwbm,String fdwbm,String startDate,String endDate) {
        List<String> list = new ArrayList<>();
        list.add("S00262");//审查逮捕批捕服刑罪犯再犯罪（件）
        list.add("S00263");//审查逮捕批捕服刑罪犯再犯罪（人)
        list.add("S00264");//审查起诉起诉服刑罪犯再犯罪（件）
        list.add("S00265");//审查起诉起诉服刑罪犯再犯罪（人）
        list.add("S00266");//审查起诉服刑罪犯再犯罪生效有罪判决（件）
        list.add("S00267");//审查起诉服刑罪犯再犯罪生效有罪判决（人）
        Map map =  getQsData(bmId,dwbm,fdwbm,list,startDate,endDate);
        return map;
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
            int end = pzList.size()-1 < 4*(index+1) ? pzList.size() : 4*(index+1);
            //System.out.println("end+++++++++++++"+end);
            for (int j=index*4;j<end;j++) {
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
    public Map<String, Object> queryZjAll(String bmId,String dwbm,String fdwbm,String type,String startDate, String endDate) {
        //查询配置表数据
        List<Map<String, Object>> pzList = tyyhDao.queryPzb(bmId,"04");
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
        int threadCount = pzList.size()%4==0 ? pzList.size()/4 : pzList.size()/4+1;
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
            xszjallDataMap.put(map.get("SQLPZBM").toString(),newlist);
        }
        Map<String,Object> resultMap = new HashMap<>();
        Map<String, Object> xsspjd= xsspjd(bmId,dwbm,fdwbm,startDate, endDate);//刑事审判监督工作
        resultMap.put("xsspjd",xsspjd);
        Map<String, Object> jdjzjjz = jdjzjjz(bmId,dwbm,fdwbm,startDate, endDate);//监督纠正减、假、暂工作
        resultMap.put("jdjzjjz",jdjzjjz);
         Map<String, Object> jdjzxszxwf = jdjzxszxwf(bmId,dwbm,fdwbm,startDate, endDate);//监督纠正刑事执行活动违法
        resultMap.put("jdjzxszxwf",jdjzxszxwf);
        Map<String, Object> sqjzzxjd1 = sqjzzxjd1(bmId,dwbm,fdwbm,startDate, endDate);//社区矫正执行监督工作左边
        resultMap.put("sqjzzxjd1",sqjzzxjd1);
        Map<String, Object> sqjzzxjd2 = sqjzzxjd2(bmId,dwbm,fdwbm,startDate, endDate);//社区矫正执行监督工作右边
        resultMap.put("sqjzzxjd2",sqjzzxjd2);
        Map<String, Object> ccxzjd = ccxzjd(bmId,dwbm,fdwbm,startDate, endDate);//财产刑执行监督工作
        resultMap.put("ccxzjd",ccxzjd);
        Map<String, Object> blfxrycxfz = blfxrycxfz(bmId,dwbm,fdwbm,startDate, endDate);//办理服刑人员重新犯罪案件
        resultMap.put("blfxrycxfz",blfxrycxfz);

        resultMap.put("type",type);
        return resultMap;
    }

    /**
     * 根据类型来查询对应的受理数和决定数
     * @param list
     * @param
     * @return
     */
    private Map getQsData(String bmId,String dwbm,String fdwbm,List<String> list,String startDate,String endDate){
        HashMap<String, Object> resultMap = new HashMap<>();
        for(String str : list){
            List<Map> resultlist = (List<Map>)xszjallDataMap.get(str);
            List<Map> resultlist1 = getNewData(dwbm,fdwbm,resultlist,str);
            for(Map<String,Object> sqlMap :resultlist1){
                if(dwbm.equals(fdwbm) || (!dwbm.endsWith("00"))){
                    if(dwbm.equals(sqlMap.get("FDWBM"))){
                        String bq = sqlMap.get("BQ").toString();
                        String tq = sqlMap.get("TQ").toString();
                        String tb = DwmcUtil.jstb(tq,bq);
                        resultMap.put(str,bq);
                        resultMap.put(str+"1",tb);
                    }
                }else{
                    if(fdwbm.equals(sqlMap.get("FDWBM"))){
                        String bq = sqlMap.get("BQ").toString();
                        String tq = sqlMap.get("TQ").toString();
                        String tb = DwmcUtil.jstb(tq,bq);
                        resultMap.put(str,bq);
                        resultMap.put(str+"1",tb);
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
    public void queryAll(String bmId,String dwbm,String fdwbm,List<String> list,Map<String,Object> resultMap,String startDate,String endDate){
        Map qsdata = new HashMap();
        List<String> dslist = new ArrayList<>();//地市
        List<String> tblist = new ArrayList<>();//同比
        List<String> pjllist = new ArrayList<>();//比率
        List<Map> firstmap =  new ArrayList<Map>();
        List<Map> newfirstmap =  new ArrayList<Map>();
        List<Map> secondmap = new ArrayList<Map>();
        List<Map> newsecondmap = new ArrayList<Map>();
       // Map map = getBqsData(bmId,dwbm,fdwbm,list,startDate,endDate);
        for(String str : list){
            if("S00243".equals(str)){
                firstmap = (List<Map>) xszjallDataMap.get("S00243");//已纠正
                newfirstmap = getNewData(dwbm,fdwbm,firstmap,"S00243");

            }
            if("S00242".equals(str)){
                secondmap = (List<Map>) xszjallDataMap.get("S00242");//提出书面监督纠正减刑、假释、暂予监外执行不当
                newsecondmap = getNewData(dwbm,fdwbm,secondmap,"S00242");
            }
            if("S00248".equals(str)){
                firstmap = (List<Map>) xszjallDataMap.get("S00248");//已纠正
                newfirstmap = getNewData(dwbm,fdwbm,firstmap,"S00248");
            }
            if("S00247".equals(str)){
                secondmap = (List<Map>) xszjallDataMap.get("S00247");//提出监督纠正刑事执行违法
                newsecondmap = getNewData(dwbm,fdwbm,secondmap,"S00247");
            }
            if("S00254".equals(str)){
                firstmap = (List<Map>) xszjallDataMap.get("S00254");//已纠正
                newfirstmap = getNewData(dwbm,fdwbm,firstmap,"S00254");
            }
            if("S00253".equals(str)){
                secondmap = (List<Map>) xszjallDataMap.get("S00253");//监外执行和社区矫正书面提出纠正（人）
                newsecondmap = getNewData(dwbm,fdwbm,secondmap,"S00253");
            }
            if("S00260".equals(str)){
                firstmap = (List<Map>) xszjallDataMap.get("S00260");//已纠正
                newfirstmap = getNewData(dwbm,fdwbm,firstmap,"S00260");
            }
            if("S00259".equals(str)){
                secondmap = (List<Map>) xszjallDataMap.get("S00259");//执行不当提出书面纠正意见
                newsecondmap = getNewData(dwbm,fdwbm,secondmap,"S00259");
            }
        }
        for(Map map1:newfirstmap ){
            for(Map map2 : newsecondmap){
                if((map1.get("DWBM").toString()).equals(map2.get("DWBM").toString()) && (map1.get("FDWBM").toString()).equals(map2.get("FDWBM").toString())){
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

                    if(dwbm.endsWith("00")){
                        if(!(fdwbm.equals(dwbm))){
                            if(fdwbm.equals(map1.get("FDWBM").toString()) ){
                                if("S00243".equals(map1.get("TJBM"))){
                                    qsdata.put(map2.get("TJBM"),sjbq);
                                    qsdata.put(map2.get("TJBM")+"1",fmtb);
                                    qsdata.put(map1.get("TJBM"),bqsbq);
                                    qsdata.put(map1.get("TJBM")+"1",fztb);
                                    qsdata.put(map1.get("TJBM")+"11",bqbbl);
                                    qsdata.put(map1.get("TJBM")+"111",endresult);
                                }
                                if("S00248".equals(map1.get("TJBM"))){
                                    qsdata.put(map2.get("TJBM"),sjbq);
                                    qsdata.put(map2.get("TJBM")+"1",fmtb);
                                    qsdata.put(map1.get("TJBM"),bqsbq);
                                    qsdata.put(map1.get("TJBM")+"1",fztb);
                                    qsdata.put(map1.get("TJBM")+"11",bqbbl);
                                    qsdata.put(map1.get("TJBM")+"111",endresult);
                                }
                                if("S00254".equals(map1.get("TJBM"))){
                                    qsdata.put(map2.get("TJBM"),sjbq);
                                    qsdata.put(map2.get("TJBM")+"1",fmtb);
                                    qsdata.put(map1.get("TJBM"),bqsbq);
                                    qsdata.put(map1.get("TJBM")+"1",fztb);
                                    qsdata.put(map1.get("TJBM")+"11",bqbbl);
                                    qsdata.put(map1.get("TJBM")+"111",endresult);
                                }
                                if("S00260".equals(map1.get("TJBM"))){
                                    qsdata.put(map2.get("TJBM"),sjbq);
                                    qsdata.put(map2.get("TJBM")+"1",fmtb);
                                    qsdata.put(map1.get("TJBM"),bqsbq);
                                    qsdata.put(map1.get("TJBM")+"1",fztb);
                                    qsdata.put(map1.get("TJBM")+"11",bqbbl);
                                    qsdata.put(map1.get("TJBM")+"111",endresult);
                                }
                            }
                        }else{
                            if(dwbm.equals(map1.get("FDWBM").toString()) ){
                                if("S00243".equals(map1.get("TJBM"))){
                                    qsdata.put(map2.get("TJBM"),sjbq);
                                    qsdata.put(map2.get("TJBM")+"1",fmtb);
                                    qsdata.put(map1.get("TJBM"),bqsbq);
                                    qsdata.put(map1.get("TJBM")+"1",fztb);
                                    qsdata.put(map1.get("TJBM")+"11",bqbbl);
                                    qsdata.put(map1.get("TJBM")+"111",endresult);
                                }
                                if("S00248".equals(map1.get("TJBM"))){
                                    qsdata.put(map2.get("TJBM"),sjbq);
                                    qsdata.put(map2.get("TJBM")+"1",fmtb);
                                    qsdata.put(map1.get("TJBM"),bqsbq);
                                    qsdata.put(map1.get("TJBM")+"1",fztb);
                                    qsdata.put(map1.get("TJBM")+"11",bqbbl);
                                    qsdata.put(map1.get("TJBM")+"111",endresult);
                                }
                                if("S00254".equals(map1.get("TJBM"))){
                                    qsdata.put(map2.get("TJBM"),sjbq);
                                    qsdata.put(map2.get("TJBM")+"1",fmtb);
                                    qsdata.put(map1.get("TJBM"),bqsbq);
                                    qsdata.put(map1.get("TJBM")+"1",fztb);
                                    qsdata.put(map1.get("TJBM")+"11",bqbbl);
                                    qsdata.put(map1.get("TJBM")+"111",endresult);
                                }
                                if("S00260".equals(map1.get("TJBM"))){
                                    qsdata.put(map2.get("TJBM"),sjbq);
                                    qsdata.put(map2.get("TJBM")+"1",fmtb);
                                    qsdata.put(map1.get("TJBM"),bqsbq);
                                    qsdata.put(map1.get("TJBM")+"1",fztb);
                                    qsdata.put(map1.get("TJBM")+"11",bqbbl);
                                    qsdata.put(map1.get("TJBM")+"111",endresult);
                                }
                            }
                        }
                    }else{
                        if("S00243".equals(map1.get("TJBM"))){
                            qsdata.put(map2.get("TJBM"),sjbq);
                            qsdata.put(map2.get("TJBM")+"1",fmtb);
                            qsdata.put(map1.get("TJBM"),bqsbq);
                            qsdata.put(map1.get("TJBM")+"1",fztb);
                            qsdata.put(map1.get("TJBM")+"11",bqbbl);
                            qsdata.put(map1.get("TJBM")+"111",endresult);
                        }
                        if("S00248".equals(map1.get("TJBM"))){
                            qsdata.put(map2.get("TJBM"),sjbq);
                            qsdata.put(map2.get("TJBM")+"1",fmtb);
                            qsdata.put(map1.get("TJBM"),bqsbq);
                            qsdata.put(map1.get("TJBM")+"1",fztb);
                            qsdata.put(map1.get("TJBM")+"11",bqbbl);
                            qsdata.put(map1.get("TJBM")+"111",endresult);
                        }
                        if("S00254".equals(map1.get("TJBM"))){
                            qsdata.put(map2.get("TJBM"),sjbq);
                            qsdata.put(map2.get("TJBM")+"1",fmtb);
                            qsdata.put(map1.get("TJBM"),bqsbq);
                            qsdata.put(map1.get("TJBM")+"1",fztb);
                            qsdata.put(map1.get("TJBM")+"11",bqbbl);
                            qsdata.put(map1.get("TJBM")+"111",endresult);
                        }
                        if("S00260".equals(map1.get("TJBM"))){
                            qsdata.put(map2.get("TJBM"),sjbq);
                            qsdata.put(map2.get("TJBM")+"1",fmtb);
                            qsdata.put(map1.get("TJBM"),bqsbq);
                            qsdata.put(map1.get("TJBM")+"1",fztb);
                            qsdata.put(map1.get("TJBM")+"11",bqbbl);
                            qsdata.put(map1.get("TJBM")+"111",endresult);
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
    private Map  getBqsData(String bmId,String dwbm,String fdwbm,List<String> list,String startDate,String endDate){
        HashMap<String, Object> resultMap = new HashMap<>();
        if(!CollectionUtils.isEmpty(list)){
            for(String str : list){
                Map<String,Object> map = tyyhDao.querySql(bmId,dwbm,fdwbm,str,startDate,endDate);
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
     *查寻图形中有两条则先
     * @param list
     * @param
     * @return
     */
    public Map queryAll2(String bmId,String dwbm,String fdwbm,List<String> list,String startDate,String endDate){
        Map resultMap = new HashMap();
        Map qsdata = new HashMap();
        List<String> dslist = new ArrayList<>();//地市
        List<String> tblist = new ArrayList<>();//同比
        List<String> pjllist = new ArrayList<>();//比率
        List<Map> firstmap =  new ArrayList<Map>();
        List<Map> newfirstmap =  new ArrayList<Map>();
        List<Map> secondmap = new ArrayList<Map>();
        List<Map> newsecondmap = new ArrayList<Map>();

       // Map map = getBqsData(bmId,dwbm,fdwbm,list,startDate,endDate);
        for(String str : list){
            if("S00237".equals(str)){
                firstmap = (List<Map>) xszjallDataMap.get("S00237");//已纠正
                newfirstmap = getNewData(dwbm,fdwbm,firstmap,"S00237");
            }
            if("S00236".equals(str)){
                secondmap = (List<Map>) xszjallDataMap.get("S00236");//提出书面监督纠正减刑、假释、暂予监外执行不当
                newsecondmap = getNewData(dwbm,fdwbm,secondmap,"S00236");
            }
            if("S00238".equals(str)){
                firstmap = (List<Map>) xszjallDataMap.get("S00238");//已纠正
                newfirstmap = getNewData(dwbm,fdwbm,firstmap,"S00238");
            }
        }
        for(Map map1:newfirstmap ){
            for(Map map2 : newsecondmap){
                if((map1.get("DWBM").toString()).equals(map2.get("DWBM").toString()) && (map1.get("FDWBM").toString()).equals(map2.get("FDWBM").toString())){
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

                    if(!"379200".equals(map1.get("DWBM").toString())) {
                        String dsbm = "";
                        if (!(dwbm.endsWith("00"))) {
                            dsbm = testDao.queryDwmc(map1.get("DWBM").toString(), fdwbm).get("DWMC").toString();
                        } else {
                            dsbm = testDao.queryDwmc(map1.get("DWBM").toString(), map1.get("FDWBM").toString()).get("DWMC").toString();
                        }
                        if("S00237".equals(map1.get("TJBM"))){
                            //String dsbm = DwmcUtil.queryDwmc(map1.get("DWBM").toString());
                            dslist.add(dsbm);
                            tblist.add(fztb);
                            pjllist.add(bqbbl);
                            resultMap.put("dsdata",dslist);//地市编码
                            resultMap.put("pjllist",pjllist);//各地市（逮捕，起诉）率
                            resultMap.put("tblist",tblist);//各地市同比
                        }
                        if("S00238".equals(map1.get("TJBM"))){
                            //String dsbm = DwmcUtil.queryDwmc(map1.get("DWBM").toString());
                            dslist.add(dsbm);
                            tblist.add(fztb);
                            pjllist.add(bqbbl);
                            resultMap.put("dsdata1",dslist);//地市编码
                            resultMap.put("pjllist1",pjllist);//各地市（逮捕，起诉）率
                            resultMap.put("tblist1",tblist);//各地市同比
                        }
                    }
                }
            }
        }
    return resultMap;
    }
    /**
     * 计算饼图 罪名  身份  客体
     *
     */
    public void jsZmBt(String dwbm,String fdwbm,String type,String lx,List<Map<String,Object>> ktfxList,String startDate,String endDate){
        //String startDate = DateUtil.getStartDate();
       // String endDate = DateUtil.getEndDate();
        Map<String, Object> zmfxMap = tyyhDao.querySqlBybm("05",dwbm,fdwbm,type, lx, startDate, endDate);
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
