package com.bmsoft.analysis.sdAnalysisserver.controller;

import com.alibaba.fastjson.JSONObject;
import com.bmsoft.analysis.common.annotations.PageHelperAnn;
import com.bmsoft.analysis.common.context.ServletContext;
import com.bmsoft.analysis.common.controller.BaseController;
import com.bmsoft.analysis.common.model.BasicResponse;
import com.bmsoft.analysis.sdAnalysisserver.mapper.TyyhDao;
import com.bmsoft.analysis.utils.OracleUtil;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;

import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import java.sql.Clob;
import java.util.*;
import java.util.regex.Pattern;

@RestController
@RequestMapping("caseTable")
@CrossOrigin("*")
public class TsfxCaseTableController extends BaseController {

    @Autowired
    private TyyhDao tyyhDao;

    private final static String PAGE_SIZE = "limit";//每页大小
    private final static String PAGE_NUM = "page";//当前页码


    @RequestMapping("caseTableList")
    @ResponseBody
    public BasicResponse caseTableList(String bmId, String dwbm, String fdwbm, String type, String startDate, String endDate,
                                       String dm, String lx, String bmsah, String xyr, String jcg, String orderCol) {
        if("01".equals(bmId) || "02".equals(bmId) || "03".equals(bmId) || "04".equals(bmId)){
            //针对与不批捕复议复核的特殊处理
            if("S00089,S00086".equals(type)){
                type = "S0011,S0008";
            }else if("S00088,S00091".equals(type)){
                type = "S0010,S0013";
            }else if("S00107,S00104".equals(type)){
                type = "S0029,S0026";
            }
            else{
            List<Map<String, Object>> maps = tyyhDao.queryTjbmMapper();
            for(Map<String, Object> map : maps){
                String prebm = map.get("PRETJBM").toString();
                String nowbm = map.get("NOWTJBM").toString();
                if(type.equals(nowbm)){
                   type = prebm;
                }
            }
        }}
        if (StringUtils.isEmpty(dwbm)){
            dwbm = "370000";
        }
        if (StringUtils.isEmpty(fdwbm)){
            fdwbm = "100000";
        }
        Map<String,Object> resultMap = new HashMap<>();
        String pageNum  = ServletContext.getRequest().getParameter(PAGE_NUM);//当前页码
        String pageSize = ServletContext.getRequest().getParameter(PAGE_SIZE);//每页大小
        int pNum  = Integer.parseInt(pageNum);
        int pSize = Integer.parseInt(pageSize);
//        int pageIndex = (pNum -1)*pSize;
//        int pageEnd = pNum*pSize;
        Map<String,String> parmMap = new HashMap<>();
        parmMap.put("bmid",bmId);
        parmMap.put("dwbm",dwbm);
        parmMap.put("fdwbm",fdwbm);
        if (StringUtils.isEmpty(dm)){
            dm = "";
        }
        if (StringUtils.isEmpty(lx)){
            lx = "";
        }
        String qt = "";
        //如果是民事页面，由于dm之自带逗号，所以通过判断是否是以逗号结尾来判断是否为其它
        if ("06".equals(bmId)){
            if (dm.endsWith(",")){
                dm = dm.substring(0,dm.length()-1);
                qt = "1";
            }
        }else {
            if (dm.contains(",")){
                qt = "1";
            }
        }
        parmMap.put("dm",dm);
        parmMap.put("lx",lx);
        parmMap.put("qt",qt);
        parmMap.put("startDate",startDate);
        parmMap.put("endDate",endDate);
        String sql ="";
        //针对与不批捕复议复核的特殊处理(逮捕)
        if("S00089,S00086".equals(type) || "S0010,S0013".equals(type) || "S00088,S00091".equals(type) || "S0011,S0008".equals(type)){
            sql = queryNewSqlForFyfh(type,parmMap);
        }else
            //针对与不批捕复议复核的特殊处理(起诉)
        if("S00107,S00104".equals(type) || "S0029,S0026".equals(type)){
            sql = queryNewSqlForFyfh(type,parmMap);
        }else{
            parmMap.put("bmdm",type);
            Map<String, Object> detailSql = tyyhDao.queryDetailSql(parmMap);
            sql = OracleUtil.oracleClob2Str((Clob) detailSql.get("SQL"));
        }

        Page<Object> page = PageHelper.startPage(pNum, pSize);
//        String countSql = "select count(*) from ("+sql+ ")";
//        Integer count = tyyhDao.queryTableCount(countSql);
        sql = "select * from ("+sql+") p where 1=1 ";
        StringBuffer sb = new StringBuffer(sql);
        if(StringUtils.isNotBlank(xyr)){
            sb.append(" and p.嫌疑人姓名 like '%").append(xyr).append("%'");
        }
        if(StringUtils.isNotBlank(bmsah)){
            sb.append(" and p.部门受案号 like '%").append(bmsah).append("%'");
        }
        if(StringUtils.isNotBlank(jcg)){
            sb.append(" and p.承办人 like '%").append(jcg).append("%'");
        }
        if(StringUtils.isNotBlank(orderCol)){
            if ("受理日期".equals(orderCol)){
                sb.append(" order by p.受理日期 desc ");
            }else if ("审结日期".equals(orderCol)){
                sb.append(" order by p.审结日期 desc ");
            }
        }
        List<Map<String, Object>> dataList = tyyhDao.queryCaseTable(sb.toString());
        resultMap.put("data", dataList);
        resultMap.put("count",page.getTotal());
        resultMap.put("code",0);
        resultMap.put("msg","");
        return toResponseSuccess(resultMap);
    }

