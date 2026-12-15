package com.bmsoft.analysis.makedatahelper.service.impl;

import com.bmsoft.analysis.makedatahelper.service.MakeDataService;
import com.bmsoft.analysis.makedatahelper.mapper.MakeDataMapper;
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
import com.bmsoft.analysis.makedatahelper.utils.RandomNameTool;
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.apache.commons.lang.RandomStringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * @Classname MakeDataServiceImpl
 * @Description TODO
 * @Date 2019/8/13 15:42
 * @Created by lxh
 */
@Service
public class MakeDataServiceImpl implements MakeDataService {

  //分析指标
  //1. 民族
  private static List<CodeVsName> mzList = new ArrayList<>();
  //2. 受教育程度
  private static List<CodeVsName> sjycdList = new ArrayList<>();
  //3. 政治面貌
  private static List<CodeVsName> zzmmList = new ArrayList<>();
  //5. 籍贯2901选取50
  private static List<CodeVsName> jgList = new ArrayList<>();
  //6. 性别
  private static List<CodeVsName> xbList = new ArrayList<>();
  //7. 身份
  private static List<CodeVsName> sfList = new ArrayList<>();
  //9. 国籍 只选取中国。9911180200001 中国
  //private static List<CodeVsName> gjList = new ArrayList<>();
  //11. 职业
  private static List<CodeVsName> zyList = new ArrayList<>();
  //12. 职务
  private static List<String> zwList = Lists
      .newArrayList("程序员", "心理学家", "腾讯技术主管", "腾讯财务主管", "腾讯码农");
  //13. yes or no
  private static List<String> ynList = Lists.newArrayList("Y", "N");
  //14. 羁押预警状态
  private static List<String> jyyjztList = Lists.newArrayList("0", "1", "2");
  //14. 预警状态
  private static List<String> yjztList = Lists.newArrayList("0", "1", "2");
  //14. 案件状态
  private static List<String> ajztList = Lists.newArrayList("1", "2", "3");
  //15.
  private static List<String> dbList = Lists.newArrayList("批准逮捕", "决定逮捕");
  //16. 审结情况
  private static List<String> sjqkList = Lists.newArrayList("起诉", "不起诉");
  //17. 证件类型
  private static List<CodeVsName> zjlxList = new ArrayList<>();
  //17. 案件类别
  private static List<CodeVsName> ajlbList = new ArrayList<>();
  //17. 移送案由
  private static List<CodeVsName> ysayList = new ArrayList<>();
  private static List<CodeVsName> ysyjList = new ArrayList<>();
  private static List<CodeVsName> ajlyList = new ArrayList<>();

  //17. 当前阶段
  private static List<String> dqjdList = Lists.newArrayList("流程结束", "裁判结果审查");
  //17. 侦查机关
  private static List<CodeVsName> zcjgList = new ArrayList<>();
  private static List<String> dqyjjdList = Lists.newArrayList("审查起诉");
  private static List<CodeVsName> zscqajsaqylxList = new ArrayList<>();
  private static List<CodeVsName> ztdList = new ArrayList<>();
  private static List<CodeVsName> ggfzxzList = new ArrayList<>();
  private static List<String> zyzadList = Lists.newArrayList("跨区、县作案", "就近作案");
  private static List<CodeVsName> ajxzList = new ArrayList<>();
  private static List<CodeVsName> qzcsList = new ArrayList<>();
  private static List<CodeVsName> qzcsddList = new ArrayList<>();
  @Autowired
  private MakeDataMapper makeDataMapper;


  @Data
  @Builder
  @NoArgsConstructor
  @AllArgsConstructor
  public static class CodeVsName {

    private String code;
    private String pidCode;
    private String name;
  }


