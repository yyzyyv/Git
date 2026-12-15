package com.bmsoft.analysis.jrfzzt.service.impl;

import com.bmsoft.analysis.jrfzzt.mapper.JrfzSuspectAnalysisMapper;
import com.bmsoft.analysis.jrfzzt.service.JrfzztSuspectAnalysisService;
import com.bmsoft.analysis.wjztoncase.converter.BasicIndexRQRSConterver;
import com.bmsoft.analysis.wjztoncase.helper.RepackageBySpecialIndexHelper;
import com.bmsoft.analysis.wjztoncase.model.AnalysisIndexRQ;
import com.bmsoft.analysis.wjztoncase.model.AnalysisIndexRS;
import com.bmsoft.analysis.wjztoncase.model.AnalysisIndexRS.Series;
import com.bmsoft.analysis.wjztoncase.model.AnalysisIndexRS.Series.SeriesBuilder;
import com.bmsoft.analysis.wjztoncase.model.AnalysisIndexTemporary;
import com.bmsoft.analysis.wjztoncase.model.BasicIndexRQ;
import com.bmsoft.analysis.wjztoncase.model.BasicIndexRQ.Area;
import com.bmsoft.analysis.wjztoncase.model.BasicIndexRQ.DateInterval;
import com.bmsoft.analysis.wjztoncase.model.BasicIndexRS;
import com.bmsoft.analysis.wjztoncase.model.BasicIndexRS.BasicIndexInfo;
import com.bmsoft.analysis.wjztoncase.model.CodeVsCount;
import com.bmsoft.analysis.wjztoncase.model.IndexModel;
import com.bmsoft.analysis.wjztoncase.model.WjztoncaseRequestDTO;
import com.google.common.base.Joiner;
import com.google.common.base.Preconditions;
import com.google.common.base.Splitter;
import com.google.common.collect.Lists;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * @Classname JrfzztSuspectAnalysisServiceImpl
 * @Description TODO
 * @Date 2019/8/2 9:32
 * @Created by lxh
 */
@Service
public class JrfzztSuspectAnalysisServiceImpl implements JrfzztSuspectAnalysisService {

  private static Gson gson = new Gson();

  @Autowired
  private JrfzSuspectAnalysisMapper jrfzSuspectAnalysisMapper;

  /**
   * @Description （统一化）接口请求参数和返回参数重新包装。多柱单段
   * @date 2019/8/2 17:18
   * @author lxh
   */
  @Override
  public AnalysisIndexRS getSuspectAnalysisInit(WjztoncaseRequestDTO wjztoncaseRequestDTO)
      throws Exception {
    //1. 请求参数格式转化
    BasicIndexRQ basicIndexRQ = BasicIndexRQRSConterver
        .transformToBasicIndexRQ(wjztoncaseRequestDTO);
    //2. 调用接口
    BasicIndexRS basicIndexRS = this.getSuspectAnalysisInit(basicIndexRQ);
    Preconditions.checkNotNull(basicIndexRS);
    //3. 包装返回值
    AnalysisIndexRS analysisIndexRS = BasicIndexRQRSConterver
        .transformToAnalysisIndexRS(basicIndexRS);
    //4. 保存到缓存
    this.saveAnalysisIndexTemporary(AnalysisIndexTemporary.builder()
        .basicIndexRQ(gson.toJson(basicIndexRQ))
        .stage(1)
        .analysisIndexRS(gson.toJson(analysisIndexRS))
        .analysisKey(analysisIndexRS.getAnalysisNo())
        .upView(1)
        .build());
    return analysisIndexRS;
  }

  @Override
  public BasicIndexRS getSuspectAnalysisInit(BasicIndexRQ basicIndexRQ) throws Exception {

    List<BasicIndexInfo> basicIndexInfo = new ArrayList<>();
    //1. 判断是否危驾分析，专题分析名称，如危驾专题分析、金融类犯罪情况分析。。。
    //topicName
    //2. 判断分析指标名称，分析指标名称，如案卡分析、嫌疑人分析
    String analysisIndexName = basicIndexRQ.getAnalysisIndexName();
    if ("2".equals(analysisIndexName)) {
      //嫌疑人
      //3. 获取基础数据指标名称(多个)，英文
      List<String> basicIndexNameList = basicIndexRQ.getBasicIndexName();
      //3.1 根据基础数据指标查询数据库，获取这条数据的其他信息，比如中文名称，单位。。。
      List<IndexModel> indexModelList = jrfzSuspectAnalysisMapper
          .findIndexByBasicIndexCodeIn(basicIndexNameList);
      //4. 地域条件
      //sql中进行判断
      Area area = basicIndexRQ.getArea();
      //5. 日期条件
      //sql中进行判断
      DateInterval dateInterval = basicIndexRQ.getDateInterval();

      indexModelList.forEach(indexModel -> {
        String analysisIndex = indexModel.getAnalysisIndex();
        switch (analysisIndex) {
          case "11":
            //起诉人数
            Long qsrsCount = jrfzSuspectAnalysisMapper
                .countQSRSByAreaAndDateInterval(area, dateInterval);
            basicIndexInfo.add(
                BasicIndexInfo.builder().count(qsrsCount).code(indexModel.getCodeNo())
                    .name(indexModel.getCodeName())
                    .unit(indexModel.getUnit()).build());
            break;
          case "22":
            //不起诉人数
            String sql = "";

            Long bqsrsCount = jrfzSuspectAnalysisMapper
                .countBQSRSByAreaAndDateInterval(area, dateInterval);
            basicIndexInfo.add(
                BasicIndexInfo.builder().count(bqsrsCount).code(indexModel.getCodeNo())
                    .name(indexModel.getCodeName())
                    .unit(indexModel.getUnit()).build());
            break;
          case "33":
            //逮捕人数
            Long dbrsCount = jrfzSuspectAnalysisMapper
                .countDBRSByAreaAndDateInterval(area, dateInterval);
            basicIndexInfo.add(
                BasicIndexInfo.builder().count(dbrsCount).code(indexModel.getCodeNo())
                    .name(indexModel.getCodeName())
                    .unit(indexModel.getUnit()).build());
            break;
          case "44":
            //纠正漏诉人数
            Long jzlsrsCount = jrfzSuspectAnalysisMapper
                .countJZLSRSByAreaAndDateInterval(area, dateInterval);
            basicIndexInfo.add(
                BasicIndexInfo.builder().count(jzlsrsCount).code(indexModel.getCodeNo())
                    .name(indexModel.getCodeName())
                    .unit(indexModel.getUnit()).build());
            break;
          case "55":
            //纠正漏捕人数
            Long jzlbrsCount = jrfzSuspectAnalysisMapper
                .countJZLBRSByAreaAndDateInterval(area, dateInterval);
            basicIndexInfo.add(
                BasicIndexInfo.builder().count(jzlbrsCount).code(indexModel.getCodeNo())
                    .name(indexModel.getCodeName())
                    .unit(indexModel.getUnit()).build());
            break;
          default:
            break;
        }
      });
      return BasicIndexRS.builder()
          .basicIndexInfo(basicIndexInfo)
          .build();
    }
    return null;
  }

