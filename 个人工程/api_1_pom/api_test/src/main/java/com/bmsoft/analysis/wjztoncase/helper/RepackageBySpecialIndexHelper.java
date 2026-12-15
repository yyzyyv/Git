package com.bmsoft.analysis.wjztoncase.helper;

import com.bmsoft.analysis.wjztoncase.model.CodeVsCount;
import com.bmsoft.analysis.wjztoncase.model.IndexModel;
import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * @Classname RepackageBySpecialIndexHelper
 * @Description TODO
 * @Date 2019/8/16 13:47
 * @Created by lxh
 */
public class RepackageBySpecialIndexHelper {

  /**
   * @Description 包装特殊类分析指标 1. 籍贯-按省分类，以辽宁省、山东省、福建省展示 2. 户籍所在地-按省分类，以辽宁省、山东省、福建省展示 3.
   * 作案时年龄-以18到25岁，26到32岁，33到40岁，41到55岁，56以上分类 4. 年龄-以18到25岁，26到32岁，33到40岁，41到55岁，56以上分类 5.
   * 住所地-按省分类，以辽宁省、山东省、福建省展示 6. 羁押天数-按30天以内，30天以上分类 1. 地域-地域 2. 地域-年龄 3. 地域-天数 4. 年龄-地域 5. 年龄-年龄 6.
   * 年龄-天数 7. 天数-地域 8. 天数-年龄
   * @date 2019/8/15 16:42
   * @author lxh
   */
  public static List<CodeVsCount> repackage(boolean isNoFirst,
      List<CodeVsCount> qsrsCodeVsCountList,
      IndexModel analysisIndexModel, String lastAnalysisIndex) {

    if (lastAnalysisIndex != null && !"".equals(lastAnalysisIndex)) {
      //判断上一次分类是否为特殊条件，isNoFirst必定为true,判断当前是否为特殊条件
      switch (lastAnalysisIndex) {
        case "B.CSD_MC":
          //籍贯
          switch (analysisIndexModel.getCodeNo()) {
            case "B.CSD_MC":
              //籍贯
              //无
              break;
            case "B.HJSZD_MC":
              //户籍所在地
              qsrsCodeVsCountList = repackageByLastCodeByAreaAndCodeByArea(isNoFirst,
                  qsrsCodeVsCountList, true,
                  true);
              break;
            case "B.ZSD_MC":
              //住所地
              qsrsCodeVsCountList = repackageByLastCodeByAreaAndCodeByArea(isNoFirst,
                  qsrsCodeVsCountList, true,
                  true);
              break;
            case "B.ZASNL":
              //作案时年龄
              qsrsCodeVsCountList = repackageByLastCodeByAreaAndCodeByAge(isNoFirst,
                  qsrsCodeVsCountList, true,
                  true);
              break;
            case "B.NL":
              //年龄
              qsrsCodeVsCountList = repackageByLastCodeByAreaAndCodeByAge(isNoFirst,
                  qsrsCodeVsCountList, true,
                  true);
              break;
            case "B.JYTS":
              //羁押天数
              qsrsCodeVsCountList = repackageByLastCodeByAreaAndCodeByDay(isNoFirst,
                  qsrsCodeVsCountList, true,
                  true);
              break;
            default:
              //上一次分类条件是特殊条件，当前分析条件不是特俗条件
              qsrsCodeVsCountList = repackageByLastCodeByAreaOrByCodeByArea(isNoFirst,
                  qsrsCodeVsCountList, true, false);
              break;
          }
          break;
        case "B.HJSZD_MC":
          //户籍所在地
          switch (analysisIndexModel.getCodeNo()) {
            case "B.CSD_MC":
              //籍贯
              qsrsCodeVsCountList = repackageByLastCodeByAreaAndCodeByArea(isNoFirst,
                  qsrsCodeVsCountList, true,
                  true);
              break;
            case "B.HJSZD_MC":
              //户籍所在地
              //无
              break;
            case "B.ZSD_MC":
              //住所地
              qsrsCodeVsCountList = repackageByLastCodeByAreaAndCodeByArea(isNoFirst,
                  qsrsCodeVsCountList, true,
                  true);
              break;
            case "B.ZASNL":
              //作案时年龄
              qsrsCodeVsCountList = repackageByLastCodeByAreaAndCodeByAge(isNoFirst,
                  qsrsCodeVsCountList, true,
                  true);
              break;
            case "B.NL":
              //年龄
              qsrsCodeVsCountList = repackageByLastCodeByAreaAndCodeByAge(isNoFirst,
                  qsrsCodeVsCountList, true,
                  true);
              break;
            case "B.JYTS":
              //羁押天数
              qsrsCodeVsCountList = repackageByLastCodeByAreaAndCodeByDay(isNoFirst,
                  qsrsCodeVsCountList, true,
                  true);
              break;
            default:
              //上一次分类条件是特殊条件，当前分析条件不是特俗条件
              qsrsCodeVsCountList = repackageByLastCodeByAreaOrByCodeByArea(isNoFirst,
                  qsrsCodeVsCountList, true, false);
              break;
          }
          break;
        case "B.ZSD_MC":
          //住所地
          switch (analysisIndexModel.getCodeNo()) {
            case "B.CSD_MC":
              //籍贯
              qsrsCodeVsCountList = repackageByLastCodeByAreaAndCodeByArea(isNoFirst,
                  qsrsCodeVsCountList, true,
                  true);
              break;
            case "B.HJSZD_MC":
              //户籍所在地
              qsrsCodeVsCountList = repackageByLastCodeByAreaAndCodeByArea(isNoFirst,
                  qsrsCodeVsCountList, true,
                  true);
              break;
            case "B.ZSD_MC":
              //住所地
              //无
              break;
            case "B.ZASNL":
              //作案时年龄
              qsrsCodeVsCountList = repackageByLastCodeByAreaAndCodeByAge(isNoFirst,
                  qsrsCodeVsCountList, true,
                  true);
              break;
            case "B.NL":
              //年龄
              qsrsCodeVsCountList = repackageByLastCodeByAreaAndCodeByAge(isNoFirst,
                  qsrsCodeVsCountList, true,
                  true);
              break;
            case "B.JYTS":
              //羁押天数
              qsrsCodeVsCountList = repackageByLastCodeByAreaAndCodeByDay(isNoFirst,
                  qsrsCodeVsCountList, true,
                  true);
              break;
            default:
              //上一次分类条件是特殊条件，当前分析条件不是特俗条件
              qsrsCodeVsCountList = repackageByLastCodeByAreaOrByCodeByArea(isNoFirst,
                  qsrsCodeVsCountList, true, false);
              break;
          }
          break;
        case "B.ZASNL":
          //作案时年龄
          switch (analysisIndexModel.getCodeNo()) {
            case "B.CSD_MC":
              //籍贯
              qsrsCodeVsCountList = repackageByLastCodeByAgeAndCodeByArea(isNoFirst,
                  qsrsCodeVsCountList, true,
                  true);
              break;
            case "B.HJSZD_MC":
              //户籍所在地
              qsrsCodeVsCountList = repackageByLastCodeByAgeAndCodeByArea(isNoFirst,
                  qsrsCodeVsCountList, true,
                  true);
              break;
            case "B.ZSD_MC":
              //住所地
              qsrsCodeVsCountList = repackageByLastCodeByAgeAndCodeByArea(isNoFirst,
                  qsrsCodeVsCountList, true,
                  true);
              break;
            case "B.ZASNL":
              //作案时年龄
              //无
              break;
            case "B.NL":
              //年龄
              qsrsCodeVsCountList = repackageByLastCodeByAgeAndCodeByAge(isNoFirst,
                  qsrsCodeVsCountList, true,
                  true);
              break;
            case "B.JYTS":
              //羁押天数
              qsrsCodeVsCountList = repackageByLastCodeByAgeAndCodeByDay(isNoFirst,
                  qsrsCodeVsCountList, true,
                  true);
              break;
            default:
              //上一次分类条件是特殊条件，当前分析条件不是特俗条件
              qsrsCodeVsCountList = repackageByLastCodeByAgeOrByCodeByAge(isNoFirst,
                  qsrsCodeVsCountList, true, false);
              break;
          }
          break;
        case "B.NL":
          //年龄
          switch (analysisIndexModel.getCodeNo()) {
            case "B.CSD_MC":
              //籍贯
              qsrsCodeVsCountList = repackageByLastCodeByAgeAndCodeByArea(isNoFirst,
                  qsrsCodeVsCountList, true,
                  true);
              break;
            case "B.HJSZD_MC":
              //户籍所在地
              qsrsCodeVsCountList = repackageByLastCodeByAgeAndCodeByArea(isNoFirst,
                  qsrsCodeVsCountList, true,
                  true);
              break;
            case "B.ZSD_MC":
              //住所地
              qsrsCodeVsCountList = repackageByLastCodeByAgeAndCodeByArea(isNoFirst,
                  qsrsCodeVsCountList, true,
                  true);
              break;
            case "B.ZASNL":
              //作案时年龄
              qsrsCodeVsCountList = repackageByLastCodeByAgeAndCodeByAge(isNoFirst,
                  qsrsCodeVsCountList, true,
                  true);
              break;
            case "B.NL":
              //年龄
              //无
              break;
            case "B.JYTS":
              //羁押天数
              qsrsCodeVsCountList = repackageByLastCodeByAgeAndCodeByDay(isNoFirst,
                  qsrsCodeVsCountList, true,
                  true);
              break;
            default:
              //上一次分类条件是特殊条件，当前分析条件不是特俗条件
              qsrsCodeVsCountList = repackageByLastCodeByAgeOrByCodeByAge(isNoFirst,
                  qsrsCodeVsCountList, true, false);
              break;
          }
          break;
        case "B.JYTS":
          //羁押天数
          switch (analysisIndexModel.getCodeNo()) {
            case "B.CSD_MC":
              //籍贯
              qsrsCodeVsCountList = repackageByLastCodeByDayAndCodeByArea(isNoFirst,
                  qsrsCodeVsCountList, true,
                  true);
              break;
            case "B.HJSZD_MC":
              //户籍所在地
              qsrsCodeVsCountList = repackageByLastCodeByDayAndCodeByArea(isNoFirst,
                  qsrsCodeVsCountList, true,
                  true);
              break;
            case "B.ZSD_MC":
              //住所地
              qsrsCodeVsCountList = repackageByLastCodeByDayAndCodeByArea(isNoFirst,
                  qsrsCodeVsCountList, true,
                  true);
              break;
            case "B.ZASNL":
              //作案时年龄
              qsrsCodeVsCountList = repackageByLastCodeByDayAndCodeByAge(isNoFirst,
                  qsrsCodeVsCountList, true,
                  true);
              break;
            case "B.NL":
              //年龄
              qsrsCodeVsCountList = repackageByLastCodeByDayAndCodeByAge(isNoFirst,
                  qsrsCodeVsCountList, true,
                  true);
              break;
            case "B.JYTS":
              //羁押天数
              //无
              break;
            default:
              //上一次分类条件是特殊条件，当前分析条件不是特俗条件
              qsrsCodeVsCountList = repackageByLastCodeByDayOrByCodeByDay(isNoFirst,
                  qsrsCodeVsCountList, true, false);
              break;
          }
          break;
        default:
          //上一次分析条件不是特殊条件，判断当前分析条件
          switch (analysisIndexModel.getCodeNo()) {
            case "B.CSD_MC":
              //籍贯
              qsrsCodeVsCountList = repackageByLastCodeByAreaOrByCodeByArea(isNoFirst,
                  qsrsCodeVsCountList, false, true);
              break;
            case "B.HJSZD_MC":
              //户籍所在地
              qsrsCodeVsCountList = repackageByLastCodeByAreaOrByCodeByArea(isNoFirst,
                  qsrsCodeVsCountList, false, true);
              break;
            case "B.ZSD_MC":
              //住所地
              qsrsCodeVsCountList = repackageByLastCodeByAreaOrByCodeByArea(isNoFirst,
                  qsrsCodeVsCountList, false, true);
              break;
            case "B.ZASNL":
              //作案时年龄
              qsrsCodeVsCountList = repackageByLastCodeByAgeOrByCodeByAge(isNoFirst,
                  qsrsCodeVsCountList, false, true);
              break;
            case "B.NL":
              //年龄
              qsrsCodeVsCountList = repackageByLastCodeByAgeOrByCodeByAge(isNoFirst,
                  qsrsCodeVsCountList, false, true);
              break;
            case "B.JYTS":
              //羁押天数
              qsrsCodeVsCountList = repackageByLastCodeByDayOrByCodeByDay(isNoFirst,
                  qsrsCodeVsCountList, false, true);
              break;
            default:
              break;
          }
          break;
      }
    } else {
      //没有上一次条件，isNoFirst必定为false 。只需判断本次分析是否为特殊条件
      switch (analysisIndexModel.getCodeNo()) {
        case "B.CSD_MC":
          //籍贯
          qsrsCodeVsCountList = repackageByLastCodeByAreaOrByCodeByArea(isNoFirst,
              qsrsCodeVsCountList, false, true);
          break;
        case "B.HJSZD_MC":
          //户籍所在地
          qsrsCodeVsCountList = repackageByLastCodeByAreaOrByCodeByArea(isNoFirst,
              qsrsCodeVsCountList, false, true);
          break;
        case "B.ZSD_MC":
          //住所地
          qsrsCodeVsCountList = repackageByLastCodeByAreaOrByCodeByArea(isNoFirst,
              qsrsCodeVsCountList, false, true);
          break;
        case "B.ZASNL":
          //作案时年龄
          qsrsCodeVsCountList = repackageByLastCodeByAgeOrByCodeByAge(isNoFirst,
              qsrsCodeVsCountList, false, true);
          break;
        case "B.NL":
          //年龄
          qsrsCodeVsCountList = repackageByLastCodeByAgeOrByCodeByAge(isNoFirst,
              qsrsCodeVsCountList, false, true);
          break;
        case "B.JYTS":
          //羁押天数
          qsrsCodeVsCountList = repackageByLastCodeByDayOrByCodeByDay(isNoFirst,
              qsrsCodeVsCountList, false, true);
          break;
        default:
          break;
      }
    }

    return qsrsCodeVsCountList;
  }

