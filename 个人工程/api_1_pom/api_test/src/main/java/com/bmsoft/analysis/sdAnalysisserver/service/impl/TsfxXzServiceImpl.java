package com.bmsoft.analysis.sdAnalysisserver.service.impl;

import com.bmsoft.analysis.sdAnalysisserver.mapper.TyyhDao;
import com.bmsoft.analysis.sdAnalysisserver.mapper.tsfxScdb194Dao;
import com.bmsoft.analysis.sdAnalysisserver.service.TsfxXzService;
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
public class TsfxXzServiceImpl implements TsfxXzService {
    @Autowired
    private tsfxScdb194Dao testDao;

    @Autowired
    private TyyhDao tyyhDao;

    volatile Map<String,Object> xzallDataMap = new HashMap<>();

    List<Map<String,Object>> allList = new ArrayList<>();
    @Override
    public Map<String, Object> xzsxcpjd() {
        return null;
    }

    @Override
    public Map<String, Object> xzsphdjd() {
        return null;
    }

    @Override
    public Map<String, Object> xzzxhdjd() {
        return null;
    }

    @Override
    public Map<String, Object> dcxzjglxzz() {
        return null;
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
    //定时将整个页面的数据从数据库中抽出放到Map中并返回
    public Map<String, Object> queryXzAll(String bmId,String dwbm,String fdwbm,String type,String startDate,String endDate) {

        //查询配置表数据
        List<Map<String, Object>> pzList = tyyhDao.queryPzb(bmId,"06");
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
            xzallDataMap.put(map.get("SQLPZBM").toString(),newlist);
        }

        Map<String,Object> resultMap = new HashMap<>();
         //行政生效裁判监督(受理数 +审查后提出抗诉+法院同期审结数+法院同期采纳数+提出再审检察建议+采纳数)
        List<String> list = new ArrayList<>();
        list.add("S00301");//受理数
        list.add("S00302");//审查后提出抗诉
        list.add("S00303");//法院同期审结数
        list.add("S00304");//法院同期采纳数
        list.add("S00305");//提出再审检察建议
        list.add("S00306");//采纳数
        getQsData(bmId,dwbm,fdwbm,list,startDate,endDate,resultMap);
       //行政生效裁判监督(采纳率=采纳/审结)
        List<String> cnlist = new ArrayList<>();
        cnlist.add("S00306");//采纳
        cnlist.add("S00307");//审结
        queryAll(bmId,dwbm,fdwbm,cnlist,resultMap,startDate,endDate);
        //行政生效裁判监督(各地市受理数+同比)
        List<String> dstblist = new ArrayList<>();
        dstblist.add("S00301");
        getDsSzAndTb(bmId,dwbm,fdwbm,dstblist,resultMap,startDate,endDate);
        //提受理案件涉案法律关系饼图
        List<Map<String,Object>> resultList = new ArrayList<>();
        jsZmBt("07",dwbm,fdwbm,"S00301","04",resultList,startDate,endDate);
        resultMap.put("tslajsaflgx",resultList);

         //行政审判活动监督(受理数)
        List<String> list1 = new ArrayList<>();
        list1.add("S00308");//行政审判活动监督：受理数
        getQsData(bmId,dwbm,fdwbm,list1,startDate,endDate,resultMap);
        //查行政审判活动监督(提出检察建议+法院采纳+采纳率)
        List<String> list2 = new ArrayList<>();
        list2.add("S00309");//提出检察建议
        list2.add("S00310");//法院采纳
        queryAll(bmId,dwbm,fdwbm,list2,resultMap,startDate,endDate);

        //行政执行活动监督(受理数)
        List<String> list3 = new ArrayList<>();
        list3.add("S00311");//行政审判活动监督：受理数
        getQsData(bmId,dwbm,fdwbm,list3,startDate,endDate,resultMap);
        //行政执行活动监督(提出检察建议+法院采纳+采纳率)
        List<String> list4 = new ArrayList<>();
        list4.add("S00312");//提出检察建议
        list4.add("S00313");//法院采纳
        queryAll(bmId,dwbm,fdwbm,list4,resultMap,startDate,endDate);
        //行政执行活动监督提出检察建议情况
        resultList = new ArrayList<>();
        jsZmBt("07",dwbm,fdwbm,"S00319","04",resultList,startDate,endDate);
        resultMap.put("xzzxhdjdtcjcjy",resultList);

        //督促行政机关履行职责(受理数)
        List<String> list5 = new ArrayList<>();
        list5.add("S00314");//督促行政机关履行职责：受理数
        getQsData(bmId,dwbm,fdwbm,list5,startDate,endDate,resultMap);
        //督促行政机关履行职责(提出检察建议+同期采纳检察建议+采纳率)
        List<String> list6 = new ArrayList<>();
        list6.add("S00315");//督促行政机关履行职责:提出检察建议
        list6.add("S00316");//督促行政机关履行职责:同期采纳检察建议
        queryAll(bmId,dwbm,fdwbm,list6,resultMap,startDate,endDate);
        //督促行政机关履行职责受理情况
        resultList = new ArrayList<>();
        jsZmBt("07",dwbm,fdwbm,"S00317","04",resultList,startDate,endDate);
        resultMap.put("dcxzjg",resultList);

        resultMap.put("type",type);
        return resultMap;
    }
    /**
     * 根据类型来查询对应的受理数和决定数
     * @param list
     * @param
     * @return
     */
    private void getQsData(String bmId,String dwbm,String fdwbm,List<String> list,String startDate,String endDate,Map resultMap){
        //HashMap<String, Object> resultMap = new HashMap<>();
        if(!CollectionUtils.isEmpty(list)){
            for(String str : list){
                   /* Clob cajly =(Clob)map.get("SQL");
                    String sql= OracleUtil.oracleClob2Str(cajly);
                    List<Map> resultlist = tyyhDao.getTyyhList(sql);*/
                    List<Map> resultlist = (List<Map>)xzallDataMap.get(str);
                   List<Map> resultlist1 = getNewData(dwbm,fdwbm,resultlist,str);
                    for(Map<String,Object> sqlMap :resultlist1){

                        if(dwbm.equals(fdwbm) || (!dwbm.endsWith("00"))){
                            if(dwbm.equals(sqlMap.get("FDWBM"))){
                                String bq = sqlMap.get("BQ").toString();
                                String tq = sqlMap.get("TQ").toString();
                                String tb = DwmcUtil.jstb(tq,bq);
                                if("S00308".equals(str)){
                                    resultMap.put("xz_xzsp_sls",bq);
                                    resultMap.put("xz_xzsp_sltb",tb);
                                }
                                if("S00311".equals(str)){
                                    resultMap.put("xz_xzzx_sls",bq);
                                    resultMap.put("xz_xzzx_sltb",tb);
                                }
                                if("S00314".equals(str)){
                                    resultMap.put("xz_xzjgzz_sls",bq);
                                    resultMap.put("xz_xzjgzz_sltb",tb);
                                }
                                if("S00301".equals(str)){
                                    resultMap.put("xz_xzsx_sls",bq);
                                    resultMap.put("xz_xzsx_sltb",tb);
                                }
                                if("S00302".equals(str)){
                                    resultMap.put("xz_xzsx_tckss",bq);
                                    resultMap.put("xz_xzsx_tcksstb",tb);
                                }
                                if("S00303".equals(str)){
                                    resultMap.put("xz_xzsx_tqsjs",bq);
                                    resultMap.put("xz_xzsx_tqsjstb",tb);
                                }
                                if("S00304".equals(str)){
                                    resultMap.put("xz_xzsx_tqcns",bq);
                                    resultMap.put("xz_xzsx_tqcnstb",tb);
                                }
                                if("S00305".equals(str)){
                                    resultMap.put("xz_xzsx_tcjcjys",bq);
                                    resultMap.put("xz_xzsx_tcjcjystb",tb);
                                }
                                if("S00306".equals(str)){
                                    resultMap.put("xz_xzsx_tcjcjycns",bq);
                                    resultMap.put("xz_xzsx_tcjcjycnstb",tb);
                                }
                            }
                        }else{
                            if(fdwbm.equals(sqlMap.get("FDWBM"))){
                                String bq = sqlMap.get("BQ").toString();
                                String tq = sqlMap.get("TQ").toString();
                                String tb = DwmcUtil.jstb(tq,bq);
                                if("S00308".equals(str)){
                                    resultMap.put("xz_xzsp_sls",bq);
                                    resultMap.put("xz_xzsp_sltb",tb);
                                }
                                if("S00311".equals(str)){
                                    resultMap.put("xz_xzzx_sls",bq);
                                    resultMap.put("xz_xzzx_sltb",tb);
                                }
                                if("S00314".equals(str)){
                                    resultMap.put("xz_xzjgzz_sls",bq);
                                    resultMap.put("xz_xzjgzz_sltb",tb);
                                }
                                if("S00301".equals(str)){
                                    resultMap.put("xz_xzsx_sls",bq);
                                    resultMap.put("xz_xzsx_sltb",tb);
                                }
                                if("S00302".equals(str)){
                                    resultMap.put("xz_xzsx_tckss",bq);
                                    resultMap.put("xz_xzsx_tcksstb",tb);
                                }
                                if("S00303".equals(str)){
                                    resultMap.put("xz_xzsx_tqsjs",bq);
                                    resultMap.put("xz_xzsx_tqsjstb",tb);
                                }
                                if("S00304".equals(str)){
                                    resultMap.put("xz_xzsx_tqcns",bq);
                                    resultMap.put("xz_xzsx_tqcnstb",tb);
                                }
                                if("S00305".equals(str)){
                                    resultMap.put("xz_xzsx_tcjcjys",bq);
                                    resultMap.put("xz_xzsx_tcjcjystb",tb);
                                }
                                if("S00306".equals(str)){
                                    resultMap.put("xz_xzsx_tcjcjycns",bq);
                                    resultMap.put("xz_xzsx_tcjcjycnstb",tb);
                                }
                            }
                        }
                    }

            }
        }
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
        List<String> pjllist = new ArrayList<>();//判处有期徒刑以上刑罚比率
        List<String> cns = new ArrayList<>();//民事生效裁判、调解书监督各地市采纳数
        List<Map> firstmap =  new ArrayList<Map>();
        List<Map> newfirstmap =  new ArrayList<Map>();
        List<Map> secondmap = new ArrayList<Map>();
        List<Map> newsecondmap = new ArrayList<Map>();

       // Map map = getBqsData(bmId,dwbm,fdwbm,list,startDate,endDate);
        String firstStr  ="";
        for(String str : list){
            if("S00306".equals(str)){
                firstmap = (List<Map>) xzallDataMap.get("S00306");//行政生效：法院采纳数
                newfirstmap = getNewData(dwbm,fdwbm,firstmap,"S00306");
                firstStr = str;
            }
            if("S00307".equals(str)){
                secondmap = (List<Map>) xzallDataMap.get("S00307");//行政生效：审结
                newsecondmap = getNewData(dwbm,fdwbm,secondmap,"S00307");
            }
            if("S00310".equals(str)){
                firstmap = (List<Map>) xzallDataMap.get("S00310");//行政审判活动监督：法院采纳数
                newfirstmap = getNewData(dwbm,fdwbm,firstmap,"S00310");
                firstStr = str;
            }
            if("S00309".equals(str)){
                secondmap = (List<Map>) xzallDataMap.get("S00309");//行政审判活动监督：提出检察建议
                newsecondmap = getNewData(dwbm,fdwbm,secondmap,"S00309");
            }
            if("S00313".equals(str)){
                firstmap = (List<Map>) xzallDataMap.get("S00313");//行政执行活动监督：法院采纳数
                newfirstmap = getNewData(dwbm,fdwbm,firstmap,"S00313");
                firstStr = str;
            }
            if("S00312".equals(str)){
                secondmap = (List<Map>) xzallDataMap.get("S00312");//行政执行活动监督：提出检察建议
                newsecondmap = getNewData(dwbm,fdwbm,secondmap,"S00312");
            }
            if("S00316".equals(str)){
                firstmap = (List<Map>) xzallDataMap.get("S00316");//督促行政机关履行职责：同期采纳检察建议
                newfirstmap = getNewData(dwbm,fdwbm,firstmap,"S00316");
                firstStr = str;
            }
            if("S00315".equals(str)){
                secondmap = (List<Map>) xzallDataMap.get("S00315");//督促行政机关履行职责：提出检察建议
                newsecondmap = getNewData(dwbm,fdwbm,secondmap,"S00315");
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
                                //行政审判活动监督(提出检察建议+法院采纳+采纳率)
                                if("S00310".equals(map1.get("TJBM"))){
                                    resultMap.put("xz_xzsp_cns",bqsbq);
                                    resultMap.put("xz_xzsp_cnstb",fztb);
                                    resultMap.put("xz_xzsp_tcs",sjbq);
                                    resultMap.put("xz_xzsp_tcstb",fmtb);
                                    resultMap.put("xz_xzsp_cnl",bqbbl);
                                    resultMap.put("xz_xzsp_cnltb",endresult);
                                }
                                //行政执行活动监督(提出检察建议+法院采纳+采纳率)
                                if("S00313".equals(map1.get("TJBM"))){
                                    resultMap.put("xz_xzzx_cns",bqsbq);
                                    resultMap.put("xz_xzzx_cnstb",fztb);
                                    resultMap.put("xz_xzzx_tcs",sjbq);
                                    resultMap.put("xz_xzzx_tcstb",fmtb);
                                    resultMap.put("xz_xzzx_cnl",bqbbl);
                                    resultMap.put("xz_xzzx_cnltb",endresult);
                                }
                                //督促行政机关履行职责(提出检察建议+同期采纳检察建议+采纳率)
                                if("S00316".equals(map1.get("TJBM"))){
                                    resultMap.put("xz_xzjgzz_cns",bqsbq);
                                    resultMap.put("xz_xzjgzz_cnstb",fztb);
                                    resultMap.put("xz_xzjgzz_tcs",sjbq);
                                    resultMap.put("xz_xzjgzz_tcstb",fmtb);
                                    resultMap.put("xz_xzjgzz_cnl",bqbbl);
                                    resultMap.put("xz_xzjgzz_cnltb",endresult);
                                }
                                //行政审判活动监督(提出检察建议+法院采纳+采纳率)
                                if("S00306".equals(map1.get("TJBM"))){
                                    resultMap.put("xz_xzsx_cnl",bqbbl);
                                    resultMap.put("xz_xzsx_cnltb",endresult);
                                }
                            }
                        }else{
                            if(dwbm.equals(map1.get("FDWBM").toString()) ){
                                //行政审判活动监督(提出检察建议+法院采纳+采纳率)
                                if("S00310".equals(map1.get("TJBM"))){
                                    resultMap.put("xz_xzsp_cns",bqsbq);
                                    resultMap.put("xz_xzsp_cnstb",fztb);
                                    resultMap.put("xz_xzsp_tcs",sjbq);
                                    resultMap.put("xz_xzsp_tcstb",fmtb);
                                    resultMap.put("xz_xzsp_cnl",bqbbl);
                                    resultMap.put("xz_xzsp_cnltb",endresult);
                                }
                                //行政执行活动监督(提出检察建议+法院采纳+采纳率)
                                if("S00313".equals(map1.get("TJBM"))){
                                    resultMap.put("xz_xzzx_cns",bqsbq);
                                    resultMap.put("xz_xzzx_cnstb",fztb);
                                    resultMap.put("xz_xzzx_tcs",sjbq);
                                    resultMap.put("xz_xzzx_tcstb",fmtb);
                                    resultMap.put("xz_xzzx_cnl",bqbbl);
                                    resultMap.put("xz_xzzx_cnltb",endresult);
                                }
                                //督促行政机关履行职责(提出检察建议+同期采纳检察建议+采纳率)
                                if("S00316".equals(map1.get("TJBM"))){
                                    resultMap.put("xz_xzjgzz_cns",bqsbq);
                                    resultMap.put("xz_xzjgzz_cnstb",fztb);
                                    resultMap.put("xz_xzjgzz_tcs",sjbq);
                                    resultMap.put("xz_xzjgzz_tcstb",fmtb);
                                    resultMap.put("xz_xzjgzz_cnl",bqbbl);
                                    resultMap.put("xz_xzjgzz_cnltb",endresult);
                                }
                                //行政审判活动监督(提出检察建议+法院采纳+采纳率)
                                if("S00306".equals(map1.get("TJBM"))){
                                    resultMap.put("xz_xzsx_cnl",bqbbl);
                                    resultMap.put("xz_xzsx_cnltb",endresult);
                                }
                            }
                        }
                    }else{
                        //行政审判活动监督(提出检察建议+法院采纳+采纳率)
                        if("S00310".equals(map1.get("TJBM"))){
                            resultMap.put("xz_xzsp_cns",bqsbq);
                            resultMap.put("xz_xzsp_cnstb",fztb);
                            resultMap.put("xz_xzsp_tcs",sjbq);
                            resultMap.put("xz_xzsp_tcstb",fmtb);
                            resultMap.put("xz_xzsp_cnl",bqbbl);
                            resultMap.put("xz_xzsp_cnltb",endresult);
                        }
                        //行政执行活动监督(提出检察建议+法院采纳+采纳率)
                        if("S00313".equals(map1.get("TJBM"))){
                            resultMap.put("xz_xzzx_cns",bqsbq);
                            resultMap.put("xz_xzzx_cnstb",fztb);
                            resultMap.put("xz_xzzx_tcs",sjbq);
                            resultMap.put("xz_xzzx_tcstb",fmtb);
                            resultMap.put("xz_xzzx_cnl",bqbbl);
                            resultMap.put("xz_xzzx_cnltb",endresult);
                        }
                        //督促行政机关履行职责(提出检察建议+同期采纳检察建议+采纳率)
                        if("S00316".equals(map1.get("TJBM"))){
                            resultMap.put("xz_xzjgzz_cns",bqsbq);
                            resultMap.put("xz_xzjgzz_cnstb",fztb);
                            resultMap.put("xz_xzjgzz_tcs",sjbq);
                            resultMap.put("xz_xzjgzz_tcstb",fmtb);
                            resultMap.put("xz_xzjgzz_cnl",bqbbl);
                            resultMap.put("xz_xzjgzz_cnltb",endresult);
                        }
                        //行政审判活动监督(提出检察建议+法院采纳+采纳率)
                        if("S00306".equals(map1.get("TJBM"))){
                            resultMap.put("xz_xzsx_cnl",bqbbl);
                            resultMap.put("xz_xzsx_cnltb",endresult);
                        }
                    }