  @Override
  public void init() {

    //分析指标
    //1. 民族
    mzList = makeDataMapper.findAllBMBy("9912");
    //2. 受教育程度
    sjycdList = makeDataMapper.findAllBMBy("9915");
    //3. 政治面貌
    zzmmList = makeDataMapper.findAllBMBy("9917");
    //5. 籍贯2901选取50
    jgList = makeDataMapper.findAllBMByJG("9913");
    //6. 性别
    xbList = makeDataMapper.findAllBMBy("9909");
    //7. 身份
    sfList = makeDataMapper.findAllBMBySF();
    //9. 国籍 只选取中国。9911180200001 中国
    //List<CodeVsName> gjList = makeDataMapper.findAllBMBy("9911");
    //11. 职业
    zyList = makeDataMapper.findAllBMBy("9942");
    //17 证件类型
    zjlxList = makeDataMapper.findAllBMBy("9910");
    //18 案件类别03,02,16,19,07
    List<String> ajlbCodeList = Lists.newArrayList("03", "02", "16", "19", "07");
    ajlbList = makeDataMapper.findAllBMByAJLB(ajlbCodeList);
    //19 移送案由////
    //  //99取50
    List<String> ayCodeList = Lists
        .newArrayList("9903103050000", "9903103040000", "9903108000000", "9903109000000");
    List<CodeVsName> ysayList2 = makeDataMapper.findAllBMByYSAYIn(ayCodeList);
    for (int i = 0; i < 20; i++) {
      int includeCountRandom = (int) (Math.random() * 99);
      ysayList.add(ysayList2.get(includeCountRandom));
    }
    ysayList.add(CodeVsName.builder().code("9903106070100").name("走私、贩卖、运输、制造毒品罪").build());
    ysayList.add(CodeVsName.builder().code("9903102470000").name("危险驾驶罪").build());
    ysayList.add(CodeVsName.builder().code("9903102370000").name("交通肇事罪").build());
    ysayList.add(CodeVsName.builder().code("9903105030000").name("诈骗罪").build());
    ysayList.add(CodeVsName.builder().code("9903105020000").name("盗窃罪").build());

    //侦查机关/移送单位
    zcjgList = makeDataMapper.findAllBMByZCJG();
    //移送意见
    ysyjList = makeDataMapper.findAllBMBy("9930");
    ajlyList = makeDataMapper.findAllBMBy("0109");
    //知识产权案件涉案企业类型
    zscqajsaqylxList = makeDataMapper.findAllBMBy("9906");
    ztdList = makeDataMapper.findAllBMBy("9928");
    ggfzxzList = makeDataMapper.findAllBMBy("9907");
    //869
    ajxzList = this.findAllBMByAJXZ("0702");
    //强制措施
    qzcsList = makeDataMapper.findAllBMBy("9924");
    //强制措施地点6856
    qzcsddList = this.findAllBMByAJXZ("1619");
  }

  private List<CodeVsName> findAllBMByAJXZ(String lbbm) {

    List<CodeVsName> parentList = makeDataMapper.findAllBMByAJXZParent(lbbm);
    List<CodeVsName> isFinal = this.findAllBMByAJXZAndTree(lbbm, parentList);
    return isFinal;
  }

  private List<CodeVsName> findAllBMByAJXZAndTree(String lbbm, List<CodeVsName> parentList) {

    List<CodeVsName> isFinal = new ArrayList<>();
    if (parentList.size() > 0) {
      parentList.forEach(t -> {
        List<CodeVsName> childList = makeDataMapper.findAllBMByAJXZPid(lbbm, t.getCode());

        if (childList.size() > 0) {
          isFinal.addAll(this.findAllBMByAJXZAndTree(lbbm, childList));
        } else {
          isFinal.add(t);
        }
      });
    }
    return isFinal;
  }

