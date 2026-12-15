package com.bmsoft.analysis.sdAnalysisserver.service.impl;

import com.bmsoft.analysis.sdAnalysisserver.mapper.TyyhDao;
import com.bmsoft.analysis.sdAnalysisserver.mapper.tsfxScdb194Dao;
import com.bmsoft.analysis.sdAnalysisserver.service.TsfxGyssService;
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
public class TsfxGyssServiceImpl implements TsfxGyssService {
    @Autowired
    private tsfxScdb194Dao testDao;

    @Autowired
    private TyyhDao tyyhDao;


    volatile Map<String,Object> gyssallDataMap = new HashMap<>();

    List<Map<String,Object>> allList = new ArrayList<>();
    @Override
    public Map<String, Object> xssl() {
        return null;
    }

    @Override
    public Map<String, Object> xsla() {
        return null;
    }

    @Override
    public Map<String, Object> bjbffycpss() {
        return null;
    }

    @Override
    public Map<String, Object> tqgyss() {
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
    public Map<String, Object> queryGyssAll(String bmId,String dwbm,String fdwbm,String type,String startDate,String endDate) {
        //查询配置表数据
        List<Map<String, Object>> pzList = tyyhDao.queryPzb(bmId,"09");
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
           gyssallDataMap.put(map.get("SQLPZBM").toString(),newlist);
        }


        Map<String,Object> resultMap = new HashMap<>();
        //公益诉讼线索受理
        List<String> list = new ArrayList<>();
        list.add("S00321");//线索受理数
        //公益诉讼线索受理（全省线索受理数）
        getQsData(bmId,dwbm,fdwbm,list,startDate,endDate,resultMap);
        //公益诉讼线索受理情况
        List<Map<String,Object>> resultList = new ArrayList<>();
        jsZmBt("08",dwbm,fdwbm,"S00321","04",resultList,startDate,endDate);
        resultMap.put("xsslqk",resultList);
        //公益诉讼线索受理（各地市线索受理数）
        getDsSzAndTb(bmId,dwbm,fdwbm,list,resultMap,startDate,endDate);

        //公益诉讼线索立案（立案数+立案数同比）
        List<String> list1 = new ArrayList<>();
        list1.add("S00324");//线索受理数
        getQsData(bmId,dwbm,fdwbm,list1,startDate,endDate,resultMap);
        //公益诉讼线索立案情况
        resultList = new ArrayList<>();
        jsZmBt("08",dwbm,fdwbm,"S00324","04",resultList,startDate,endDate);
        resultMap.put("xslaqk",resultList);
        //公益诉讼线索立案（各地市线索立案数）
        getDsSzAndTb(bmId,dwbm,fdwbm,list1,resultMap,startDate,endDate);

        //公益诉讼线索立案（占受案比）
        querySab(bmId,dwbm,fdwbm,resultMap,startDate,endDate);

        //诉前程序（诉前程序案件）
        List<String> list2= new ArrayList<>();
        list2.add("S00327");//诉前程序案件
        getQsData(bmId,dwbm,fdwbm,list2,startDate,endDate,resultMap);

        //公益诉讼诉前程序类型分析
        resultList = new ArrayList<>();
        jsZmBt("08",dwbm,fdwbm,"S00327","04",resultList,startDate,endDate);
        resultMap.put("sqcxlx",resultList);

        //诉前程序（规定时间整改到位+各地市整改到位率）_________待完善

        getDsSzAndTb(bmId,dwbm,fdwbm,list2,resultMap,startDate,endDate);

        //提起公益诉讼（件数+同比）
        List<String> list3= new ArrayList<>();
        list3.add("S00330");//提起公益诉讼
        getQsData(bmId,dwbm,fdwbm,list3,startDate,endDate,resultMap);
        //提起公益诉讼（占立案数）
        queryZlab(bmId,dwbm,fdwbm,resultMap,startDate,endDate);
        //提起公益诉讼案件情况
        resultList = new ArrayList<>();
        jsZmBt("08",dwbm,fdwbm,"S00336","04",resultList,startDate,endDate);
        resultMap.put("tqgyssaj",resultList);

        //提起公益诉讼涉案领域
        resultList = new ArrayList<>();
        jsZmBt("08",dwbm,fdwbm,"S00330","04",resultList,startDate,endDate);
        resultMap.put("tqgysssaly",resultList);

        resultMap.put("type",type);
        return resultMap;
    }

