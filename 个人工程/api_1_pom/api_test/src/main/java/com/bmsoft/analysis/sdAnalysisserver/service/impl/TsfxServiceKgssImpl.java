package com.bmsoft.analysis.sdAnalysisserver.service.impl;

import com.bmsoft.analysis.sdAnalysisserver.mapper.TyyhDao;
import com.bmsoft.analysis.sdAnalysisserver.mapper.tsfxScdb194Dao;
import com.bmsoft.analysis.sdAnalysisserver.service.TsfxKgssService;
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
public class TsfxServiceKgssImpl implements TsfxKgssService {
    @Autowired
    private tsfxScdb194Dao testDao;

    @Autowired
    private TyyhDao tyyhDao;

    volatile Map<String,Object> kgssallDataMap = new HashMap<>();

    List<Map<String,Object>> allList = new ArrayList<>();
    @Override
    public Map<String, Object> blxsss() {
        return null;
    }

    @Override
    public Map<String, Object> bjbfjcjgcljd() {
        return null;
    }

    @Override
    public Map<String, Object> bjbffycpss() {
        return null;
    }

    @Override
    public Map<String, Object> blgjpcaj() {
        return null;
    }

    @Override
    public Map<String, Object> gjsfjz() {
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
    public Map<String, Object> queryKgssAll(String bmId,String dwbm,String fdwbm,String type,String startDate,String endDate) {
        //查询配置表数据
        List<Map<String, Object>> pzList = tyyhDao.queryPzb(bmId,"07");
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
            kgssallDataMap.put(map.get("SQLPZBM").toString(),newlist);
        }




        Map<String,Object> resultMap = new HashMap<>();
        //办理刑事申诉案件工作(刑事申诉受理数+不服检察机关处理决定申诉+不服法院生效刑事裁判申诉)
        List<String> list = new ArrayList<>();
        list.add("S00394");//办理刑事申诉案件工作:刑事申诉受理数
        list.add("S00337");//办理刑事申诉案件工作:不服检察机关处理决定申诉
        list.add("S00349");//办理刑事申诉案件工作:不服法院生效刑事裁判申诉
        list.add("S00348");//办理刑事申诉案件工作:办结数（不服检察机关处理决定）
        getQsData(list,startDate,endDate,resultMap,bmId,dwbm,fdwbm);
        //经立案复查，维持 变更 纠正原决定情况
        List<Map<String,Object>> resultList = new ArrayList<>();
        jsZmBt("10","S00342","04",resultList,startDate,endDate,dwbm,fdwbm);
        resultMap.put("jlafc",resultList);

        //变更 纠正原决定情况
        resultList = new ArrayList<>();
        jsZmBt("10","S00347","04",resultList,startDate,endDate,dwbm,fdwbm);
        resultMap.put("bgjzyjd",resultList);

        //办理刑事申诉案件工作(各地市办结数+各地市办结数同比)(不服检察机关处理决定)
        List<String> list1 = new ArrayList<>();
        list1.add("S00348");
        getDsSzAndTb(list1,resultMap,startDate,endDate,bmId,dwbm,fdwbm);
        //办理刑事申诉案件工作:不服法院生效刑事裁判申诉（办结不服法院裁判申诉案件+立案复查+经复查提出抗诉+经复查改判）
        List<String> list2 = new ArrayList<>();
        list2.add("S00351");//办理刑事申诉案件工作:办结不服法院裁判申诉案件
        list2.add("S00350");//办理刑事申诉案件工作:立案复查
        list2.add("S00352");//办理刑事申诉案件工作:经复查提出抗诉
        list2.add("S00354");//办理刑事申诉案件工作:经复查改判
        getQsData(list2,startDate,endDate,resultMap,bmId,dwbm,fdwbm);
        //办理刑事申诉案件工作:不服法院生效刑事裁判申诉（各地市办结不服法院裁判申诉案件）
        List<String> list3 = new ArrayList<>();
        list3.add("S00351");
        getDsSzAndTb(list3,resultMap,startDate,endDate,bmId,dwbm,fdwbm);
        //办理国家赔偿案件情况
        List<String> list4 = new ArrayList<>();
        list4.add("S00356");//受理刑事赔偿申请
        list4.add("S00357");//办结国家赔偿案件
        list4.add("S00358");//已支付赔偿
        getQsData(list4,startDate,endDate,resultMap,bmId,dwbm,fdwbm);

        //国家司法救助工作
        List<String> list5 = new ArrayList<>();
        list5.add("S00361");//受理司法救助
        list5.add("S00362");//办结司法救助案件
        list5.add("S00363");// 发放救助金发放人数
        list5.add("S00369");// 救助金发放金额
        getQsData(list5,startDate,endDate,resultMap,bmId,dwbm,fdwbm);
        //办结司法救助情况
        resultList = new ArrayList<>();
        jsZmBt("10","S00363","04",resultList,startDate,endDate,dwbm,fdwbm);
        resultMap.put("bjsfjz",resultList);

        //国家司法救助工作:各地市办结司法救助情况
        List<String> list6 = new ArrayList<>();
        list6.add("S00362");
        getDsSzAndTb(list6,resultMap,startDate,endDate,bmId,dwbm,fdwbm);

        resultMap.put("type",type);
        return resultMap;
    }