  @Override
  public void makeRandomBaseData() {

    //this.init();
    //每次跑都手动增加10000，切记
    int startIndex = 40000;
    //获取全部的承办单位
//    List<WxjsOrgnatition> wxjsOrgnatitionList = Lists.newArrayList(WxjsOrgnatition
//        .builder()
//        .oRG_LEV4_CODE("130530")
//        .oRG_LEV4_NAME("新河县院")
//        .build());
    List<CodeVsName> wxjsOrgnatitionList = makeDataMapper.getCBDW();
    //每个承办单位20/30/40/50条数据不等
    List<Integer> includeCount = Lists.newArrayList(20, 30, 40, 50);
    List<String> timeOfCsrq = Lists
        .newArrayList("1990", "1991", "1992", "1993", "1994", "1995", "1996", "1997");
    List<String> timeOfYear = Lists
        .newArrayList("2018", "2019");
    List<String> timeOfMonth = Lists
        .newArrayList("01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12");
    List<String> timeOfDay = Lists.newArrayList(
        "01", "02", "03", "04", "05", "06", "07", "08", "09", "10",
        "11", "12", "13", "14", "15", "16", "17", "18", "19", "20",
        "21", "22", "23", "24", "25", "26", "27", "28");

    for (CodeVsName cbdw : wxjsOrgnatitionList) {

      int includeCountRandom = (int) (Math.random() * 4);
      int timeOfYearRandom = (int) (Math.random() * 2);
      int timeOfMonthRandom = (int) (Math.random() * 12);
      int timeOfDayRandom = (int) (Math.random() * 28);

      for (int i = 0; i < includeCount.get(includeCountRandom); i++) {
        String cbdwBm = cbdw.getCode();
        String cbdwMc = cbdw.getName();
        String time =
            timeOfYear.get(timeOfYearRandom) + "-" + timeOfMonth.get(timeOfMonthRandom) + "-"
                + timeOfDay.get(timeOfDayRandom) + " 10:10:10";
        String csrq =
            timeOfCsrq.get(timeOfYearRandom) + "-" + timeOfMonth.get(timeOfMonthRandom) + "-"
                + timeOfDay.get(timeOfDayRandom) + " 10:10:10";
        //int num = (int) (Math.random() * 10000);
        String num = String.valueOf(System.currentTimeMillis()).substring(4, 13);
        String bmsah =
            cbdwMc + "起诉受[" + timeOfYear.get(timeOfYearRandom) + "]" + cbdwBm + num + "号";
        String tysah = cbdwBm + i + startIndex;
        String xyrbh = RandomStringUtils.randomAlphanumeric(7);
        String fqdwbm = cbdwBm.substring(0, 4);
        String fql = timeOfYear.get(timeOfYearRandom);
        int xbRandom = (int) (Math.random() * 3);
        //1. 添加案件基本信息
        //移送案由
        int ysayRandom = (int) (Math.random() * 25);
        //15.
        int ysyjRandom = (int) (Math.random() * 2);
        String xm = RandomNameTool.getName(xbRandom);
        //14. 是否在逃
        int sfztRandom = (int) (Math.random() * 2);
        AJJBXX build1 = AJJBXX.builder().ajmc(xm + ysayList.get(ysayRandom).getName())
            .ysayAydm(ysayList.get(ysayRandom).getCode())
            .ysayAymc(ysayList.get(ysayRandom).getName())
            .ysyjDm(ysyjList.get(ysyjRandom).getCode()).ysyjMc(ysyjList.get(ysyjRandom).getName())
            .build();
        XYRJBXX build = XYRJBXX.builder().bmsah(bmsah).tysah(tysah).xyrbh(xyrbh).cbdwBm(cbdwBm)
            .cbdwMc(cbdwMc).fqdwbm(Integer.valueOf(fqdwbm))
            .fql(fql).cjsj(time).zhxgsj(time).csrq(csrq).xm(xm).sfzt(ynList.get(sfztRandom))
            .build();
        int sjqkRandom = (int) (Math.random() * 2);
        SCQS scqs = SCQS.builder()
            .sjqkMc(sjqkList.get(sjqkRandom)).build();
        //1.案件基本信息
        try {
          this.insertAJJBXX(build1, build);
        } catch (Exception e) {
          e.printStackTrace();
        }
        try {
          //2.添加嫌疑人基本信息
          this.insertXYRJBXX(build);
        } catch (Exception e) {
          e.printStackTrace();
        }
        //审结日期2成没有
        int randomOfSJRQ = (int) (Math.random() * 10);
        try {
          //3.添加嫌疑人情况
          this.insertXYRQK(build1, build, randomOfSJRQ);
        } catch (Exception e) {
          e.printStackTrace();
        }
        try {
          //4. 添加审查起诉
          this.insertSCQS(scqs, build, randomOfSJRQ);
        } catch (Exception e) {
          e.printStackTrace();
        }
        try {
          //5 添加审查逮捕
          this.insertSCDB(build, randomOfSJRQ);
        } catch (Exception e) {
          e.printStackTrace();
        }
        try {
          //6 添加犯罪嫌疑人
          this.insertFZXYR(build);
        } catch (Exception e) {
          e.printStackTrace();
        }
        try {
          //7. 添加LAJD
          this.insertLAJD(build);
        } catch (Exception e) {
          e.printStackTrace();
        }
        try {
          //8. 知识产权情况
          this.insertZSCQQK(build);
        } catch (Exception e) {
          e.printStackTrace();
        }
        try {
          //9. MX
          this.insertMX(build);
        } catch (Exception e) {
          e.printStackTrace();
        }
        try {
          //10. WJSCQS
          this.insertWJSCQS(scqs, build, randomOfSJRQ);
        } catch (Exception e) {
          e.printStackTrace();
        }
        try {
          //11. QZCSQK
          this.insertQZCSQK(build);
        } catch (Exception e) {
          e.printStackTrace();
        }
      }
    }

  }

