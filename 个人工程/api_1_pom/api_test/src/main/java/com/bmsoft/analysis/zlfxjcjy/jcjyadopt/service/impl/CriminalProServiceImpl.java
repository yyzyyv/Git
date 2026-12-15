package com.bmsoft.analysis.zlfxjcjy.jcjyadopt.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.bmsoft.analysis.zlfxjcjy.jcjyadopt.constants.Constant;
import com.bmsoft.analysis.zlfxjcjy.jcjyadopt.dto.requestDto.JcjyPageReqDto;
import com.bmsoft.analysis.zlfxjcjy.jcjyadopt.dto.requestDto.JcjyReqDto;
import com.bmsoft.analysis.zlfxjcjy.jcjyadopt.dto.responseDto.JcjyHistogramDetails;
import com.bmsoft.analysis.zlfxjcjy.jcjyadopt.dto.responseDto.JcjyMapDetails;
import com.bmsoft.analysis.zlfxjcjy.jcjyadopt.dto.responseDto.JcjyOverViewDto;
import com.bmsoft.analysis.zlfxjcjy.jcjyadopt.dto.responseDto.JcjyXsPie;
import com.bmsoft.analysis.zlfxjcjy.jcjyadopt.entity.JCJYBaseBean;
import com.bmsoft.analysis.zlfxjcjy.jcjyadopt.entity.JCJYRankBean;
import com.bmsoft.analysis.zlfxjcjy.jcjyadopt.entity.JCJYHistogrBean;
import com.bmsoft.analysis.zlfxjcjy.jcjyadopt.entity.JCJYSelBean;
import com.bmsoft.analysis.zlfxjcjy.jcjyadopt.entity.KVBean;
import com.bmsoft.analysis.zlfxjcjy.jcjyadopt.service.CriminalProService;
import com.bmsoft.analysis.zlfxjcjy.jcjyadopt.util.Calculation;
import com.bmsoft.analysis.zlfxjcjy.jcjyadopt.util.DateUtil;
import com.bmsoft.analysis.zlfxjcjy.jcjyadopt.util.LevelUtil;
import com.bmsoft.analysis.zlfxjcjy.mapper.CriminalProDao;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 检察建议采纳情况 刑事检察 部分
 */
@Service
@Slf4j
public class CriminalProServiceImpl implements CriminalProService {

  @Autowired
  private CriminalProDao criminalProDao;

  /**
   * 处理请求入参  变为数据库的查询条件参数
   */
  private JCJYSelBean getSelData(JcjyReqDto req, String type, String source) {
    Date curStart = req.getStartDate();
    Date curEnd = req.getEndDate();
    Date lastStart = DateUtil.getVaricus(curStart, Constant.LastYear);
    Date lastEnd = DateUtil.getVaricus(curEnd, Constant.LastYear);
    String cityCode = req.getCityCode();
    Byte level = LevelUtil.getLevelByCode(cityCode);
    String likeCode = LevelUtil.getLikeCode(level, cityCode);
    String ajlb_bm = Constant.pathList.get(type);
    Date curFristDayOfMonth = DateUtil.getVaricus(curStart, Constant.curMonthFristDay);
    Date curLastDayOfMonth = DateUtil.getVaricus(curEnd, Constant.curMonthLastDay);
    JCJYSelBean sel = new JCJYSelBean(curStart, curEnd, lastStart, lastEnd, cityCode, level,
        likeCode, ajlb_bm, curFristDayOfMonth, curLastDayOfMonth);
    log.debug("selData:{},source:{}", JSONObject.toJSONString(sel), source);
    return sel;
  }

  //总览
  @Override
  public JcjyOverViewDto zonglan(JcjyReqDto req, String type) {
    JcjyOverViewDto dto = criminalProDao.selJcjyOverView(this.getSelData(req, type, "zonglan"));
    if (dto == null) {
      return null;
    }
    Calculation c = Calculation.getInstance();
    //采纳率
    dto.setCainalv(
        c.getRatio(new BigDecimal(dto.getTichushu()), new BigDecimal(dto.getCainashu())));
    //同期采纳率
    dto.setCainalvTQ(
        c.getRatio(new BigDecimal(dto.getTichushuTQ()), new BigDecimal(dto.getCainashuTQ())));
    //提出数同比
    dto.setTichuTB(c.percentBigDecimal(new BigDecimal(dto.getTichushu()),
        new BigDecimal(dto.getTichushuTQ())));
    //采纳数同比
    dto.setCainaTB(c.percentBigDecimal(new BigDecimal(dto.getCainashu()),
        new BigDecimal(dto.getCainashuTQ())));
    //采纳率同比
    dto.setCainalvTB(
        c.percentBigDecimal(new BigDecimal(dto.getCainalv()), new BigDecimal(dto.getCainalvTQ())));
    return dto;
  }