  /**
   * @Description 添加分析指标，表现形式为多柱多段
   * @date 2019/8/8 14:08
   * @author lxh
   */
  @Override
  public AnalysisIndexRS getSuspectAnalysisByIndex(AnalysisIndexRQ analysisIndexRQ)
      throws Exception {

    String analysisKey = analysisIndexRQ.getAnalysisKey();
    String crumbsKey = analysisIndexRQ.getCrumbsKey();

    //1. 通过key和面包屑检查缓存是否已经存在
    AnalysisIndexTemporary temporary = jrfzSuspectAnalysisMapper
        .findTemporaryByAnalysisKey(analysisKey, crumbsKey);

    //2. 缓存存在，返回
    if (temporary != null && temporary.getAnalysisIndexRS() != null && !""
        .equals(temporary.getAnalysisIndexRS())) {
      return gson.fromJson(temporary.getAnalysisIndexRS(), AnalysisIndexRS.class);
    }

    //3. 缓存不存在，实时查询
    return this.getLiveSuspectAnalysisByIndex(analysisIndexRQ);
  }

  /**
   * @Description 选择其中一个基础指标下钻。表现形式为多柱单段
   * @date 2019/8/8 14:08
   * @author lx h
   */
  @Override
  public AnalysisIndexRS getDownView(AnalysisIndexRQ analysisIndexRQ) throws Exception {

    //1.
    String analysisKey = analysisIndexRQ.getAnalysisKey();
    String crumbsKey = analysisIndexRQ.getCrumbsKey();
    //1.1 获取第一条数据，更新where条件，更新策略为追加
    AnalysisIndexTemporary firstTemporary = jrfzSuspectAnalysisMapper
        .findFirstTemporaryByAnalysisKey(analysisKey);
    //1.2 通过key和面包屑检查缓存是否已经存在 肯定存在
    AnalysisIndexTemporary temporary = jrfzSuspectAnalysisMapper
        .findTemporaryByAnalysisKey(analysisKey, crumbsKey);

    //2. 获取下钻的基础数据指标 中文名称/英文名称
    String basicIndexCode = analysisIndexRQ.getBasicIndexCode();
    String basicIndexName = analysisIndexRQ.getBasicIndexName();

    //3. 获取缓存信息的返回值，缓存的是多柱多段结果，根据x轴中文名称，找到对应的单柱多段柱子，
    AnalysisIndexRS analysisIndexRSFromDB = gson
        .fromJson(temporary.getAnalysisIndexRS(), AnalysisIndexRS.class);

    List<String> data = analysisIndexRSFromDB.getData();
    int i = data.indexOf(basicIndexName);
    List<Series> series = analysisIndexRSFromDB.getSeries();
    List<Series> newSeries = series.stream().peek(t -> {
      t.setData(Lists.newArrayList(t.getData().get(i)));
    }).collect(Collectors.toList());

    //4. 单柱多段转化多柱单段
    List<String> nameList = new ArrayList<>();
    List<Integer> dataList = new ArrayList<>();

    newSeries.forEach(t -> {
      nameList.add(t.getName());
      dataList.add(t.getData().get(0));
    });

    //由于实体类使用了默认值，所以大于12重新赋值
    SeriesBuilder seriesBuilder = Series.builder();
    if (nameList.size() > 12) {
      seriesBuilder.barWidth(null);
    }
    seriesBuilder.type("bar")
        .stack("使用情况")
        .name("全部")
        .data(dataList);
    AnalysisIndexRS analysisIndexRS = AnalysisIndexRS.builder()
        .data(nameList)
        .series(Lists.newArrayList(seriesBuilder.build()))
        .build();
    //5. 保存到缓存
    this.saveAnalysisIndexTemporary(AnalysisIndexTemporary.builder()
        .analysisKey(analysisIndexRQ.getAnalysisKey())
        .crumbsKey(analysisIndexRQ.getCrumbsKey())
        .crumbsKeyCn(analysisIndexRQ.getCrumbsKeyCn())
        //.basicIndexRQ(gson.toJson(basicIndexRQ))
        .analysisIndexRQ(gson.toJson(analysisIndexRQ))
        .analysisIndexRS(gson.toJson(analysisIndexRS))
        .upView(1)
        .build());
    //6. 更新第一条数据，主要更新where条件，即BasicCondition字段，更新方式为追加，每个条件以英文逗号隔开，
    // 每个条件包括参数和值，用|隔开。第一个条件为基础数据指标，以后都是码表的分类。例如：QSRS|起诉人数,MZ_MC|汉族
    String oldBasicCondition = firstTemporary.getBasicCondition();

    String newBasicCondition = Joiner.on("|").join(basicIndexCode, basicIndexName);
    if (oldBasicCondition != null) {
      newBasicCondition = Joiner.on(",").join(oldBasicCondition, newBasicCondition);
    }
    jrfzSuspectAnalysisMapper.updateAnalysisIndexTemporary(AnalysisIndexTemporary.builder()
        .analysisKey(firstTemporary.getAnalysisKey())
        .basicCondition(newBasicCondition)
        .build());
    return analysisIndexRS;
  }