    /**
     * 计算饼图 罪名  身份  客体
     *
     */
    public void jsZmBt(String bm,String type,String lx,List<Map<String,Object>> ktfxList,String startDate,String endDate,String dwbm,String fdwbm){
        //String startDate = DateUtil.getStartDate();
        // String endDate = DateUtil.getEndDate();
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
    private void getQsData(List<String> list,String startDate,String endDate,Map resultMap,String bmid,String dwbm,String fdwbm){
        //HashMap<String, Object> resultMap = new HashMap<>();
        if(!CollectionUtils.isEmpty(list)){
            for(String str : list){
                   /* Clob cajly =(Clob)map.get("SQL");
                    String sql= OracleUtil.oracleClob2Str(cajly);
                    List<Map> resultlist = tyyhDao.getTyyhList(sql);*/
                List<Map> resultlist = (List<Map>)kgssallDataMap.get(str);
                List<Map> resultlist1 = getNewData(dwbm,fdwbm,resultlist,str);
                    for(Map<String,Object> sqlMap :resultlist1){

                        if(dwbm.equals(fdwbm) || (!dwbm.endsWith("00"))){
                            if(dwbm.equals(sqlMap.get("FDWBM"))){
                                String bq = sqlMap.get("BQ").toString();
                                String tq = sqlMap.get("TQ").toString();
                                String tb = DwmcUtil.jstb(tq,bq);
                                if("S00394".equals(str)){
                                    resultMap.put("kgss_xsss_sls",bq);
                                    resultMap.put("kgss_xsss_sltb",tb);
                                }
                                if("S00337".equals(str)){
                                    resultMap.put("kgss_xsss_bfjgclss",bq);
                                    resultMap.put("kgss_xsss_bfjgclsstb",tb);
                                }
                                if("S00349".equals(str)){
                                    resultMap.put("kgss_xsss_bffyxssxcp",bq);
                                    resultMap.put("kgss_xsss_bffyxssxcptb",tb);
                                }
                                if("S00348".equals(str)){
                                    resultMap.put("kgss_xsss_bjs",bq);
                                    resultMap.put("kgss_xsss_bjstb",tb);
                                }
                                if("S00351".equals(str)){
                                    resultMap.put("kgss_xsss_bjbffycpss",bq);
                                    resultMap.put("kgss_xsss_bjbffycpsstb",tb);
                                }
                                if("S00350".equals(str)){
                                    resultMap.put("kgss_xsss_lafc",bq);
                                    resultMap.put("kgss_xsss_lafctb",tb);
                                }
                                if("S00352".equals(str)){
                                    resultMap.put("kgss_xsss_jfctcks",bq);
                                    resultMap.put("kgss_xsss_jfctckstb",tb);
                                }
                                if("S00354".equals(str)){
                                    resultMap.put("kgss_xsss_jfcgp",bq);
                                    resultMap.put("kgss_xsss_jfcgptb",tb);
                                }
                                if("S00356".equals(str)){
                                    resultMap.put("kgss_gjpc_slxspc",bq);
                                    resultMap.put("kgss_gjpc_slxspctb",tb);
                                }
                                if("S00357".equals(str)){
                                    resultMap.put("kgss_gjpc_blgjpc",bq);
                                    resultMap.put("kgss_gjpc_blgjpctb",tb);
                                }
                                if("S00358".equals(str)){
                                    resultMap.put("kgss_gjpc_yzfpc",bq);
                                    resultMap.put("kgss_gjpc_yzfpctb",tb);
                                }
                                if("S00361".equals(str)){
                                    resultMap.put("kgss_gjsfjz_jzjs",bq);
                                    resultMap.put("kgss_gjsfjz_jzjstb",tb);
                                }
                                if("S00362".equals(str)){
                                    resultMap.put("kgss_gjsfjz_bjjs",bq);
                                    resultMap.put("kgss_gjsfjz_bjjstb",tb);
                                }
                                if("S00363".equals(str)){
                                    resultMap.put("kgss_gjsfjz_jzjffrs",bq);
                                    resultMap.put("kgss_gjsfjz_jzjffrstb",tb);
                                }
                                if("S00369".equals(str)){
                                    resultMap.put("kgss_gjsfjz_jzjffje",bq);
                                    resultMap.put("kgss_gjsfjz_jjzjffjetb",tb);
                                }
                            }
                        }else{
                            if(fdwbm.equals(sqlMap.get("FDWBM"))){
                                String bq = sqlMap.get("BQ").toString();
                                String tq = sqlMap.get("TQ").toString();
                                String tb = DwmcUtil.jstb(tq,bq);
                                if("S00394".equals(str)){
                                    resultMap.put("kgss_xsss_sls",bq);
                                    resultMap.put("kgss_xsss_sltb",tb);
                                }
                                if("S00337".equals(str)){
                                    resultMap.put("kgss_xsss_bfjgclss",bq);
                                    resultMap.put("kgss_xsss_bfjgclsstb",tb);
                                }
                                if("S00349".equals(str)){
                                    resultMap.put("kgss_xsss_bffyxssxcp",bq);
                                    resultMap.put("kgss_xsss_bffyxssxcptb",tb);
                                }
                                if("S00348".equals(str)){
                                    resultMap.put("kgss_xsss_bjs",bq);
                                    resultMap.put("kgss_xsss_bjstb",tb);
                                }
                                if("S00351".equals(str)){
                                    resultMap.put("kgss_xsss_bjbffycpss",bq);
                                    resultMap.put("kgss_xsss_bjbffycpsstb",tb);
                                }
                                if("S00350".equals(str)){
                                    resultMap.put("kgss_xsss_lafc",bq);
                                    resultMap.put("kgss_xsss_lafctb",tb);
                                }
                                if("S00352".equals(str)){
                                    resultMap.put("kgss_xsss_jfctcks",bq);
                                    resultMap.put("kgss_xsss_jfctckstb",tb);
                                }
                                if("S00354".equals(str)){
                                    resultMap.put("kgss_xsss_jfcgp",bq);
                                    resultMap.put("kgss_xsss_jfcgptb",tb);
                                }
                                if("S00356".equals(str)){
                                    resultMap.put("kgss_gjpc_slxspc",bq);
                                    resultMap.put("kgss_gjpc_slxspctb",tb);
                                }
                                if("S00357".equals(str)){
                                    resultMap.put("kgss_gjpc_blgjpc",bq);
                                    resultMap.put("kgss_gjpc_blgjpctb",tb);
                                }
                                if("S00358".equals(str)){
                                    resultMap.put("kgss_gjpc_yzfpc",bq);
                                    resultMap.put("kgss_gjpc_yzfpctb",tb);
                                }
                                if("S00361".equals(str)){
                                    resultMap.put("kgss_gjsfjz_jzjs",bq);
                                    resultMap.put("kgss_gjsfjz_jzjstb",tb);
                                }
                                if("S00362".equals(str)){
                                    resultMap.put("kgss_gjsfjz_bjjs",bq);
                                    resultMap.put("kgss_gjsfjz_bjjstb",tb);
                                }
                                if("S00363".equals(str)){
                                    resultMap.put("kgss_gjsfjz_jzjffrs",bq);
                                    resultMap.put("kgss_gjsfjz_jzjffrstb",tb);
                                }
                                if("S00369".equals(str)){
                                    resultMap.put("kgss_gjsfjz_jzjffje",bq);
                                    resultMap.put("kgss_gjsfjz_jjzjffjetb",tb);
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
    public void queryAll(List<String> list,Map<String,Object> resultMap,String startDate,String endDate,String bmid,String dwbm,String fdwbm){
        Map qsdata = new HashMap();
        List<String> dslist = new ArrayList<>();//地市
        List<String> tblist = new ArrayList<>();//同比
        List<String> pjllist = new ArrayList<>();//判处有期徒刑以上刑罚比率
        List<String> cns = new ArrayList<>();//民事生效裁判、调解书监督各地市采纳数
        List<Map> firstmap =  null;
        List<Map> secondmap = null;
        Map map = getBqsData(list,startDate,endDate,bmid,dwbm,fdwbm);
        String firstStr  ="";
        for(String str : list){
            if("S00310".equals(str)){
                firstmap = (List<Map>) map.get("S00310");//行政审判活动监督：法院采纳数
                firstStr = str;
            }
            if("S00309".equals(str)){
                secondmap = (List<Map>) map.get("S00309");//行政审判活动监督：提出检察建议
            }
            if("S00313".equals(str)){
                firstmap = (List<Map>) map.get("S00313");//行政执行活动监督：法院采纳数
                firstStr = str;
            }
            if("S00312".equals(str)){
                secondmap = (List<Map>) map.get("S00312");//行政执行活动监督：提出检察建议
            }
            if("S00316".equals(str)){
                firstmap = (List<Map>) map.get("S00316");//督促行政机关履行职责：同期采纳检察建议
                firstStr = str;
            }
            if("S00315".equals(str)){
                secondmap = (List<Map>) map.get("S00315");//督促行政机关履行职责：提出检察建议
            }
        }
        for(Map map1:firstmap ){
            for(Map map2 : secondmap){
                if((map1.get("DWBM").toString()).equals(map2.get("DWBM").toString())){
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
                    if((map1.get("FDWBM").toString().equals(map2.get("FDWBM").toString())) && "100000".equals(map1.get("FDWBM").toString()) ){

                        //督促行政机关履行职责(提出检察建议+同期采纳检察建议+采纳率)
                        if("S00316".equals(map1.get("TJBM"))){
                            resultMap.put("xz_xzjgzz_cns",bqsbq);
                            resultMap.put("xz_xzjgzz_cnstb",fztb);
                            resultMap.put("xz_xzjgzz_tcs",sjbq);
                            resultMap.put("xz_xzjgzz_tcstb",fmtb);
                            resultMap.put("xz_xzjgzz_cnl",bqbbl);
                            resultMap.put("xz_xzjgzz_cnltb",endresult);
                        }
                    }
                    if(!"370000".equals(map1.get("DWBM").toString())){
                        //行政执行活动监督各地市(采纳率)
                        if("S00313".equals(map1.get("TJBM"))){
                            String dsbm = DwmcUtil.queryDwmc(map1.get("DWBM").toString());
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
            resultMap.put("xz_xzzx_cnl",pjllist);//各地市（逮捕，起诉）率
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
    private Map  getBqsData(List<String> list,String startDate,String endDate,String bmid,String dwbm,String fdwbm){
        HashMap<String, Object> resultMap = new HashMap<>();
        if(!CollectionUtils.isEmpty(list)){
            for(String str : list){
                Map<String,Object> map = tyyhDao.querySql(bmid,dwbm ,fdwbm ,str ,startDate ,endDate );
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
    private void getDsSzAndTb(List<String> list,Map resultMap,String startDate,String endDate,String bmid,String dwbm,String fdwbm ){
        List<String> dslist = new ArrayList<>();//地市
        List<String> tblist = new ArrayList<>();//同比
        List<String> ksslist = new ArrayList<>();
        if(!CollectionUtils.isEmpty(list)){
            for(String str : list) {
                /*Clob cajly = (Clob) map.get("SQL");
                String sql = OracleUtil.oracleClob2Str(cajly);
                List<Map> resultlist = tyyhDao.getTyyhList(sql);*/
                List<Map> resultlist = (List<Map> )kgssallDataMap.get(str);
                List<Map> resultlist1 = getNewData(dwbm,fdwbm,resultlist,str);
                for (Map<String, Object> sqlMap : resultlist1) {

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
                        if(dwbm.equals(sqlMap.get("FDWBM"))|| dwbm.equals(sqlMap.get("DWBM"))){
                            if(!"379200".equals(sqlMap.get("DWBM"))){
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
                }
                    //办理刑事申诉案件工作：各地办结情况
                    if("S00348".equals(str)){
                        resultMap.put("kgss_xsss_bjds",dslist);
                        resultMap.put("kgss_xsss_bjtb",tblist);
                        resultMap.put("kgss_xsss_dsbjs",ksslist);
                    }
                    //经复查改判
                    if("S00351".equals(str)){
                        resultMap.put("kgss_xsss_jfcgpds",dslist);
                        resultMap.put("kgss_xsss_dsjfcgptb",tblist);
                        resultMap.put("kgss_xsss_jfcgpjs",ksslist);
                    }
                    //各地市办结司法救助
                    if("S00362".equals(str)){
                        resultMap.put("kgss_gjsfjz_bjsfjzds",dslist);
                        resultMap.put("kgss_gjsfjz_bjsfjztb",tblist);
                        resultMap.put("kgss_gjsfjz_bjsfjzjs",ksslist);
                    }
                }
            }
        }
    }