  //地图数据
  @Override
  public List<JcjyMapDetails> mapDetails(JcjyReqDto req, String type) {
    List<JcjyMapDetails> detList = criminalProDao
        .mapDetails(this.getSelData(req, type, "mapDetails"));
    //提出数总数
    Integer tichuCount = 0;
    //采纳数总数
    Integer cainaCount = 0;
    for (JcjyMapDetails d : detList) {
      tichuCount += d.getTichushu();
      cainaCount += d.getCainashu();
    }
    Calculation c = Calculation.getInstance();
    Double cainalvAvg = c.getRatio(new BigDecimal(tichuCount), new BigDecimal(cainaCount));
    for (JcjyMapDetails d : detList) {
      double cainalv = c.getRatio(new BigDecimal(d.getTichushu()), new BigDecimal(d.getCainashu()));
      double pianchalv = c.percentBigDecimal(new BigDecimal(cainalv), new BigDecimal(cainalvAvg));
      d.setCainalv(cainalv);
      d.setPianchalv(pianchalv);
    }
    log.debug("mapDetails result:{}", JSONObject.toJSONString(detList));
    return detList;
  }

  //柱状图数据
  @Override
  public JcjyHistogramDetails histogramDetails(JcjyReqDto req, String type) {
    JCJYSelBean sel = this.getSelData(req, type, "histogramDetails");
    List<String> months = DateUtil.getYear_Months(sel.getCurStart(), sel.getCurEnd());
    List<JCJYHistogrBean> baseData = criminalProDao.histogramDetails(sel);
    Map<String, JCJYBaseBean> details = new HashMap<>();
    List<Integer> tcList = new ArrayList<>();
    List<Integer> cnList = new ArrayList<>();
    List<Double> cnlList = new ArrayList<>();
    Calculation c = Calculation.getInstance();
    for (String m : months) {
      JCJYHistogrBean b = this.getCurMonthData(baseData, m);
      if (b == null) {
        continue;
      }
      tcList.add(b.getTichushu());
      cnList.add(b.getCainashu());
      Double cainalv = c.getRatio(new BigDecimal(b.getTichushu()), new BigDecimal(b.getCainashu()));
      b.setCainalv(cainalv);
      cnlList.add(cainalv);
      details.put(m, b);

    }
    JcjyHistogramDetails result = new JcjyHistogramDetails();
    result.setMonths(months);
    result.setCnList(cnList);
    result.setCnlList(cnlList);
    result.setTcList(tcList);
    result.setDetails(details);
    return result;
  }


  private JCJYHistogrBean getCurMonthData(List<JCJYHistogrBean> data, String month) {
    if (StringUtils.isBlank(month)) {
      return null;
    }
    for (JCJYHistogrBean d : data) {
      if (month.equals(d.getYearOfMonth())) {
        return d;
      }
    }
    //默认给 0
    JCJYHistogrBean d = new JCJYHistogrBean();
    d.setTichushu(0);
    d.setCainashu(0);
    return d;
  }