  private void insertQZCSQK(XYRJBXX build) {

    int qzcsRandom = (int) (Math.random() * 6);
    //700取200
    int zcjgRandom = (int) (Math.random() * 200);
    //6856取200
    int qzcsddRandom = (int) (Math.random() * 200);
    int xbRandom = (int) (Math.random() * 2);
    String xm = RandomNameTool.getName(xbRandom);
    QZCSQK build1 = QZCSQK.builder()
        .bmsah(build.getBmsah())
        .tysah(build.getTysah())
        .xyrbh(build.getXyrbh())
        .sfsc("N")
        .cbdwBm(build.getCbdwBm())
        .cbdwMc(build.getCbdwMc())
        .fqdwbm(build.getFqdwbm())
        .fql(build.getFql())
        .cjsj(build.getCjsj())
        .zhxgsj(build.getZhxgsj())
        .qzcsbh("1")
        .qzcscqrq(build.getCjsj())
        .qzcsDm(qzcsList.get(qzcsRandom).getCode())
        .qzcsMc(qzcsList.get(qzcsRandom).getName())
        .pzjg(zcjgList.get(zcjgRandom).getName())
        .zxjg(zcjgList.get(zcjgRandom).getName())
        .zxrq(build.getCjsj())
        .qzcsdd(qzcsddList.get(qzcsddRandom).getName())
        .bzrxm(xm)
        .bzj(String.valueOf((int) ((Math.random() * 3000) + 3000)))
        .zxhzrq(build.getCjsj())
        .qzcsjcrq(build.getCjsj())
        .build();
    makeDataMapper.insertQZCSQK(build1);
  }

  private void insertWJSCQS(SCQS scqs, XYRJBXX build, int randomOfSJRQ) {

    int sfywcnbhrRandom = (int) (Math.random() * 2);
    int sfywcnbhr1Random = (int) (Math.random() * 2);

    WJSCQS build1 = WJSCQS.builder()
        .bmsah(build.getBmsah())
        .tysah(build.getTysah())
        .sfsc("N")
        .cbdwBm(build.getCbdwBm())
        .cbdwMc(build.getCbdwMc())
        .fqdwbm(build.getFqdwbm())
        .fql(build.getFql())
        .cjsj(build.getCjsj())
        .zhxgsj(build.getZhxgsj())
        .sjrq(randomOfSJRQ < 8 ? build.getCjsj() : null)
        .sjqkMc(scqs.getSjqkMc())
        .sfywcnbhr(ynList.get(sfywcnbhrRandom))
        .sfywcnbhr1(ynList.get(sfywcnbhr1Random))
        .build();
    makeDataMapper.insertWJSCQS(build1);
  }

  private void insertMX(XYRJBXX build) {

    //869 取800
    int ajxzRandom = (int) (Math.random() * 800);

    int randomOfAJXZ = (int) (Math.random() * 10);
    String ajxzCode = ajxzList.get(ajxzRandom).getCode();
    String ajxzName = ajxzList.get(ajxzRandom).getName();
    //
    List<CodeVsName> collectOfMS = ajxzList.stream().filter(t -> t.getCode().contains("07023"))
        .collect(Collectors.toList());
    //
    List<CodeVsName> collectOfXZ = ajxzList.stream().filter(t -> t.getCode().contains("07025"))
        .collect(Collectors.toList());

    if (randomOfAJXZ < 4) {
      //63
      int randomOfAJXZAndXZ = (int) (Math.random() * 60);
      ajxzCode = collectOfXZ.get(randomOfAJXZAndXZ).getCode();
      ajxzName = collectOfXZ.get(randomOfAJXZAndXZ).getName();
    } else if (4 <= randomOfAJXZ && randomOfAJXZ < 8) {
      //806
      int randomOfAJXZAndMS = (int) (Math.random() * 700);
      ajxzCode = collectOfMS.get(randomOfAJXZAndMS).getCode();
      ajxzName = collectOfMS.get(randomOfAJXZAndMS).getName();

    }

    MX build1 = MX.builder()
        .bmsah(build.getBmsah())
        .tysah(build.getTysah())
        .sfsc("N")
        .cbdwBm(build.getCbdwBm())
        .cbdwMc(build.getCbdwMc())
        .fqdwbm(build.getFqdwbm())
        .fql(build.getFql())
        .cjsj(build.getCjsj())
        .zhxgsj(build.getZhxgsj())
        .ajxzDm(ajxzCode)
        .ajxzMc(ajxzName)
        .build();
    makeDataMapper.insertMX(build1);


  }