    @RequestMapping("caseXyrTableList")
    @PageHelperAnn
    @ResponseBody
    public JSONObject caseXyrTableList() {
        JSONObject jo = new JSONObject();
        List<Map<String, Object>> dataList = tyyhDao.queryXyrCaseTable();
        jo.put("data", dataList);
        return jo;
    }

    @RequestMapping("queryCol")
    @ResponseBody
    public String queryCol(String bmId, String dwbm, String fdwbm, String type, String startDate, String endDate,String lx,String dm) {
        if("01".equals(bmId) || "02".equals(bmId) || "03".equals(bmId) || "04".equals(bmId)){
            if("S00089,S00086".equals(type)){
                type = "S0011";
            }else if("S00088,S00091".equals(type)){
                type = "S0010";
            }else if("S00107,S00104".equals(type)){
                type = "S0029";
            }else{
                List<Map<String, Object>> maps = tyyhDao.queryTjbmMapper();
                for(Map<String, Object> map : maps){
                    String prebm = map.get("PRETJBM").toString();
                    String nowbm = map.get("NOWTJBM").toString();
                    if(type.equals(nowbm)){
                        type = prebm;
                    }
                }
            }

        }else{
            if("S00089,S00086".equals(type)){
                type = "S00089";
            }else if("S00088,S00091".equals(type)){
                type = "S00088";
            }else if("S00107,S00104".equals(type)){
                type = "S00107";
            }
        }
        if (StringUtils.isEmpty(dwbm)){
            dwbm = "370000";
        }
        if (StringUtils.isEmpty(fdwbm)){
            fdwbm = "100000";
        }
        Map<String,String> parmMap = new HashMap<>();
        parmMap.put("bmid",bmId);
        parmMap.put("dwbm",dwbm);
        parmMap.put("fdwbm",fdwbm);
        if (StringUtils.isEmpty(dm)){
            dm = "";
        }
        if (StringUtils.isEmpty(lx)){
            lx = "";
        }
        String qt = "";
        //如果是民事页面，由于dm之自带逗号，所以通过判断是否是以逗号结尾来判断是否为其它
        if ("06".equals(bmId)){
            if (dm.endsWith(",")){
                dm = dm.substring(0,dm.length()-1);
                qt = "1";
            }
        }else {
            if (dm.contains(",")){
                qt = "1";
            }
        }
        parmMap.put("dm",dm);
        parmMap.put("lx",lx);
        parmMap.put("qt",qt);
        parmMap.put("startDate",startDate);
        parmMap.put("endDate",endDate);
        //针对与不批捕复议复核的特殊处理(逮捕)
        parmMap.put("bmdm",type);
        Map<String, Object> detailSql = tyyhDao.queryDetailSql(parmMap);
        String sql = OracleUtil.oracleClob2Str((Clob) detailSql.get("SQL"));
        sql = "select rownum,t.* from ("+sql+" ) t where rownum =1";
        List<Map<String, Object>> dataList = tyyhDao.queryCaseTable(sql);
        List<Map<String, String>> colList = new ArrayList<>();
        if (CollectionUtils.isEmpty(dataList)){
            return JSONObject.toJSONString(colList);
        }
        Map<String, String> firstColMap = new HashMap<>();
        firstColMap.put("field", "zizeng");
        firstColMap.put("title", "序号");
        firstColMap.put("templet", "#zizeng");
        firstColMap.put("width","5%");
        colList.add(firstColMap);
        Set<String> strings = dataList.get(0).keySet();
       // List<String> collect = strings.stream().sorted().collect(Collectors.toList());
        for (String key : strings) {
            String regex = ".*[a-zA-z]+.*";
            if(Pattern.compile(regex).matcher(key).matches()){
                continue;
            }
            Map<String, String> colMap = new HashMap<>();
            colMap.put("field", key);
            colMap.put("title", key);
            colMap.put("align","center");
            if ("部门受案号".equals(key)){
                colMap.put("event","caseDetal");
            }
            if ("承办人".equals(key)){
                colMap.put("event","cbrHandle");
            }
            if ("嫌疑人姓名".equals(key)){
                colMap.put("event","xyrHandle");
            }
            colList.add(colMap);
        }
        String s = JSONObject.toJSONString(colList);
        //jo.put("cols", s);
        return s;
    }

    public String queryNewSqlForFyfh(String str,Map<String,String> parmMap){
        String resultSql = "";
        String[] strs = str.split(",");
        for(int i = 0 ;i< strs.length;i++){
            String sql1 ="";
            if(i< (strs.length- 1)){
                parmMap.put("bmdm",strs[i]);
                Map<String, Object> detailSql = tyyhDao.queryDetailSql(parmMap);
                sql1= OracleUtil.oracleClob2Str((Clob) detailSql.get("SQL")) + " union all ";
            }else{
                parmMap.put("bmdm",strs[i]);
                Map<String, Object> detailSql = tyyhDao.queryDetailSql(parmMap);
                sql1 = OracleUtil.oracleClob2Str((Clob) detailSql.get("SQL"));
            }
            resultSql+=sql1;
        }

       return resultSql;
    }



}
