package com.bmsoft.analysis.sdAnalysisserver.service.impl;

import com.bmsoft.analysis.sdAnalysisserver.mapper.TyyhDao;
import com.bmsoft.analysis.sdAnalysisserver.mapper.tsfxScdb194Dao;
import com.bmsoft.analysis.sdAnalysisserver.service.TsfxXsssjdService;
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
public class TsfxXsssjdServiceImpl implements TsfxXsssjdService {

    @Autowired
    private tsfxScdb194Dao testDao;

    @Autowired
    private TyyhDao tyyhDao;


    volatile Map<String,Object> xsssallDataMap = new HashMap<>();

    List<Map<String,Object>> allList = new ArrayList<>();

    @Override
    public Map<String, Object> queryJdla(String bmId,String dwbm,String fdwbm,String type,String startDate,String endDate) {
        Map<String,Object> resultMap = new HashMap<>();
        //罪名分析饼图
        List<Map<String,Object>> resultList = new ArrayList<>();
        if("00".equals(bmId)){
            jsZmBt(bmId,dwbm,fdwbm,"S00112","01",resultList,startDate,endDate);
        }else{
            jsZmBt(bmId,dwbm,fdwbm,"S0034","01",resultList,startDate,endDate);
        }

        resultMap.put("zmfx",resultList);
        //案件来源饼图
        resultList = new ArrayList<>();
        if("00".equals(bmId)){
            jsZmBt(bmId,dwbm,fdwbm,"S00111","04",resultList,startDate,endDate);
        }else{
            jsZmBt(bmId,dwbm,fdwbm,"S0033","04",resultList,startDate,endDate);
        }

        resultMap.put("ajly",resultList);
        //全省展示数据
        List<String> list = new ArrayList<>();
        list.add("S00112");//受理监督公安机关立案件数
        list.add("S00111");//实际监督公安机关立案件数
        list.add("S00113");//监督公安机关立案判决生效人数
        Map map = getQsData(bmId,dwbm,fdwbm,list,startDate,endDate);//获取监督立案全省展示数据（人数《件数》，同比）
        resultMap.put("data",map);
        return resultMap;
    }
    //监督撤案
    @Override
    public Map<String, Object> queryJdca(String bmId,String dwbm,String fdwbm,String type,String startDate,String endDate) {
        Map<String,Object> resultMap = new HashMap<>();
        //全省展示数据
        List<String> list = new ArrayList<>();
        list.add("S00130");//受理撤案件数
        list.add("S00131");//审查后的撤案件数
        Map map = getQsData(bmId,dwbm,fdwbm,list,startDate,endDate);//获取监督撤案全省展示数据（人数《件数》，同比）
        resultMap.put("data",map);
        //罪名分析饼图
        List<Map<String,Object>> resultList = new ArrayList<>();
        if("00".equals(bmId)){
            jsZmBt(bmId,dwbm,fdwbm,"S00131","01",resultList,startDate,endDate);
        }else{
            jsZmBt(bmId,dwbm,fdwbm,"S0053","01",resultList,startDate,endDate);
        }

        resultMap.put("zmfx",resultList);
        //监督撤案案件来源分析
        resultList = new ArrayList<>();
        if("00".equals(bmId)){
            jsZmBt(bmId,dwbm,fdwbm,"S00130","04",resultList,startDate,endDate);
        }else{
            jsZmBt(bmId,dwbm,fdwbm,"S0052","04",resultList,startDate,endDate);
        }
        resultMap.put("ajly",resultList);
        return resultMap;
    }
     //监督立案判决情况
    @Override
    public Map<String, Object> queryJdlaPjqk(String bmId,String dwbm,String fdwbm,String type,String startDate,String endDate) {
        Map<String,Object> resultMap = new HashMap<>();
        //全省展示数据
        List<String> list = new ArrayList<>();
        list.add("S00144");//监督立案判处有期徒刑以上刑法人数
        list.add("S00131");//立案判处生效人数
        //将获取的监督撤案全省展示数据（人数《件数》，同比）放到返回的Map中
        queryAll(bmId,dwbm,fdwbm,list,resultMap,startDate,endDate);
        return resultMap;
    }
    //侦查监督工作;监督纠正侦查机关活动违法各地采纳率情况
    @Override
    public Map<String, Object> queryZcjd1(String bmId,String dwbm,String fdwbm,String type,String startDate,String endDate) {
        Map<String,Object> resultMap = new HashMap<>();
        //全省展示数据
        List<String> list = new ArrayList<>();
        list.add("S00114");//监督纠正公安机关侦查活动违法件数
        list.add("S00115");//已纠正公安机关侦查活动违法件数
        //将获取的纠正公安机关侦查活动违法全省展示数据（人数《件数》，同比）放到返回的Map中
        queryAll(bmId,dwbm,fdwbm,list,resultMap,startDate,endDate);
        return resultMap;
    }
    //侦查监督工作;纠正漏捕
    @Override
    public Map<String, Object> queryZcjd2(String bmId,String dwbm,String fdwbm,String type,String startDate,String endDate) {
        Map<String,Object> resultMap = new HashMap<>();
        //全省展示数据
        List<String> list = new ArrayList<>();
        list.add("S00145");//纠正漏捕人数
        list.add("S00147");//纠正漏捕后判处3年有期徒刑以上刑法人数
        //将获取的纠正漏捕情况全省展示数据（人数《件数》，同比）放到返回的Map中
        queryAll(bmId,dwbm,fdwbm,list,resultMap,startDate,endDate);
        List<Map<String,Object>> resultList = new ArrayList<>();
        //S00132 key值有问题，暂时注释
        if("00".equals(bmId)){
            jsZmBt(bmId,dwbm,fdwbm,"S00132","04",resultList,startDate,endDate);
        }else {
            jsZmBt(bmId,dwbm,fdwbm,"S0054","04",resultList,startDate,endDate);
        }
        resultMap.put("wfjd",resultList);
        return resultMap;
    }
    //侦查监督工作;纠正漏诉
    @Override
    public Map<String, Object> queryJzls(String bmId,String dwbm,String fdwbm,String type,String startDate,String endDate) {
        Map<String,Object> resultMap = new HashMap<>();
        //全省展示数据
        List<String> list = new ArrayList<>();
        list.add("S00148");//纠正漏诉人数
        list.add("S00149");//纠正漏诉做出生效判决人数
        //将获取的纠正漏诉情况全省展示数据（人数《件数》，同比）放到返回的Map中
        queryAll(bmId,dwbm,fdwbm,list,resultMap,startDate,endDate);
        return resultMap;
    }
    //侦查监督工作;刑事审判监督工作
    @Override
    public Map<String, Object> queryXssp(String bmId,String dwbm,String fdwbm,String type,String startDate,String endDate) {
        Map<String,Object> resultMap = new HashMap<>();
        //全省展示数据
        List<String> list = new ArrayList<>();
        list.add("S00150");//提起形势抗诉件数
        list.add("S00151");//法院采纳件数
        //将获取的刑事审判监督工作全省展示数据（人数《件数》，同比）放到返回的Map中
        queryAll(bmId,dwbm,fdwbm,list,resultMap,startDate,endDate);
        return resultMap;
    }