  private void insertZSCQQK(XYRJBXX build) {

    int tzzsfhqfzscqxwRandom = (int) (Math.random() * 2);
    int zscqajsaqylxRandom = (int) (Math.random() * 32);

    ZSCQQK build1 = ZSCQQK.builder()
        .bmsah(build.getBmsah())
        .tysah(build.getTysah())
        .sfsc("N")
        .cbdwBm(build.getCbdwBm())
        .cbdwMc(build.getCbdwMc())
        .fqdwbm(build.getFqdwbm())
        .fql(build.getFql())
        .cjsj(build.getCjsj())
        .zhxgsj(build.getZhxgsj())
        .tzzsfhqfzscqxw(ynList.get(tzzsfhqfzscqxwRandom))
        .zscqajsaqylxDm(zscqajsaqylxList.get(zscqajsaqylxRandom).getCode())
        .zscqajsaqylxMc(zscqajsaqylxList.get(zscqajsaqylxRandom).getName())
        .zscqajsagbdqDms("9911180200001")
        .zscqajsagbdqMcs("中国")
        .build();
    makeDataMapper.insertZSCQQK(build1);
  }

  private void insertLAJD(XYRJBXX build) {

    LAJD build1 = LAJD.builder()
        .bmsah(build.getBmsah())
        .tysah(build.getTysah())
        .sfsc("N")
        .cbdwBm(build.getCbdwBm())
        .cbdwMc(build.getCbdwMc())
        .fqdwbm(build.getFqdwbm())
        .fql(build.getFql())
        .cjsj(build.getCjsj())
        .zhxgsj(build.getZhxgsj())
        .latzgacarq(build.getCjsj())
        .lagajgzdcarq(build.getCjsj())
        .gajgzdlarq(build.getCjsj())
        .tzgajglarq(build.getCjsj())
        .build();
    makeDataMapper.insertLAJD(build1);
  }

  private void insertFZXYR(XYRJBXX build) {

    int sfwjytqdbdfzxyrRandom = (int) (Math.random() * 2);

    FZXYR fzxyr = FZXYR.builder()
        .bmsah(build.getBmsah())
        .tysah(build.getTysah())
        .xyrbh(build.getXyrbh())
        .sfsc("N")
        .cbdwBm(build.getCbdwBm())
        .cbdwMc(build.getCbdwMc())
        .fqdwbm(build.getFqdwbm())
        .fql(Integer.valueOf(build.getFql()))
        .cjsj(build.getCjsj())
        .zhxgsj(build.getZhxgsj())
        .sfwjytqdbdfzxyr(ynList.get(sfwjytqdbdfzxyrRandom))
        .build();
    makeDataMapper.insertFZXYR(fzxyr);
  }

  private void insertSCDB(XYRJBXX build, int randomOfSJRQ) {

    int sjcljgMcRandom = (int) (Math.random() * 2);

    SCDB build1 = SCDB.builder()
        .bmsah(build.getBmsah())
        .tysah(build.getTysah())
        .sfsc("N")
        .cbdwBm(build.getCbdwBm())
        .cbdwMc(build.getCbdwMc())
        .fqdwbm(build.getFqdwbm())
        .fql(build.getFql())
        .cjsj(build.getCjsj())
        .zhxgsj(build.getZhxgsj())
        .sjcljgMc(dbList.get(sjcljgMcRandom))
        .sjrq(randomOfSJRQ < 8 ? build.getCjsj() : null)
        .build();
    makeDataMapper.insertSCDB(build1);
  }