  /**
   * @Description 包括23个省，5个自治区，4个直辖市，2个特别行政区。 1. 上一次是地域，当前不是特殊条件 2. 上一次不是特殊条件，当前是地域 3. 上一次为空，当前是地域
   * @date 2019/8/16 9:24
   * @author lxh
   */
  private static List<CodeVsCount> repackageByLastCodeByAreaOrByCodeByArea(boolean isNoFirst,
      List<CodeVsCount> qsrsCodeVsCountList, boolean isLastCodeSpecial, boolean isCodeSpecial) {

    List<CodeVsCount> newCodeVsCountList = new ArrayList<>();
    //非第一次。 例如：1. 民族，住所地；2. 住所地, 性别;3. 住所地，籍贯
    if (isNoFirst) {
      if (isLastCodeSpecial) {
        if (isCodeSpecial) {
          //上一次分析指标是特殊条件，当前分析指标是地域。例如3. 住所地，籍贯

        } else {
          //上一次分类条件是地域,当前分类条件不是特殊条件。例如2. 住所地, 性别
          //河北省 男
          //河北省邯郸市 男； 河北省石家庄市 男；
          //先按性别分类
          Set<String> codeSet = Sets
              .newHashSet(Lists.transform(qsrsCodeVsCountList, CodeVsCount::getCode));

          for (String code : codeSet) {
            List<CodeVsCount> collect = qsrsCodeVsCountList.stream()
                .filter(t -> t.getCode().equals(code)).collect(Collectors.toList());
            List<CodeVsCount> codeVsCountListByCode = repackageByAreaAndCurCodeIsNotSpecialAndLastCodeIsSpecial(
                collect);
            List<CodeVsCount> newCollect = getMergeResultByCode(codeVsCountListByCode, code);
            newCodeVsCountList.addAll(newCollect);
          }
        }
      } else {
        if (isCodeSpecial) {
          //上一次分析指标不是特殊条件，当前分析指标是地域。例如1. 民族，住所地
          //汉族 男；汉族 女。
          //汉族 男1；汉族 男2；汉族 女1；汉族 女2；
          //先按民族分类
          Set<String> lastCodeSet = Sets
              .newHashSet(Lists.transform(qsrsCodeVsCountList, CodeVsCount::getLastCode));

          for (String lastCode : lastCodeSet) {
            List<CodeVsCount> collect = qsrsCodeVsCountList.stream()
                .filter(t -> t.getLastCode().equals(lastCode)).collect(Collectors.toList());
            List<CodeVsCount> codeVsCountListByLastCode = repackageByAreaAndCurCodeIsSpecialOrLastCodeIsNotSpecial(
                collect);
            List<CodeVsCount> newCollect = getMergeResultByLastCode(codeVsCountListByLastCode,
                lastCode);

            newCodeVsCountList.addAll(newCollect);
          }
        }
      }
    } else {
      //第一次，操作步骤：直接按照地域分组
      List<CodeVsCount> codeVsCountListByLastCode = repackageByAreaAndCurCodeIsSpecialOrLastCodeIsNotSpecial(
          qsrsCodeVsCountList);
      newCodeVsCountList = getMergeResultByLastCode(codeVsCountListByLastCode, null);

    }

    return newCodeVsCountList;
  }