  /**
   * @Description 上钻。多柱单段
   * @date 2019/8/8 14:08
   * @author lxh
   */
  @Override
  public AnalysisIndexRS getUpView(AnalysisIndexRQ analysisIndexRQ) throws Exception {
    //1. 通过key和面包屑检查缓存是否已经存在 肯定存在
    //这里的缓存数据是多柱单段/多柱多端两张格式，这里取多柱单段的数据，两种格式以upView字段区分
    String analysisKey = analysisIndexRQ.getAnalysisKey();
    String crumbsKey = analysisIndexRQ.getCrumbsKey();
    AnalysisIndexTemporary temporary = jrfzSuspectAnalysisMapper
        .findTemporaryByAnalysisKeyAndUpView(analysisKey, crumbsKey, 1);

    //2. 拿到缓存数据，这里的缓存数据是多柱单段
    AnalysisIndexRS analysisIndexRSFromDB = gson
        .fromJson(temporary.getAnalysisIndexRS(), AnalysisIndexRS.class);

    //3. 跟新第一条数据,即where条件发生变化
    String newBasicCondition = "";
    if (!"".equals(crumbsKey)) {
      List<String> crumbsKeyArr = analysisIndexRQ.getCrumbsKeyArr();

      AnalysisIndexTemporary firstTemporary = jrfzSuspectAnalysisMapper
          .findFirstTemporaryByAnalysisKey(analysisKey);
      String oldBasicCondition = firstTemporary.getBasicCondition();
      List<String> newBasicConditionList = new ArrayList<>();
      List<String> oldBasicConditionList = Splitter.on(",").splitToList(oldBasicCondition);

      if (crumbsKeyArr.size() > 1) {

        for (String old : oldBasicConditionList) {
          List<String> perOld = Splitter.on("|").splitToList(old);
          if (perOld.get(0).equals(crumbsKeyArr.get(crumbsKeyArr.size() - 2))) {
            newBasicConditionList.add(old);
            break;
          }
          newBasicConditionList.add(old);
        }
        newBasicCondition = Joiner.on(",").join(newBasicConditionList);

      } else {
        newBasicConditionList.add(oldBasicConditionList.get(0));
      }

    }
    jrfzSuspectAnalysisMapper.updateAnalysisIndexTemporary(AnalysisIndexTemporary.builder()
        .analysisKey(analysisKey)
        .basicCondition(newBasicCondition)
        .build());

    //4. 删除当前数据之后的数据
    jrfzSuspectAnalysisMapper.deleteTemporaryByAnalysisKeyAndIdGt(temporary);

    return analysisIndexRSFromDB;
  }

  /**
   * @Description 上钻。多柱多段
   * @date 2019/8/8 14:08
   * @author lxh
   */
  @Override
  public AnalysisIndexRS getUpViewNew(AnalysisIndexRQ analysisIndexRQ) throws Exception {
    //1. 通过key和面包屑检查缓存是否已经存在 肯定存在
    //这里的缓存数据是多柱单段/多柱多端两张格式，这里取多柱多段的数据，两种格式以upView字段区分
    String analysisKey = analysisIndexRQ.getAnalysisKey();
    String crumbsKey = analysisIndexRQ.getCrumbsKey();
    AnalysisIndexTemporary temporary = jrfzSuspectAnalysisMapper
        .findTemporaryByAnalysisKeyAndUpViewNot(analysisKey, crumbsKey);

    //2. 拿到缓存数据，这里的缓存数据是多柱多段
    AnalysisIndexRS analysisIndexRSFromDB = gson
        .fromJson(temporary.getAnalysisIndexRS(), AnalysisIndexRS.class);

    //3. 跟新第一条数据,即where条件发生变化
    String newBasicCondition = null;
    if (!"".equals(crumbsKey)) {
      List<String> crumbsKeyArr = analysisIndexRQ.getCrumbsKeyArr();

      AnalysisIndexTemporary firstTemporary = jrfzSuspectAnalysisMapper
          .findFirstTemporaryByAnalysisKey(analysisKey);

      String oldBasicCondition = firstTemporary.getBasicCondition();
      if (oldBasicCondition != null) {
        List<String> newBasicConditionList = new ArrayList<>();
        List<String> oldBasicConditionList = Splitter.on(",").splitToList(oldBasicCondition);

        if (crumbsKeyArr.size() > 1) {

          for (String old : oldBasicConditionList) {
            List<String> perOld = Splitter.on("|").splitToList(old);
            if (perOld.get(0).equals(crumbsKeyArr.get(crumbsKeyArr.size() - 2))) {
              break;
            }
            newBasicConditionList.add(old);
          }
          newBasicCondition = Joiner.on(",").join(newBasicConditionList);
        }
      }
    }

    jrfzSuspectAnalysisMapper.updateAnalysisIndexTemporary(AnalysisIndexTemporary.builder()
        .analysisKey(analysisKey)
        .basicCondition(newBasicCondition)
        .build());

    //4. 删除当前数据之后的数据
    jrfzSuspectAnalysisMapper.deleteTemporaryByAnalysisKeyAndIdGt(temporary);

    return analysisIndexRSFromDB;
  }

  @Override
  public List<AnalysisIndexTemporary> findAllTemporaryByAnalysisKey(String analysisKey)
      throws Exception {
    return jrfzSuspectAnalysisMapper.findAllTemporaryByAnalysisKey(analysisKey);
  }