  /**
   * @Description 与案件一对一
   * @date 2019/9/2 9:52
   * @author lxh
   */
  private void insertSCQS(SCQS scqs, XYRJBXX build, int randomOfSJRQ) {

    int ztdRandom = (int) (Math.random() * 3);
    int sflajdajRandom = (int) (Math.random() * 2);
    int sfjdxzjgysRandom = (int) (Math.random() * 2);
    int sfdwfzRandom = (int) (Math.random() * 2);
    int sfdbajRandom = (int) (Math.random() * 2);
    int sfstajRandom = (int) (Math.random() * 2);
    int sfzdzrsgRandom = (int) (Math.random() * 2);
    int ggfzxzRandom = (int) (Math.random() * 4);
    int randomOfYSPJRQ = (int) (Math.random() * 10);
    int randomOfTCKSRQ = (int) (Math.random() * 10);
    int randomOfYCTCRQ = (int) (Math.random() * 10);
    int randomOfECTCRQ = (int) (Math.random() * 10);
    SCQS build1 = SCQS.builder()
        .sjqkMc(scqs.getSjqkMc())
        .bmsah(build.getBmsah())
        .tysah(build.getTysah())
        .sfsc("N")
        .cbdwBm(build.getCbdwBm())
        .cbdwMc(build.getCbdwMc())
        .fqdwbm(build.getFqdwbm())
        .fql(build.getFql())
        .cjsj(build.getCjsj())
        .zhxgsj(build.getZhxgsj())
        .tcksrq(randomOfTCKSRQ < 8 ? build.getCjsj() : null)
        .sjrq(randomOfSJRQ < 8 ? build.getCjsj() : null)
        .yctcrq(randomOfYCTCRQ < 5 ? build.getCjsj() : null)
        .ectcrq(randomOfECTCRQ < 5 ? build.getCjsj() : null)
        .yspjrq(randomOfYSPJRQ < 8 ? build.getCjsj() : null)
        .yspjsxrq(build.getCjsj())
        .ztdDm(ztdList.get(ztdRandom).getCode())
        .ztdMc(ztdList.get(ztdRandom).getName())
        .saje(new Double((int) ((Math.random() * 5000) + 1000)))
        .sflajdaj(ynList.get(sflajdajRandom))
        .sfjdxzjgys(ynList.get(sfjdxzjgysRandom))
        .sfdwfz(ynList.get(sfdwfzRandom))
        .sfdbaj(ynList.get(sfdbajRandom))
        .sfstaj(ynList.get(sfstajRandom))
        .sfzdzrsg(ynList.get(sfzdzrsgRandom))
        .ggfzxzDm(ggfzxzList.get(ggfzxzRandom).getCode())
        .ggfzxzMc(ggfzxzList.get(ggfzxzRandom).getName())
        .gtfzrs((int) Math.random() * 5)
        .build();
    makeDataMapper.insertSCQS(build1);
  }

  /**
   * @Description 与案件多对一
   * @date 2019/9/2 9:52
   * @author lxh
   */
  private void insertXYRQK(AJJBXX ajjbxx, XYRJBXX build, int randomOfSJRQ) {

    int sfjzlbdxRandom = (int) (Math.random() * 2);
    int zyzadRandom = (int) (Math.random() * 2);
    int sflajddxRandom = (int) (Math.random() * 2);
    int sfjdxzzfjgysajdxRandom = (int) (Math.random() * 2);
    int sfslhqtRandom = (int) (Math.random() * 2);
    int randomOfCHQSRQ = (int) (Math.random() * 10);
    int randomOfESPJRQ = (int) (Math.random() * 10);

    XYRQK build1 = XYRQK.builder()
        .bmsah(build.getBmsah())
        .tysah(build.getTysah())
        .xyrbh(build.getXyrbh())
        .sfsc("N")
        .cbdwBm(build.getCbdwBm())
        .cbdwMc(build.getCbdwMc())
        .fqdwbm(build.getFqdwbm())
        .fql(build.getFql())
        .cjsj(build.getCjsj())
        .zhxgsj(build.getZhxgsj())
        .sjrq(randomOfSJRQ < 8 ? build.getCjsj() : null)
        .chqsrq(randomOfCHQSRQ < 8 ? null : build.getCjsj())
        .sfjzlbdx(ynList.get(sfjzlbdxRandom))
        .espjrq(randomOfESPJRQ < 8 ? null : build.getCjsj())
        .bcysqsslrq(build.getCjsj())
        .ysyjDm(ajjbxx.getYsyjDm())
        .ysyjMc(ajjbxx.getYsyjMc())
        .ysAydm(ajjbxx.getYsayAydm())
        .ysAymc(ajjbxx.getYsayAymc())
        .zyzadMc(zyzadList.get(zyzadRandom))
        .zwfzlarq(build.getCjsj())
        .qkMc("无")
        .sfzt(build.getSfzt())
        .sflajddx(ynList.get(sflajddxRandom))
        .sfjdxzzfjgysajdx(ynList.get(sfjdxzzfjgysajdxRandom))
        .sfslhqt(ynList.get(sfslhqtRandom))
        .build();
    makeDataMapper.insertXYRQK(build1);
  }