  /**
   * @Description 0到18，以19到25岁，26到32岁，33到40岁，41到55岁，56以上分类 1. 上一次是年龄，当前不是特殊条件 2. 上一次不是特殊条件，当前是年龄 3.
   * 上一次为空，当前是年龄
   * @date 2019/8/16 13:54
   * @author lxh
   */
  private static List<CodeVsCount> repackageByLastCodeByAgeOrByCodeByAge(boolean isNoFirst,
      List<CodeVsCount> qsrsCodeVsCountList, boolean isLastCodeSpecial, boolean isCodeSpecial) {
    List<CodeVsCount> newCodeVsCountList = new ArrayList<>();
    //非第一次。 例如：1. 民族，年龄；2. 年龄, 性别;3. 年龄，年龄
    if (isNoFirst) {
      if (isLastCodeSpecial) {
        if (isCodeSpecial) {
          //上一次分析指标是年龄，当前分析指标是年龄。例如3. 年龄，年龄

        } else {
          //上一次分类条件是年龄,当前分类条件不是特殊条件。例如2. 年龄, 性别
          //1 男， 2 男， 20 男
          //1-18 男； 19-25 男；
          //先按性别分类
          Set<String> codeSet = Sets
              .newHashSet(Lists.transform(qsrsCodeVsCountList, CodeVsCount::getCode));

          for (String code : codeSet) {
            List<CodeVsCount> collect = qsrsCodeVsCountList.stream()
                .filter(t -> t.getCode().equals(code)).collect(Collectors.toList());
            List<CodeVsCount> codeVsCountListBytCode = repackageByAgeAndCurCodeIsNotSpecialAndLastCodeIsSpecial(
                collect);
            List<CodeVsCount> newCollect = getMergeResultByCode(codeVsCountListBytCode, code);

            newCodeVsCountList.addAll(newCollect);
          }
        }
      } else {
        if (isCodeSpecial) {
          //上一次分析指标不是特殊条件，当前分析指标是地域。例如1. 民族，年龄
          //汉族 1；汉族 2; 汉族 20
          //汉族 1-18；汉族 19-25
          //先按民族分类
          Set<String> lastCodeSet = Sets
              .newHashSet(Lists.transform(qsrsCodeVsCountList, CodeVsCount::getLastCode));

          for (String lastCode : lastCodeSet) {
            List<CodeVsCount> collect = qsrsCodeVsCountList.stream()
                .filter(t -> t.getLastCode().equals(lastCode)).collect(Collectors.toList());
            List<CodeVsCount> codeVsCountListByLastCode = repackageByAgeAndCurCodeIsSpecialOrLastCodeIsNotSpecial(
                collect);
            List<CodeVsCount> newCollect = getMergeResultByLastCode(codeVsCountListByLastCode,
                lastCode);

            newCodeVsCountList.addAll(newCollect);
          }
        }
      }
    } else {
      //第一次，操作步骤：直接按照年龄分组
      List<CodeVsCount> newCollect = repackageByAgeAndCurCodeIsSpecialOrLastCodeIsNotSpecial(
          qsrsCodeVsCountList);
      newCodeVsCountList = getMergeResultByLastCode(newCollect, null);
    }

    return newCodeVsCountList;
  }

  /**
   * @Description 1. 上一次是天数，当前不是特殊条件 2. 上一次不是特殊条件，当前是天数 3. 上一次为空，当前是天数
   * @date 2019/8/19 15:21
   * @author lxh
   */
  private static List<CodeVsCount> repackageByLastCodeByDayOrByCodeByDay(boolean isNoFirst,
      List<CodeVsCount> qsrsCodeVsCountList,
      boolean isLastCodeSpecial, boolean isCodeSpecial) {

    List<CodeVsCount> newCodeVsCountList = new ArrayList<>();
    //非第一次。 例如：1. 民族，天数；2. 天数, 性别;3. 天数，天数
    if (isNoFirst) {
      if (isLastCodeSpecial) {
        if (isCodeSpecial) {
          //上一次分析指标是年龄，当前分析指标是年龄。例如3. 天数，天数

        } else {
          //上一次分类条件是年龄,当前分类条件不是特殊条件。例如2. 天数, 性别
          //1 男， 2 男， 40 男
          //0-30 男； 31以上 男；
          //先按性别分类
          Set<String> codeSet = Sets
              .newHashSet(Lists.transform(qsrsCodeVsCountList, CodeVsCount::getCode));

          for (String code : codeSet) {
            List<CodeVsCount> collect = qsrsCodeVsCountList.stream()
                .filter(t -> t.getCode().equals(code)).collect(Collectors.toList());
            List<CodeVsCount> codeVsCountListByCode = repackageByDayAndCurCodeIsNotSpecialAndLastCodeIsSpecial(
                collect);
            List<CodeVsCount> newCollect = getMergeResultByCode(codeVsCountListByCode, code);

            newCodeVsCountList.addAll(newCollect);
          }
        }
      } else {
        if (isCodeSpecial) {
          //上一次分析指标不是特殊条件，当前分析指标是天数。例如1. 民族，天数
          //汉族 1；汉族 2; 汉族 40
          //汉族 0-30；汉族 31以上
          //先按民族分类
          Set<String> lastCodeSet = Sets
              .newHashSet(Lists.transform(qsrsCodeVsCountList, CodeVsCount::getLastCode));

          for (String lastCode : lastCodeSet) {
            List<CodeVsCount> collect = qsrsCodeVsCountList.stream()
                .filter(t -> t.getLastCode().equals(lastCode)).collect(Collectors.toList());
            List<CodeVsCount> codeVsCountListByLastCode = repackageByDayAndCurCodeIsSpecialOrLastCodeIsNotSpecial(
                collect);
            List<CodeVsCount> newCollect = getMergeResultByLastCode(codeVsCountListByLastCode,
                lastCode);

            newCodeVsCountList.addAll(newCollect);
          }
        }
      }
    } else {
      //第一次，操作步骤：直接按照年龄分组
      List<CodeVsCount> newCollect = repackageByDayAndCurCodeIsSpecialOrLastCodeIsNotSpecial(
          qsrsCodeVsCountList);
      newCodeVsCountList = getMergeResultByLastCode(newCollect, null);
    }

    return newCodeVsCountList;
  }