  private AnalysisIndexRS getLiveSuspectAnalysisByIndex(AnalysisIndexRQ analysisIndexRQ) {

    List<BasicIndexInfo> basicIndexInfoList = new ArrayList<>();

    //1. 通过key获取嫌疑人基础指标缓存 必定存在，即获取第一条数据，主要是拿到where条件BasicCondition字段
    AnalysisIndexTemporary firstTemporary = jrfzSuspectAnalysisMapper
        .findFirstTemporaryByAnalysisKey(analysisIndexRQ.getAnalysisKey());
    Preconditions.checkNotNull(firstTemporary);

    //1.1 判断是否第一次下钻
    boolean isNoFirst = false;
    if (firstTemporary.getBasicCondition() != null && !""
        .equals(firstTemporary.getBasicCondition())) {
      isNoFirst = true;
    }
    //1.2 获取上一次分析的结果(lastTemporary) 和group by 的code (lastAnalysisIndex)
    //上次分析的结果用来包装返回结果数据；
    //上次的group by code用来拼接sql
    AnalysisIndexTemporary lastTemporary = null;
    String lastAnalysisIndex = "";
    if (isNoFirst) {
      String analysisKey = analysisIndexRQ.getAnalysisKey();
      String crumbsKey = analysisIndexRQ.getCrumbsKey();
      List<String> asList = Splitter.on(",").splitToList(crumbsKey);
      List<String> stringList = new ArrayList<>(asList);
      stringList.remove(stringList.size() - 1);
      String join = Joiner.on(",").join(stringList);
      lastTemporary = jrfzSuspectAnalysisMapper
          .findTemporaryByAnalysisKeyAndUpView(analysisKey, join, 1);
      lastAnalysisIndex = stringList.get(stringList.size() - 1);

    }

    //2. 获取分析数据指标名称(单个)
    List<String> analysisIndexList = Splitter.on(",").splitToList(analysisIndexRQ.getCrumbsKey());
    IndexModel analysisIndexModel = jrfzSuspectAnalysisMapper
        .findIndexByAnalysisIndexCode(analysisIndexList.get(analysisIndexList.size() - 1));

    //3. 获取基础数据指标名称(多个)
    BasicIndexRQ basicIndexRQ = gson.fromJson(firstTemporary.getBasicIndexRQ(), BasicIndexRQ.class);
    List<String> basicIndexNameList = basicIndexRQ.getBasicIndexName();
    List<IndexModel> indexModelList = jrfzSuspectAnalysisMapper
        .findIndexByBasicIndexCodeIn(basicIndexNameList);
    //3.1 如果不是第一次下钻则进行此方法,过滤基础指标
    List<String> basicConditionList = new ArrayList<>();
    if (isNoFirst) {
      basicConditionList = Splitter.on(",")
          .splitToList(firstTemporary.getBasicCondition());

      //第一项是基础指标,其余都是x轴分类条件
      List<String> basicIndexCodeVsName = Splitter.on("|").splitToList(basicConditionList.get(0));
      indexModelList = indexModelList.stream()
          .filter(t -> t.getCodeName().equals(basicIndexCodeVsName.get(1)))
          .collect(Collectors.toList());

    }
    //4. 地域条件
    //sql中进行判断
    Area area = basicIndexRQ.getArea();
    //5. 日期条件
    //sql中进行判断
    DateInterval dateInterval = basicIndexRQ.getDateInterval();

    for (IndexModel indexModel : indexModelList) {

      String analysisIndex = indexModel.getAnalysisIndex();
      switch (analysisIndex) {
        case "11":
          //起诉人数
          //非第一次钻都会有条件
          String qsrsConditionSql = getConditionSql(basicConditionList);
          String qsrs =
              lastAnalysisIndex != null && !"".equals(lastAnalysisIndex) ? ", CASE "
                  + "WHEN " + lastAnalysisIndex + " IS NULL THEN '其他或空' "
                  + "ELSE " + lastAnalysisIndex + " END lastCode " : "";
          String qsrsSql =
              "select COUNT(1) as count, CASE "
                  + "WHEN " + analysisIndexModel.getCodeNo() + " IS NULL THEN '其他或空' "
                  + "ELSE " + analysisIndexModel.getCodeNo() + " END code "
                  + qsrs
                  + "from TYYW_GG_AJJBXX A "
                  + "inner join TYYW_GG_XYRJBXX B on A.bmsah = B.bmsah "
                  + "INNER JOIN DIM_ORGNAZITION_QG E ON A.CBDW_BM = E.ORG_LEV4_CODE "
                  + " INNER JOIN DIM_AY F ON A.YSAY_AYDM = F.DM3 "
                  //+ "INNER JOIN DIM_AJLB G ON A.AJLB_BM=G.AJLBBM "
                  + "inner join TYYW_GS_SCQS H on A.bmsah = H.bmsah "
                  + "inner join TYYW_GS_XYRQK I on B.bmsah = I.bmsah and B.xyrbh = I.xyrbh "
                  + "WHERE A.AJLB_BM = '0301' "
                  + "AND (F.DM2 = '9903103050000' or F.DM2 = '9903103040000') "
                  + "AND H.SJQK_MC = '起诉' ";
          if (!"".equals(qsrsConditionSql)) {
            qsrsSql = qsrsSql + qsrsConditionSql;
          }
          if (dateInterval != null) {
            qsrsSql = qsrsSql + "and I.SJRQ>= '" + dateInterval.getFrom() + "' AND I.SJRQ <= '"
                + dateInterval.getTo() + "' ";
          }
          if (area != null) {
            if (area.getProvinceCode() != null && !"".equals(area.getProvinceCode())) {
              qsrsSql = qsrsSql + "and E.ORG_LEV2_CODE = '" + area.getProvinceCode() + "' ";
            }
            if (area.getCityCode() != null && !"".equals(area.getCityCode())) {
              qsrsSql = qsrsSql + "and E.ORG_LEV3_CODE = '" + area.getCityCode() + "' ";
            }
            if (area.getTownCode() != null && !"".equals(area.getTownCode())) {
              qsrsSql = qsrsSql + "and E.ORG_LEV4_CODE = '" + area.getTownCode() + "' ";
            }
          }

          String qsrsGroupBySql = "";
          if (analysisIndexList.size() > 2) {
            qsrsGroupBySql = Joiner.on(",").join(Lists
                .newArrayList(analysisIndexList.get(analysisIndexList.size() - 1),
                    analysisIndexList.get(analysisIndexList.size() - 2)));
          } else {
            qsrsGroupBySql = analysisIndexRQ.getCrumbsKey();
          }
          qsrsSql = qsrsSql + "group by " + qsrsGroupBySql + " ";
          qsrsSql = qsrsSql + "order by " + qsrsGroupBySql + " ";

          basicIndexInfoList
              .addAll(getResult(lastTemporary, isNoFirst, indexModel, qsrsSql, analysisIndexModel,
                  lastAnalysisIndex));
          break;
        case "22":
          //不起诉人数
          //非第一次钻都会有条件
          String bqsrsConditionSql = getConditionSql(basicConditionList);
          String bqsrs =
              lastAnalysisIndex != null && !"".equals(lastAnalysisIndex) ? ", CASE "
                  + "WHEN " + lastAnalysisIndex + " IS NULL THEN '其他或空' "
                  + "ELSE " + lastAnalysisIndex + " END lastCode " : "";
          String bqsrsSql =
              "select COUNT(1) as count, CASE "
                  + "WHEN " + analysisIndexModel.getCodeNo() + " IS NULL THEN '其他或空' "
                  + "ELSE " + analysisIndexModel.getCodeNo() + " END code "
                  + bqsrs
                  + "from TYYW_GG_AJJBXX A "
                  + "INNER JOIN TYYW_GG_XYRJBXX B ON A.BMSAH = B.BMSAH "
                  + "INNER JOIN DIM_ORGNAZITION_QG E ON A.CBDW_BM = E.ORG_LEV4_CODE "
                  + "INNER JOIN DIM_AY F ON A.YSAY_AYDM=F.DM3 "
                  //+ "INNER JOIN DIM_AJLB G ON A.AJLB_BM=G.AJLBBM\n"
                  + "INNER JOIN TYYW_GS_SCQS H ON A.BMSAH = H.BMSAH "
                  + "INNER JOIN TYYW_GS_XYRQK I ON B.BMSAH = I.BMSAH AND B.XYRBH = I.XYRBH "
                  + "WHERE A.AJLB_BM = '0301' "
                  + "AND H.SJQK_MC LIKE '%不起诉%' "
                  + "AND (F.DM2 = '9903103050000' or F.DM2 = '9903103040000') ";
          if (!"".equals(bqsrsConditionSql)) {
            bqsrsSql = bqsrsSql + bqsrsConditionSql;
          }
          if (dateInterval != null) {
            bqsrsSql = bqsrsSql + "and H.SJRQ >= '" + dateInterval.getFrom() + "' AND H.SJRQ <= '"
                + dateInterval.getTo() + "' ";
          }
          if (area != null) {
            if (area.getProvinceCode() != null && !"".equals(area.getProvinceCode())) {
              bqsrsSql = bqsrsSql + "and E.ORG_LEV2_CODE = '" + area.getProvinceCode() + "' ";
            }
            if (area.getCityCode() != null && !"".equals(area.getCityCode())) {
              bqsrsSql = bqsrsSql + "and E.ORG_LEV3_CODE = '" + area.getCityCode() + "' ";
            }
            if (area.getTownCode() != null && !"".equals(area.getTownCode())) {
              bqsrsSql = bqsrsSql + "and E.ORG_LEV4_CODE = '" + area.getTownCode() + "' ";
            }
          }

          String bqsrsGroupBySql = "";
          if (analysisIndexList.size() > 2) {
            bqsrsGroupBySql = Joiner.on(",").join(Lists
                .newArrayList(analysisIndexList.get(analysisIndexList.size() - 1),
                    analysisIndexList.get(analysisIndexList.size() - 2)));
          } else {
            bqsrsGroupBySql = analysisIndexRQ.getCrumbsKey();
          }
          bqsrsSql = bqsrsSql + "group by " + bqsrsGroupBySql + " ";
          bqsrsSql = bqsrsSql + "order by " + bqsrsGroupBySql + " ";

          basicIndexInfoList.addAll(
              getResult(lastTemporary, isNoFirst, indexModel, bqsrsSql, analysisIndexModel,
                  lastAnalysisIndex));
          break;
        case "33":
          //逮捕人数
          //非第一次钻都会有条件
          String dbrsConditionSql = getConditionSql(basicConditionList);
          String dbrs =
              lastAnalysisIndex != null && !"".equals(lastAnalysisIndex) ? ", CASE "
                  + "WHEN " + lastAnalysisIndex + " IS NULL THEN '其他或空' "
                  + "ELSE " + lastAnalysisIndex + " END lastCode " : "";
          String dbrsSql =
              "select COUNT(1) as count, CASE "
                  + "WHEN " + analysisIndexModel.getCodeNo() + " IS NULL THEN '其他或空' "
                  + "ELSE " + analysisIndexModel.getCodeNo() + " END code "
                  + dbrs
                  + "from TYYW_GG_AJJBXX A "
                  + "inner join TYYW_GG_XYRJBXX B on A.bmsah = B.bmsah "
                  + "inner join TYYW_ZJ_SCDB C on A.bmsah = C.bmsah "
                  + "inner join TYYW_ZJ_FZXYR D on D.bmsah = B.bmsah AND B.XYRBH = D.XYRBH "
                  + "INNER JOIN DIM_ORGNAZITION_QG E ON A.CBDW_BM = E.ORG_LEV4_CODE "
                  + "INNER JOIN DIM_AY F ON A.YSAY_AYDM = F.DM3 "
                  //+ "INNER JOIN DIM_AJLB G ON A.AJLB_BM=G.AJLBBM\n"
                  + "WHERE (C.SJCLJG_MC = '批准逮捕' OR C.SJCLJG_MC = '决定逮捕') "
                  + "AND (F.DM2 = '9903103050000' or F.DM2 = '9903103040000') ";
          if (!"".equals(dbrsConditionSql)) {
            dbrsSql = dbrsSql + dbrsConditionSql;
          }
          if (dateInterval != null) {
            dbrsSql =
                dbrsSql + "and C.SJRQ >= '" + dateInterval.getFrom() + "' AND C.SJRQ <= '"
                    + dateInterval.getTo() + "' ";
          }
          if (area != null) {
            if (area.getProvinceCode() != null && !"".equals(area.getProvinceCode())) {
              dbrsSql = dbrsSql + "and E.ORG_LEV2_CODE = '" + area.getProvinceCode() + "' ";
            }
            if (area.getCityCode() != null && !"".equals(area.getCityCode())) {
              dbrsSql = dbrsSql + "and E.ORG_LEV3_CODE = '" + area.getCityCode() + "' ";
            }
            if (area.getTownCode() != null && !"".equals(area.getTownCode())) {
              dbrsSql = dbrsSql + "and E.ORG_LEV4_CODE = '" + area.getTownCode() + "' ";
            }
          }

          String dbrsGroupBySql = "";
          if (analysisIndexList.size() > 2) {
            dbrsGroupBySql = Joiner.on(",").join(Lists
                .newArrayList(analysisIndexList.get(analysisIndexList.size() - 1),
                    analysisIndexList.get(analysisIndexList.size() - 2)));
          } else {
            dbrsGroupBySql = analysisIndexRQ.getCrumbsKey();
          }
          dbrsSql = dbrsSql + "group by " + dbrsGroupBySql + " ";
          dbrsSql = dbrsSql + "order by " + dbrsGroupBySql + " ";

          basicIndexInfoList.addAll(
              getResult(lastTemporary, isNoFirst, indexModel, dbrsSql, analysisIndexModel,
                  lastAnalysisIndex));
          break;
        case "44":
          //纠正漏诉人数
          //非第一次钻都会有条件
          String jzlsrsConditionSql = getConditionSql(basicConditionList);
          String jzlsrs =
              lastAnalysisIndex != null && !"".equals(lastAnalysisIndex) ? ", CASE "
                  + "WHEN " + lastAnalysisIndex + " IS NULL THEN '其他或空' "
                  + "ELSE " + lastAnalysisIndex + " END lastCode " : "";
          String jzlsrsSql =
              "select COUNT(1) as count, CASE "
                  + "WHEN " + analysisIndexModel.getCodeNo() + " IS NULL THEN '其他或空' "
                  + "ELSE " + analysisIndexModel.getCodeNo() + " END code "
                  + jzlsrs
                  + "from TYYW_GG_AJJBXX A "
                  + "inner join TYYW_GG_XYRJBXX B on A.bmsah = B.bmsah "
                  + "INNER JOIN DIM_ORGNAZITION_QG E ON A.CBDW_BM = E.ORG_LEV4_CODE "
                  + "INNER JOIN DIM_AY F ON A.YSAY_AYDM = F.DM3 "
                  //+ "INNER JOIN DIM_AJLB G ON A.AJLB_BM=G.AJLBBM\n"
                  + "inner join TYYW_GS_SCQS H on A.bmsah = H.bmsah "
                  + "inner join TYYW_GS_XYRQK I on I.bmsah = B.bmsah AND B.XYRBH = I.XYRBH "
                  + "WHERE (F.DM2 = '9903103050000' or F.DM2 = '9903103040000') "
                  + "AND I.SFJZLBDX = 'Y' "
                  + "AND H.SJQK_MC = '起诉' ";
          if (!"".equals(jzlsrsConditionSql)) {
            jzlsrsSql = jzlsrsSql + jzlsrsConditionSql;
          }
          if (dateInterval != null) {
            jzlsrsSql =
                jzlsrsSql + "and H.SJRQ  >= '" + dateInterval.getFrom() + "' AND H.SJRQ <= '"
                    + dateInterval.getTo() + "' ";
          }
          if (area != null) {
            if (area.getProvinceCode() != null && !"".equals(area.getProvinceCode())) {
              jzlsrsSql = jzlsrsSql + "and E.ORG_LEV2_CODE = '" + area.getProvinceCode() + "' ";
            }
            if (area.getCityCode() != null && !"".equals(area.getCityCode())) {
              jzlsrsSql = jzlsrsSql + "and E.ORG_LEV3_CODE = '" + area.getCityCode() + "' ";
            }
            if (area.getTownCode() != null && !"".equals(area.getTownCode())) {
              jzlsrsSql = jzlsrsSql + "and E.ORG_LEV4_CODE = '" + area.getTownCode() + "' ";
            }
          }

          String jzlsrsGroupBySql = "";
          if (analysisIndexList.size() > 2) {
            jzlsrsGroupBySql = Joiner.on(",").join(Lists
                .newArrayList(analysisIndexList.get(analysisIndexList.size() - 1),
                    analysisIndexList.get(analysisIndexList.size() - 2)));
          } else {
            jzlsrsGroupBySql = analysisIndexRQ.getCrumbsKey();
          }
          jzlsrsSql = jzlsrsSql + "group by " + jzlsrsGroupBySql + " ";
          jzlsrsSql = jzlsrsSql + "order by " + jzlsrsGroupBySql + " ";

          basicIndexInfoList
              .addAll(
                  getResult(lastTemporary, isNoFirst, indexModel, jzlsrsSql, analysisIndexModel,
                      lastAnalysisIndex));
          break;
        case "55":
          //纠正漏捕人数
          //非第一次钻都会有条件
          String jzlbrsConditionSql = getConditionSql(basicConditionList);
          String jzlbrs =
              lastAnalysisIndex != null && !"".equals(lastAnalysisIndex) ? ", CASE "
                  + "WHEN " + lastAnalysisIndex + " IS NULL THEN '其他或空' "
                  + "ELSE " + lastAnalysisIndex + " END lastCode " : "";
          String jzlbrsSql =
              "select COUNT(1) as count, CASE "
                  + "WHEN " + analysisIndexModel.getCodeNo() + " IS NULL THEN '其他或空' "
                  + "ELSE " + analysisIndexModel.getCodeNo() + " END code "
                  + jzlbrs
                  + "from TYYW_GG_AJJBXX A "
                  + "inner join TYYW_GG_XYRJBXX B on A.bmsah = B.bmsah "
                  + "inner join TYYW_ZJ_SCDB C on A.bmsah = C.bmsah "
                  + "inner join TYYW_ZJ_FZXYR D on D.bmsah = B.bmsah AND B.XYRBH = D.XYRBH "
                  + "INNER JOIN DIM_ORGNAZITION_QG E ON A.CBDW_BM = E.ORG_LEV4_CODE "
                  + "INNER JOIN DIM_AY F ON A.YSAY_AYDM = F.DM3 "
                  //+ "INNER JOIN DIM_AJLB G ON A.AJLB_BM=G.AJLBBM\n"
                  + "WHERE A.AJLB_BM IN ('0201','0214') "
                  + "AND (F.DM2 = '9903103050000' or F.DM2 = '9903103040000') "
                  + "AND D.SFWJYTQDBDFZXYR = 'Y' "
                  + "AND (C.SJCLJG_MC = '批准逮捕' OR C.SJCLJG_MC = '决定逮捕') ";
          if (!"".equals(jzlbrsConditionSql)) {
            jzlbrsSql = jzlbrsSql + jzlbrsConditionSql;
          }
          if (dateInterval != null) {
            jzlbrsSql =
                jzlbrsSql + "and C.SJRQ >= '" + dateInterval.getFrom() + "' AND C.SJRQ <= '"
                    + dateInterval.getTo() + "' ";
          }
          if (area != null) {
            if (area.getProvinceCode() != null && !"".equals(area.getProvinceCode())) {
              jzlbrsSql = jzlbrsSql + "and E.ORG_LEV2_CODE = '" + area.getProvinceCode() + "' ";
            }
            if (area.getCityCode() != null && !"".equals(area.getCityCode())) {
              jzlbrsSql = jzlbrsSql + "and E.ORG_LEV3_CODE = '" + area.getCityCode() + "' ";
            }
            if (area.getTownCode() != null && !"".equals(area.getTownCode())) {
              jzlbrsSql = jzlbrsSql + "and E.ORG_LEV4_CODE = '" + area.getTownCode() + "' ";
            }
          }

          String jzlbrsGroupBySql = "";
          if (analysisIndexList.size() > 2) {
            jzlbrsGroupBySql = Joiner.on(",").join(Lists
                .newArrayList(analysisIndexList.get(analysisIndexList.size() - 1),
                    analysisIndexList.get(analysisIndexList.size() - 2)));
          } else {
            jzlbrsGroupBySql = analysisIndexRQ.getCrumbsKey();
          }
          jzlbrsSql = jzlbrsSql + "group by " + jzlbrsGroupBySql + " ";
          jzlbrsSql = jzlbrsSql + "order by " + jzlbrsGroupBySql + " ";

          basicIndexInfoList
              .addAll(getResult(lastTemporary, isNoFirst, indexModel, jzlbrsSql, analysisIndexModel,
                  lastAnalysisIndex));

          break;
        default:
          break;
      }
    }

    //分析指标分类，按最大容量。 案例：按民族分：起诉人数有20个民族，不起诉人数有25个名族，相同民族有10个。共计民族种类35个
    Set<String> nameSet = new HashSet<>();
    basicIndexInfoList.forEach(basicIndexInfo -> {
      basicIndexInfo.getCodeVsCountList().forEach(codeVsCount -> {
        nameSet.add(codeVsCount.getCode());
      });
    });

    basicIndexInfoList.forEach(basicIndexInfo -> {
      //当前容量。 案例：起诉人数20个民族/25个民族
      List<String> perCodeList = Lists
          .transform(basicIndexInfo.getCodeVsCountList(), CodeVsCount::getCode);
      //最大容量。 案例：民族种类35个
      nameSet.forEach(code -> {
        if (!perCodeList.contains(code)) {
          basicIndexInfo.getCodeVsCountList()
              .add(CodeVsCount.builder().code(code).count(0).build());
        }
      });
    });

    //排序 保证每个柱子的分类集合顺序一致
    basicIndexInfoList.forEach(basicIndexInfo -> {
      Collections.sort(basicIndexInfo.getCodeVsCountList());
    });
    //拿到第一颗柱，分类属性最全。 案例：起诉人数为第一颗柱，不起诉人数为第二颗柱
    //包含所有分类，共包含35个民族
    List<Series> seriesList = new ArrayList<>();
    basicIndexInfoList.get(0).getCodeVsCountList().forEach(codeVsCount -> {
      seriesList.add(Series.builder()
          .type("bar")
          .barWidth(50)
          .stack("使用情况")
          .name(codeVsCount.getCode())
          .data(Lists.newArrayList(codeVsCount.getCount()))
          .build());
    });

    //柱子名称
    List<String> nameList = new ArrayList<>();

    for (int i = 0; i < basicIndexInfoList.size(); i++) {
      BasicIndexInfo basicIndexInfo = basicIndexInfoList.get(i);
      nameList.add(basicIndexInfo.getName());

      //从第二颗柱子开始，因为已经有第一颗柱子了
      if (i != 0) {

        //包含35个民族的数量
        List<Integer> dataList = Lists
            .transform(basicIndexInfo.getCodeVsCountList(), CodeVsCount::getCount);

        for (int k = 0; k < basicIndexInfoList.size(); k++) {

          if (i == k) {
            for (int m = 0; m < seriesList.size(); m++) {
              seriesList.get(m).getData().add(dataList.get(m));
            }
          }
        }
      }
    }

    //如果x轴超过12个，barWidth 属性不要。
    if (nameList.size() > 12) {
      seriesList.forEach(t -> t.setBarWidth(null));
    }
    AnalysisIndexRS analysisIndexRS = AnalysisIndexRS.builder().data(nameList).series(seriesList)
        .build();

    //4. 保存到缓存
    this.saveAnalysisIndexTemporary(AnalysisIndexTemporary.builder()
        .analysisKey(analysisIndexRQ.getAnalysisKey())
        .crumbsKey(analysisIndexRQ.getCrumbsKey())
        .crumbsKeyCn(analysisIndexRQ.getCrumbsKeyCn())
        .basicIndexRQ(gson.toJson(basicIndexRQ))
        .analysisIndexRQ(gson.toJson(analysisIndexRQ))
        .analysisIndexRS(gson.toJson(analysisIndexRS))
        .build());
    return analysisIndexRS;
  }

