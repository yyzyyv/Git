package com.bmsoft.analysis.sdAnalysisserver.service.impl;

import com.bmsoft.analysis.sdAnalysisserver.mapper.TyyhDao;
import com.bmsoft.analysis.sdAnalysisserver.mapper.tsfxScdb194Dao;
import com.bmsoft.analysis.sdAnalysisserver.service.TsfxMsService;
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
public class TsfxMsServiceImpl implements TsfxMsService {
    @Autowired
    private tsfxScdb194Dao testDao;

    @Autowired
    private TyyhDao tyyhDao;

    volatile Map<String,Object> msallDataMap = new HashMap<>();

    List<Map<String,Object>> allList = new ArrayList<>();
    @Override
    public Map<String, Object> mssxcptj() {
        return null;
    }

    @Override
    public Map<String, Object> zsjcjy() {
        return null;
    }

    @Override
    public Map<String, Object> tcks() {
        return null;
    }

    @Override
    public Map<String, Object> mssphdjd() {
        return null;
    }

    @Override
    public Map<String, Object> mszxhdjd() {
        return null;
    }

    @Override
    public Map<String, Object> mszcqs() {
        return null;
    }

    @Override
    public Map<String, Object> xjssjd() {
        return null;
    }

    @Override
    public Map<String, Object> yxfgjjfz() {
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
   public Map<String, Object> queryMsAll(String bmId,String dwbm,String fdwbm,String type,String startDate,String endDate) {
        //查询配置表数据
        List<Map<String, Object>> pzList = tyyhDao.queryPzb(bmId,"05");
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
            msallDataMap.put(map.get("SQLPZBM").toString(),newlist);
        }


        Map<String,Object> resultMap = new HashMap<>();

        List<String> list = new ArrayList<>();
        list.add("S00271");//民事生效裁判、调解书监督受理数
        //查询当前年份截至到今天的相应数据的数值和同比（民事生效裁判、调解书监督受理数）
        getQsData(bmId,dwbm,fdwbm,list,startDate,endDate,resultMap);
        //查询民事生效裁判、调解书监督中提出抗诉、法院采纳、采纳率以及各地市的采纳率
       List<String> list2 = new ArrayList<>();
       list2.add("S00272");//提出抗诉数
       list2.add("S00273");//法院采纳
       queryAll(bmId,dwbm,fdwbm,list2,resultMap,startDate,endDate);

        //各地提出再审检察建议情况
       List<String> list3= new ArrayList<>();
       list3.add("S00275");//提出抗诉数
       list3.add("S00274");//法院采纳
       queryAll(bmId,dwbm,fdwbm,list3,resultMap,startDate,endDate);
       List<Map<String,Object>> resultList = new ArrayList<>();
       jsZmBt(bmId,dwbm,fdwbm,"S00272","04",resultList,startDate,endDate);
       resultMap.put("tcksflgxqk",resultList);//提出抗诉涉案法律关系情况
       resultList = new ArrayList<>();
       jsZmBt(bmId,dwbm,fdwbm,"S00278","04",resultList,startDate,endDate);
       resultMap.put("tckslyfx",resultList);//提出抗诉的法定理由分析
       resultList = new ArrayList<>();
       jsZmBt(bmId,dwbm,fdwbm,"S00275","04",resultList,startDate,endDate);
       resultMap.put("zsjcjyflfx",resultList);//再审检察建议涉案法律分析
       resultList = new ArrayList<>();
       jsZmBt(bmId,dwbm,fdwbm,"S00279","04",resultList,startDate,endDate);
       resultMap.put("zsjcjyfdly",resultList);//再审检察建议法定理由

       //各地提出抗诉
       List<String> list4= new ArrayList<>();
       list4.add("S00278");//抗诉件数
       getDsSzAndTb(bmId,dwbm,fdwbm,list4,resultMap,startDate,endDate);
       //民事审判活动监督(受理+结案)
       List<String> list5= new ArrayList<>();
       list5.add("S00280");//受理数
       list5.add("S00281");//结案数
       getQsData(bmId,dwbm,fdwbm,list5,startDate,endDate,resultMap);
       //民事审判活动监督(提出检察建议数+采纳数+采纳率 + 各地市采纳率)
       List<String> list6= new ArrayList<>();
       list6.add("S00282");//提出检察建议数
       list6.add("S00283");//法院采纳数
       queryAll(bmId,dwbm,fdwbm,list6,resultMap,startDate,endDate);
       //民事执行活动监督(受理+结案)
       List<String> list7= new ArrayList<>();
       list7.add("S00284");//受理数
       list7.add("S00285");//结案数
       getQsData(bmId,dwbm,fdwbm,list7,startDate,endDate,resultMap);
       //民事执行活动监督(提出检察建议数+采纳数+采纳率 + 各地市采纳率)
       List<String> list8= new ArrayList<>();
       list8.add("S00286");//提出检察建议数
       list8.add("S00287");//法院采纳数
       queryAll(bmId,dwbm,fdwbm,list8,resultMap,startDate,endDate);
       //提出检察建议情况
       resultList = new ArrayList<>();
       jsZmBt(bmId,dwbm,fdwbm,"S00320","04",resultList,startDate,endDate);
       resultMap.put("tcjcjyqk",resultList);
       //民事支持起诉工作(受理数+同比)
       List<String> list9 = new ArrayList<>();
       list9.add("S00288");//民事支持起诉工作受理数
       getQsData(bmId,dwbm,fdwbm,list9,startDate,endDate,resultMap);

       //民事支持起诉工作(支持起诉+占审结率+各地市审结率)
       List<String> list10= new ArrayList<>();
       list10.add("S00289");//支持起诉数
       list10.add("S00290");//审结数
       queryAll(bmId,dwbm,fdwbm,list10,resultMap,startDate,endDate);
       //涉案法律关系情况
       resultList = new ArrayList<>();
       jsZmBt(bmId,dwbm,fdwbm,"S00288","04",resultList,startDate,endDate);
       resultMap.put("ms_saflgxqk",resultList);

        //涉案法律关系情况
       resultList = new ArrayList<>();
       jsZmBt(bmId,dwbm,fdwbm,"S00292","04",resultList,startDate,endDate);
       resultMap.put("xj_saflgxqk",resultList);
       //虚假诉讼监督(民事生效裁判、调解书提出抗诉案件涉及虚假诉讼+民事执行活动监督提出检察建议涉及虚假诉讼+各地市虚假诉讼案件监督情况)
        List<String> list12= new ArrayList<>();
        list12.add("S00291");//案件数
        list12.add("S00292");//民事生效裁判、调解书提出抗诉案件涉及虚假诉讼
        list12.add("S00296");//民事执行活动监督提出检察建议涉及虚假诉讼
        getQsData(bmId,dwbm,fdwbm,list12,startDate,endDate,resultMap);
        //获取各地市虚假诉讼监督案件数
        List<String> list13= new ArrayList<>();
        list13.add("S00291");
        getDsSzAndTb(bmId,dwbm,fdwbm,list13,resultMap,startDate,endDate);
       //影响非公经济发展案件监督
        List<String> list14= new ArrayList<>();
        list14.add("S00297");
        getDsSzAndTb(bmId,dwbm,fdwbm,list14,resultMap,startDate,endDate);
        resultMap.put("type",type);
         return resultMap;
    }
    /**
     * 计算饼图 罪名  身份  客体
     *
     */
    public void jsZmBt(String bmId,String dwbm,String fdwbm,String type,String lx,List<Map<String,Object>> ktfxList,String startDate,String endDate){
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
            String mc = (String) map.get("MC");
            String dm = "";
            if (null == map.get("DM")){
                dm = dmsb.toString();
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
                    List<Map> resultlist = (List<Map>)msallDataMap.get(str);
                    List<Map> resultlist1 = getNewData(dwbm,fdwbm,resultlist,str);
                    for(Map<String,Object> sqlMap :resultlist1){

                        if(dwbm.equals(fdwbm) || (!dwbm.endsWith("00"))){
                            if(dwbm.equals(sqlMap.get("FDWBM"))){
                                String bq = sqlMap.get("BQ").toString();
                                String tq = sqlMap.get("TQ").toString();
                                String tb = DwmcUtil.jstb(tq,bq);
                                if("S00271".equals(str)){
                                    resultMap.put("ms_mssx_sls",bq);
                                    resultMap.put("ms_mssx_sltb",tb);
                                }
                                if("S00280".equals(str)){
                                    resultMap.put("ms_mssp_sls",bq);
                                    resultMap.put("ms_mssp_sltb",tb);
                                }
                                if("S00281".equals(str)){
                                    resultMap.put("ms_mssp_jas",bq);
                                    resultMap.put("ms_mssp_jatb",tb);
                                }
                                if("S00284".equals(str)){
                                    resultMap.put("ms_mszx_sls",bq);
                                    resultMap.put("ms_mszx_sltb",tb);
                                }
                                if("S00285".equals(str)){
                                    resultMap.put("ms_mszx_jas",bq);
                                    resultMap.put("ms_mszx_jatb",tb);
                                }
                                if("S00288".equals(str)){
                                    resultMap.put("ms_msqs_sls",bq);
                                    resultMap.put("ms_msqs_slstb",tb);
                                }
                                //虚假诉讼监督案件数
                                if("S00291".equals(str)){
                                    resultMap.put("ms_xjss_ajs",bq);
                                    resultMap.put("ms_xjss_ajstb",tb);
                                }
                                //民事生效裁判、调解书提出抗诉案件涉及虚假诉讼
                                if("S00292".equals(str)){
                                    resultMap.put("ms_xjss_mssxajs",bq);
                                    resultMap.put("ms_xjss_mssxajstb",tb);
                                }
                                // 民事执行活动监督提出检察建议涉及虚假诉讼
                                if("S00296".equals(str)){
                                    resultMap.put("ms_xjss_mszxajs",bq);
                                    resultMap.put("ms_xjss_mszxajstb",tb);
                                }
                            }
                        }else{
                            if(fdwbm.equals(sqlMap.get("FDWBM"))){
                                String bq = sqlMap.get("BQ").toString();
                                String tq = sqlMap.get("TQ").toString();
                                String tb = DwmcUtil.jstb(tq,bq);
                                if("S00271".equals(str)){
                                    resultMap.put("ms_mssx_sls",bq);
                                    resultMap.put("ms_mssx_sltb",tb);
                                }
                                if("S00280".equals(str)){
                                    resultMap.put("ms_mssp_sls",bq);
                                    resultMap.put("ms_mssp_sltb",tb);
                                }
                                if("S00281".equals(str)){
                                    resultMap.put("ms_mssp_jas",bq);
                                    resultMap.put("ms_mssp_jatb",tb);
                                }
                                if("S00284".equals(str)){
                                    resultMap.put("ms_mszx_sls",bq);
                                    resultMap.put("ms_mszx_sltb",tb);
                                }
                                if("S00285".equals(str)){
                                    resultMap.put("ms_mszx_jas",bq);
                                    resultMap.put("ms_mszx_jatb",tb);
                                }
                                if("S00288".equals(str)){
                                    resultMap.put("ms_msqs_sls",bq);
                                    resultMap.put("ms_msqs_slstb",tb);
                                }
                                //虚假诉讼监督案件数
                                if("S00291".equals(str)){
                                    resultMap.put("ms_xjss_ajs",bq);
                                    resultMap.put("ms_xjss_ajstb",tb);
                                }
                                //民事生效裁判、调解书提出抗诉案件涉及虚假诉讼
                                if("S00292".equals(str)){
                                    resultMap.put("ms_xjss_mssxajs",bq);
                                    resultMap.put("ms_xjss_mssxajstb",tb);
                                }
                                // 民事执行活动监督提出检察建议涉及虚假诉讼
                                if("S00296".equals(str)){
                                    resultMap.put("ms_xjss_mszxajs",bq);
                                    resultMap.put("ms_xjss_mszxajstb",tb);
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
    public void queryAll(String bmId,String dwbm,String fdwbm,List<String> list,Map<String,Object> resultMap,String startDate,String endDate) {
        Map qsdata = new HashMap();
        List<String> dslist = new ArrayList<>();//地市
        List<String> tblist = new ArrayList<>();//同比
        List<String> pjllist = new ArrayList<>();//判处有期徒刑以上刑罚比率
        List<String> cns = new ArrayList<>();//民事生效裁判、调解书监督各地市采纳数
        List<Map> firstmap = new ArrayList<Map>();
        List<Map> newfirstmap = new ArrayList<Map>();
        List<Map> secondmap = new ArrayList<Map>();
        List<Map> newsecondmap = new ArrayList<Map>();
        //Map map = getBqsData(bmId,dwbm,fdwbm,list,startDate,endDate);
        String firstStr = "";
        for (String str : list) {
            if ("S00273".equals(str)) {
                firstmap = (List<Map>) msallDataMap.get("S00273");//法院采纳数
                newfirstmap = getNewData(dwbm, fdwbm, firstmap, "S00273");
                firstStr = str;
            }
            if ("S00272".equals(str)) {
                secondmap = (List<Map>) msallDataMap.get("S00272");//提出抗诉数
                newsecondmap = getNewData(dwbm, fdwbm, secondmap, "S00272");
            }
            if ("S00274".equals(str)) {
                firstmap = (List<Map>) msallDataMap.get("S00274");//法院采纳数
                newfirstmap = getNewData(dwbm, fdwbm, firstmap, "S00274");
                firstStr = str;
            }
            if ("S00275".equals(str)) {
                secondmap = (List<Map>) msallDataMap.get("S00275");//提出抗诉数
                newsecondmap = getNewData(dwbm, fdwbm, secondmap, "S00275");
            }
            if ("S00283".equals(str)) {
                firstmap = (List<Map>) msallDataMap.get("S00283");//法院采纳数
                newfirstmap = getNewData(dwbm, fdwbm, firstmap, "S00283");
                firstStr = str;
            }
            if ("S00282".equals(str)) {
                secondmap = (List<Map>) msallDataMap.get("S00282");//
                newsecondmap = getNewData(dwbm, fdwbm, secondmap, "S00282");
            }
            if ("S00284".equals(str)) {
                secondmap = (List<Map>) msallDataMap.get("S00284");//提出抗诉数
                newsecondmap = getNewData(dwbm, fdwbm, secondmap, "S00284");
            }
            if ("S00287".equals(str)) {
                firstmap = (List<Map>) msallDataMap.get("S00287");//法院采纳数
                newfirstmap = getNewData(dwbm, fdwbm, firstmap, "S00287");
                firstStr = str;
            }
            if ("S00286".equals(str)) {
                secondmap = (List<Map>) msallDataMap.get("S00286");//提出抗诉数
                newsecondmap = getNewData(dwbm, fdwbm, secondmap, "S00286");
            }
            if ("S00289".equals(str)) {
                firstmap = (List<Map>) msallDataMap.get("S00289");//法院采纳数
                newfirstmap = getNewData(dwbm, fdwbm, firstmap, "S00289");
                firstStr = str;
            }
            if ("S00290".equals(str)) {
                secondmap = (List<Map>) msallDataMap.get("S00290");//
                newsecondmap = getNewData(dwbm, fdwbm, secondmap, "S00290");
            }
        }
        for (Map map1 : newfirstmap) {
            for (Map map2 : newsecondmap) {
                if ((map1.get("DWBM").toString()).equals(map2.get("DWBM").toString()) && (map1.get("FDWBM").toString()).equals(map2.get("FDWBM").toString())) {
                    String bqsbq = map1.get("BQ").toString();//分子本期
                    String bqstq = map1.get("TQ").toString();//分子同期
                    String sjbq = map2.get("BQ").toString();//分母本期
                    String sjtq = map2.get("TQ").toString();//分母同期
                    String fztb = DwmcUtil.jstb(bqstq, bqsbq);//分子同比
                    String fmtb = DwmcUtil.jstb(sjtq, sjbq);//分母同比
                    //占比率 = 分子本期/分母本期
                    String bqbbl = DwmcUtil.jszb(sjbq, bqsbq);
                    //比去年同期高（低）的百分比数
                    double tqbbldb = DwmcUtil.jsbfd(sjtq, bqstq);//同期率
                    double bqbbldb = DwmcUtil.jsbfd(sjbq, bqsbq);//本期率
                    double result = bqbbldb - tqbbldb;
                    double result1 = (double) Math.round(result * 1000) / 1000 * 100;
                    String endresult = String.valueOf((double) Math.round(result1 * 1000) / 1000);

                    if (dwbm.endsWith("00")) {
                        if (!(fdwbm.equals(dwbm))) {
                            if (fdwbm.equals(map1.get("FDWBM").toString())) {
                                if ("S00273".equals(map1.get("TJBM"))) {
                                    resultMap.put("ms_mssx_fycn", bqsbq);
                                    //resultMap.put("ms_mssx_fycntb",fztb);
                                    resultMap.put("ms_mssx_tcks", sjbq);
                                    resultMap.put("ms_mssx_cnl", bqbbl);
                                    resultMap.put("ms_mssx_tckstb", fmtb);
                                }
                                if ("S00274".equals(map1.get("TJBM"))) {
                                    resultMap.put("ms_zsjc_tcs", sjbq);
                                    resultMap.put("ms_zsjc_tcstb", fmtb);
                                    resultMap.put("ms_zsjc_cns", bqsbq);
                                    resultMap.put("ms_zsjc_cnstb", fztb);
                                    resultMap.put("ms_zsjc_cnl", bqbbl);
                                    resultMap.put("ms_zsjc_cnltb", endresult);
                                }
                                if ("S00283".equals(map1.get("TJBM"))) {
                                    resultMap.put("ms_mssp_tcs", sjbq);
                                    resultMap.put("ms_mssp_tcstb", fmtb);
                                    resultMap.put("ms_mssp_cns", bqsbq);
                                    resultMap.put("ms_mssp_cnstb", fztb);
                                    resultMap.put("ms_mssp_cnl", bqbbl);
                                    resultMap.put("ms_mssp_cnltb", endresult);

                                    //resultMap.put("ms_zsjc_cnltb",fmtb);
                                }
                                if ("S00287".equals(map1.get("TJBM"))) {
                                    resultMap.put("ms_mszx_tcs", sjbq);
                                    resultMap.put("ms_mszx_tcstb", fmtb);
                                    resultMap.put("ms_mszx_cns", bqsbq);
                                    resultMap.put("ms_mszx_cnstb", fztb);
                                    resultMap.put("ms_mszx_cnl", bqbbl);
                                    resultMap.put("ms_mszx_cnltb", endresult);

                                }
                                if ("S00289".equals(map1.get("TJBM"))) {
                                    resultMap.put("ms_msqs_qss", sjbq);
                                    resultMap.put("ms_msqs_qsstb", fmtb);
                                    resultMap.put("ms_msqs_sjl", bqbbl);
                                    //resultMap.put("ms_mszx_cnltb",endresult);

                                }
                            }
                        } else {
                            if (dwbm.equals(map1.get("FDWBM").toString())) {
                                if ("S00273".equals(map1.get("TJBM"))) {
                                    resultMap.put("ms_mssx_fycn", bqsbq);
                                    //resultMap.put("ms_mssx_fycntb",fztb);
                                    resultMap.put("ms_mssx_tcks", sjbq);
                                    resultMap.put("ms_mssx_cnl", bqbbl);
                                    resultMap.put("ms_mssx_tckstb", fmtb);
                                }
                                if ("S00274".equals(map1.get("TJBM"))) {
                                    resultMap.put("ms_zsjc_tcs", sjbq);
                                    resultMap.put("ms_zsjc_tcstb", fmtb);
                                    resultMap.put("ms_zsjc_cns", bqsbq);
                                    resultMap.put("ms_zsjc_cnstb", fztb);
                                    resultMap.put("ms_zsjc_cnl", bqbbl);
                                    resultMap.put("ms_zsjc_cnltb", endresult);
                                }
                                if ("S00283".equals(map1.get("TJBM"))) {
                                    resultMap.put("ms_mssp_tcs", sjbq);
                                    resultMap.put("ms_mssp_tcstb", fmtb);
                                    resultMap.put("ms_mssp_cns", bqsbq);
                                    resultMap.put("ms_mssp_cnstb", fztb);
                                    resultMap.put("ms_mssp_cnl", bqbbl);
                                    resultMap.put("ms_mssp_cnltb", endresult);

                                    //resultMap.put("ms_zsjc_cnltb",fmtb);
                                }
                                if ("S00287".equals(map1.get("TJBM"))) {
                                    resultMap.put("ms_mszx_tcs", sjbq);
                                    resultMap.put("ms_mszx_tcstb", fmtb);
                                    resultMap.put("ms_mszx_cns", bqsbq);
                                    resultMap.put("ms_mszx_cnstb", fztb);
                                    resultMap.put("ms_mszx_cnl", bqbbl);
                                    resultMap.put("ms_mszx_cnltb", endresult);

                                }
                                if ("S00289".equals(map1.get("TJBM"))) {
                                    resultMap.put("ms_msqs_qss", sjbq);
                                    resultMap.put("ms_msqs_qsstb", fmtb);
                                    resultMap.put("ms_msqs_sjl", bqbbl);
                                    //resultMap.put("ms_mszx_cnltb",endresult);

                                }
                            }
                        }
                    } else {
                        if ("S00273".equals(map1.get("TJBM"))) {
                            resultMap.put("ms_mssx_fycn", bqsbq);
                            //resultMap.put("ms_mssx_fycntb",fztb);
                            resultMap.put("ms_mssx_tcks", sjbq);
                            resultMap.put("ms_mssx_cnl", bqbbl);
                            resultMap.put("ms_mssx_tckstb", fmtb);
                        }
                        if ("S00274".equals(map1.get("TJBM"))) {
                            resultMap.put("ms_zsjc_tcs", sjbq);
                            resultMap.put("ms_zsjc_tcstb", fmtb);
                            resultMap.put("ms_zsjc_cns", bqsbq);
                            resultMap.put("ms_zsjc_cnstb", fztb);
                            resultMap.put("ms_zsjc_cnl", bqbbl);
                            resultMap.put("ms_zsjc_cnltb", endresult);
                        }
                        if ("S00283".equals(map1.get("TJBM"))) {
                            resultMap.put("ms_mssp_tcs", sjbq);
                            resultMap.put("ms_mssp_tcstb", fmtb);
                            resultMap.put("ms_mssp_cns", bqsbq);
                            resultMap.put("ms_mssp_cnstb", fztb);
                            resultMap.put("ms_mssp_cnl", bqbbl);
                            resultMap.put("ms_mssp_cnltb", endresult);

                            //resultMap.put("ms_zsjc_cnltb",fmtb);
                        }
                        if ("S00287".equals(map1.get("TJBM"))) {
                            resultMap.put("ms_mszx_tcs", sjbq);
                            resultMap.put("ms_mszx_tcstb", fmtb);
                            resultMap.put("ms_mszx_cns", bqsbq);
                            resultMap.put("ms_mszx_cnstb", fztb);
                            resultMap.put("ms_mszx_cnl", bqbbl);
                            resultMap.put("ms_mszx_cnltb", endresult);

                        }
                        if ("S00289".equals(map1.get("TJBM"))) {
                            resultMap.put("ms_msqs_qss", sjbq);
                            resultMap.put("ms_msqs_qsstb", fmtb);
                            resultMap.put("ms_msqs_sjl", bqbbl);
                            //resultMap.put("ms_mszx_cnltb",endresult);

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
                        //民事生效裁判、调解书监督各地市采纳数以及采纳率
                        if ("S00273".equals(map1.get("TJBM"))) {
                            //String dsbm = DwmcUtil.queryDwmc(map1.get("DWBM").toString());
                            dslist.add(dsbm);//地市i编码
                            cns.add(bqsbq);//采纳数
                            pjllist.add(bqbbl);//采纳率
                        }
                        if ("S00274".equals(map1.get("TJBM"))) {
                            //String dsbm = DwmcUtil.queryDwmc(map1.get("DWBM").toString());
                            dslist.add(dsbm);//地市i编码
                            cns.add(bqsbq);//采纳数
                            pjllist.add(bqbbl);//采纳率
                        }
                        if ("S00283".equals(map1.get("TJBM"))) {
                            // String dsbm = DwmcUtil.queryDwmc(map1.get("DWBM").toString());
                            dslist.add(dsbm);//地市i编码
                            //cns.add(bqsbq);//采纳数
                            pjllist.add(bqbbl);//采纳率
                        }
                        if ("S00287".equals(map1.get("TJBM"))) {
                            //String dsbm = DwmcUtil.queryDwmc(map1.get("DWBM").toString());
                            dslist.add(dsbm);//地市i编码
                            //cns.add(bqsbq);//采纳数
                            pjllist.add(bqbbl);//采纳率
                        }
                        if ("S00289".equals(map1.get("TJBM"))) {
                            //String dsbm = DwmcUtil.queryDwmc(map1.get("DWBM").toString());
                            dslist.add(dsbm);//地市i编码
                            //cns.add(bqsbq);//采纳数
                            pjllist.add(bqbbl);//采纳率
                        }
                    }
                }
            }
        }
        if ("S00273".equals(firstStr)) {
            resultMap.put("ms_mssx_dsbm", dslist);//地市编码
            resultMap.put("ms_mssx_dscnl", pjllist);//各地市（逮捕，起诉）率
            resultMap.put("ms_mssx_dscns", cns);//各地市采纳数集合
        }
        if ("S00274".equals(firstStr)) {
            resultMap.put("ms_zsjc_dsbm", dslist);//地市编码
            resultMap.put("ms_zsjc_dscnl", pjllist);//各地市（逮捕，起诉）率
            resultMap.put("ms_zsjc_dscns", cns);//各地市采纳数集合
        }
        if ("S00283".equals(firstStr)) {
            resultMap.put("ms_mssp_dsbm", dslist);//地市编码
            resultMap.put("ms_mssp_dscnl", pjllist);//各地市（逮捕，起诉）率
            //resultMap.put("ms_mssp_cns",cns);//各地市采纳数集合
        }
        if ("S00287".equals(firstStr)) {
            resultMap.put("ms_mszx_dsbm", dslist);//地市编码
            resultMap.put("ms_mszx_dscnl", pjllist);//各地市（逮捕，起诉）率
            //resultMap.put("ms_mssp_cns",cns);//各地市采纳数集合
        }
        if ("S00289".equals(firstStr)) {
            resultMap.put("ms_msqs_dsbm", dslist);//地市编码
            resultMap.put("ms_msqs_dssjl", pjllist);//各地市（逮捕，起诉）率
            //resultMap.put("ms_mssp_cns",cns);//各地市采纳数集合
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
                Map<String,Object> map = tyyhDao.querySql("06",dwbm,fdwbm,str,startDate,endDate);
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
                    List<Map> resultlist = (List<Map>)msallDataMap.get(str);
                    List<Map> resultlist1 = getNewData(dwbm,fdwbm,resultlist,str);
                    for(Map<String,Object> sqlMap :resultlist1){
                        if(dwbm.equals(fdwbm) || (!dwbm.endsWith("00"))){
                            if(dwbm.equals(sqlMap.get("FDWBM"))){
                                String bq = sqlMap.get("BQ").toString();
                                String tq = sqlMap.get("TQ").toString();
                                String tb = DwmcUtil.jstb(tq,bq);
                                //String dsbm = DwmcUtil.queryDwmc(sqlMap.get("DWBM").toString());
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
                                    //String dsbm = DwmcUtil.queryDwmc(sqlMap.get("DWBM").toString());
                                    String dsbm = testDao.queryDwmc(sqlMap.get("DWBM").toString(),sqlMap.get("FDWBM").toString()).get("DWMC").toString();
                                    dslist.add(dsbm);
                                    tblist.add(tb);
                                    ksslist.add(bq);
                                }
                            }
                        }
                    }
                    //各地抗诉情况
                    if("S00278".equals(str)){
                        resultMap.put("ms_msks_dsbm",dslist);
                        resultMap.put("ms_msks_kstb",tblist);
                        resultMap.put("ms_msks_ks",ksslist);

                    }
                    //各地虚假诉讼情况
                    if("S00291".equals(str)){
                        resultMap.put("ms_xjss_dsbm",dslist);
                        resultMap.put("ms_xjss_dstb",tblist);
                        resultMap.put("ms_xjss_dsajs",ksslist);
                    }
                    //各地虚假诉讼情况
                    if("S00297".equals(str)){
                        resultMap.put("ms_fgjj_dsbm",dslist);
                        resultMap.put("ms_fgjj_dstb",tblist);
                        resultMap.put("ms_fgjj_dsajs",ksslist);
                    }
                }


        }
    }
}