  /**
   * @Description 当前分析指标，为特殊条件，（上一次分析指标不是特殊条件 or 没有上一次分析指标） 1. 按30天以内 2. 30天以上分类
   * @date 2019/8/16 9:24
   * @author lxh
   */
  private static List<CodeVsCount> repackageByDayAndCurCodeIsSpecialOrLastCodeIsNotSpecial(
      List<CodeVsCount> qsrsCodeVsCountList) {

    List<CodeVsCount> newCodeVsCountList = new ArrayList<>();

    List<CodeVsCount> collect0 = qsrsCodeVsCountList.stream()
        .filter(
            t -> t.getCode() != null && !"".equals(t.getCode()) && !"其他或空".equals(t.getCode()))
        .filter(t1 -> 0 <= Integer.valueOf(t1.getCode()) && Integer.valueOf(t1.getCode()) <= 30)
        .peek(t2 -> t2.setCode("0-30"))
        .collect(Collectors.toList());
    if (collect0.size() > 0) {
      qsrsCodeVsCountList.removeAll(collect0);
    }

    List<CodeVsCount> collect31 = new ArrayList<>();
    if (qsrsCodeVsCountList.size() > 0) {
      collect31 = qsrsCodeVsCountList.stream()
          .filter(
              t -> t.getCode() != null && !"".equals(t.getCode()) && !"其他或空"
                  .equals(t.getCode()))
          .filter(t1 -> 31 <= Integer.valueOf(t1.getCode()))
          .peek(t2 -> t2.setCode("31以上"))
          .collect(Collectors.toList());
      if (collect31.size() > 0) {
        qsrsCodeVsCountList.removeAll(collect31);
      }
    }

    if (collect0.size() > 0) {
      newCodeVsCountList.addAll(collect0);
    }
    if (collect31.size() > 0) {
      newCodeVsCountList.addAll(collect31);
    }
    if (qsrsCodeVsCountList.size() > 0) {
      newCodeVsCountList.addAll(qsrsCodeVsCountList);
    }

    return newCodeVsCountList;
  }

  /**
   * @Description 当前分析指标，不是特殊条件，上一次分析指标是特殊条件 1. 按30天以内 2. 30天以上分类
   * @date 2019/8/16 9:24
   * @author lxh
   */
  private static List<CodeVsCount> repackageByDayAndCurCodeIsNotSpecialAndLastCodeIsSpecial(
      List<CodeVsCount> qsrsCodeVsCountList) {

    List<CodeVsCount> newCodeVsCountList = new ArrayList<>();

    List<CodeVsCount> collect0 = qsrsCodeVsCountList.stream()
        .filter(t -> t.getLastCode() != null && !"".equals(t.getLastCode()) && !"其他或空"
            .equals(t.getLastCode()))
        .filter(
            t1 -> 0 <= Integer.valueOf(t1.getLastCode()) && Integer.valueOf(t1.getLastCode()) <= 30)
        .peek(t2 -> t2.setLastCode("0-30"))
        .collect(Collectors.toList());
    if (collect0.size() > 0) {
      qsrsCodeVsCountList.removeAll(collect0);
    }

    List<CodeVsCount> collect31 = new ArrayList<>();
    if (qsrsCodeVsCountList.size() > 0) {
      collect31 = qsrsCodeVsCountList.stream()
          .filter(t -> t.getLastCode() != null && !"".equals(t.getLastCode()) && !"其他或空"
              .equals(t.getLastCode()))
          .filter(t1 -> 31 <= Integer.valueOf(t1.getLastCode()))
          .peek(t2 -> t2.setLastCode("31以上"))
          .collect(Collectors.toList());
      if (collect31.size() > 0) {
        qsrsCodeVsCountList.removeAll(collect31);
      }
    }

    if (collect0.size() > 0) {
      newCodeVsCountList.addAll(collect0);
    }
    if (collect31.size() > 0) {
      newCodeVsCountList.addAll(collect31);
    }
    if (qsrsCodeVsCountList.size() > 0) {
      newCodeVsCountList.addAll(qsrsCodeVsCountList);
    }

    return newCodeVsCountList;
  }

