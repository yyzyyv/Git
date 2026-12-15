package com.bmsoft.analysis.zlfxjcjy.jcjyadopt.util;

import com.bmsoft.analysis.zlfxjcjy.jcjyadopt.constants.Constant;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.logging.SimpleFormatter;


/**
 * 日期处理工具类
 */

public class DateUtil {

  private DateUtil() {
  }

  //private static Calendar cal = Calendar.getInstance();

  public static Date getVaricus(Date cur, String type) {
    if (cur == null) {
      return null;
    }
    Calendar cal = Calendar.getInstance();
    cal.setTime(cur);
    switch (type) {
      case Constant.LastYear:
        cal.add(Calendar.YEAR, -1);
        break;
      case Constant.curMonthFristDay:
        cal.set(Calendar.DAY_OF_MONTH, 1);
        cal.set(Calendar.HOUR_OF_DAY, 0);
        cal.set(Calendar.MINUTE, 0);
        cal.set(Calendar.SECOND, 0);
        break;
      case Constant.curMonthLastDay:
        cal.set(Calendar.DAY_OF_MONTH, cal.getActualMaximum(Calendar.DAY_OF_MONTH));
        cal.set(Calendar.HOUR_OF_DAY, 23);
        cal.set(Calendar.MINUTE, 59);
        cal.set(Calendar.SECOND, 59);
        break;
      default:
        return null;
    }
    return cal.getTime();
  }


  public static List<String> getYear_Months(Date start, Date end) {
    Calendar cal = Calendar.getInstance();
    cal.setTime(start);
    int sYear = cal.get(Calendar.YEAR);
    int sMonth = cal.get(Calendar.MONTH);
    cal.setTime(end);
    int eYear = cal.get(Calendar.YEAR);
    int eMonth = cal.get(Calendar.MONTH);
    int months = (eYear - sYear) * 12 + eMonth - sMonth + 1;
    SimpleDateFormat sf = new SimpleDateFormat("yyyy-MM");
    List<String> res = new ArrayList<>();
    for (int x = 0; x < months; x++) {
      cal.setTime(start);
      cal.add(Calendar.MONTH,x);
      res.add(sf.format(cal.getTime()));
    }
    return res;
  }

 /* public static void main(String[] args) throws ParseException {
    //getYearMonth(null,null);
    SimpleDateFormat sf = new SimpleDateFormat("yyyy-MM-dd");

    //System.out.println(sf.format(getVaricus(new Date(), Constant.curMonthLastDay).getTime()));
    Date d1 = sf.parse("2019-12-22");
    Date d2 = sf.parse("2018-10-02");

    getYearMonth(d2, d1);


  }*/

}