    /**
     * 计算饼图 罪名  身份  客体
     *
     */
    public void jsZmBt(String bmId,String dwbm,String fdwbm,String type,String lx,List<Map<String,Object>> ktfxList,String startDate,String endDate){
        //String startDate = DateUtil.getStartDate();
        // String endDate = DateUtil.getEndDate();
        Map<String, Object> zmfxMap = tyyhDao.querySqlBybm(bmId,dwbm,fdwbm,type, lx, startDate, endDate);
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
    /**
     * 根据类型来查询对应的受理数和决定数
     * @param list
     * @param
     * @return
     */
    private void getQsData(String bmId,String dwbm,String fdwbm,List<String> list,String startDate,String endDate,Map resultMap){
        if(!CollectionUtils.isEmpty(list)){
            for(String str : list){
                    /*Clob cajly =(Clob)map.get("SQL");
                    String sql= OracleUtil.oracleClob2Str(cajly);
                    List<Map> resultlist = tyyhDao.getTyyhList(sql);*/
                    List<Map> resultlist = (List<Map>)gyssallDataMap.get(str);
                    List<Map> resultlist1 = getNewData(dwbm,fdwbm,resultlist,str);
                    for(Map<String,Object> sqlMap :resultlist1){
                        if(dwbm.equals(fdwbm) || (!dwbm.endsWith("00"))){
                            if(dwbm.equals(sqlMap.get("FDWBM"))){
                                String bq = sqlMap.get("BQ").toString();
                                String tq = sqlMap.get("TQ").toString();
                                String tb = DwmcUtil.jstb(tq,bq);
                                if("S00321".equals(str)){
                                    resultMap.put("gyss_xssl_sls",bq);
                                    resultMap.put("gyss_xssl_slstb",tb);
                                }
                                if("S00324".equals(str)){
                                    resultMap.put("gyss_xsla_las",bq);
                                    resultMap.put("gyss_xsla_lastb",tb);
                                }
                                if("S00327".equals(str)){
                                    resultMap.put("gyss_sqcx_sqcxajs",bq);
                                    resultMap.put("gyss_sqcx_sqcxajstb",tb);
                                }
                                if("S00330".equals(str)){
                                    resultMap.put("gyss_tqgyss_tqgyss",bq);
                                    resultMap.put("gyss_tqgyss_tqgysstb",tb);
                                }
                            }
                        }else{
                            if(fdwbm.equals(sqlMap.get("FDWBM"))){
                                String bq = sqlMap.get("BQ").toString();
                                String tq = sqlMap.get("TQ").toString();
                                String tb = DwmcUtil.jstb(tq,bq);
                                if("S00321".equals(str)){
                                    resultMap.put("gyss_xssl_sls",bq);
                                    resultMap.put("gyss_xssl_slstb",tb);
                                }
                                if("S00324".equals(str)){
                                    resultMap.put("gyss_xsla_las",bq);
                                    resultMap.put("gyss_xsla_lastb",tb);
                                }
                                if("S00327".equals(str)){
                                    resultMap.put("gyss_sqcx_sqcxajs",bq);
                                    resultMap.put("gyss_sqcx_sqcxajstb",tb);
                                }
                                if("S00330".equals(str)){
                                    resultMap.put("gyss_tqgyss_tqgyss",bq);
                                    resultMap.put("gyss_tqgyss_tqgysstb",tb);
                                }
                            }
                        }
                    }
            }
        }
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
                Map<String,Object> map = tyyhDao.querySql("08",dwbm,fdwbm,str,startDate,endDate);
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
                    /*Clob cajly =(Clob)map.get("SQL");
                    String sql= OracleUtil.oracleClob2Str(cajly);
                    List<Map> resultlist = tyyhDao.getTyyhList(sql);*/
                    List<Map> resultlist = (List<Map>)gyssallDataMap.get(str);
                    List<Map> resultlist1 = getNewData(dwbm,fdwbm,resultlist,str);
                    for(Map<String,Object> sqlMap :resultlist1){
                        if(dwbm.equals(fdwbm) || (!dwbm.endsWith("00"))){
                            if(dwbm.equals(sqlMap.get("FDWBM"))){
                                String bq = sqlMap.get("BQ").toString();
                                String tq = sqlMap.get("TQ").toString();
                                String tb = DwmcUtil.jstb(tq,bq);
                                String dsbm = testDao.queryDwmc(sqlMap.get("DWBM").toString(),fdwbm).get("DWMC").toString();
                                dslist.add(dsbm);
                                tblist.add(tb);
                                ksslist.add(bq);
                            }
                        }else{
                            if(dwbm.equals(sqlMap.get("FDWBM"))|| dwbm.equals(sqlMap.get("DWBM"))){
                                if(!"379200".equals(sqlMap.get("DWBM"))){
                                    String bq = sqlMap.get("BQ").toString();
                                    String tq = sqlMap.get("TQ").toString();
                                    String tb = DwmcUtil.jstb(tq,bq);
                                    String dsbm = testDao.queryDwmc(sqlMap.get("DWBM").toString(),sqlMap.get("FDWBM").toString()).get("DWMC").toString();
                                    dslist.add(dsbm);
                                    tblist.add(tb);
                                    ksslist.add(bq);
                                }
                            }
                        }

                    }
                    //各地市（公益诉讼线索受理数）
                    if("S00321".equals(str)){
                        resultMap.put("gyss_xssl_slds",dslist);
                        resultMap.put("gyss_xssl_sltb",tblist);
                        resultMap.put("gyss_xssl_dssls",ksslist);
                    }
                    //各地市（公益诉讼线索立案数）
                    if("S00324".equals(str)){
                        resultMap.put("gyss_xsla_dslads",dslist);
                        resultMap.put("gyss_xsla_dslatb",tblist);
                        resultMap.put("gyss_xsla_dslas",ksslist);
                    }

                //各地市（公益诉讼诉前程序案件数）
                if("S00327".equals(str)){
                    resultMap.put("gyss_sqcx_dssqds",dslist);
                    resultMap.put("gyss_sqcx_dssqtb",tblist);
                    resultMap.put("gyss_sqcx_dssqs",ksslist);
                }
                }
            }
        }


    //公益诉讼线索立案：占受案比
    public void querySab(String bmId,String dwbm,String fdwbm,Map<String,Object> resultMap,String startDate,String endDate){
        Map qsdata = new HashMap();
        List<String> dslist = new ArrayList<>();//地市
        List<String> bqsllist = new ArrayList<>();//不起诉率
        List<String> bqstblist = new ArrayList<>();//不起诉同比

        /*List<String> list = new ArrayList<>();
        list.add("S00325");//民事案件
        list.add("S00326");//行政案件
        list.add("S00322");//民事线索
        list.add("S00323");//行政线索*/

        //Map map = getBqsData(bmId,dwbm,fdwbm,list,startDate,endDate);
        List<Map> fylist = new ArrayList<Map>();
        List<Map> fhlist = new ArrayList<Map>();
        List<Map> newfylist = new ArrayList<Map>();
        List<Map> newfhlist = new ArrayList<Map>();
        List<Map> gbfylist = new ArrayList<Map>();
        List<Map> gbfhlist = new ArrayList<Map>();
        List<Map> newgbfylist = new ArrayList<Map>();
        List<Map> newgbfhlist = new ArrayList<Map>();
        List<Map> fyfhlist = new ArrayList<Map>();
        List<Map> gbfyfhlist = new ArrayList<Map>();
       /* List<Map> newfyfhlist = new ArrayList<Map>();
        List<Map> newgbfyfhlist = new ArrayList<Map>();*/
       /* fylist = (List<Map>) gyssallDataMap.get("S00325");//民事案件
        fhlist = (List<Map>) gyssallDataMap.get("S00326");//行政案件
        gbfylist = (List<Map>) gyssallDataMap.get("S00322");//民事线索
        gbfhlist = (List<Map>) gyssallDataMap.get("S00323");//行政线索
        newfylist = getNewData(dwbm,fdwbm,fylist,"S00325");
        newfhlist = getNewData(dwbm,fdwbm,fhlist,"S00326");
        newgbfylist = getNewData(dwbm,fdwbm,gbfylist,"S00322");
        newgbfhlist = getNewData(dwbm,fdwbm,gbfhlist,"S00323");*/

        //fyfhlist = queryHb(newfylist,newfhlist);//民事案件+行政案件
        //gbfyfhlist = queryHb(newfylist,newfhlist);//民事线索+行政线索
        fylist = (List<Map>) gyssallDataMap.get("S00324");
        fhlist = (List<Map>) gyssallDataMap.get("S00321");
        fyfhlist = getNewData(dwbm,fdwbm,fylist,"S00324");
        gbfyfhlist = getNewData(dwbm,fdwbm,fhlist,"S00321");
        for(Map map1:fyfhlist ){
            for(Map map2 : gbfyfhlist){
                if((map1.get("DWBM").toString()).equals(map2.get("DWBM").toString()) && (map1.get("FDWBM").toString()).equals(map2.get("FDWBM").toString())){
                    String bjbq = map1.get("BQ").toString();//本期民事案件+行政案件
                    String bjtq = map1.get("TQ").toString();//同期民事案件+行政案件
                    String sljcbq = map2.get("BQ").toString();//本期民事线索+行政线索
                    String sljctq = map2.get("TQ").toString();//同期民事线索+行政线索
                    //String tb = DwmcUtil.jstb(bjtq,bjbq);//本期（民事案件+行政案件）同比
                    //String gbzb = DwmcUtil.jszb(sljctq,sljcbq);//本期（民事线索+行政线索）同比

                    //本期（占受案比率 = 本期民事案件+行政案件/本期民事线索+行政线索）
                    String bqbbl = DwmcUtil.jszb(sljcbq,bjbq);
                    //同期（复议复核率 = 本期改变原决定复核复议/本期复核复议数）
                    //String tqbbl = DwmcUtil.jszb(bjtq,sljctq);

                    //比去年同期高（低）的百分比数
                    /*double tqbbldb = DwmcUtil.jsbfd(bjbq,sljcbq);//同期复议复核率
                    double bqbbldb = DwmcUtil.jsbfd(bjtq,sljctq);//本期复议复核率
                    double result = bqbbldb- tqbbldb;
                    double result1 = (double)Math.round(tqbbldb*1000)/1000*100;
                    String endresult = String.valueOf((double)Math.round(result1*1000)/1000);*/
                    if(dwbm.endsWith("00")){
                        if(!(fdwbm.equals(dwbm))){
                            if(fdwbm.equals(map1.get("FDWBM").toString()) ){
                                resultMap.put("gyss_xsla_zsab",bqbbl);//占受案比
                            }
                        }else{
                            if(dwbm.equals(map1.get("FDWBM").toString()) ){
                                resultMap.put("gyss_xsla_zsab",bqbbl);//占受案比
                            }
                        }
                    }else{
                        resultMap.put("gyss_xsla_zsab",bqbbl);//占受案比
                    }

                    /*if((map1.get("FDWBM").toString().equals(map2.get("FDWBM").toString())) && "100000".equals(map1.get("FDWBM").toString()) ){
                        resultMap.put("gyss_xsla_zsab",bqbbl);//占受案比
                        //qsdata.put("S00110008",bjbq);
                        //qsdata.put("S001100081",tb);
                        //qsdata.put("S00100013",sljcbq);
                       // qsdata.put("S001000131",gbzb)                                   ;
                    }*/
                }
            }
        }
    };
    //提起公益诉讼:占立案数比
    public void queryZlab(String bmId,String dwbm,String fdwbm,Map<String,Object> resultMap,String startDate,String endDate){
        Map qsdata = new HashMap();
        List<String> dslist = new ArrayList<>();//地市
        List<String> bqsllist = new ArrayList<>();//不起诉率
        List<String> bqstblist = new ArrayList<>();//不起诉同比

       /* List<String> list = new ArrayList<>();
        list.add("S00331");//民事案件
        list.add("S00332");//行政案件
        list.add("S00330");//公益诉讼案件
        Map map = getBqsData(bmId,dwbm,fdwbm,list,startDate,endDate);*/
       List<Map> mslist = new ArrayList<Map>();
        List<Map> xzlist = new ArrayList<Map>();
        List<Map> newmslist = new ArrayList<Map>();
        List<Map> newxzlist = new ArrayList<Map>();
        List<Map> msxzlist = new ArrayList<Map>();
        List<Map> gysslist = new ArrayList<Map>();
        List<Map> newgysslist = new ArrayList<Map>();
         /*mslist = (List<Map>) gyssallDataMap.get("S00331");//民事案件
        xzlist = (List<Map>) gyssallDataMap.get("S00332");//行政案件
        gysslist = (List<Map>) gyssallDataMap.get("S00330");//公益诉讼
        newmslist = getNewData(dwbm,fdwbm,mslist,"S00331");
        newxzlist = getNewData(dwbm,fdwbm,xzlist,"S00332");
        msxzlist = queryHb(newmslist,newxzlist);//民事案件+行政案件
       // gbfyfhlist = queryHb(fylist,fhlist);//民事线索+行政线索
        newgysslist = getNewData(dwbm,fdwbm,gysslist,"S00330");*/
        gysslist = (List<Map>) gyssallDataMap.get("S00330");
        xzlist = (List<Map>) gyssallDataMap.get("S00324");
        newgysslist = getNewData(dwbm,fdwbm,gysslist,"S00330");
        msxzlist = getNewData(dwbm,fdwbm,xzlist,"S00324");
        for(Map map1:newgysslist ){
            for(Map map2 : msxzlist){
                if((map1.get("DWBM").toString()).equals(map2.get("DWBM").toString()) && (map1.get("FDWBM").toString()).equals(map2.get("FDWBM").toString())){
                    String bjbq = map1.get("BQ").toString();//本期民事案件+行政案件
                    String bjtq = map1.get("TQ").toString();//同期民事案件+行政案件
                    String sljcbq = map2.get("BQ").toString();//本期民事线索+行政线索
                    String sljctq = map2.get("TQ").toString();//同期民事线索+行政线索
                    //String tb = DwmcUtil.jstb(bjtq,bjbq);//本期（民事案件+行政案件）同比
                    //String gbzb = DwmcUtil.jszb(sljctq,sljcbq);//本期（民事线索+行政线索）同比

                    //本期（占受案比率 = 本期民事案件+行政案件/本期民事线索+行政线索）
                    String bqbbl = DwmcUtil.jszb(sljcbq,bjbq);
                    //同期（复议复核率 = 本期改变原决定复核复议/本期复核复议数）
                    //String tqbbl = DwmcUtil.jszb(bjtq,sljctq);

                    //比去年同期高（低）的百分比数
                    /*double tqbbldb = DwmcUtil.jsbfd(bjbq,sljcbq);//同期复议复核率
                    double bqbbldb = DwmcUtil.jsbfd(bjtq,sljctq);//本期复议复核率
                    double result = bqbbldb- tqbbldb;
                    double result1 = (double)Math.round(tqbbldb*1000)/1000*100;
                    String endresult = String.valueOf((double)Math.round(result1*1000)/1000);*/
                    if(dwbm.endsWith("00")){
                        if(!(fdwbm.equals(dwbm))){
                            if(fdwbm.equals(map1.get("FDWBM").toString()) ){
                                resultMap.put("gyss_tqgyss_zlab",bqbbl);//占立案比
                            }
                        }else{
                            if(dwbm.equals(map1.get("FDWBM").toString()) ){
                                resultMap.put("gyss_tqgyss_zlab",bqbbl);//占立案比
                            }
                        }
                    }else{
                             resultMap.put("gyss_tqgyss_zlab",bqbbl);//占立案比
                    }

                    /*if((map1.get("FDWBM").toString().equals(map2.get("FDWBM").toString())) && "100000".equals(map1.get("FDWBM").toString()) ){
                        resultMap.put("gyss_tqgyss_zlab",bqbbl);//占立案比
                        //qsdata.put("S00110008",bjbq);
                        //qsdata.put("S001100081",tb);
                        //qsdata.put("S00100013",sljcbq);
                        // qsdata.put("S001000131",gbzb);
                    }*/

                }

            }
        }

    };
    /**
     * 数据的合并，求一些利率
     */
    public List<Map> queryHb(List<Map> slmap ,List<Map> jcmap){
        List<Map> list = new ArrayList<>();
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
                    //同期（受理+积存）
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
}