  /**
   * @Description 当前分析指标，为特殊条件，（上一次分析指标不是特殊条件 or 没有上一次分析指标） 1. 0到18 2. 以19到25岁 3. 26到32岁 4. 33到40岁
   * 5. 41到55岁 6. 56以上分类
   * @date 2019/8/16 9:24
   * @author lxh
   */
  private static List<CodeVsCount> repackageByAgeAndCurCodeIsSpecialOrLastCodeIsNotSpecial(
      List<CodeVsCount> qsrsCodeVsCountList) {

    List<CodeVsCount> newCodeVsCountList = new ArrayList<>();

    List<CodeVsCount> collect0 = qsrsCodeVsCountList.stream()
        .filter(t -> t.getCode() != null && !"".equals(t.getCode()) && !"其他或空".equals(t.getCode()))
        .filter(t1 -> 0 <= Integer.valueOf(t1.getCode()) && Integer.valueOf(t1.getCode()) <= 18)
        .peek(t2 -> t2.setCode("0-18"))
        .collect(Collectors.toList());
    if (collect0.size() > 0) {
      qsrsCodeVsCountList.removeAll(collect0);
    }

    List<CodeVsCount> collect19 = new ArrayList<>();
    if (qsrsCodeVsCountList.size() > 0) {
      collect19 = qsrsCodeVsCountList.stream()
          .filter(
              t -> t.getCode() != null && !"".equals(t.getCode()) && !"其他或空".equals(t.getCode()))
          .filter(t1 -> 19 <= Integer.valueOf(t1.getCode()) && Integer.valueOf(t1.getCode()) <= 25)
          .peek(t2 -> t2.setCode("19-25"))
          .collect(Collectors.toList());
      if (collect19.size() > 0) {
        qsrsCodeVsCountList.removeAll(collect19);
      }
    }

    List<CodeVsCount> collect26 = new ArrayList<>();
    if (qsrsCodeVsCountList.size() > 0) {
      collect26 = qsrsCodeVsCountList.stream()
          .filter(
              t -> t.getCode() != null && !"".equals(t.getCode()) && !"其他或空".equals(t.getCode()))
          .filter(t1 -> 26 <= Integer.valueOf(t1.getCode()) && Integer.valueOf(t1.getCode()) <= 32)
          .peek(t2 -> t2.setCode("26-32"))
          .collect(Collectors.toList());
      if (collect26.size() > 0) {
        qsrsCodeVsCountList.removeAll(collect26);
      }
    }

    List<CodeVsCount> collect33 = new ArrayList<>();
    if (qsrsCodeVsCountList.size() > 0) {
      collect33 = qsrsCodeVsCountList.stream()
          .filter(
              t -> t.getCode() != null && !"".equals(t.getCode()) && !"其他或空".equals(t.getCode()))
          .filter(t1 -> 33 <= Integer.valueOf(t1.getCode()) && Integer.valueOf(t1.getCode()) <= 40)
          .peek(t2 -> t2.setCode("33-40"))
          .collect(Collectors.toList());
      if (collect33.size() > 0) {
        qsrsCodeVsCountList.removeAll(collect33);
      }
    }

    List<CodeVsCount> collect41 = new ArrayList<>();
    if (qsrsCodeVsCountList.size() > 0) {
      collect41 = qsrsCodeVsCountList.stream()
          .filter(
              t -> t.getCode() != null && !"".equals(t.getCode()) && !"其他或空".equals(t.getCode()))
          .filter(t1 -> 41 <= Integer.valueOf(t1.getCode()) && Integer.valueOf(t1.getCode()) <= 55)
          .peek(t2 -> t2.setCode("41-55"))
          .collect(Collectors.toList());
      if (collect41.size() > 0) {
        qsrsCodeVsCountList.removeAll(collect41);
      }
    }

    List<CodeVsCount> collect56 = new ArrayList<>();
    if (qsrsCodeVsCountList.size() > 0) {
      collect56 = qsrsCodeVsCountList.stream()
          .filter(
              t -> t.getCode() != null && !"".equals(t.getCode()) && !"其他或空".equals(t.getCode()))
          .filter(t1 -> 56 <= Integer.valueOf(t1.getCode()))
          .peek(t2 -> t2.setCode("56以上"))
          .collect(Collectors.toList());
      if (collect56.size() > 0) {
        qsrsCodeVsCountList.removeAll(collect56);
      }
    }

    if (collect0.size() > 0) {
      newCodeVsCountList.addAll(collect0);
    }
    if (collect19.size() > 0) {
      newCodeVsCountList.addAll(collect19);
    }
    if (collect26.size() > 0) {
      newCodeVsCountList.addAll(collect26);
    }
    if (collect33.size() > 0) {
      newCodeVsCountList.addAll(collect33);
    }
    if (collect41.size() > 0) {
      newCodeVsCountList.addAll(collect41);
    }
    if (collect56.size() > 0) {
      newCodeVsCountList.addAll(collect56);
    }
    if (qsrsCodeVsCountList.size() > 0) {
      newCodeVsCountList.addAll(qsrsCodeVsCountList);
    }

    return newCodeVsCountList;
  }

  /**
   * @Description 当前分析指标不是特殊条件，上一次分析指标是特殊条件 1. 0到18 2. 以19到25岁 3. 26到32岁 4. 33到40岁 5. 41到55岁 6.
   * 56以上分类
   * @date 2019/8/16 9:24
   * @author lxh
   */
  private static List<CodeVsCount> repackageByAgeAndCurCodeIsNotSpecialAndLastCodeIsSpecial(
      List<CodeVsCount> qsrsCodeVsCountList) {

    List<CodeVsCount> newCodeVsCountList = new ArrayList<>();

    List<CodeVsCount> collect0 = qsrsCodeVsCountList.stream()
        .filter(t -> t.getLastCode() != null && !"".equals(t.getLastCode()) && !"其他或空"
            .equals(t.getLastCode()))
        .filter(
            t1 -> 0 <= Integer.valueOf(t1.getLastCode()) && Integer.valueOf(t1.getLastCode()) <= 18)
        .peek(t2 -> t2.setLastCode("0-18"))
        .collect(Collectors.toList());
    if (collect0.size() > 0) {
      qsrsCodeVsCountList.removeAll(collect0);
    }

    List<CodeVsCount> collect19 = new ArrayList<>();
    if (qsrsCodeVsCountList.size() > 0) {
      collect19 = qsrsCodeVsCountList.stream()
          .filter(
              t -> t.getLastCode() != null && !"".equals(t.getLastCode()) && !"其他或空"
                  .equals(t.getLastCode()))
          .filter(t1 -> 19 <= Integer.valueOf(t1.getLastCode())
              && Integer.valueOf(t1.getLastCode()) <= 25)
          .peek(t2 -> t2.setLastCode("19-25"))
          .collect(Collectors.toList());
      if (collect19.size() > 0) {
        qsrsCodeVsCountList.removeAll(collect19);
      }
    }

    List<CodeVsCount> collect26 = new ArrayList<>();
    if (qsrsCodeVsCountList.size() > 0) {
      collect26 = qsrsCodeVsCountList.stream()
          .filter(
              t -> t.getLastCode() != null && !"".equals(t.getLastCode()) && !"其他或空"
                  .equals(t.getLastCode()))
          .filter(t1 -> 26 <= Integer.valueOf(t1.getLastCode())
              && Integer.valueOf(t1.getLastCode()) <= 32)
          .peek(t2 -> t2.setLastCode("26-32"))
          .collect(Collectors.toList());
      if (collect26.size() > 0) {
        qsrsCodeVsCountList.removeAll(collect26);
      }
    }

    List<CodeVsCount> collect33 = new ArrayList<>();
    if (qsrsCodeVsCountList.size() > 0) {
      collect33 = qsrsCodeVsCountList.stream()
          .filter(
              t -> t.getLastCode() != null && !"".equals(t.getLastCode()) && !"其他或空"
                  .equals(t.getLastCode()))
          .filter(t1 -> 33 <= Integer.valueOf(t1.getLastCode())
              && Integer.valueOf(t1.getLastCode()) <= 40)
          .peek(t2 -> t2.setLastCode("33-40"))
          .collect(Collectors.toList());
      if (collect33.size() > 0) {
        qsrsCodeVsCountList.removeAll(collect33);
      }
    }

    List<CodeVsCount> collect41 = new ArrayList<>();
    if (qsrsCodeVsCountList.size() > 0) {
      collect41 = qsrsCodeVsCountList.stream()
          .filter(
              t -> t.getLastCode() != null && !"".equals(t.getLastCode()) && !"其他或空"
                  .equals(t.getLastCode()))
          .filter(t1 -> 41 <= Integer.valueOf(t1.getLastCode())
              && Integer.valueOf(t1.getLastCode()) <= 55)
          .peek(t2 -> t2.setLastCode("41-55"))
          .collect(Collectors.toList());
      if (collect41.size() > 0) {
        qsrsCodeVsCountList.removeAll(collect41);
      }
    }

    List<CodeVsCount> collect56 = new ArrayList<>();
    if (qsrsCodeVsCountList.size() > 0) {
      collect56 = qsrsCodeVsCountList.stream()
          .filter(
              t -> t.getLastCode() != null && !"".equals(t.getLastCode()) && !"其他或空"
                  .equals(t.getLastCode()))
          .filter(t1 -> 56 <= Integer.valueOf(t1.getLastCode()))
          .peek(t2 -> t2.setLastCode("56以上"))
          .collect(Collectors.toList());
      if (collect56.size() > 0) {
        qsrsCodeVsCountList.removeAll(collect56);
      }
    }

    if (collect0.size() > 0) {
      newCodeVsCountList.addAll(collect0);
    }
    if (collect19.size() > 0) {
      newCodeVsCountList.addAll(collect19);
    }
    if (collect26.size() > 0) {
      newCodeVsCountList.addAll(collect26);
    }
    if (collect33.size() > 0) {
      newCodeVsCountList.addAll(collect33);
    }
    if (collect41.size() > 0) {
      newCodeVsCountList.addAll(collect41);
    }
    if (collect56.size() > 0) {
      newCodeVsCountList.addAll(collect56);
    }
    if (qsrsCodeVsCountList.size() > 0) {
      newCodeVsCountList.addAll(qsrsCodeVsCountList);
    }

    return newCodeVsCountList;
  }