  private void saveAnalysisIndexTemporary(AnalysisIndexTemporary build) {
    jrfzSuspectAnalysisMapper.insertAnalysisIndexTemporary(build);
  }

  private String getConditionSql(List<String> basicConditionList) {

    //模糊查询
    //籍贯
    //户籍所在地
    //住所地
    List<String> area = Lists.newArrayList("B.CSD_MC", "B.HJSZD_MC", "B.ZSD_MC");
    //大于小于
    //作案时年龄
    //年龄
    //羁押天数
    List<String> ageAndDay = Lists.newArrayList("B.ZASNL", "B.NL", "B.JYTS");
    //1.是否主犯2.是否担任实职3.是否单位领导4.是否农村基层组织人员5.是否在逃
    //6.是否党委政府领导7.是否为两级以上人大代表8.是否为两级以上政协委员9.是否村级组织人员10.是否残疾人
    //Y是
    //N否
    List<String> yesOrNo = Lists
        .newArrayList("B.SFZF", "B.SFDRSZ", "B.SFDWLD", "B.SFNCJCZZRY", "B.SFZT",
            "B.SFDWZFLD", "B.SFWLJYSRDDB", "B.SFWLJYSZXWY", "B.SFCJZZRY", "B.SFCJR");
    //羁押预警状态
    //0没有预警或超期
    //1羁押期限预警
    //2羁押期限超期
    List<String> status = Lists.newArrayList("B.JYYJZT");

    String conditionSql = "";
    if (basicConditionList.size() > 1) {
      List<String> newBasicConditionList = new ArrayList<>(basicConditionList);
      newBasicConditionList.remove(0);
      for (String condition : newBasicConditionList) {
        List<String> codeVsName = Splitter.on("|")
            .splitToList(condition);
        if (area.contains(codeVsName.get(0))) {
          //包含
          if ("其他或空".equals(codeVsName.get(1))) {
            conditionSql =
                conditionSql + "and " + codeVsName.get(0) + " is null ";
          } else {
            conditionSql =
                conditionSql + "and " + codeVsName.get(0) + " like '%" + codeVsName.get(1) + "%' ";
          }
        } else if (ageAndDay.contains(codeVsName.get(0))) {
          //大于小于
          if ("其他或空".equals(codeVsName.get(1))) {
            conditionSql =
                conditionSql + "and " + codeVsName.get(0) + " is null ";
          } else {
            String newCodeVsName = codeVsName.get(1).replaceAll("以上", "");
            List<String> stringList = Splitter.on("-").splitToList(newCodeVsName);
            if (stringList.size() > 1) {
              conditionSql =
                  conditionSql + "and " + codeVsName.get(0) + " > '" + stringList.get(0) + "' and "
                      + codeVsName.get(0) + " < '" + stringList.get(1) + "' ";
            } else {
              conditionSql =
                  conditionSql + "and " + codeVsName.get(0) + " > '" + stringList.get(0) + "' ";
            }
          }
        } else if (yesOrNo.contains(codeVsName.get(0))) {
          //是否
          if ("其他或空".equals(codeVsName.get(1))) {
            conditionSql =
                conditionSql + "and " + codeVsName.get(0) + " is null ";
          } else if ("是".equals(codeVsName.get(1))) {
            conditionSql =
                conditionSql + "and " + codeVsName.get(0) + " = 'Y' ";
          } else if ("否".equals(codeVsName.get(1))) {
            conditionSql =
                conditionSql + "and " + codeVsName.get(0) + " = 'N' ";
          } else {
            conditionSql =
                conditionSql + "and " + codeVsName.get(0) + " = '" + codeVsName.get(1) + "' ";
          }
        } else if (status.contains(codeVsName.get(0))) {
          //状态
          if ("其他或空".equals(codeVsName.get(1))) {
            conditionSql =
                conditionSql + "and " + codeVsName.get(0) + " is null ";
          } else if ("没有预警或超期".equals(codeVsName.get(1))) {
            conditionSql =
                conditionSql + "and " + codeVsName.get(0) + " = '0' ";
          } else if ("羁押期限预警".equals(codeVsName.get(1))) {
            conditionSql =
                conditionSql + "and " + codeVsName.get(0) + " = '1' ";
          } else if ("羁押期限超期".equals(codeVsName.get(1))) {
            conditionSql =
                conditionSql + "and " + codeVsName.get(0) + " = '2' ";
          } else {
            conditionSql =
                conditionSql + "and " + codeVsName.get(0) + " = '" + codeVsName.get(1) + "' ";
          }
        } else {
          if ("其他或空".equals(codeVsName.get(1))) {
            conditionSql =
                conditionSql + "and " + codeVsName.get(0) + " is null ";
          } else {
            conditionSql =
                conditionSql + "and " + codeVsName.get(0) + " = '" + codeVsName.get(1) + "' ";
          }
        }
      }
    }
    return conditionSql;
  }

