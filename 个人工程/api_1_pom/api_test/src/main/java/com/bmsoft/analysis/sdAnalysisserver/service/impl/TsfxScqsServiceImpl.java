package com.bmsoft.analysis.sdAnalysisserver.service.impl;


import com.bmsoft.analysis.sdAnalysisserver.mapper.tsfxScdb194Dao;
import com.bmsoft.analysis.sdAnalysisserver.service.TsfxScdbService;
import com.bmsoft.analysis.sdAnalysisserver.service.TsfxScqsService;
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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.stream.Collectors;

@Service
public class TsfxScqsServiceImpl implements TsfxScqsService {
    @Autowired
    private tsfxScdb194Dao testdao;
    @Autowired
    private com.bmsoft.analysis.sdAnalysisserver.mapper.TyyhDao TyyhDao;
    @Autowired
    private TsfxScdbService tsfxscdbservice;

    volatile Map<String,Object> qsallDataMap = new HashMap<>();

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
        List<Map<String, Object>> pzList = TyyhDao.queryPzb(newbmId,"02");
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

        // 审查逮捕地图，编码为S0058 pb，审查起诉地图，编码为S0060 qs
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
      if("00".equals(bmId)){
          if("pb".equals(dituType)){
              dituType = "S00136";
          }else if("qs".equals(dituType)){
              dituType = "S00138";
          }
      }else{
          if("pb".equals(dituType)){
              dituType = "S0058";
          }else if("qs".equals(dituType)){
              dituType = "S0060";
          }
      }
        if ("370000".equals(dwbm)){
            fdwbm = "100000";
        }else if (dwbm.endsWith("00")&&dwbm.equals(fdwbm)){
            fdwbm = "370000";
        }
        Map<String,Object> sqlMap = TyyhDao.querySql(bmId,dwbm,fdwbm,dituType,startDate,endDate);
        String sql = oracleClob2Str((Clob)sqlMap.get("SQL"));
        List<Map<String, Object>> dituDataList =TyyhDao.queryDituData(sql);
        List<Map<String, Object>> resultList = new ArrayList<>();
        List<Map> newDituData = getNewDituData(dwbm, fdwbm, dituDataList, dituType);
        for (Map<String,Object> map : newDituData){
            Map<String,Object> resultMap = new HashMap<>();
            Map<String, Object> dwmcMap = new HashMap<>();
            if (map.get("DWBM").equals(map.get("FDWBM"))){
                List<Map<String, Object>> dwmcList = testdao.queryDwbm(map.get("DWBM").toString(), map.get("FDWBM").toString());
                dwmcMap = dwmcList.get(0);
            } else {

                dwmcMap = testdao.queryDwmc(map.get("DWBM").toString(), map.get("FDWBM").toString());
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
                        List<Map<String, Object>> maps = TyyhDao.queryTjbmMapper();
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
                qsallDataMap.put(map.get("SQLPZBM").toString(),newlist);
            }else{
                List<Map<String, Object>> maps = TyyhDao.queryTjbmMapper();
                maps.forEach((x) ->{
                    String pretjbm = x.get("PRETJBM").toString();
                    if(map.get("SQLPZBM").toString().equals(pretjbm)){
                        qsallDataMap.put(x.get("NOWTJBM").toString(),newlist);
                    }
                });
            }
        }
        return resultList;
    }


    @Override
    public Map getqsajdata(String bmId,String dwbm,String fdwbm,String type,String startDate,String endDate) {
        HashMap<String, Object> resultMap = new HashMap<>();
        HashMap<String, Object> endmap = new HashMap();
        List<String> list = new ArrayList<>();
        Map map1 = new HashMap();
        if("qs".equals(type)){
            if("00".equals(bmId)){
                list.add("S00138");//起诉受理件数
                list.add("S00092");//起诉受理人数
                list.add("S00139");//决定起诉件数
                list.add("S00093");//决定起诉人数
            }else{
                list.add("S0060");//起诉受理件数(1-4)
                list.add("S0014");//起诉受理人数(1-4)
                list.add("S0061");//决定起诉件数(1-4)
                list.add("S0015");//决定起诉人数(1-4)
            }
            List<Map> qslist  =  new ArrayList<Map>();
            //全省
            if("00".equals(bmId)){
                qslist =  TyyhDao.getQsData(dwbm,fdwbm,"S00093","S00094");//获取2015-2019起诉和不起诉人数；
            }else{
                //1-4监察部
                qslist = TyyhDao.getQsData(dwbm,fdwbm,"S0015","S0016");//获取2015-2019起诉和不起诉人数；
            }
            List<String> qslist1 = new ArrayList<>();//年份
            List<String> qslist2 = new ArrayList<>();//起诉人数
            List<String> qslist3 = new ArrayList<>();//不起诉人数
            for(Map map : qslist){
                qslist1.add(map.get("NF").toString()+"年");
                qslist2.add(map.get("DBZS").toString());
                qslist3.add(map.get("BBZS").toString());
            }
            resultMap.put("pbnf",qslist1);
            resultMap.put("pbrs",qslist2);
            resultMap.put("bpbrs",qslist3);
        }
        if("pb".equals(type)){
            if("00".equals(bmId)){
                list.add("S00136");//逮捕受理件数
                list.add("S00079");//逮捕受理人数
                list.add("S00137");//决定逮捕件数
                list.add("S00080");//决定逮捕人数
            }else{
                list.add("S0058");//逮捕受理件数(1-4)
                list.add("S0001");//逮捕受理人数(1-4)
                list.add("S0059");//决定逮捕件数(1-4)
                list.add("S0002");//决定逮捕人数(1-4)
            }
            List<Map> pblist = new ArrayList<Map>();
            //全省
            if("00".equals(bmId)){
                pblist = TyyhDao.getPbData(dwbm,fdwbm,"S00080","S00081");//获取2015-2019批捕和不批捕人数；
            }else{
                //1-4监察部
                pblist = TyyhDao.getPbData(dwbm,fdwbm,"S0002","S0003");//获取2015-2019批捕和不批捕人数；
            }
            List<String> qslist1 = new ArrayList<>();//年份
            List<String> qslist2 = new ArrayList<>();//起诉人数
            List<String> qslist3 = new ArrayList<>();//不起诉人数
            for(Map map : pblist){
                qslist1.add(map.get("NF").toString()+"年");
                qslist2.add(map.get("DBZS").toString());
                qslist3.add(map.get("BBZS").toString());
            }
            resultMap.put("pbnf",qslist1);
            resultMap.put("pbrs",qslist2);
            resultMap.put("bpbrs",qslist3);
        }
        Map map = getData2(bmId, dwbm,fdwbm,list,startDate,endDate);//获取全省受理和批准相关件数和人数
        resultMap.put("data",map);
        return resultMap;
    }

    @Override
    public Map getqsbqsdata(String bmId,String dwbm,String fdwbm,String type,String startDate,String endDate,Map<String,Object> pballDataMap) {
        HashMap<String, Object> resultMap = new HashMap<>();
        Map qsdata = new HashMap();
        List<String> dslist = new ArrayList<>();//地市
        List<String> bqsllist = new ArrayList<>();//不起诉率
        List<String> bqstblist = new ArrayList<>();//不起诉同比

        /*当折线图或者柱状图要求下转时使用
        List<Map<String,Object>> bqsllist = new ArrayList<>();//不起诉率
        List<Map<String,Object>> bqstblist = new ArrayList<>();//不起诉同比*/

        //List<String> list = new ArrayList<>();
        /*if("qs".equals(type)){
            list.add("S00094");//不起诉人数
            list.add("S00098");//审结人数人数
        }
        if("pb".equals(type)){
            list.add("S00081");//不起诉人数
            list.add("S00085");//审结人数人数
        }*/

        //Map map = getBqsData(bmId,dwbm,fdwbm,list,startDate,endDate);
        List<Map> bsqmap = new ArrayList<>();
        List<Map> sjmap = new ArrayList<>();
        List<Map> newbsqmap = new ArrayList<>();
        List<Map> newsjmap = new ArrayList<>();
        if("qs".equals(type)){
            bsqmap = (List<Map>) pballDataMap.get("S00094");
            sjmap = (List<Map>) pballDataMap.get("S00098");
            newbsqmap= getNewData( dwbm,fdwbm, bsqmap,"S00094");
            newsjmap = getNewData( dwbm,fdwbm, sjmap,"S00098");
        }
        if("pb".equals(type)){
            bsqmap = (List<Map>) pballDataMap.get("S00081");
            sjmap = (List<Map>) pballDataMap.get("S00085");
            newbsqmap= getNewData( dwbm,fdwbm, bsqmap,"S00081");
            newsjmap = getNewData( dwbm,fdwbm, sjmap,"S00085");
        }

        for(Map map1:newbsqmap ){
            for(Map map2 : newsjmap){
                if((map1.get("DWBM").toString()).equals(map2.get("DWBM").toString()) && (map1.get("FDWBM").toString()).equals(map2.get("FDWBM").toString())){
                    String bqsbq = map1.get("BQ").toString();//本期S00094不起诉人数
                    String bqstq = map1.get("TQ").toString();//同期S00094不起诉人数
                    String sjbq = map2.get("BQ").toString();//本期S00098审结人数
                    String sjtq = map2.get("TQ").toString();//同期S00098审结人数
                    String tb = jstb(bqstq,bqsbq);//S00094同比
                    //不起诉率 = 本期不起诉人数/本期起诉审结数
                    String bqbbl = jszb(sjbq,bqsbq);
                    //比去年同期高（低）的百分比数
                    double tqbbldb = jsbfd(sjtq,bqstq);//同期不捕率
                    double bqbbldb = jsbfd(sjbq,bqsbq);//本期不捕率
                    double result = bqbbldb- tqbbldb;
                    double result1 = (double)Math.round(result*1000)/1000*100;
                    String result2 = String.valueOf((double)Math.round(result1*1000)/1000);
                    if(dwbm.endsWith("00")){
                        if(!(fdwbm.equals(dwbm))){
                            if(fdwbm.equals(map1.get("FDWBM").toString()) ){
                                if("pb".equals(type)){
                                    qsdata.put("S00081",bqsbq);
                                    qsdata.put("S000811",tb);
                                    qsdata.put("S0008111",bqbbl);
                                    qsdata.put("S00081111",result2);
                                }
                                if("qs".equals(type)){
                                    qsdata.put("S00094",bqsbq);
                                    qsdata.put("S000941",tb);
                                    qsdata.put("S0009411",bqbbl);
                                    qsdata.put("S00094111",result2);
                                }

                            }
                        }else{
                            if(dwbm.equals(map1.get("FDWBM").toString()) ){
                                if("pb".equals(type)){
                                    qsdata.put("S00081",bqsbq);
                                    qsdata.put("S000811",tb);
                                    qsdata.put("S0008111",bqbbl);
                                    qsdata.put("S00081111",result2);
                                }
                                if("qs".equals(type)){
                                    qsdata.put("S00094",bqsbq);
                                    qsdata.put("S000941",tb);
                                    qsdata.put("S0009411",bqbbl);
                                    qsdata.put("S00094111",result2);
                                }

                            }
                        }
                    }else{
                        if("pb".equals(type)){
                            qsdata.put("S00081",bqsbq);
                            qsdata.put("S000811",tb);
                            qsdata.put("S0008111",bqbbl);
                            qsdata.put("S00081111",result2);
                        }
                        if("qs".equals(type)){
                            qsdata.put("S00094",bqsbq);
                            qsdata.put("S000941",tb);
                            qsdata.put("S0009411",bqbbl);
                            qsdata.put("S00094111",result2);
                        }
                    }
                    //现在方式：全省数据，包括省院，针对山东省院的只是省院

                    if(!"379200".equals(map1.get("DWBM").toString())){
                        String dsbm="";
                        if(!(dwbm.endsWith("00"))){
                            dsbm = testdao.queryDwmc(map1.get("DWBM").toString(),fdwbm).get("DWMC").toString();
                        }else{
                            dsbm = testdao.queryDwmc(map1.get("DWBM").toString(),map1.get("FDWBM").toString()).get("DWMC").toString();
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
        return resultMap;
    }

    @Override
    public Map getqsbjdata(String bmId,String dwbm,String fdwbm,String type,String startDate,String endDate,Map<String,Object> newpballDataMap) {
        HashMap<String, Object> resultMap = new HashMap<>();
        Map qsdata = new HashMap();
        List<String> dslist = new ArrayList<>();//地市
        List<String> bqsllist = new ArrayList<>();//不起诉率
        List<String> bqstblist = new ArrayList<>();//不起诉同比

        /*List<String> list = new ArrayList<>();
        if("qs".equals(type)){
            list.add("S00156");//办结件数
            list.add("S00138");//受理件数
            list.add("S00128");//积存件数
        }
        if("pb".equals(type)){
            list.add("S00155");//办结件数
            list.add("S00136");//受理件数
            list.add("S00126");//积存件数
        }*/

       // Map map = getBqsData(bmId,dwbm,fdwbm,list,startDate,endDate);
        List<Map> bjmap = new ArrayList<>();
        List<Map> slmap = new ArrayList<>();
        List<Map> jcmap = new ArrayList<>();
        List<Map> sljclist = new ArrayList<>();
        List<Map> newbjmap = new ArrayList<>();
        List<Map> newslmap = new ArrayList<>();
        List<Map> newjcmap = new ArrayList<>();
        List<Map> newsljclist = new ArrayList();
        if("qs".equals(type)){
            bjmap = (List<Map>) newpballDataMap.get("S00156");
            newbjmap=getNewData(dwbm,fdwbm,bjmap,"S00156");
            slmap = (List<Map>) newpballDataMap.get("S00138");
            newslmap=getNewData(dwbm,fdwbm,slmap,"S00138");
            jcmap = (List<Map>) newpballDataMap.get("S00128");
            newjcmap=getNewData(dwbm,fdwbm,jcmap,"S00128");
        }
        if("pb".equals(type)){
            bjmap = (List<Map>) newpballDataMap.get("S00155");
            newbjmap=getNewData(dwbm,fdwbm,bjmap,"S00155");
            slmap = (List<Map>) newpballDataMap.get("S00136");
            newslmap=getNewData(dwbm,fdwbm,slmap,"S00136");
            jcmap = (List<Map>) newpballDataMap.get("S00126");
            newjcmap =getNewData(dwbm,fdwbm,jcmap,"S00126");
        }
        sljclist = queryHb(newslmap,newjcmap);
        if("qs".equals(type)){
            newsljclist = getNewData(dwbm,fdwbm,sljclist,"S00138S00128");
        }
        if("pb".equals(type)){
            newsljclist = getNewData(dwbm,fdwbm,sljclist,"S00136S00126");
        }
        for(Map map1:newbjmap ){
            for(Map map2 : newsljclist){
                if((map1.get("DWBM").toString()).equals(map2.get("DWBM").toString()) && (map1.get("FDWBM").toString()).equals(map2.get("FDWBM").toString())){
                        String bjbq = map1.get("BQ").toString();//本期办结数
                        String bjtq = map1.get("TQ").toString();//同期办结数
                        String sljcbq = map2.get("BQ").toString();//本期(受理+积存)
                        String sljctq = map2.get("TQ").toString();//同期期(受理+积存)
                        String tb = jstb(bjtq,bjbq);//S00094同比

                        //本期（平均办结率 = 办结/（受理+积存））
                        String bqbbl = jszb(String.valueOf(sljcbq),bjbq);
                        //同期（平均办结率 = 办结/（受理+积存））
                        String tqbbl = jszb(String.valueOf(sljctq),bjtq);

                        //比去年同期高（低）的百分比数
                        double tqbbldb = jsbfd(String.valueOf(sljctq),bjtq);//同期逮捕案件平均办结率
                        double bqbbldb = jsbfd(String.valueOf(sljcbq),bjbq);//本期逮捕案件平均办结率
                        double result = bqbbldb- tqbbldb;
                        double result1 = (double)Math.round(result*1000)/1000*100;
                        String endresult = String.valueOf((double)Math.round(result1*1000)/1000);
                        //String endresult = jsbfd4(result2);

                    if(dwbm.endsWith("00")){
                        if(!(fdwbm.equals(dwbm))){
                            if(fdwbm.equals(map1.get("FDWBM").toString()) ){
                                if("pb".equals(type)){
                                    qsdata.put("S00155",bjbq);
                                    qsdata.put("S001551",tb);
                                    qsdata.put("S0015511",bqbbl);
                                    qsdata.put("S00155111",endresult);
                                }
                                if("qs".equals(type)){
                                    qsdata.put("S00156",bjbq);
                                    qsdata.put("S001561",tb);
                                    qsdata.put("S0015611",bqbbl);
                                    qsdata.put("S00156111",endresult);
                                }
                            }
                        }else{
                            if(dwbm.equals(map1.get("FDWBM").toString()) ){
                                if("pb".equals(type)){
                                    qsdata.put("S00155",bjbq);
                                    qsdata.put("S001551",tb);
                                    qsdata.put("S0015511",bqbbl);
                                    qsdata.put("S00155111",endresult);
                                }
                                if("qs".equals(type)){
                                    qsdata.put("S00156",bjbq);
                                    qsdata.put("S001561",tb);
                                    qsdata.put("S0015611",bqbbl);
                                    qsdata.put("S00156111",endresult);
                                }
                            }
                        }
                    }else{
                        if("pb".equals(type)){
                            qsdata.put("S00155",bjbq);
                            qsdata.put("S001551",tb);
                            qsdata.put("S0015511",bqbbl);
                            qsdata.put("S00155111",endresult);
                        }
                        if("qs".equals(type)){
                            qsdata.put("S00156",bjbq);
                            qsdata.put("S001561",tb);
                            qsdata.put("S0015611",bqbbl);
                            qsdata.put("S00156111",endresult);
                        }
                    }
                    //现在方式：全省数据，包括省院，针对山东省院的只是省院

                    if(!"379200".equals(map1.get("DWBM").toString())){
                        String dsbm="";
                        if(!(dwbm.endsWith("00"))){
                            dsbm = testdao.queryDwmc(map1.get("DWBM").toString(),fdwbm).get("DWMC").toString();
                        }else{
                            dsbm = testdao.queryDwmc(map1.get("DWBM").toString(),map1.get("FDWBM").toString()).get("DWMC").toString();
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
        resultMap.put("dsbqsl",bqsllist);//各地市（办结）率
        resultMap.put("bqstb",bqstblist);//各地市办结同比
        return resultMap;
    }
   // @Override
    public Map getbqsfyfhdata(String bmId,String dwbm,String fdwbm,String startDate,String endDate) {
        HashMap<String, Object> resultMap = new HashMap<>();
        //起诉：不捕复议复核
        queryBbfyfhdata(bmId,dwbm,fdwbm,resultMap,startDate,endDate);
        //起诉:测回起诉
        queryChqsdata(bmId,dwbm,fdwbm,resultMap,startDate,endDate);
        return resultMap;
    }

    @Override
    public Map querypjqkdata(String bmId,String dwbm,String fdwbm,String startDate,String endDate) {
        HashMap<String, Object> resultMap = new HashMap<>();
        querypjqkqsdata(bmId,dwbm,fdwbm,resultMap,startDate,endDate);
        return resultMap;
    }

    /**
     * 根据类型来查询对应的受理数和决定数
     * @param list
     * @param
     * @return
     */
    private Map getData2(String bmId,String dwbm,String fdwbm,List<String> list,String startDate,String endDate){
        HashMap<String, Object> resultMap = new HashMap<>();
        StringBuffer buff = new StringBuffer();
        buff.append("select (");
        if(!CollectionUtils.isEmpty(list)) {
            for (String str : list) {
                if (!(list.get(list.size() - 1).equals(str))) {
                    buff.append("f_tyyw_mid_tj('" + bmId + "','" + dwbm + "','" + fdwbm + "','','" + str + "','" + startDate + "','" + endDate + "') || ' union all ' ||");
                } else {
                    buff.append("f_tyyw_mid_tj('" + bmId + "','" + dwbm + "','" + fdwbm + "','','" + str + "','" + startDate + "','" + endDate + "')");
                }

            }
        }
        buff.append(") as sql from dual");
        String sql = buff.toString();
        Map map = TyyhDao.queryDituData(sql).get(0);
        if(CollectionUtils.isEmpty(map)){

        }else {
            Clob cajly =(Clob)map.get("SQL");
            String endSql= OracleUtil.oracleClob2Str(cajly);
            List<Map> resultlist2 = TyyhDao.getTyyhList(endSql);
            List<Map> newQsfxData = getNewQsfxData(dwbm, fdwbm, resultlist2, list);
            if(newQsfxData.size() == 0){
                 for(String str : list){
                     if("00".equals(bmId)){
                         resultMap.put(str,"0");
                         resultMap.put(str+"1","0");
                     }else{
                         List<Map<String, Object>> maps = TyyhDao.queryTjbmMapper();
                         maps.forEach((x) -> {
                             if(str.equals(x.get("PRETJBM").toString())){
                                 resultMap.put(x.get("NOWTJBM").toString(),"0");
                                 resultMap.put(x.get("NOWTJBM").toString()+"1","0");
                             }
                         });

                     }

                 }
            }else{
                for(Map<String,Object> sqlMap :newQsfxData){
                    if(dwbm.endsWith("00")){
                        if(!(fdwbm.equals(dwbm))){
                            if((fdwbm.equals(sqlMap.get("FDWBM")))){
                                if("00".equals(bmId)){
                                    String bq = sqlMap.get("BQ").toString();
                                    String tq = sqlMap.get("TQ").toString();
                                    String tjbm = sqlMap.get("TJBM").toString();
                                    String tb = jstb(tq,bq);
                                    resultMap.put(tjbm,bq);
                                    resultMap.put(tjbm+"1",tb);
                                }else{
                                    List<Map<String, Object>> maps = TyyhDao.queryTjbmMapper();
                                    String bq = sqlMap.get("BQ").toString();
                                    String tq = sqlMap.get("TQ").toString();
                                    String tjbm = sqlMap.get("TJBM").toString();
                                    String tb = jstb(tq,bq);
                                    maps.forEach((x) -> {
                                        if(tjbm.equals(x.get("PRETJBM").toString())){
                                            resultMap.put(x.get("NOWTJBM").toString(),bq);
                                            resultMap.put(x.get("NOWTJBM").toString()+"1",tb);
                                        }
                                    });

                                }

                            }
                        }else{
                            if("00".equals(bmId)){
                                if(dwbm.equals(sqlMap.get("FDWBM"))){
                                    String bq = sqlMap.get("BQ").toString();
                                    String tq = sqlMap.get("TQ").toString();
                                    String tjbm = sqlMap.get("TJBM").toString();
                                    String tb = jstb(tq,bq);
                                    resultMap.put(tjbm,bq);
                                    resultMap.put(tjbm+"1",tb);
                                }
                            }else{
                                if(dwbm.equals(sqlMap.get("FDWBM"))){
                                    List<Map<String, Object>> maps = TyyhDao.queryTjbmMapper();
                                    String bq = sqlMap.get("BQ").toString();
                                    String tq = sqlMap.get("TQ").toString();
                                    String tjbm = sqlMap.get("TJBM").toString();
                                    String tb = jstb(tq,bq);
                                    maps.forEach((x) -> {
                                        if(tjbm.equals(x.get("PRETJBM").toString())){
                                            resultMap.put(x.get("NOWTJBM").toString(),bq);
                                            resultMap.put(x.get("NOWTJBM").toString()+"1",tb);
                                        }
                                    });
                                    resultMap.put(tjbm,bq);
                                    resultMap.put(tjbm+"1",tb);
                                }
                            }

                        }
                    }else{
                        if((sqlMap.get("DWBM").toString()).equals(sqlMap.get("FDWBM").toString())){
                            if(dwbm.equals(sqlMap.get("FDWBM"))){
                                String bq = sqlMap.get("BQ").toString();
                                String tq = sqlMap.get("TQ").toString();
                                String tjbm = sqlMap.get("TJBM").toString();
                                String tb = jstb(tq,bq);
                                if("00".equals(bmId)){
                                    resultMap.put(tjbm,bq);
                                    resultMap.put(tjbm+"1",tb);
                                }else{
                                    List<Map<String, Object>> maps = TyyhDao.queryTjbmMapper();
                                    maps.forEach((x) -> {
                                        if(tjbm.equals(x.get("PRETJBM").toString())){
                                            resultMap.put(x.get("NOWTJBM").toString(),bq);
                                            resultMap.put(x.get("NOWTJBM").toString()+"1",tb);
                                        }
                                    });
                                }

                            }
                        }
                    }

                }
            }
        }
        return  resultMap;
    }

    private void getData3(List<Map> resultlist2,String dwbm,String fdwbm,HashMap<String, Object> resultMap){
        for(Map<String,Object> sqlMap :resultlist2){
            if(dwbm.endsWith("00")){
                if(!(fdwbm.equals(dwbm))){
                    if((fdwbm.equals(sqlMap.get("FDWBM")))){
                        String bq = sqlMap.get("BQ").toString();
                        String tq = sqlMap.get("TQ").toString();
                        String tjbm = sqlMap.get("TJBM").toString();
                        String tb = jstb(tq,bq);
                        resultMap.put(tjbm,bq);
                        resultMap.put(tjbm+"1",tb);
                    }
                }else{
                    if(dwbm.equals(sqlMap.get("FDWBM"))){
                        String bq = sqlMap.get("BQ").toString();
                        String tq = sqlMap.get("TQ").toString();
                        String tjbm = sqlMap.get("TJBM").toString();
                        String tb = jstb(tq,bq);
                        resultMap.put(tjbm,bq);
                        resultMap.put(tjbm+"1",tb);
                    }
                }
            }else{
                if((sqlMap.get("DWBM").toString()).equals(sqlMap.get("FDWBM").toString())){
                    if(dwbm.equals(sqlMap.get("FDWBM"))){
                        String bq = sqlMap.get("BQ").toString();
                        String tq = sqlMap.get("TQ").toString();
                        String tjbm = sqlMap.get("TJBM").toString();
                        String tb = jstb(tq,bq);
                        resultMap.put(tjbm,bq);
                        resultMap.put(tjbm+"1",tb);
                    }
                }
            }

        }
    }

    /**
     * 计算饼图 罪名  身份  客体
     *
     */
    public void jsZmBtBybm(String bm,String dwbm,String fdwbm,String type,String lx,List<Map<String,Object>> ktfxList,String startDate,String endDate){
        // String startDate = DateUtil.getStartDate();
        // String endDate = DateUtil.getEndDate();
        Map<String, Object> zmfxMap = TyyhDao.newquerySqlBybm(bm,dwbm,fdwbm, type, lx, startDate, endDate);
        String zmfxSql = OracleUtil.oracleClob2Str((Clob)zmfxMap.get("SQL"));
        List<Map<String, Object>> zmfxData = TyyhDao.queryDituData(zmfxSql);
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
            zmMap.put("dm",dm);
            zmMap.put("lx",lx);
            zmMap.put("tjbm",tjbm);
            zmMap.put("name", mc);
            zmMap.put("value", bqPart);
            String jstb = jstb1(tq, bqPart);
            zmMap.put("jstb",jstb);
            ktfxList.add(zmMap);
        }
    }
    /**
     * 计算同比饼图
     */
    private String jstb1(String tq,String bq){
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
     * 计算同比
     */
    private String jstb(String tq,String bq){
        //判断同期是否为0，为0则同比上升或下降为0
        if("0".equals(tq)){
            return "0";
        }
        double tqDouble = Double.parseDouble(tq);
        double bqDouble = Double.parseDouble(bq);
        double result = (bqDouble - tqDouble)/tqDouble*100;
        NumberFormat nf = NumberFormat.getNumberInstance();
        nf.setMaximumFractionDigits(1);
        String result2 = nf.format(result);
        return result2;
    }


    /**
     * 计算占比
     */
    public String jszb(String all,String part){
        if("0".equals(all)|| StringUtils.isEmpty(all)){
            return "0";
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
        return  result;
    }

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

    public List<Map> queryHb(List<Map> slmap ,List<Map> jcmap){
        List<Map> list = new ArrayList<>();
        for(Map slmap1 :slmap){
            for(Map jcmap1 :jcmap){
                if((slmap1.get("DWBM").toString()).equals(jcmap1.get("DWBM").toString())&& (slmap1.get("FDWBM").toString()).equals(jcmap1.get("FDWBM").toString())){
                    Map sljcmap = new HashMap();
                    String tjbm1 = slmap1.get("TJBM").toString();
                    String tjbm2 = jcmap1.get("TJBM").toString();
                    String tjbm = tjbm1+tjbm2;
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
                    sljcmap.put("TJBM",tjbm);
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
        Map map = TyyhDao.queryDituData(sql).get(0);
        if(CollectionUtils.isEmpty(map)){
            //resultMap.put(str,resultlist);
        }else {
            Clob cajly =(Clob)map.get("SQL");
            String endSql= OracleUtil.oracleClob2Str(cajly);
            List<Map> resultlist2 = TyyhDao.getTyyhList(endSql);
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
    //逮捕：不捕复议复核
    public void queryBbfyfhdata(String bmId,String dwbm,String fdwbm,Map<String,Object> resultMap,String startDate,String endDate){
        Map qsdata = new HashMap();
        List<String> dslist = new ArrayList<>();//地市
        List<String> bqsllist = new ArrayList<>();//不起诉率
        List<String> bqstblist = new ArrayList<>();//不起诉同比

        /*List<String> list = new ArrayList<>();
        list.add("S00107");//复核受理数
        list.add("S00104");//复议受理数
        list.add("S00109");//改变复核数
        list.add("S00106");//改变复议数*/

        //Map map = getBqsData(bmId,dwbm,fdwbm,list,startDate,endDate);
        List<Map> fylist = new ArrayList<Map>();
        List<Map> fhlist = new ArrayList<Map>();
        List<Map> gbfylist = new ArrayList<Map>();
        List<Map> gbfhlist = new ArrayList<Map>();
        List<Map> newfylist = new ArrayList<Map>();
        List<Map> newfhlist = new ArrayList<Map>();
        List<Map> newgbfylist = new ArrayList<Map>();
        List<Map> newgbfhlist = new ArrayList<Map>();
        List<Map> fyfhlist = new ArrayList<Map>();
        List<Map> gbfyfhlist = new ArrayList<Map>();
        fylist = (List<Map>) qsallDataMap.get("S00104");
        fhlist = (List<Map>) qsallDataMap.get("S00107");
        gbfylist = (List<Map>) qsallDataMap.get("S00106");
        gbfhlist = (List<Map>) qsallDataMap.get("S00109");
        newfylist = getNewData( dwbm,fdwbm,fylist,"S00104");
        newfhlist = getNewData( dwbm,fdwbm,fhlist,"S00107");
        newgbfylist = getNewData( dwbm,fdwbm,gbfylist,"S00106");
        newgbfhlist = getNewData( dwbm,fdwbm,gbfhlist,"S00109");

        fyfhlist = queryHb(newfylist,newfhlist);
        gbfyfhlist = queryHb(newgbfylist,newgbfhlist);
        for(Map map1:fyfhlist ){
            for(Map map2 : gbfyfhlist){
                if((map1.get("DWBM").toString()).equals(map2.get("DWBM").toString())  && (map1.get("FDWBM").toString().equals(map2.get("FDWBM").toString()))){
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
                    double tqbbldb = jsbfd(bjbq,sljcbq);//同期复议复核率
                    double bqbbldb = jsbfd(bjtq,sljctq);//本期复议复核率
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


                    if((map1.get("FDWBM").toString().equals(map2.get("FDWBM").toString())) && fdwbm.equals(map1.get("FDWBM").toString()) ){
                        qsdata.put("S00107S00104",bjbq);
                        qsdata.put("S00107S001041",tb);
                        qsdata.put("S00109S00106",sljcbq);
                        qsdata.put("S00109S001061",gbtb);
                        qsdata.put("S00109S0010611",bqbbl);
                        qsdata.put("S00109S00106111",endresult);

                    }

                }

            }
        }
        resultMap.put("fyfhdata",qsdata);//全省数据
    };

    //逮捕：撤回起诉
    public void queryChqsdata(String bmId,String dwbm,String fdwbm,Map<String,Object> resultMap,String startDate,String endDate){
        Map qsdata = new HashMap();
        /*List<String> list = new ArrayList<>();
        list.add("S00099");//撤回起诉人数*/
        //Map map = getBqsData(bmId,dwbm,fdwbm,list,startDate,endDate);
        List<Map> chlist = (List<Map>) qsallDataMap.get("S00099");
        List<Map> newchlist = getNewData(dwbm,fdwbm,chlist,"S00099");
        for(Map chmap:newchlist){

            if(dwbm.endsWith("00")){
                if(!(fdwbm.equals(dwbm))){
                    if(fdwbm.equals(chmap.get("FDWBM").toString()) ){
                        String bqchrs = chmap.get("BQ").toString();//全省本期撤回起诉人数
                        String tqchrs = chmap.get("TQ").toString();//全省同期撤回起诉人数
                        String tb = jstb(tqchrs,bqchrs);
                        qsdata.put("S00099",bqchrs);
                        qsdata.put("S000991",tb);
                    }
                }else{
                    if(dwbm.equals(chmap.get("FDWBM").toString()) ){
                        String bqchrs = chmap.get("BQ").toString();//全省本期撤回起诉人数
                        String tqchrs = chmap.get("TQ").toString();//全省同期撤回起诉人数
                        String tb = jstb(tqchrs,bqchrs);
                        qsdata.put("S00099",bqchrs);
                        qsdata.put("S000991",tb);
                    }
                }
            }else{
                String bqchrs = chmap.get("BQ").toString();//全省本期撤回起诉人数
                String tqchrs = chmap.get("TQ").toString();//全省同期撤回起诉人数
                String tb = jstb(tqchrs,bqchrs);
                qsdata.put("S00099",bqchrs);
                qsdata.put("S000991",tb);
            }

        }
        resultMap.put("chdata",qsdata);//全省数据
    };

    //判决情况全省数据
    public void querypjqkqsdata(String bmId,String dwbm,String fdwbm,Map<String,Object> resultMap,String startDate,String endDate){
        Map qsdata = new HashMap();
        List<Map> newqslist = new ArrayList<Map>();
        List<Map> newpjlist = new ArrayList<Map>();
        /*List<String> list = new ArrayList<>();
        list.add("S00093");//起诉人数
        list.add("S00100");//法院同期生效判决人数*/

       // Map map = getBqsData(bmId,dwbm,fdwbm,list,startDate,endDate);
        List<Map> qslist = (List<Map>) qsallDataMap.get("S00093");
        List<Map> pjlist = (List<Map>) qsallDataMap.get("S00100");
        newqslist = getNewData(dwbm, fdwbm,qslist,"S00093");
        newpjlist = getNewData(dwbm, fdwbm,pjlist,"S00100");

        for(Map map1:newqslist ){
            for(Map map2 : newpjlist){
                if((map1.get("DWBM").toString()).equals(map2.get("DWBM").toString())&&(map1.get("FDWBM").toString()).equals(map2.get("FDWBM").toString())){
                    String bjbq = map1.get("BQ").toString();//本期起诉数
                    String bjtq = map1.get("TQ").toString();//同期起诉数
                    String sljcbq = map2.get("BQ").toString();//本期法院同期做出生效有罪判决人数
                    String sljctq = map2.get("TQ").toString();//同期法院同期做出生效有罪判决人数
                    String tb = jstb(bjtq,bjbq);//本期复核复议数同比
                    String gbzb = jszb(sljctq,sljcbq);//本期改变复核复议数同比

                    if(dwbm.endsWith("00")){
                        if(!(fdwbm.equals(dwbm))){
                            if(fdwbm.equals(map1.get("FDWBM").toString()) ){
                                qsdata.put("S00093",bjbq);
                                qsdata.put("S000931",tb);
                                qsdata.put("S00100",sljcbq);
                                qsdata.put("S001001",gbzb);
                            }
                        }else{
                            if(dwbm.equals(map1.get("FDWBM").toString()) ){
                                qsdata.put("S00093",bjbq);
                                qsdata.put("S000931",tb);
                                qsdata.put("S00100",sljcbq);
                                qsdata.put("S001001",gbzb);
                            }
                        }
                    }else{
                        qsdata.put("S00093",bjbq);
                        qsdata.put("S000931",tb);
                        qsdata.put("S00100",sljcbq);
                        qsdata.put("S001001",gbzb);
                    }
                }
            }
        }
        resultMap.put("pjdata",qsdata);//全省数据
    };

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
            int end = pzList.size()-1 < 4*(index+1) ? pzList.size() : 4*(index+1);
            for (int j=index*4;j<end;j++) {
                if (j != end - 1) {
                    sb.append("f_tyyw_tj_fxyp_sqlpz_tjsql('" + bmId + "','" + dwbm + "','" + fdwbm + "','','" + pzList.get(j).get("SQLPZBM") + "','" + startDate + "','" + endDate + "') || ' union all ' ||");
                } else {
                    sb.append("f_tyyw_tj_fxyp_sqlpz_tjsql('" + bmId + "','" + dwbm + "','" + fdwbm + "','','" + pzList.get(j).get("SQLPZBM") + "','" + startDate + "','" + endDate + "')");
                }

            }
            sb.append(")as sql from dual");
            Map<String, Object> sqlMap = TyyhDao.queryDituData(sb.toString()).get(0);
            String sql = OracleUtil.oracleClob2Str((Clob)sqlMap.get("SQL"));
            List<Map<String, Object>> list = TyyhDao.queryDituData(sql);
            for (Map<String,Object> map : list){
                allList.add(map);
            }
        }
    }

    public Map queryAll(String bmId,String dwbm,String fdwbm,String type,String startDate,String endDate){
       Map resultMap = new HashMap();
       //起诉：起诉地图数据
       // List<Map<String,Object>> dtlist= tsfxscdbservice.queryDituData(bmId,dwbm,fdwbm,"qs",startDate,endDate);
        //resultMap.put("scqs_dt",dtlist);
        //起诉：审查趋势分析（所有数据）
        //Map qsMap = getqsajdata(bmId,dwbm,fdwbm,"qs",startDate,endDate);
       // resultMap.put("scqs_qs",qsMap);
        //起诉犯罪侵害客体分析+起诉嫌疑人身份情况+起诉涉及前五
 /*       Map<String,Object> ktMap  = tsfxscdbservice.queryKtfx(bmId,dwbm,fdwbm,"qs",startDate,endDate,qsallDataMap);
        resultMap.put("scqs_qsdata",ktMap);*/
        //起诉：不起诉情况（人数+同比+各地市同比+各地市办结率）
        Map bsqMap = getqsbqsdata(bmId,dwbm,fdwbm,"qs",startDate,endDate,qsallDataMap);
        resultMap.put("scqs_bqs",bsqMap);
        //起诉：不起诉情况（不起诉情形分析+不起诉嫌疑人身份情况+不起诉涉及前五）
//        Map<String,Object> bqsMapData = tsfxscdbservice.queryZmfx(bmId,dwbm,fdwbm,"qs",startDate,endDate,qsallDataMap);
//        resultMap.put("scqs_bqsdata",bqsMapData);
        //起诉：办结情况
        Map bjMap = getqsbjdata(bmId,dwbm,fdwbm,"qs",startDate,endDate,qsallDataMap);
        resultMap.put("scqs_bj",bjMap);
        //起诉:不起诉复议复核()
         Map bqsfyfh = getbqsfyfhdata(bmId,dwbm,fdwbm,startDate,endDate);
         resultMap.put("scqs_bqsfyfh",bqsfyfh);
        //判决情况（再跟业务详细讨论一下）
        Map pj =  querypjqkdata(bmId,dwbm,fdwbm,startDate,endDate);
        resultMap.put("scqs_pj",pj);
        resultMap.put("type","qs");
        return resultMap;
    }

    public List<Map> getNewData( String dwbm,String fdwbm,List<Map> dataList,String tjbm){
        List<Map> aa = new ArrayList<>();
        List<Map<String,Object>> dsList = new ArrayList<Map<String,Object>>();
        if(dwbm.equals(fdwbm) || (!dwbm.endsWith("00"))){
             dsList = testdao.queryDwbm2(dwbm, fdwbm);
        }else{
             dsList = testdao.queryDwbm(dwbm, fdwbm);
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

    /**
     * 查询饼图数据
     */
    @Override
    public Map<String, Object> queryPie(String bmId, String dwbm, String fdwbm, String type, String startDate, String endDate){
        Map<String,Object> resultMap = new HashMap<>();
        ExecutorService executorService = Executors.newCachedThreadPool();
        executorService.submit(()->{
            Map<String, Object> ktfxMap = tsfxscdbservice.queryKtfx(bmId, dwbm, fdwbm, "qs", startDate, endDate, null);
            resultMap.put("scqs_qsdata", ktfxMap);

        });
        executorService.submit(()->{
            Map<String,Object> bqsMapData = tsfxscdbservice.queryZmfx(bmId,dwbm,fdwbm,"qs",startDate,endDate,qsallDataMap);
            resultMap.put("scqs_bqsdata",bqsMapData);
        });
        executorService.submit(()->{
            List<Map<String,Object>> fyList = new ArrayList<>();
            if("00".equals(bmId)){
                jsZmBtBybm(bmId,dwbm,fdwbm,"S00107", "01",fyList,startDate,endDate);
            }else{
                jsZmBtBybm(bmId,dwbm,fdwbm,"S0029", "01",fyList,startDate,endDate);
            }
            resultMap.put("fybt",fyList);//复议饼图
            fyList = new ArrayList<>();
            if("00".equals(bmId)){
                jsZmBtBybm(bmId,dwbm,fdwbm,"S00104", "01",fyList,startDate,endDate);
            }else{
                jsZmBtBybm(bmId,dwbm,fdwbm,"S0026", "01",fyList,startDate,endDate);
            }
            resultMap.put("fhbt",fyList);//复核饼图
        });

        executorService.submit(()->{
            List<Map<String, Object>> fyfhList = new ArrayList<>();
            Map<String,Object> tempMap = new HashMap<>();
            //撤回起诉嫌疑人身份  S00099
            Map<String, Object> xyrmap = new HashMap<String, Object>();
            if("00".equals(bmId)){
                xyrmap = TyyhDao.newquerySqlBybm(bmId,dwbm,fdwbm,"S00099", "03", startDate, endDate);
            }else{
                xyrmap = TyyhDao.newquerySqlBybm(bmId,dwbm,fdwbm,"S0021", "03", startDate, endDate);
            }

            String xyrSql = OracleUtil.oracleClob2Str((Clob) xyrmap.get("SQL"));
            List<Map<String, Object>> xyrList = TyyhDao.queryDituData(xyrSql);
            String mc ="";
            String tq = "";
            String bq = "";
            String bqAll = "";
            StringBuffer dmsb = new StringBuffer();
            for(Map<String,Object> map : xyrList){
                if (null == map.get("DM")){
                    continue;
                }
                String dm = map.get("DM").toString();
                dmsb.append(dm).append(",");
            }
            for(Map<String,Object> map : xyrList){
                Map<String,Object> xyrResultMap = new HashMap<>();
                mc = map.get("MC").toString();
                tq = map.get("TQ").toString();
                bq = map.get("BQ").toString();
                String tjbm = map.get("TJBM").toString();
                String dm = "";
                if (null == map.get("DM")){
                    dm = dmsb.toString().substring(0,dmsb.length()-1);
                }else {
                    dm = map.get("DM").toString();
                }
                xyrResultMap.put("name",mc);
                xyrResultMap.put("value",bq);
                xyrResultMap.put("lx","03");
                xyrResultMap.put("tjbm",tjbm);
                xyrResultMap.put("dm",dm);
                xyrResultMap.put("value",bq);
                Map<String, Object> sjMap = new HashMap<String, Object>();
                if("00".equals(bmId)){
                    sjMap = TyyhDao.querySql(bmId,dwbm,fdwbm,"S00099", startDate, endDate);
                }else{
                    sjMap = TyyhDao.querySql(bmId,dwbm,fdwbm,"S0021", startDate, endDate);
                }
                String sjSql = OracleUtil.oracleClob2Str((Clob) sjMap.get("SQL"));
                List<Map<String, Object>> sjList = TyyhDao.queryDituData(sjSql);
                for(Map<String,Object> map1 : sjList){
                    if(fdwbm.equals(map1.get("FDWBM"))){
                        bqAll = map1.get("BQ").toString();
                    }
                }
                String jszb = jszb(bqAll, bq);
                xyrResultMap.put("jszb",jszb);
                fyfhList.add(xyrResultMap);
            }
            tempMap.put("xyr",fyfhList);
            //不起诉罪名前五
            fyfhList = new ArrayList<>();
            Map<String, Object> zmmap = new HashMap<String, Object>();
            if("00".equals(bmId)){
                zmmap = TyyhDao.newquerySqlBybm(bmId,dwbm,fdwbm,"S00099", "01", startDate, endDate);
            }else{
                zmmap = TyyhDao.newquerySqlBybm(bmId,dwbm,fdwbm,"S0021", "01", startDate, endDate);
            }
            //Map<String, Object> zmmap = TyyhDao.querySqlBybm(bmId,dwbm,fdwbm,"S00099", "01", startDate, endDate);
            String zmSql = OracleUtil.oracleClob2Str((Clob) zmmap.get("SQL"));
            List<Map<String, Object>> zmList = TyyhDao.queryDituData(zmSql);
            dmsb = new StringBuffer();
            for(Map<String,Object> map : zmList){
                if (null == map.get("DM")){
                    continue;
                }
                String dm = map.get("DM").toString();
                dmsb.append(dm).append(",");
            }
            for(Map<String,Object> map : zmList){
                Map<String,Object> zmResultMap = new HashMap<>();
                mc = map.get("MC").toString();
                tq = map.get("TQ").toString();
                bq = map.get("BQ").toString();
                String tjbm = map.get("TJBM").toString();
                String dm = "";
                if (null == map.get("DM")){
                    dm = dmsb.toString().substring(0,dmsb.length()-1);
                }else {
                    dm = map.get("DM").toString();
                }
                zmResultMap.put("lx","01");
                zmResultMap.put("tjbm",tjbm);
                zmResultMap.put("dm",dm);
                zmResultMap.put("name",mc);
                zmResultMap.put("value",bq);
                String jstb = jstb(tq, bq);
                zmResultMap.put("jstb",jstb);
                fyfhList.add(zmResultMap);
            }
            tempMap.put("zm",fyfhList);
            resultMap.put("scqs_bqsfyfhpie",tempMap);
        });
        Map<String,Object> tempMap = new HashMap<>();
        List<Map<String,Object>> resultList = new ArrayList<>();
        if("00".equals(bmId)){
            jsZmBtBybm("00",dwbm,fdwbm,"S00100","01",resultList,startDate,endDate);
        }else{
            jsZmBtBybm(bmId,dwbm,fdwbm,"S0022","01",resultList,startDate,endDate);
        }
        tempMap.put("sxpjzm",resultList);
        resultMap.put("scqs_pjpie",tempMap);
        executorService.shutdown();
        while (true){
            if(executorService.isTerminated()){
                break;
            }
        }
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
        Map getqsajdata = getqsajdata(bmId, dwbm, fdwbm, type, startDate, endDate);
        resultMap.put("qsfxmap",getqsajdata);
       /* Map<String, Object> ktfxmap = tsfxscdbservice.queryKtfx(bmId, dwbm, fdwbm, type, startDate, endDate,qsallDataMap);
        resultMap.put("scqs_qsdata",ktfxmap);*/
        Map<String, Object> queryAll = queryAll(bmId, dwbm, fdwbm, type, startDate, endDate);

        Map<String, Object> map = queryPie(bmId, dwbm, fdwbm, type, startDate, endDate);

        resultMap.putAll(queryAll);
        resultMap.putAll(map);
        return resultMap;
    }
    public List<Map> getNewDituData( String dwbm,String fdwbm,List<Map<String, Object>> dataList,String tjbm){
        List<Map> aa = new ArrayList<>();
        List<Map<String,Object>> dsList = new ArrayList<Map<String,Object>>();
        if(!dwbm.endsWith("00") || dwbm.equals(fdwbm)){
            dsList = testdao.queryDwbm4(dwbm, fdwbm);
        }else{
            dsList = testdao.queryDwbm3(dwbm, fdwbm);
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

    public List<Map> getNewQsfxData( String dwbm,String fdwbm,List<Map> dataList,List<String>strs){
        List<Map> aa = new ArrayList<>();
        List<Map<String,Object>> dsList = new ArrayList<Map<String,Object>>();
        //dsList = testdao.queryDwbm3(dwbm, fdwbm);

        if(dwbm.equals(fdwbm) || !(dwbm.endsWith("00"))){
            List<Map> fdwbm1 = dataList.stream().filter((x) -> (
                    x.get("FDWBM").toString().equals(dwbm)
            )).collect(Collectors.toList());

            for(String str: strs){
                if(fdwbm1.stream().anyMatch(p -> (p.get("FDWBM").toString().equals(dwbm) && p.get("TJBM").toString().equals(str)))){

                    List<Map> dwbm2 = fdwbm1.stream().filter(p -> (p.get("FDWBM").toString().equals(dwbm) && p.get("TJBM").toString().equals(str))).collect(
                            Collectors.toList());
                    dwbm2.stream().forEach(k -> aa.add(k));

                }else{
                    Map<String,Object> map=new HashMap();
                    map.put("TJBM",str);
                    map.put("DWBM", dwbm);
                    map.put("FDWBM", dwbm);
                    map.put("TQ", 0);
                    map.put("BQ", 0);
                    aa.add(map);
                }

            }
        }else{
            List<Map> fdwbm1 = dataList.stream().filter((x) -> (
                    x.get("FDWBM").toString().equals(fdwbm)
            )).collect(Collectors.toList());

            for(String str: strs){
                if(fdwbm1.stream().anyMatch(p -> (p.get("FDWBM").toString().equals(fdwbm) && p.get("TJBM").toString().equals(str)))){

                    List<Map> dwbm2 = fdwbm1.stream().filter(p -> (p.get("FDWBM").toString().equals(fdwbm) && p.get("TJBM").toString().equals(str))).collect(
                            Collectors.toList());
                    dwbm2.stream().forEach(k -> aa.add(k));

                }else{
                    Map<String,Object> map=new HashMap();
                    map.put("TJBM",str);
                    map.put("DWBM", dwbm);
                    map.put("FDWBM", fdwbm);
                    map.put("TQ", 0);
                    map.put("BQ", 0);
                    aa.add(map);
                }

            }
        }



        return aa;
    }


}