  /**
   * @Description 当前分析指标，为特殊条件，（上一次分析指标不是特殊条件 or 没有上一次分析指标） 包括23个省，5个自治区，4个直辖市，2个特别行政区。
   * @date 2019/8/16 9:24
   * @author lxh
   */
  private static List<CodeVsCount> repackageByAreaAndCurCodeIsSpecialOrLastCodeIsNotSpecial(
      List<CodeVsCount> qsrsCodeVsCountList) {

    List<CodeVsCount> newCodeVsCountList = new ArrayList<>();

    List<CodeVsCount> collect23 = qsrsCodeVsCountList.stream()
        .filter(t -> t.getCode().contains("省"))
        .peek(t2 -> {
          int i = t2.getCode().indexOf("省");
          t2.setCode(t2.getCode().substring(0, i + 1));
        }).collect(Collectors.toList());
    if (collect23.size() > 0) {
      qsrsCodeVsCountList.removeAll(collect23);
    }

    List<CodeVsCount> collect4 = new ArrayList<>();
    if (qsrsCodeVsCountList.size() > 0) {
      collect4 = qsrsCodeVsCountList.stream()
          .filter(t -> {
            if (t.getCode().contains("北京") || t.getCode().contains("天津")
                || t.getCode().contains("上海") || t.getCode().contains("重庆")) {
              return true;
            } else {
              return false;
            }
          })
          .peek(t2 -> {
            if (t2.getCode().contains("北京")) {
              int i = t2.getCode().indexOf("北京");
              t2.setCode(t2.getCode().substring(0, i + 2));
            } else if (t2.getCode().contains("天津")) {
              int i = t2.getCode().indexOf("天津");
              t2.setCode(t2.getCode().substring(0, i + 2));
            } else if (t2.getCode().contains("上海")) {
              int i = t2.getCode().indexOf("上海");
              t2.setCode(t2.getCode().substring(0, i + 2));
            } else {
              int i = t2.getCode().indexOf("重庆");
              t2.setCode(t2.getCode().substring(0, i + 2));
            }
          }).collect(Collectors.toList());
      if (collect4.size() > 0) {
        qsrsCodeVsCountList.removeAll(collect4);
      }
    }

    List<CodeVsCount> collect2 = new ArrayList<>();
    if (qsrsCodeVsCountList.size() > 0) {
      collect2 = qsrsCodeVsCountList.stream()
          .filter(t -> {
            if (t.getCode().contains("香港") || t.getCode().contains("澳门")) {
              return true;
            } else {
              return false;
            }
          })
          .peek(t2 -> {
            if (t2.getCode().contains("香港")) {
              int i = t2.getCode().indexOf("香港");
              t2.setCode(t2.getCode().substring(0, i + 2));
            } else {
              int i = t2.getCode().indexOf("澳门");
              t2.setCode(t2.getCode().substring(0, i + 2));
            }
          }).collect(Collectors.toList());
      if (collect2.size() > 0) {
        qsrsCodeVsCountList.removeAll(collect2);
      }
    }

    List<CodeVsCount> collect5 = new ArrayList<>();
    if (qsrsCodeVsCountList.size() > 0) {
      collect5 = qsrsCodeVsCountList.stream()
          .filter(t -> {
            if (t.getCode().contains("内蒙古") || t.getCode().contains("广西壮族")
                || t.getCode().contains("西藏") || t.getCode().contains("宁夏回族") || t.getCode()
                .contains("新疆维吾尔")) {
              return true;
            } else {
              return false;
            }
          })
          .peek(t2 -> {
            if (t2.getCode().contains("内蒙古")) {
              int i = t2.getCode().indexOf("内蒙古");
              t2.setCode(t2.getCode().substring(0, i + 3));
            } else if (t2.getCode().contains("广西壮族")) {
              int i = t2.getCode().indexOf("广西壮族");
              t2.setCode(t2.getCode().substring(0, i + 4));
            } else if (t2.getCode().contains("西藏")) {
              int i = t2.getCode().indexOf("西藏");
              t2.setCode(t2.getCode().substring(0, i + 2));
            } else if (t2.getCode().contains("宁夏回族")) {
              int i = t2.getCode().indexOf("宁夏回族");
              t2.setCode(t2.getCode().substring(0, i + 4));
            } else {
              int i = t2.getCode().indexOf("新疆维吾尔");
              t2.setCode(t2.getCode().substring(0, i + 5));
            }
          }).collect(Collectors.toList());
      if (collect5.size() > 0) {
        qsrsCodeVsCountList.removeAll(collect5);
      }
    }

    if (collect2.size() > 0) {
      newCodeVsCountList.addAll(collect2);
    }
    if (collect4.size() > 0) {
      newCodeVsCountList.addAll(collect4);
    }
    if (collect5.size() > 0) {
      newCodeVsCountList.addAll(collect5);
    }
    if (collect23.size() > 0) {
      newCodeVsCountList.addAll(collect23);
    }
    if (qsrsCodeVsCountList.size() > 0) {
      newCodeVsCountList.addAll(qsrsCodeVsCountList);
    }

    return newCodeVsCountList;
  }