  /**
   * @Description 与案件多对一
   * @date 2019/9/2 9:54
   * @author lxh
   */
  private void insertXYRJBXX(XYRJBXX build) {

    //分析指标
    //1. 民族
    int zmRandom = (int) (Math.random() * 57);
    //2. 受教育程度
    int sjycdRandom = (int) (Math.random() * 13);
    //3. 政治面貌
    int zzmmRandom = (int) (Math.random() * 14);
    //4. 职务
    int zwRandom = (int) (Math.random() * 5);
    //5. 籍贯2901选取50
    int jgRandom = (int) (Math.random() * 100);
    //6. 性别
    int xbRandom = (int) (Math.random() * 3);
    //7. 身份
    int sfRandom = (int) (Math.random() * 149);
    //8. 是否主犯
    int sfzfRandom = (int) (Math.random() * 2);
    //9. 国籍 只选取中国。9911180200001 中国
    //10. 职业
    int zyRandom = (int) (Math.random() * 12);
    //11. 是否担任实职
    int sfdrszRandom = (int) (Math.random() * 2);
    //12. 是否单位领导
    int sfdwldRandom = (int) (Math.random() * 2);
    //13. 是否农村基层组织人员
    int sfncjczzryRandom = (int) (Math.random() * 2);

    //15. 羁押预警状态
    int jyyjztRandom = (int) (Math.random() * 3);
    //16. 是否党委政府领导
    int sfdwzfldRandom = (int) (Math.random() * 2);
    //17 是否为两级以上人大代表
    int sfwljysrddbRandom = (int) (Math.random() * 2);
    //18. 是否为两级以上政协委员
    int sfwljyszxwyRandom = (int) (Math.random() * 2);
    //19. 是否村级组织人员
    int sfcjzzryRandom = (int) (Math.random() * 2);
    //20. 是否残疾人
    int sfcjrRandom = (int) (Math.random() * 2);
    //20. 是否为单位
    int sfwdwRandom = (int) (Math.random() * 2);
    //20. 证件类型
    int zjlxRandom = (int) (Math.random() * 10);

    XYRJBXX build1 = XYRJBXX.builder()
        .sfzt(build.getSfzt())
        .bmsah(build.getBmsah())
        .tysah(build.getTysah())
        .xyrbh(build.getXyrbh())
        .sfsc("N")
        .cbdwBm(build.getCbdwBm())
        .cbdwMc(build.getCbdwMc())
        .fqdwbm(build.getFqdwbm())
        .fql(build.getFql())
        .cjsj(build.getCjsj())
        .zhxgsj(build.getZhxgsj())
        .xm(build.getXm())
        .mzDm(mzList.get(zmRandom).getCode())
        .mzMc(mzList.get(zmRandom).getName())
        .sjyzkDm(sjycdList.get(sjycdRandom).getCode())
        .sjyzkMc(sjycdList.get(sjycdRandom).getName())
        .zzmmDm(zzmmList.get(zzmmRandom).getCode())
        .zzmmMc(zzmmList.get(zzmmRandom).getName())
        .zw(zwList.get(zwRandom))
        .csdDm(jgList.get(jgRandom).getCode())
        .csdMc(jgList.get(jgRandom).getName())
        .xbDm(xbList.get(xbRandom).getCode())
        .xbMc(xbList.get(xbRandom).getName())
        .sfDm(sfList.get(sfRandom).getCode())
        .sfMc(sfList.get(sfRandom).getName())
        .hjszdDm(jgList.get(jgRandom).getCode())
        .hjszdMc(jgList.get(jgRandom).getName())
        .zasnl((int) ((Math.random() * 30) + 20))
        .sfzf(ynList.get(sfzfRandom))
        .nl((int) ((Math.random() * 30) + 20))
        .gjDm("9911180200001")
        .gjMc("中国")
        .zsdDm(jgList.get(jgRandom).getCode())
        .zsdMc(jgList.get(jgRandom).getName())
        .zyDm(zyList.get(zyRandom).getCode())
        .zyMc(zyList.get(zyRandom).getName())
        .sfdrsz(ynList.get(sfdrszRandom))
        .sfdwld(ynList.get(sfdwldRandom))
        .sfncjczzry(ynList.get(sfncjczzryRandom))
        .jyyjzt(jyyjztList.get(jyyjztRandom))
        .jyts((int) (Math.random() * 30))
        .sfdwzfld(ynList.get(sfdwzfldRandom))
        .sfwljysrddb(ynList.get(sfwljysrddbRandom))
        .sfwljyszxwy(ynList.get(sfwljyszxwyRandom))
        .sfcjzzry(ynList.get(sfcjzzryRandom))
        .sfcjr(ynList.get(sfcjrRandom))
        .csrq(build.getCsrq())
        .zjlxDm(zjlxList.get(zjlxRandom).getCode())
        .zjlxMc(zjlxList.get(zjlxRandom).getName())
        .sfwdw(ynList.get(sfwdwRandom))
        .build();
    makeDataMapper.insertXYRJBXX(build1);
  }

