package com.bmsoft.analysis.utils;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * 时间工具类
 */
public class DatetimeUtils {

  private static final String TIME_YYYY_MM_DD_HH_MM_SS = "yyyy-MM-dd HH:mm:ss";

  /**
   * 时间戳转日期时间
   */
  public static String conTimeTime(Long currentTime) {
    SimpleDateFormat format = new SimpleDateFormat(TIME_YYYY_MM_DD_HH_MM_SS);
    return format.format(currentTime);
  }

  /**
   * 获取格式化日期 year 年 month 月 date 日
   */
  public static String getDateFormat() {
    Date date = new Date();
    // 时间格式化类
    SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy年MM月dd日");
    // 把日期格式化成一个字符串
    return simpleDateFormat.format(date);
  }

  public static String getNowDateTs() {
    Date date = new Date();
    // 时间格式化类
    SimpleDateFormat simpleDateFormat = new SimpleDateFormat(
        "yyyy-MM");
    // 把日期格式化成一个字符串
    return simpleDateFormat.format(date);
  }

  /**
   * 获取格式化日期 year 年 month 月 date 日
   */
  public static String getNowDateTsv2() {
    Date date = new Date();
    SimpleDateFormat simpleDateFormat = new SimpleDateFormat(
        "yyyy-MM-dd HH:mm:ss");
    String dateStr = simpleDateFormat.format(date);

    return getFormatDate(dateStr, "yyyy-MM-dd HH:mm:ss") + "";
  }

  /**
   * 获取格式化后的日期，默认是yyyy-MM-dd HH:mm:ss create by hzl 2018/6/20
   */
  public static String getFormatDate(Date date) {

    // 时间格式化类
    SimpleDateFormat simpleDateFormat = new SimpleDateFormat(
        "yyyy-MM-dd HH:mm:ss");

    // 把日期格式化成一个字符串
    return simpleDateFormat.format(date);
  }

  // 重载方法：自定义格式
  public static String getFormatDate(Date date, String pattern) {

    // 时间格式化类
    SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern);

    // 把日期格式化成一个字符串
    return simpleDateFormat.format(date);
  }

  // 将日期格式为"yyyyMMdd",转换为时间毫秒数
  public static long getFormatDate(String strDate) {
    SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd");
    long time = 0;
    try {
      time = simpleDateFormat.parse(strDate).getTime();
    } catch (ParseException e) {
      e.printStackTrace();
    }
    return time;
  }

  // 自定义转换格式,返回long型的时间毫秒数
  public static long getFormatDate(String strDate, String pattern) {
    SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern);
    long time = 0;
    try {
      time = simpleDateFormat.parse(strDate).getTime();
    } catch (ParseException e) {
      e.printStackTrace();
    }
    return time;
  }

  // 自定义转换格式,返回Date型的时间戳格式
  public static Date getDate(String strDate, String pattern) {
    SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern);
    Date parse = null;
    try {
      parse = simpleDateFormat.parse(strDate);
    } catch (ParseException e) {
      e.printStackTrace();
    }
    return parse;
  }

  public static void main(String[] args) throws ParseException {

    // 输入日期，转化为毫秒数，用DATE方法()
    /**
     * 先用SimpleDateFormat.parse() 方法将日期字符串转化为Date格式
     * 通过Date.getTime()方法，将其转化为毫秒数
     */
    // String date = "2001-03-15 15-37-05";
    // String date = "2018-06-27 14-30-00";
    // String date = "20180627" + " " + "14:30";
    // SimpleDateFormat simpleDateFormat = new SimpleDateFormat(
    // "yyyyMMdd HH:mm");// 24小时制
    // SimpleDateFormat simpleDateFormat = new
    // SimpleDateFormat("yyyy-MM-dd HH-mm-ss");//24小时制
    // SimpleDateFormat simpleDateFormat = new
    // SimpleDateFormat("yyyy-MM-dd hh:mm:ss");//12小时制
    // long time = simpleDateFormat.parse(date).getTime();
    // System.out.println(time);//1530081000000
    // System.out.println(time);//1530081000000

    // String date2= "20141009";
    // SimpleDateFormat simpleDateFormat2 = new
    // SimpleDateFormat("yyyyMMdd");
    // long time2 = simpleDateFormat2.parse(date2).getTime();
    // System.out.println(time2);//1412784000000
    //
    // Date date = new Date();
    // System.out.println(date);
    // long l = System.currentTimeMillis();
    // System.out.println(l);

    String dateStr = "2018-03-01 00:00:00";

    System.out.println(getFormatDate(dateStr, "yyyy-MM-dd HH:mm:ss") + "");
  }
}