  /**
   * @Description 当前分析指标，不是特殊条件，上一次分析指标是特殊条件 包括23个省，5个自治区，4个直辖市，2个特别行政区。
   * @date 2019/8/16 9:24
   * @author lxh
   */
  private static List<CodeVsCount> repackageByAreaAndCurCodeIsNotSpecialAndLastCodeIsSpecial(
      List<CodeVsCount> qsrsCodeVsCountList) {

    List<CodeVsCount> newCodeVsCountList = new ArrayList<>();

    List<CodeVsCount> collect23 = qsrsCodeVsCountList.stream()
        .filter(t -> t.getLastCode().contains("省"))
        .peek(t2 -> {
          int i = t2.getLastCode().indexOf("省");
          t2.setLastCode(t2.getLastCode().substring(0, i + 1));
        }).collect(Collectors.toList());
    qsrsCodeVsCountList.removeAll(collect23);

    List<CodeVsCount> collect4 = new ArrayList<>();
    if (qsrsCodeVsCountList.size() > 0) {
      collect4 = qsrsCodeVsCountList.stream()
          .filter(t -> {
            if (t.getLastCode().contains("北京") || t.getLastCode().contains("天津")
                || t.getLastCode().contains("上海") || t.getLastCode().contains("重庆")) {
              return true;
            } else {
              return false;
            }
          })
          .peek(t2 -> {
            if (t2.getLastCode().contains("北京")) {
              int i = t2.getLastCode().indexOf("北京");
              t2.setLastCode(t2.getLastCode().substring(0, i + 2));
            } else if (t2.getLastCode().contains("天津")) {
              int i = t2.getLastCode().indexOf("天津");
              t2.setLastCode(t2.getLastCode().substring(0, i + 2));
            } else if (t2.getLastCode().contains("上海")) {
              int i = t2.getLastCode().indexOf("上海");
              t2.setLastCode(t2.getLastCode().substring(0, i + 2));
            } else {
              int i = t2.getLastCode().indexOf("重庆");
              t2.setLastCode(t2.getLastCode().substring(0, i + 2));
            }
          }).collect(Collectors.toList());
      if (collect4.size() > 0) {
        qsrsCodeVsCountList.removeAll(collect4);
      }
    }

    List<CodeVsCount> collect2 = new ArrayList<>();
    if (qsrsCodeVsCountList.size() > 0) {
      collect2 = qsrsCodeVsCountList.stream()
          .filter(t -> {
            if (t.getLastCode().contains("香港") || t.getLastCode().contains("澳门")) {
              return true;
            } else {
              return false;
            }
          })
          .peek(t2 -> {
            if (t2.getLastCode().contains("香港")) {
              int i = t2.getLastCode().indexOf("香港");
              t2.setLastCode(t2.getLastCode().substring(0, i + 2));
            } else {
              int i = t2.getLastCode().indexOf("澳门");
              t2.setLastCode(t2.getLastCode().substring(0, i + 2));
            }
          }).collect(Collectors.toList());
      if (collect2.size() > 0) {
        qsrsCodeVsCountList.removeAll(collect2);
      }
    }

    List<CodeVsCount> collect5 = new ArrayList<>();
    if (qsrsCodeVsCountList.size() > 0) {
      collect5 = qsrsCodeVsCountList.stream()
          .filter(t -> {
            if (t.getLastCode().contains("内蒙古") || t.getLastCode().contains("广西壮族")
                || t.getLastCode().contains("西藏") || t.getLastCode().contains("宁夏回族") || t
                .getLastCode()
                .contains("新疆维吾尔")) {
              return true;
            } else {
              return false;
            }
          })
          .peek(t2 -> {
            if (t2.getLastCode().contains("内蒙古")) {
              int i = t2.getLastCode().indexOf("内蒙古");
              t2.setLastCode(t2.getLastCode().substring(0, i + 3));
            } else if (t2.getLastCode().contains("广西壮族")) {
              int i = t2.getLastCode().indexOf("广西壮族");
              t2.setLastCode(t2.getLastCode().substring(0, i + 4));
            } else if (t2.getLastCode().contains("西藏")) {
              int i = t2.getLastCode().indexOf("西藏");
              t2.setLastCode(t2.getLastCode().substring(0, i + 2));
            } else if (t2.getLastCode().contains("宁夏回族")) {
              int i = t2.getLastCode().indexOf("宁夏回族");
              t2.setLastCode(t2.getLastCode().substring(0, i + 4));
            } else {
              int i = t2.getLastCode().indexOf("新疆维吾尔");
              t2.setLastCode(t2.getLastCode().substring(0, i + 5));
            }
          }).collect(Collectors.toList());
      if (collect5.size() > 0) {
        qsrsCodeVsCountList.removeAll(collect5);
      }
    }

    if (collect2.size() > 0) {
      newCodeVsCountList.addAll(collect2);
    }
    if (collect4.size() > 0) {
      newCodeVsCountList.addAll(collect4);
    }
    if (collect5.size() > 0) {
      newCodeVsCountList.addAll(collect5);
    }
    if (collect23.size() > 0) {
      newCodeVsCountList.addAll(collect23);
    }
    if (qsrsCodeVsCountList.size() > 0) {
      newCodeVsCountList.addAll(qsrsCodeVsCountList);
    }

    return newCodeVsCountList;
  }

  private static List<CodeVsCount> getMergeResultByLastCode(List<CodeVsCount> qsrsCodeVsCountList,
      String lastCode) {

    Set<String> codeSet = Sets
        .newHashSet(Lists.transform(qsrsCodeVsCountList, CodeVsCount::getCode));
    List<CodeVsCount> newCodeVsCountList = new ArrayList<>();
    codeSet.forEach(code -> {
      int sum = qsrsCodeVsCountList.stream().filter(t -> t.getCode().equals(code))
          .mapToInt(CodeVsCount::getCount).sum();
      newCodeVsCountList
          .add(CodeVsCount.builder().code(code).count(sum).lastCode(lastCode).build());
    });

    return newCodeVsCountList;
  }

  private static List<CodeVsCount> getMergeResultByCode(List<CodeVsCount> qsrsCodeVsCountList,
      String code) {

    Set<String> lastCodeSet = Sets
        .newHashSet(Lists.transform(qsrsCodeVsCountList, CodeVsCount::getLastCode));
    List<CodeVsCount> newCodeVsCountList = new ArrayList<>();
    lastCodeSet.forEach(lastCode -> {
      int sum = qsrsCodeVsCountList.stream().filter(t -> t.getLastCode().equals(lastCode))
          .mapToInt(CodeVsCount::getCount).sum();
      newCodeVsCountList
          .add(CodeVsCount.builder().code(code).count(sum).lastCode(lastCode).build());
    });

    return newCodeVsCountList;
  }

  /**
   * @Description 1. 【地域-地域】 2. 地域-年龄 3. 地域-天数 4. 年龄-地域 5. 年龄-年龄 6. 年龄-天数 7. 天数-地域 8. 天数-年龄
   * @date 2019/8/19 9:34
   * @author lxh
   */
  private static List<CodeVsCount> repackageByLastCodeByAreaAndCodeByArea(boolean isNoFirst,
      List<CodeVsCount> qsrsCodeVsCountList, boolean isLastCodeSpecial, boolean isCodeSpecial) {

    //1.将lastcode 转化。上一次是地域
    List<CodeVsCount> codeVsCountListOfLastCodeIsSpecial = repackageByAreaAndCurCodeIsNotSpecialAndLastCodeIsSpecial(
        qsrsCodeVsCountList);
    //2.在1. 完成的基础上，将code 转化。当前是地域
    List<CodeVsCount> codeVsCountListOfCodeIsSpecial = repackageByAreaAndCurCodeIsSpecialOrLastCodeIsNotSpecial(
        codeVsCountListOfLastCodeIsSpecial);

    return repackageGroupByCodeAndLastCode(codeVsCountListOfCodeIsSpecial);
  }

  /**
   * @Description 1. 地域-地域 【2. 地域-年龄】 3. 地域-天数 4. 年龄-地域 5. 年龄-年龄 6. 年龄-天数 7. 天数-地域 8. 天数-年龄
   * @date 2019/8/19 9:34
   * @author lxh
   */
  private static List<CodeVsCount> repackageByLastCodeByAreaAndCodeByAge(boolean isNoFirst,
      List<CodeVsCount> qsrsCodeVsCountList, boolean isLastCodeSpecial, boolean isCodeSpecial) {

    //1.将lastcode 转化。上一次是地域
    List<CodeVsCount> codeVsCountListOfLastCodeIsSpecial = repackageByAreaAndCurCodeIsNotSpecialAndLastCodeIsSpecial(
        qsrsCodeVsCountList);
    //2.在1. 完成的基础上，将code 转化。当前是年龄
    List<CodeVsCount> codeVsCountListOfCodeIsSpecial = repackageByAgeAndCurCodeIsSpecialOrLastCodeIsNotSpecial(
        codeVsCountListOfLastCodeIsSpecial);

    return repackageGroupByCodeAndLastCode(codeVsCountListOfCodeIsSpecial);
  }

  /**
   * @Description 1. 地域-地域 2. 地域-年龄 【3. 地域-天数】 4. 年龄-地域 5. 年龄-年龄 6. 年龄-天数 7. 天数-地域 8. 天数-年龄
   * @date 2019/8/19 9:34
   * @author lxh
   */
  private static List<CodeVsCount> repackageByLastCodeByAreaAndCodeByDay(boolean isNoFirst,
      List<CodeVsCount> qsrsCodeVsCountList, boolean isLastCodeSpecial, boolean isCodeSpecial) {

    //1.将lastcode 转化。上一次是地域
    List<CodeVsCount> codeVsCountListOfLastCodeIsSpecial = repackageByAreaAndCurCodeIsNotSpecialAndLastCodeIsSpecial(
        qsrsCodeVsCountList);
    //2.在1. 完成的基础上，将code 转化。当前是天数
    List<CodeVsCount> codeVsCountListOfCodeIsSpecial = repackageByDayAndCurCodeIsSpecialOrLastCodeIsNotSpecial(
        codeVsCountListOfLastCodeIsSpecial);

    return repackageGroupByCodeAndLastCode(codeVsCountListOfCodeIsSpecial);
  }