  //当前地市排名
  @Override
  public PageInfo<JCJYRankBean> cityRank(JcjyPageReqDto req, String type) {
    JCJYSelBean sel = this.getSelData(req, type, "cityRank");
    PageHelper.startPage(req.getPageNum(), req.getPageSize());
    List<JCJYRankBean> pList = criminalProDao.cityRank(sel);
    //查询提出数与采纳数 总数
    JCJYBaseBean c = this.selCount(sel);
    Calculation cal = Calculation.getInstance();
    //总提出数  为后续 计算占比
    Integer tcC = c.getTichushu();
    //整体评价采纳率  与  具体的偏差率做比较
    double cCainaLv = cal.getRatio(new BigDecimal(tcC), new BigDecimal(c.getCainashu()));
    for (JCJYRankBean l : pList) {
      //提出数 数据库查询
      Integer tichu = l.getTichushu();
      //采纳数 数据库查询
      Integer caina = l.getCainashu();
      //提出数同期 数据库查询
      Integer tichuTQ = l.getTichuTQ();
      //计算采纳率
      double cainalv = cal.getRatio(new BigDecimal(tichu), new BigDecimal(caina));
      //计算偏差率
      double pianchalv = cal.percentBigDecimal(new BigDecimal(cainalv), new BigDecimal(cCainaLv));
      //计算占比检查建议提出数
      double zhanbi = cal.getRatio(new BigDecimal(tcC), new BigDecimal(tichu));
      //计算 提出数同比
      double tb = cal.percentBigDecimal(new BigDecimal(tichu), new BigDecimal(tichuTQ));
      l.setCainalv(cainalv);
      l.setPianchalv(pianchalv);
      l.setZhanbi(zhanbi);
      l.setTichuTB(tb);
    }
    PageInfo<JCJYRankBean> res = new PageInfo<>(pList);
    return res;
  }

  //案由排名
  @Override
  public PageInfo<JCJYRankBean> causeRank(JcjyPageReqDto req, String type) {
    JCJYSelBean sel = this.getSelData(req, type, "causeRank");
    PageHelper.startPage(req.getPageNum(), req.getPageSize());
    List<JCJYRankBean> pList = criminalProDao.causeRank(sel);
    //查询提出数与采纳数 总数
    JCJYBaseBean c = this.selCount(sel);
    Calculation cal = Calculation.getInstance();
    //总提出数  为后续 计算占比
    Integer tcC = c.getTichushu();
    //整体评价采纳率  与  具体的偏差率做比较
    //double cCainaLv = cal.getRatio(new BigDecimal(tcC), new BigDecimal(c.getCainashu()));
    for (JCJYRankBean l : pList) {
      //提出数 数据库查询
      Integer tichu = l.getTichushu();
      //采纳数 数据库查询
      Integer caina = l.getCainashu();
      //提出数同期 数据库查询
      Integer tichuTQ = l.getTichuTQ();
      //计算采纳率
      double cainalv = cal.getRatio(new BigDecimal(tichu), new BigDecimal(caina));
      //计算偏差率
      //double pianchalv = cal.percentBigDecimal(new BigDecimal(cainalv), new BigDecimal(cCainaLv));
      //计算占比检查建议提出数
      double zhanbi = cal.getRatio(new BigDecimal(tcC), new BigDecimal(tichu));
      //计算 提出数同比
      double tb = cal.percentBigDecimal(new BigDecimal(tichu), new BigDecimal(tichuTQ));
      l.setCainalv(cainalv);
      //l.setPianchalv(pianchalv);
      l.setZhanbi(zhanbi);
      l.setTichuTB(tb);
    }
    PageInfo<JCJYRankBean> res = new PageInfo<>(pList);
    return res;
  }


  //查询当前条件下的  提出 与  采纳  总数
  private JCJYBaseBean selCount(JCJYSelBean sel) {
    JCJYBaseBean c = criminalProDao.selCount(sel);
    return c;
  }

  //饼图 提出与采纳的检察建议性质  占比
  @Override
  public JcjyXsPie pie(JcjyReqDto req, String type) {
    JCJYSelBean sel = this.getSelData(req, type, "pie");
    List<JCJYRankBean> pies = criminalProDao.pie(sel);
    List<String> names = new ArrayList<>();
    List<KVBean> tichuPie = new ArrayList<>();
    List<KVBean> cainaPie = new ArrayList<>();
    for (JCJYRankBean p : pies) {
      String name = p.getName();
      String code = p.getCode();
      int tichu = p.getTichushu();
      int caina = p.getCainashu();
      names.add(name);
      tichuPie.add(new KVBean(name, String.valueOf(tichu), code));
      cainaPie.add(new KVBean(name, String.valueOf(caina), code));
    }
    JcjyXsPie res = new JcjyXsPie();
    res.setNames(names);
    res.setCainaPie(cainaPie);
    res.setTichuPie(tichuPie);
    return res;
  }
}