  private void insertAJJBXX(AJJBXX ajjbxx, XYRJBXX build) {

    int randomOfBJRQ = (int) (Math.random() * 10);
    int sfygxtsjRandom = (int) (Math.random() * 2);
    int sfdbajRandom = (int) (Math.random() * 2);
    int sfswajRandom = (int) (Math.random() * 2);
    int sfzxhdRandom = (int) (Math.random() * 2);
    int sfjbajRandom = (int) (Math.random() * 2);
    //案件类别'0201','0214',0301,0304,0204
    int ajlbRandom = (int) (Math.random() * 93);
    String ajlbCode = ajlbList.get(ajlbRandom).getCode();
    String ajlbName = ajlbList.get(ajlbRandom).getName();
    int randomOfAJLB = (int) (Math.random() * 93);
    if (randomOfAJLB < 45) {
      ajlbCode = "0301";
      ajlbName = "一审公诉案件";
    } else if (45 < randomOfAJLB && randomOfAJLB < 55) {
      ajlbCode = "0201";
      ajlbName = "审查逮捕案件";
    } else if (55 < randomOfAJLB && randomOfAJLB < 65) {
      ajlbCode = "0204";
      ajlbName = "立案监督案件";
    } else if (65 < randomOfAJLB && randomOfAJLB < 75) {
      ajlbCode = "0214";
      ajlbName = "未成年人侦监";
    } else if (75 < randomOfAJLB && randomOfAJLB < 85) {
      ajlbCode = "0304";
      ajlbName = "二审抗诉案件";
    } else if (randomOfAJLB > 85) {
      ajlbCode = "0306";
      ajlbName = "不起诉复议案件";
    }
    //移送单位
    int ysdwRandom = (int) (Math.random() * 2);
    //当前阶段
    int dqjdRandom = (int) (Math.random() * 2);
    //15. 羁押预警状态
    int jyyjztRandom = (int) (Math.random() * 3);
    //15. 预警状态
    int yjztRandom = (int) (Math.random() * 3);
    //15.739 取200
    int zcjgRandom = (int) (Math.random() * 200);
    //15.
    int ajztRandom = (int) (Math.random() * 3);
    //15.
    int sfgzajRandom = (int) (Math.random() * 2);

    //15.
    int ajlyRandom = (int) (Math.random() * 6);
    //15.
    int dqyjjdRandom = (int) (Math.random() * 1);
    int cbrRandom = (int) (Math.random() * 2);
    AJJBXX build1 = AJJBXX.builder()
        .ajmc(ajjbxx.getAjmc())
        .ysayAydm(ajjbxx.getYsayAydm())
        .ysyjDm(ajjbxx.getYsyjDm())
        .ysyjMc(ajjbxx.getYsyjMc())
        .ysayAymc(ajjbxx.getYsayAymc())
        .bmsah(build.getBmsah())
        .tysah(build.getTysah())
        .sfsc("N")
        .cbdwBm(build.getCbdwBm())
        .cbdwMc(build.getCbdwMc())
        .fqdwbm(Integer.valueOf(build.getFqdwbm()))
        .fql(build.getFql())
        .cjsj(build.getCjsj())
        .zhxgsj(build.getZhxgsj())
        .sfygxtsj(ynList.get(sfygxtsjRandom))
        .slrq(build.getCjsj())
        .ajlbBm(ajlbCode)
        .ajlbMc(ajlbName)
        .zcjgDwdm(zcjgList.get(zcjgRandom).getCode())
        .zcjgDwmc(zcjgList.get(zcjgRandom).getName())
        .ysdwDwdm(zcjgList.get(ysdwRandom).getCode())
        .ysdwDwmc(zcjgList.get(ysdwRandom).getName())

        .cbr(RandomNameTool.getName(cbrRandom))
        .ajzt(ajztList.get(ajztRandom))
        .sfswaj(ynList.get(sfswajRandom))
        .sfdbaj(ynList.get(sfdbajRandom))
        .wcrq(randomOfBJRQ < 3 ? build.getCjsj() : null)
        .dqjd(dqjdList.get(dqjdRandom))
        .bjrq(randomOfBJRQ < 3 ? build.getCjsj() : null)
        .yjzt(yjztList.get(yjztRandom))
        .jyyjzt(jyyjztList.get(jyyjztRandom))
        .fxdj("0")
        .sfgzaj(ynList.get(sfgzajRandom))

        .sfjbaj(ynList.get(sfjbajRandom))
        .dqyjjd(dqyjjdList.get(dqyjjdRandom))
        .ajlyDm(ajlyList.get(ajlyRandom).getCode())
        .ajlyMc(ajlyList.get(ajlyRandom).getName())
        .sfzxhd(ynList.get(sfzxhdRandom))
        .build();
    makeDataMapper.insertAJJBXX(build1);
  }
}