  /**
   * @Description 1. 地域-地域 2. 地域-年龄 3. 地域-天数 【4. 年龄-地域】 5. 年龄-年龄 6. 年龄-天数 7. 天数-地域 8. 天数-年龄
   * @date 2019/8/19 9:34
   * @author lxh
   */
  private static List<CodeVsCount> repackageByLastCodeByAgeAndCodeByArea(boolean isNoFirst,
      List<CodeVsCount> qsrsCodeVsCountList, boolean isLastCodeSpecial, boolean isCodeSpecial) {

    //1.将lastcode 转化。上一次是年龄
    List<CodeVsCount> codeVsCountListOfLastCodeIsSpecial = repackageByAgeAndCurCodeIsNotSpecialAndLastCodeIsSpecial(
        qsrsCodeVsCountList);
    //2.在1. 完成的基础上，将code 转化。当前是地域
    List<CodeVsCount> codeVsCountListOfCodeIsSpecial = repackageByAreaAndCurCodeIsSpecialOrLastCodeIsNotSpecial(
        codeVsCountListOfLastCodeIsSpecial);

    return repackageGroupByCodeAndLastCode(codeVsCountListOfCodeIsSpecial);
  }

  /**
   * @Description 1. 地域-地域 2. 地域-年龄 3. 地域-天数 4. 年龄-地域 【5. 年龄-年龄】 6. 年龄-天数 7. 天数-地域 8. 天数-年龄
   * @date 2019/8/19 9:34
   * @author lxh
   */
  private static List<CodeVsCount> repackageByLastCodeByAgeAndCodeByAge(boolean isNoFirst,
      List<CodeVsCount> qsrsCodeVsCountList, boolean isLastCodeSpecial, boolean isCodeSpecial) {

    //1.将lastcode 转化。上一次是年龄
    List<CodeVsCount> codeVsCountListOfLastCodeIsSpecial = repackageByAgeAndCurCodeIsNotSpecialAndLastCodeIsSpecial(
        qsrsCodeVsCountList);
    //2.在1. 完成的基础上，将code 转化。当前是地域
    List<CodeVsCount> codeVsCountListOfCodeIsSpecial = repackageByAgeAndCurCodeIsSpecialOrLastCodeIsNotSpecial(
        codeVsCountListOfLastCodeIsSpecial);

    return repackageGroupByCodeAndLastCode(codeVsCountListOfCodeIsSpecial);
  }

  /**
   * @Description 1. 地域-地域 2. 地域-年龄 3. 地域-天数 4. 年龄-地域 5. 年龄-年龄 【6. 年龄-天数】 7. 天数-地域 8. 天数-年龄
   * @date 2019/8/19 9:34
   * @author lxh
   */
  private static List<CodeVsCount> repackageByLastCodeByAgeAndCodeByDay(boolean isNoFirst,
      List<CodeVsCount> qsrsCodeVsCountList, boolean isLastCodeSpecial, boolean isCodeSpecial) {

    //1.将lastcode 转化。上一次是年龄
    List<CodeVsCount> codeVsCountListOfLastCodeIsSpecial = repackageByAgeAndCurCodeIsNotSpecialAndLastCodeIsSpecial(
        qsrsCodeVsCountList);
    //2.在1. 完成的基础上，将code 转化。当前是天数
    List<CodeVsCount> codeVsCountListOfCodeIsSpecial = repackageByDayAndCurCodeIsSpecialOrLastCodeIsNotSpecial(
        codeVsCountListOfLastCodeIsSpecial);

    return repackageGroupByCodeAndLastCode(codeVsCountListOfCodeIsSpecial);
  }

  /**
   * @Description 1. 地域-地域 2. 地域-年龄 3. 地域-天数 4. 年龄-地域 5. 年龄-年龄 6. 年龄-天数 【7. 天数-地域】 8. 天数-年龄
   * @date 2019/8/19 9:34
   * @author lxh
   */
  private static List<CodeVsCount> repackageByLastCodeByDayAndCodeByArea(boolean isNoFirst,
      List<CodeVsCount> qsrsCodeVsCountList, boolean isLastCodeSpecial, boolean isCodeSpecial) {

    //1.将lastcode 转化。上一次是天数
    List<CodeVsCount> codeVsCountListOfLastCodeIsSpecial = repackageByDayAndCurCodeIsNotSpecialAndLastCodeIsSpecial(
        qsrsCodeVsCountList);
    //2.在1. 完成的基础上，将code 转化。当前是地域
    List<CodeVsCount> codeVsCountListOfCodeIsSpecial = repackageByAreaAndCurCodeIsSpecialOrLastCodeIsNotSpecial(
        codeVsCountListOfLastCodeIsSpecial);

    return repackageGroupByCodeAndLastCode(codeVsCountListOfCodeIsSpecial);
  }

  /**
   * @Description 1. 地域-地域 2. 地域-年龄 3. 地域-天数 4. 年龄-地域 5. 年龄-年龄 6. 年龄-天数 7. 天数-地域 【8. 天数-年龄】
   * @date 2019/8/19 9:34
   * @author lxh
   */
  private static List<CodeVsCount> repackageByLastCodeByDayAndCodeByAge(boolean isNoFirst,
      List<CodeVsCount> qsrsCodeVsCountList, boolean isLastCodeSpecial, boolean isCodeSpecial) {

    //1.将lastcode 转化。上一次是天数
    List<CodeVsCount> codeVsCountListOfLastCodeIsSpecial = repackageByDayAndCurCodeIsNotSpecialAndLastCodeIsSpecial(
        qsrsCodeVsCountList);
    //2.在1. 完成的基础上，将code 转化。当前是年龄
    List<CodeVsCount> codeVsCountListOfCodeIsSpecial = repackageByAgeAndCurCodeIsSpecialOrLastCodeIsNotSpecial(
        codeVsCountListOfLastCodeIsSpecial);

    return repackageGroupByCodeAndLastCode(codeVsCountListOfCodeIsSpecial);
  }

  private static List<CodeVsCount> repackageGroupByCodeAndLastCode(
      List<CodeVsCount> qsrsCodeVsCountList) {

    List<CodeVsCount> result = new ArrayList<>();

    //先按照code分组，再按照lastCode分组
    Map<String, Map<String, List<CodeVsCount>>> collect = qsrsCodeVsCountList.stream()
        .collect(Collectors.groupingBy(CodeVsCount::getCode,
            Collectors.groupingBy(CodeVsCount::getLastCode)));

    //code汇总
    Set<String> codeSet = collect.keySet();
    codeSet.forEach(code -> {
      Map<String, List<CodeVsCount>> lastCodeListMap = collect.get(code);
      //lastCode汇总
      Set<String> lastCodeSet = lastCodeListMap.keySet();
      lastCodeSet.forEach(lastCode -> {
        List<CodeVsCount> codeVsCountList = lastCodeListMap.get(lastCode);

        if (codeVsCountList.size() == 1) {
          result.add(codeVsCountList.get(0));
        } else {
          int sum = codeVsCountList.stream().mapToInt(CodeVsCount::getCount).sum();
          result.add(CodeVsCount.builder().code(code).count(sum).lastCode(lastCode).build());
        }
      });
    });

    return result;
  }
}