    @Override
    public Map<String, Object> queryKtfx(String type) {
        return null;
    }

    @Override
    public Map<String, Object> queryZmfx(String type) {
        return null;
    }

    @Override
    public Map<String, Object> queryBhbqs() {
        return null;
    }

    @Override
    public Map<String, Object> queryBhqpx() {
        return null;
    }


    /**
     * 计算饼图 罪名  身份  客体
     *
     */
    public void jsZmBt(String bmId,String dwbm,String fdwbm,String type,String lx,List<Map<String,Object>> ktfxList,String startDate,String endDate ){
        Map<String, Object> zmfxMap = tyyhDao.querySqlBybm(bmId,dwbm,fdwbm,type, lx, startDate, endDate);
        String zmfxSql = OracleUtil.oracleClob2Str((Clob)zmfxMap.get("SQL"));
        List<Map<String, Object>> zmfxData = tyyhDao.queryDituData(zmfxSql);
        //List<Map<String, Object>> zmfxData = (List<Map<String, Object>>)xsssallDataMap.get(type);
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
     * 计算饼图  各个指标饼图
     */
    public void jszbBt(String bmId,String dwbm,String fdwbm,String[] bmArr,List<Map<String,Object>> ktfxList){
        String startDate = DateUtil.getStartDate();
        String endDate = DateUtil.getEndDate();
        for(String bm : bmArr) {
            Map<String, Object> bhclMap = new HashMap<>();
            Map<String, Object> querySql = tyyhDao.querySql(bmId,dwbm,fdwbm,bm, startDate, endDate);
            String sql = OracleUtil.oracleClob2Str((Clob) querySql.get("SQL"));
            List<Map<String, Object>> DataList = tyyhDao.queryDituData(sql);
            String bq = "";
            String tjmc = "";
            String tq1 = "";
            String jstb = "";
            for (Map<String, Object> map : DataList) {
                if ("100000".equals(map.get("FDWBM"))) {
                    bq = map.get("BQ").toString();
                    tjmc = map.get("TJMC").toString();
                    tq1 = map.get("TQ").toString();
                    jstb = DwmcUtil.jstb(tq1, bq);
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
        Map<String, Object> map2 = tyyhDao.querySqlBybm(bmId,dwbm,fdwbm,type, lx,startDate,endDate);
        String tbSql = OracleUtil.oracleClob2Str((Clob)map2.get("SQL"));
        List<Map<String, Object>> xyrData = tyyhDao.queryDituData(tbSql);
        String bqPart ="";
        String tq = "";
        for(Map<String,Object> map : xyrData) {
            Map<String, Object> xyrMap = new HashMap<>();
            String mc = map.get("MC").toString();
            bqPart = map.get("BQ").toString();
            tq = map.get("TQ").toString();
            xyrMap.put("name", mc);
            xyrMap.put("value", bqPart);
            //  String jstb = jstb(tq, bqPart);
            // xyrMap.put("jstb",jstb);
            Map<String, Object> map3 = tyyhDao.querySql(bmId,dwbm,fdwbm,type, startDate, endDate);
            String sql = OracleUtil.oracleClob2Str((Clob) map3.get("SQL"));
            List<Map<String, Object>> Data = tyyhDao.queryDituData(sql);
            String bq = "";
            for (Map<String, Object> map1 : Data) {
                if ("100000".equals(map1.get("FDWBM"))) {
                    bq = map1.get("BQ").toString();
                }
            }
            String jszb = DwmcUtil.jszb(bq, bqPart);
            xyrMap.put("jszb", jszb);
            ktfxList.add(xyrMap);
        }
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
            List<Map> resultlist = (List<Map>)xsssallDataMap.get(str);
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
        List<String> pjllist = new ArrayList<>();//判处有期徒刑以上刑罚比率
        List<Map> firstmap =  new ArrayList<Map>();
        List<Map> newfirstmap =  new ArrayList<Map>();
        List<Map> secondmap =  new ArrayList<Map>();
        List<Map> newsecondmap =  new ArrayList<Map>();
       // Map map = getBqsData(bmId,dwbm,fdwbm,list,startDate,endDate);

        for(String str : list){
            if("S00144".equals(str)){
                firstmap = (List<Map>) xsssallDataMap.get("S00144");//监督立案判处有期徒刑以上刑法人数
                newfirstmap = getNewData(dwbm,fdwbm,firstmap,"S00144");

            }
            if("S00131".equals(str)){
                secondmap = (List<Map>) xsssallDataMap.get("S00131");//立案判处生效人数
                newsecondmap = getNewData(dwbm,fdwbm,secondmap,"S00131");
            }
            if("S00114".equals(str)){
                secondmap = (List<Map>) xsssallDataMap.get("S00114");//全省+各地市-共监督纠正公安机关侦查活动违法件数
                newsecondmap = getNewData(dwbm,fdwbm,secondmap,"S00114");
            }
            if("S00115".equals(str)){
                firstmap = (List<Map>) xsssallDataMap.get("S00115");//全省+各地市-已纠正公安机关侦查活动违法件数
                newfirstmap = getNewData(dwbm,fdwbm,firstmap,"S00115");
            }
            if("S00147".equals(str)){
                firstmap = (List<Map>) xsssallDataMap.get("S00147");//纠正漏捕判处3年有期徒刑以上刑法人数
                newfirstmap = getNewData(dwbm,fdwbm,firstmap,"S00147");
            }
            if("S00145".equals(str)){
                secondmap = (List<Map>) xsssallDataMap.get("S00145");//纠正漏捕总人数
                newsecondmap = getNewData(dwbm,fdwbm,secondmap,"S00145");
            }
            if("S00149".equals(str)){
                firstmap = (List<Map>) xsssallDataMap.get("S00149");//纠正漏诉判决生效人数
                newfirstmap = getNewData(dwbm,fdwbm,firstmap,"S00149");
            }
            if("S00148".equals(str)){
                secondmap = (List<Map>) xsssallDataMap.get("S00148");//纠正漏诉总人数
                newsecondmap = getNewData(dwbm,fdwbm,secondmap,"S00148");
            }
            if("S00151".equals(str)){
                firstmap = (List<Map>) xsssallDataMap.get("S00151");//共提起刑事抗诉件数
                newfirstmap = getNewData(dwbm,fdwbm,firstmap,"S00151");
            }
            if("S00150".equals(str)){
                secondmap = (List<Map>) xsssallDataMap.get("S00150");//法院采纳抗诉件数
                newsecondmap = getNewData(dwbm,fdwbm,secondmap,"S00150");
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
                                if("S00144".equals(map1.get("TJBM"))){
                                    qsdata.put(map1.get("TJBM"),bqsbq);
                                    qsdata.put(map1.get("TJBM")+"1",fztb);
                                    qsdata.put(map1.get("TJBM")+"11",bqbbl);
                                    qsdata.put(map1.get("TJBM")+"111",endresult);
                                }
                                if("S00115".equals(map1.get("TJBM"))){
                                    qsdata.put(map1.get("TJBM"),bqsbq);
                                    qsdata.put(map1.get("TJBM")+"1",fztb);
                                    qsdata.put("S00114",sjbq);
                                    qsdata.put("S001141",fmtb);
                                    // qsdata.put(map1.get("TJBM")+"1",fztb);
                                    qsdata.put(map1.get("TJBM")+"11",bqbbl);
                                    qsdata.put(map1.get("TJBM")+"111",endresult);
                                }
                                if("S00147".equals(map1.get("TJBM"))){
                                    qsdata.put(map1.get("TJBM"),bqsbq);
                                    qsdata.put(map1.get("TJBM")+"1",fztb);
                                    qsdata.put("S00145",sjbq);
                                    qsdata.put("S001451",fmtb);
                                    qsdata.put(map1.get("TJBM")+"1",fztb);
                                    qsdata.put(map1.get("TJBM")+"11",bqbbl);
                                    qsdata.put(map1.get("TJBM")+"111",endresult);
                                }
                                if("S00149".equals(map1.get("TJBM"))){
                                    qsdata.put(map1.get("TJBM"),bqsbq);
                                    qsdata.put(map1.get("TJBM")+"1",fztb);
                                    qsdata.put("S00148",sjbq);
                                    qsdata.put("S001481",fmtb);
                                    /*qsdata.put(map1.get("TJBM")+"1",fztb);
                                    qsdata.put(map1.get("TJBM")+"11",bqbbl);
                                    qsdata.put(map1.get("TJBM")+"111",endresult);*/
                                }
                                if("S00151".equals(map1.get("TJBM"))){
                                    qsdata.put(map1.get("TJBM"),bqsbq);
                                    qsdata.put(map1.get("TJBM")+"1",fztb);
                                    qsdata.put("S00150",sjbq);
                                    qsdata.put("S001501",fmtb);
                                    qsdata.put(map1.get("TJBM")+"1",fztb);
                                    qsdata.put(map1.get("TJBM")+"11",bqbbl);
                                    qsdata.put(map1.get("TJBM")+"111",endresult);
                                }
                            }
                        }else{
                            if(dwbm.equals(map1.get("FDWBM").toString()) ){
                                if("S00144".equals(map1.get("TJBM"))){
                                    qsdata.put(map1.get("TJBM"),bqsbq);
                                    qsdata.put(map1.get("TJBM")+"1",fztb);
                                    qsdata.put(map1.get("TJBM")+"11",bqbbl);
                                    qsdata.put(map1.get("TJBM")+"111",endresult);
                                }
                                if("S00115".equals(map1.get("TJBM"))){
                                    qsdata.put(map1.get("TJBM"),bqsbq);
                                    qsdata.put(map1.get("TJBM")+"1",fztb);
                                    qsdata.put("S00114",sjbq);
                                    qsdata.put("S001141",fmtb);
                                    // qsdata.put(map1.get("TJBM")+"1",fztb);
                                    qsdata.put(map1.get("TJBM")+"11",bqbbl);
                                    qsdata.put(map1.get("TJBM")+"111",endresult);
                                }
                                if("S00147".equals(map1.get("TJBM"))){
                                    qsdata.put(map1.get("TJBM"),bqsbq);
                                    qsdata.put(map1.get("TJBM")+"1",fztb);
                                    qsdata.put("S00145",sjbq);
                                    qsdata.put("S001451",fmtb);
                                    qsdata.put(map1.get("TJBM")+"1",fztb);
                                    qsdata.put(map1.get("TJBM")+"11",bqbbl);
                                    qsdata.put(map1.get("TJBM")+"111",endresult);
                                }
                                if("S00149".equals(map1.get("TJBM"))){
                                    qsdata.put(map1.get("TJBM"),bqsbq);
                                    qsdata.put(map1.get("TJBM")+"1",fztb);
                                    qsdata.put("S00148",sjbq);
                                    qsdata.put("S001481",fmtb);
                                    /*qsdata.put(map1.get("TJBM")+"1",fztb);
                                    qsdata.put(map1.get("TJBM")+"11",bqbbl);
                                    qsdata.put(map1.get("TJBM")+"111",endresult);*/
                                }
                                if("S00151".equals(map1.get("TJBM"))){
                                    qsdata.put(map1.get("TJBM"),bqsbq);
                                    qsdata.put(map1.get("TJBM")+"1",fztb);
                                    qsdata.put("S00150",sjbq);
                                    qsdata.put("S001501",fmtb);
                                    qsdata.put(map1.get("TJBM")+"1",fztb);
                                    qsdata.put(map1.get("TJBM")+"11",bqbbl);
                                    qsdata.put(map1.get("TJBM")+"111",endresult);
                                }
                            }
                        }
                    }else{
                        if("S00144".equals(map1.get("TJBM"))){
                            qsdata.put(map1.get("TJBM"),bqsbq);
                            qsdata.put(map1.get("TJBM")+"1",fztb);
                            qsdata.put(map1.get("TJBM")+"11",bqbbl);
                            qsdata.put(map1.get("TJBM")+"111",endresult);
                        }
                        if("S00115".equals(map1.get("TJBM"))){
                            qsdata.put(map1.get("TJBM"),bqsbq);
                            qsdata.put(map1.get("TJBM")+"1",fztb);
                            qsdata.put("S00114",sjbq);
                            qsdata.put("S001141",fmtb);
                            // qsdata.put(map1.get("TJBM")+"1",fztb);
                            qsdata.put(map1.get("TJBM")+"11",bqbbl);
                            qsdata.put(map1.get("TJBM")+"111",endresult);
                        }
                        if("S00147".equals(map1.get("TJBM"))){
                            qsdata.put(map1.get("TJBM"),bqsbq);
                            qsdata.put(map1.get("TJBM")+"1",fztb);
                            qsdata.put("S00145",sjbq);
                            qsdata.put("S001451",fmtb);
                            qsdata.put(map1.get("TJBM")+"1",fztb);
                            qsdata.put(map1.get("TJBM")+"11",bqbbl);
                            qsdata.put(map1.get("TJBM")+"111",endresult);
                        }
                        if("S00149".equals(map1.get("TJBM"))){
                            qsdata.put(map1.get("TJBM"),bqsbq);
                            qsdata.put(map1.get("TJBM")+"1",fztb);
                            qsdata.put("S00148",sjbq);
                            qsdata.put("S001481",fmtb);
                            /*qsdata.put(map1.get("TJBM")+"1",fztb);
                            qsdata.put(map1.get("TJBM")+"11",bqbbl);
                            qsdata.put(map1.get("TJBM")+"111",endresult);*/
                        }
                        if("S00151".equals(map1.get("TJBM"))){
                            qsdata.put(map1.get("TJBM"),bqsbq);
                            qsdata.put(map1.get("TJBM")+"1",fztb);
                            qsdata.put("S00150",sjbq);
                            qsdata.put("S001501",fmtb);
                            qsdata.put(map1.get("TJBM")+"1",fztb);
                            qsdata.put(map1.get("TJBM")+"11",bqbbl);
                            qsdata.put(map1.get("TJBM")+"111",endresult);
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
                        if("S00149".equals(map1.get("TJBM"))){
                            //String dsbm = DwmcUtil.queryDwmc(map1.get("DWBM").toString());
                            dslist.add(dsbm);
                            tblist.add(fztb);
                            pjllist.add(bqbbl);
                        }
                        if("S00151".equals(map1.get("TJBM"))){
                            //String dsbm = DwmcUtil.queryDwmc(map1.get("DWBM").toString());
                            dslist.add(dsbm);
                            tblist.add(fztb);
                            pjllist.add(bqbbl);
                        }
                        if("S00144".equals(map1.get("TJBM"))){
                            //String dsbm = DwmcUtil.queryDwmc(map1.get("DWBM").toString());
                            dslist.add(dsbm);
                            tblist.add(fztb);
                            pjllist.add(bqbbl);
                        }
                        if("S00115".equals(map1.get("TJBM"))){
                            //String dsbm = DwmcUtil.queryDwmc(map1.get("DWBM").toString());
                            dslist.add(dsbm);
                            tblist.add(fztb);
                            pjllist.add(bqbbl);
                        }
                        if("S00147".equals(map1.get("TJBM"))){
                            //String dsbm = DwmcUtil.queryDwmc(map1.get("DWBM").toString());
                            dslist.add(dsbm);
                            tblist.add(fztb);
                            pjllist.add(bqbbl);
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
        //String startDate = DateUtil.getStartDate();
        //String endDate = DateUtil.getEndDate();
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

    public Map<String, Object> queryXsssjdAll(String bmId,String dwbm,String fdwbm,String type,String startDate,String endDate) {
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
        List<Map<String, Object>> pzList = tyyhDao.queryPzb(newbmId,"03");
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
                xsssallDataMap.put(map.get("SQLPZBM").toString(),newlist);
            }else{
                List<Map<String, Object>> maps = tyyhDao.queryTjbmMapper();
                maps.forEach((x) ->{
                    String pretjbm = x.get("PRETJBM").toString();
                    if(map.get("SQLPZBM").toString().equals(pretjbm)){
                        xsssallDataMap.put(x.get("NOWTJBM").toString(),newlist);
                    }
                });
            }
        }


        Map resultMap = new HashMap();
       //监督立案
        Map<String, Object> jdlzMap = queryJdla(bmId,dwbm,fdwbm,type,startDate,endDate);
        resultMap.put("xsssjd_jdla",jdlzMap);
       //监督撤案
        Map<String, Object> jdcaMap =  queryJdca(bmId,dwbm,fdwbm,type,startDate,endDate);
        resultMap.put("xsssjd_jdca",jdcaMap);
       //监督立案判决情况
        Map<String, Object> jdlapjMap = queryJdlaPjqk(bmId,dwbm,fdwbm,type,startDate,endDate);
        resultMap.put("xsssjd_jdlapj",jdlapjMap);
        //侦查监督工作;监督纠正侦查机关活动违法各地采纳率情况
        Map<String, Object> wfjcjdMap = queryZcjd1(bmId,dwbm,fdwbm,type,startDate,endDate);
        resultMap.put("xsssjd_zcjdwf",wfjcjdMap);
        //侦查监督工作;纠正漏捕
        Map<String, Object> zcjdjzlbMap = queryZcjd2(bmId,dwbm,fdwbm,type,startDate,endDate);
        resultMap.put("xsssjd_zcjdlb",zcjdjzlbMap);
          //纠正漏诉情况
        Map<String, Object> jzlsMap =  queryJzls(bmId,dwbm,fdwbm,type,startDate,endDate);
        resultMap.put("xsssjd_jzls",jzlsMap);
        //刑事审判监督工作
        Map<String, Object> xsspMap = queryXssp(bmId,dwbm,fdwbm,type,startDate,endDate);
        resultMap.put("xsssjd_xssp",xsspMap);
        resultMap.put("type",type);
        return  resultMap;
    }
}