  private List<BasicIndexInfo> getResult(AnalysisIndexTemporary lastTemporary, boolean isNoFirst,
      IndexModel indexModel, String qsrsSql, IndexModel analysisIndexModel,
      String lastAnalysisIndex) {

    List<BasicIndexInfo> basicIndexInfoList = new ArrayList<>();

    List<CodeVsCount> qsrsCodeVsCountList = jrfzSuspectAnalysisMapper
        .getResultBySql(qsrsSql);

    // 特殊分析指标替换成中文名称
    qsrsCodeVsCountList = this
        .replaceEnToCn(qsrsCodeVsCountList, analysisIndexModel.getCodeNo(), lastAnalysisIndex);

    //特殊分析指标需要重新包装，比如年龄需要分段展示，比如1-18，19-30，31-50，50以上
    qsrsCodeVsCountList = RepackageBySpecialIndexHelper
        .repackage(isNoFirst, qsrsCodeVsCountList, analysisIndexModel, lastAnalysisIndex);

    //非第一次分析，需要重现包装返回值。
    if (isNoFirst) {
      AnalysisIndexRS analysisIndexRSFromDB = gson
          .fromJson(lastTemporary.getAnalysisIndexRS(), AnalysisIndexRS.class);

      //拿到上一次分类的结果
      List<String> lastCodeList = analysisIndexRSFromDB.getData();
      for (String lastCodeName : lastCodeList) {
        List<CodeVsCount> collect = qsrsCodeVsCountList.stream()
            .filter(t -> t.getLastCode().equals(lastCodeName)).collect(Collectors.toList());
        basicIndexInfoList.add(
            BasicIndexInfo.builder()
                //.code()
                .name(lastCodeName)
                .unit(indexModel.getUnit())
                .codeVsCountList(collect)
                .build());
      }

    } else {
      basicIndexInfoList.add(
          BasicIndexInfo.builder().code(indexModel.getCodeNo())
              .name(indexModel.getCodeName())
              .unit(indexModel.getUnit())
              .codeVsCountList(qsrsCodeVsCountList)
              .build());
    }

    return basicIndexInfoList;
  }