                    //各地市数据：
                    if(!"379200".equals(map1.get("DWBM").toString())){
                        String dsbm="";
                        if(!(dwbm.endsWith("00"))){
                            dsbm = testDao.queryDwmc(map1.get("DWBM").toString(),fdwbm).get("DWMC").toString();
                        }else{
                            dsbm = testDao.queryDwmc(map1.get("DWBM").toString(),map1.get("FDWBM").toString()).get("DWMC").toString();
                        }
                        //行政执行活动监督各地市(采纳率)
                        if("S00313".equals(map1.get("TJBM"))){
                            //String dsbm = DwmcUtil.queryDwmc(map1.get("DWBM").toString());
                            dslist.add(dsbm);//地市i编码
                            //cns.add(bqsbq);//采纳数
                            pjllist.add(bqbbl);//采纳率
                        }
                    }
                }
            }
        }
        if("S00313".equals(firstStr)){
            resultMap.put("xz_xzzx_dsbm",dslist);//地市编码
            resultMap.put("xz_xzzx_dscnl",pjllist);//各地市（逮捕，起诉）率
            //resultMap.put("xz_xzzx_cns",cns);//各地市采纳数集合
        }

       /* resultMap.put("data",qsdata);//全省数据
        resultMap.put("dsdata",dslist);//地市编码
        resultMap.put("pjllist",pjllist);//各地市（逮捕，起诉）率
        resultMap.put("tblist",tblist);//各地市同比*/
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
                Map<String,Object> map = tyyhDao.querySql("07",dwbm,fdwbm,str,startDate,endDate);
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
     * 获取各地市某一确定的编码的数值以及同比
     * @param list
     * @param
     * @return
     */
    private void getDsSzAndTb(String bmId,String dwbm,String fdwbm,List<String> list,Map resultMap,String startDate,String endDate){
        List<String> dslist = new ArrayList<>();//地市
        List<String> tblist = new ArrayList<>();//同比
        List<String> ksslist = new ArrayList<>();
        if(!CollectionUtils.isEmpty(list)){
            for(String str : list){
                   /* Clob cajly =(Clob)map.get("SQL");
                    String sql= OracleUtil.oracleClob2Str(cajly);
                    List<Map> resultlist = tyyhDao.getTyyhList(sql);*/
                    List<Map> resultlist = (List<Map>)xzallDataMap.get(str);
                    List<Map> resultlist1 = getNewData(dwbm,fdwbm,resultlist,str);
                    for(Map<String,Object> sqlMap :resultlist1) {
                        if(dwbm.equals(fdwbm) || (!dwbm.endsWith("00"))){
                            if(dwbm.equals(sqlMap.get("FDWBM"))){
                                String bq = sqlMap.get("BQ").toString();
                                String tq = sqlMap.get("TQ").toString();
                                String tb = DwmcUtil.jstb(tq, bq);
                                String dsbm = testDao.queryDwmc(sqlMap.get("DWBM").toString(),fdwbm).get("DWMC").toString();
                                dslist.add(dsbm);
                                tblist.add(tb);
                                ksslist.add(bq);
                            }
                        }else{
                            if(dwbm.equals(sqlMap.get("FDWBM")) &&  !"379200".equals(sqlMap.get("DWBM"))){
                                String bq = sqlMap.get("BQ").toString();
                                String tq = sqlMap.get("TQ").toString();
                                String tb = DwmcUtil.jstb(tq, bq);
                                String dsbm = testDao.queryDwmc(sqlMap.get("DWBM").toString(),sqlMap.get("FDWBM").toString()).get("DWMC").toString();
                                dslist.add(dsbm);
                                tblist.add(tb);
                                ksslist.add(bq);
                            }
                        }
                    }
                    //行政生效各地市受理数以及同比
                    if("S00301".equals(str)){
                        resultMap.put("xz_xzsx_dsbm",dslist);
                        resultMap.put("xz_xzsx_dssltb",tblist);
                        resultMap.put("xz_xzsx_dssl",ksslist);
                    }
                }

            }
        }
    /**
     * 计算饼图 罪名  身份  客体
     *
     */
    public void jsZmBt(String bm,String dwbm,String fdwbm,String type,String lx,List<Map<String,Object>> ktfxList,String startDate,String endDate ){
        Map<String, Object> zmfxMap = tyyhDao.querySqlBybm(bm,dwbm,fdwbm,type, lx, startDate, endDate);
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
            String mc = (String) map.get("MC");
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
