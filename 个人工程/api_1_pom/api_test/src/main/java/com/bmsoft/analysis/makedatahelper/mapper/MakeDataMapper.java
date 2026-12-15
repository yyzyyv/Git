package com.bmsoft.analysis.makedatahelper.mapper;

import com.bmsoft.analysis.makedatahelper.service.impl.MakeDataServiceImpl.CodeVsName;
import com.bmsoft.analysis.makedatahelper.model.AJJBXX;
import com.bmsoft.analysis.makedatahelper.model.FZXYR;
import com.bmsoft.analysis.makedatahelper.model.LAJD;
import com.bmsoft.analysis.makedatahelper.model.MX;
import com.bmsoft.analysis.makedatahelper.model.QZCSQK;
import com.bmsoft.analysis.makedatahelper.model.SCDB;
import com.bmsoft.analysis.makedatahelper.model.SCQS;
import com.bmsoft.analysis.makedatahelper.model.WJSCQS;
import com.bmsoft.analysis.makedatahelper.model.XYRJBXX;
import com.bmsoft.analysis.makedatahelper.model.XYRQK;
import com.bmsoft.analysis.makedatahelper.model.ZSCQQK;
import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

/**
 * @Classname ExportExcelService
 * @Description TODO
 * @Date 2019/8/13 15:42
 * @Created by lxh
 */
@Mapper
public interface MakeDataMapper {

  @Select("SELECT a.DM as code, a.FDM as pidCode, a.MC as name FROM XT_DM_FLDM a WHERE a.LBBM = #{lbbm}")
  List<CodeVsName> findAllBMBy(String lbbm);

  @Select(
      "SELECT a.DM as code, a.FDM as pidCode, a.MC as name FROM XT_DM_FLDM a WHERE a.LBBM = \"9913\"  "
          + "and (a.FDM is not null or a.FDM != \"\");")
  List<CodeVsName> findAllBMByJG(String s);

  @Select(
      "SELECT a.DM as code, a.FDM as pidCode, a.MC as name FROM XT_DM_FLDM a WHERE a.LBBM = \"9916\"  "
          + "and a.DM not in(\"9916192605000\",\"9916192608000\",\"9916192608002\"\n"
          + ",\"9916192616000\",\"9916192621000\",\"9916192621100\",\"9916192621200\","
          + "\"9916192621300\",\"9916192621400\",\"9916192624000\",\"9916192625000\")")
  List<CodeVsName> findAllBMBySF();

  @Select("select ORG_LEV4_CODE as code, ORG_LEV4_NAME as name from DIM_ORGNAZITION_QG")
  List<CodeVsName> getCBDW();

  @Select({
      "<script>",
      "SELECT AJLBBM as code, AJLBMC as name FROM DIM_AJLB WHERE YWBM in ",
      "<foreach item='item' index='index' collection='list'",
      "open='(' separator=',' close=')'>",
      "#{item}",
      "</foreach>",
      "</script>"
  })
  List<CodeVsName> findAllBMByAJLB(@Param("list") List<String> ajlbCodeList);

  @Select({
      "<script>",
      "SELECT DM3 as code, MC3 as name FROM DIM_AY WHERE DM2 IN ",
      "<foreach item='item' index='index' collection='list'",
      "open='(' separator=',' close=')'>",
      "#{item}",
      "</foreach>",
      "</script>"
  })
  List<CodeVsName> findAllBMByYSAYIn(@Param("list") List<String> ayCodeList);

  @Select("select code, name from bsf_bm_summary WHERE table_name = \"bm_case_zcjg\" and is_final = 1")
  List<CodeVsName> findAllBMByZCJG();

  @Select("SELECT a.DM as code, a.MC as name FROM XT_DM_FLDM a WHERE a.LBBM = #{lbbm} and ( a.FDM is null or a.FDM = \"\" )")
  List<CodeVsName> findAllBMByAJXZParent(String lbbm);

  @Select("SELECT a.DM as code, a.MC as name FROM XT_DM_FLDM a WHERE a.LBBM = #{lbbm} and a.FDM = #{code} ")
  List<CodeVsName> findAllBMByAJXZPid(@Param("lbbm") String lbbm, @Param("code") String code);

  void insertAJJBXX(AJJBXX build1);

  void insertXYRJBXX(XYRJBXX builder);

  void insertXYRQK(XYRQK xyrqk);

  void insertSCQS(SCQS scqs);

  void insertLAJD(LAJD build1);

  void insertFZXYR(FZXYR fzxyr);

  void insertSCDB(SCDB scdb);

  void insertWJSCQS(WJSCQS build1);

  void insertMX(MX build1);

  void insertZSCQQK(ZSCQQK build1);

  void insertQZCSQK(QZCSQK build1);
}