  private List<CodeVsCount> replaceEnToCn(List<CodeVsCount> qsrsCodeVsCountList, String codeNo,
      String lastAnalysisIndex) {

    //1.是否主犯2.是否担任实职3.是否单位领导4.是否农村基层组织人员5.是否在逃
    //6.是否党委政府领导7.是否为两级以上人大代表8.是否为两级以上政协委员9.是否村级组织人员10.是否残疾人
    //Y是
    //N否
    List<String> yesOrNo = Lists
        .newArrayList("B.SFZF", "B.SFDRSZ", "B.SFDWLD", "B.SFNCJCZZRY", "B.SFZT",
            "B.SFDWZFLD", "B.SFWLJYSRDDB", "B.SFWLJYSZXWY", "B.SFCJZZRY", "B.SFCJR");
    //羁押预警状态
    //0没有预警或超期
    //1羁押期限预警
    //2羁押期限超期
    List<String> status = Lists.newArrayList("B.JYYJZT");

    //上一次分析指标
    if (lastAnalysisIndex != null && !"".equals(lastAnalysisIndex)) {

      //是否
      if (yesOrNo.contains(lastAnalysisIndex)) {
        qsrsCodeVsCountList = qsrsCodeVsCountList.stream().peek(t -> {
          if (t.getLastCode().equals("Y")) {
            t.setLastCode("是");
          } else if (t.getLastCode().equals("N")) {
            t.setLastCode("否");
          }
        }).collect(Collectors.toList());
      } else if (status.contains(lastAnalysisIndex)) {
        qsrsCodeVsCountList = qsrsCodeVsCountList.stream().peek(t -> {
          if (t.getLastCode().equals("0")) {
            t.setLastCode("没有预警或超期");
          } else if (t.getLastCode().equals("1")) {
            t.setLastCode("羁押期限预警");
          } else if (t.getLastCode().equals("2")) {
            t.setLastCode("羁押期限超期");
          }
        }).collect(Collectors.toList());
      }
    }

    //当前分析指标
    //是否
    if (yesOrNo.contains(codeNo)) {
      qsrsCodeVsCountList = qsrsCodeVsCountList.stream().peek(t -> {
        if (t.getCode().equals("Y")) {
          t.setCode("是");
        } else if (t.getCode().equals("N")) {
          t.setCode("否");
        }
      }).collect(Collectors.toList());
    } else if (status.contains(codeNo)) {
      qsrsCodeVsCountList = qsrsCodeVsCountList.stream().peek(t -> {
        if (t.getCode().equals("0")) {
          t.setCode("没有预警或超期");
        } else if (t.getCode().equals("1")) {
          t.setCode("羁押期限预警");
        } else if (t.getCode().equals("2")) {
          t.setCode("羁押期限超期");
        }
      }).collect(Collectors.toList());
    }
    return qsrsCodeVsCountList;
  }
}