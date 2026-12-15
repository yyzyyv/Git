package com.bmsoft.analysis.utils;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.*;


/** 
 * 日期处理工具类 
 * @author dylan_xu 
 * @date Mar 11, 2012 
 * @modified by 
 * @modified date 
 * @since JDK1.6 
 * @see com.util.DateUtil
 */
  
public class DateUtil {  
    // ~ Static fields/initializers  
    // =============================================  
  
    private static String defaultDatePattern = null;
    private static String timePattern = "HH:mm";  
    private static Calendar cale = Calendar.getInstance();  
    public static final String TS_FORMAT = DateUtil.getDatePattern() + " HH:mm:ss.S";  
    /** 日期格式yyyy-MM字符串常量 */  
    @SuppressWarnings("unused")
	private static final String MONTH_FORMAT = "yyyy-MM";  
    /** 日期格式yyyy-MM-dd字符串常量 */  
    private static final String DATE_FORMAT = "yyyy-MM-dd";  
    /** 日期格式HH:mm:ss字符串常量 */  
    private static final String HOUR_FORMAT = "HH:mm:ss";  
    /** 日期格式yyyy-MM-dd HH:mm:ss字符串常量 */  
    private static final String DATETIME_FORMAT = "yyyy-MM-dd HH:mm:ss";  
    /** 某天开始时分秒字符串常量  00:00:00 */  
    @SuppressWarnings("unused")
	private static final String DAY_BEGIN_STRING_HHMMSS = " 00:00:00";  
    /**  某天结束时分秒字符串常量  23:59:59  */  
    public static final String DAY_END_STRING_HHMMSS = " 23:59:59";  
    private static SimpleDateFormat sdf_date_format = new SimpleDateFormat(DATE_FORMAT);  
    private static SimpleDateFormat sdf_hour_format = new SimpleDateFormat(HOUR_FORMAT);  
    private static SimpleDateFormat sdf_datetime_format = new SimpleDateFormat(DATETIME_FORMAT);  
      
  
    // ~ Methods  
    // ================================================================  
  
    public DateUtil() {  
    }  
  /**
   * date to String 
   * @param date date 
   * @param type dateType 1yyyy-MM-dd   2HH:mm:ss   3yyyy-MM-dd HH:mm:ss   
   * @return
   */
    public static String getDateToString(Date date,Integer type){
    	switch (type) {
		case 1:
			return sdf_date_format.format(date);
		case 2:
			return sdf_hour_format.format(date);
		case 3:
			return sdf_datetime_format.format(date);
		}
    	return null;
    }
    
    /**
     * String to Date
     * @param date date 
     * @param type dateType 1yyyy-MM-dd   2HH:mm:ss   3yyyy-MM-dd HH:mm:ss    4yyyy年mm月dd日
     * @return
     * @throws ParseException 
     */
      public static Date getStringToDate(String date,Integer type) throws ParseException{
      	switch (type) {
  		case 1:
  			return sdf_date_format.parse(date);
  		case 2:
  			return sdf_hour_format.parse(date);
  		case 3:
  			return sdf_datetime_format.parse(date);
//  		case 4:
//  			String nowDate = sdf_date_format.parse(date);
//  			String y=nowDate.split("-")[0];
//  			String m=nowDate.split("-")[1];
//  			String d=nowDate.split("-")[0];
//  			
//  			return y+"年"+;
  		}
      	return null;
      }
    
    /** 
     * 获得服务器当前日期及时间，以格式为：yyyy-MM-dd HH:mm:ss的日期字符串形式返回 
     * @author dylan_xu 
     * @date Mar 11, 2012 
     * @return 
     */  
    public static String getDateTime() {  
        try {  
            return sdf_datetime_format.format(new Date());  
        } catch (Exception e) {  
            return "";
        }  
    }  
  
    /** 
     * 获得服务器当前日期，以格式为：yyyy-MM-dd的日期字符串形式返回 
     * @author dylan_xu 
     * @date Mar 11, 2012 
     * @return 
     */  
    public static String getDate() {  
        try {  
            return sdf_date_format.format(cale.getTime());  
        } catch (Exception e) {  
            return "";
        }  
    }  
  
    /** 
     * 获得服务器当前时间，以格式为：HH:mm:ss的日期字符串形式返回 
     * @author dylan_xu 
     * @date Mar 11, 2012 
     * @return 
     */  
    public static String getTime() {  
        String temp = " ";  
        try {  
            temp += sdf_hour_format.format(cale.getTime());  
            return temp;  
        } catch (Exception e) {  
            return "";
        }  
    }  
  
    /** 
     * 统计时开始日期的默认值 
     * @author dylan_xu 
     * @date Mar 11, 2012 
     * @return 
     */  
    public static String getStartDate() {  
        try {  
            return getYear() + "-01-01";  
        } catch (Exception e) {  
            return "";
        }  
    }  
  
    /** 
     * 统计时结束日期的默认值 
     * @author dylan_xu 
     * @date Mar 11, 2012 
     * @return 
     */  
    public static String getEndDate() {  
        try {  
            return getDate();  
        } catch (Exception e) {  
            return "";
        }  
    }  
  
    /** 
     * 获得服务器当前日期的年份 
     * @author dylan_xu 
     * @date Mar 11, 2012 
     * @return 
     */  
    public static String getYear() {  
        try {  
            return String.valueOf(cale.get(Calendar.YEAR));  
        } catch (Exception e) {  
            return "";
        }  
    }  
  
    /** 
     * 获得服务器当前日期的月份 
     * @author dylan_xu 
     * @date Mar 11, 2012 
     * @return 
     */  
    public static String getMonth() {  
        try {  
            java.text.DecimalFormat df = new java.text.DecimalFormat();  
            df.applyPattern("00;00");  
            return df.format((cale.get(Calendar.MONTH) + 1));  
        } catch (Exception e) {  
            return "";
        }  
    }  
  
    /** 
     * 获得服务器在当前月中天数 
     * @author dylan_xu 
     * @date Mar 11, 2012 
     * @return 
     */  
    public static String getDay() {  
        try {  
            return String.valueOf(cale.get(Calendar.DAY_OF_MONTH));  
        } catch (Exception e) {  
            return "";
        }  
    }  
  
    /** 
     * 比较两个日期相差的天数 
     * @author dylan_xu 
     * @date Mar 11, 2012 
     * @param date1 
     * @param date2 
     * @return 
     */  
    public static int getMargin(String date1, String date2) {  
        int margin;  
        try {  
            ParsePosition pos = new ParsePosition(0);  
            ParsePosition pos1 = new ParsePosition(0);  
            Date dt1 = sdf_date_format.parse(date1, pos);  
            Date dt2 = sdf_date_format.parse(date2, pos1);  
            long l = dt1.getTime() - dt2.getTime();  
            margin = (int) (l / (24 * 60 * 60 * 1000));  
            return margin;  
        } catch (Exception e) {  
            return 0;
        }  
    }  
  
    /** 
     * 比较两个日期相差的天数 
     * @author dylan_xu 
     * @date Mar 11, 2012 
     * @param date1 
     * @param date2 
     * @return 
     */  
    public static double getDoubleMargin(String date1, String date2) {  
        double margin;  
        try {  
            ParsePosition pos = new ParsePosition(0);  
            ParsePosition pos1 = new ParsePosition(0);  
            Date dt1 = sdf_datetime_format.parse(date1, pos);  
            Date dt2 = sdf_datetime_format.parse(date2, pos1);  
            long l = dt1.getTime() - dt2.getTime();  
            margin = (l / (24 * 60 * 60 * 1000.00));  
            return margin;  
        } catch (Exception e) {  
            return 0;
        }  
    }  
  
    /** 
     * 比较两个日期相差的月数 
     * @author dylan_xu 
     * @date Mar 11, 2012 
     * @param date1 
     * @param date2 
     * @return 
     */  
    public static int getMonthMargin(String date1, String date2) {  
        int margin;  
        try {  
            margin = (Integer.parseInt(date2.substring(0, 4)) - Integer.parseInt(date1.substring(0, 4))) * 12;  
            margin += (Integer.parseInt(date2.substring(4, 7).replaceAll("-0",  
                    "-")) - Integer.parseInt(date1.substring(4, 7).replaceAll("-0", "-")));  
            return margin;  
        } catch (Exception e) {  
            return 0;
        }  
    }  
  
    /** 
     * 返回日期加X天后的日期 
     * @author dylan_xu 
     * @date Mar 11, 2012 
     * @param date 
     * @param i 
     * @return 
     */  
    public static String addDay(String date, int i) {  
        try {  
            GregorianCalendar gCal = new GregorianCalendar(  
                    Integer.parseInt(date.substring(0, 4)),   
                    Integer.parseInt(date.substring(5, 7)) - 1,   
                    Integer.parseInt(date.substring(8, 10)));  
            gCal.add(GregorianCalendar.DATE, i);  
            return sdf_date_format.format(gCal.getTime());  
        } catch (Exception e) {  
            return getDate();
        }  
    }
  
    /** 
     * 返回日期加X月后的日期 
     * @author dylan_xu 
     * @date Mar 11, 2012 
     * @param date 
     * @param i 
     * @return 
     */  
    public static String addMonth(String date, int i) {  
        try {  
            GregorianCalendar gCal = new GregorianCalendar(  
                    Integer.parseInt(date.substring(0, 4)),   
                    Integer.parseInt(date.substring(5, 7)) - 1,   
                    Integer.parseInt(date.substring(8, 10)));  
            gCal.add(GregorianCalendar.MONTH, i);  
            return sdf_date_format.format(gCal.getTime());  
        } catch (Exception e) {  
            return getDate();
        }  
    }  

    /** 
     * 返回日期加X年后的日期 
     * @author dylan_xu 
     * @date Mar 11, 2012 
     * @param date 
     * @param i 
     * @return 
     */  
    public static String addYear(String date, int i) {  
        try {  
            GregorianCalendar gCal = new GregorianCalendar(  
                    Integer.parseInt(date.substring(0, 4)),   
                    Integer.parseInt(date.substring(5, 7)) - 1,   
                    Integer.parseInt(date.substring(8, 10)));  
            gCal.add(GregorianCalendar.YEAR, i);  
            return sdf_date_format.format(gCal.getTime());  
        } catch (Exception e) {  
            return "";
        }  
    }  
  
    /** 
     * 返回某年某月中的最大天 
     * @author dylan_xu 
     * @date Mar 11, 2012 
     * @param iyear
     * @param imonth
     * @return 
     */  
    public static int getMaxDay(int iyear, int imonth) {  
        int day = 0;  
        try {  
            if (imonth == 1 || imonth == 3 || imonth == 5 || imonth == 7  
                    || imonth == 8 || imonth == 10 || imonth == 12) {  
                day = 31;  
            } else if (imonth == 4 || imonth == 6 || imonth == 9 || imonth == 11) {  
                day = 30;  
            } else if ((0 == (iyear % 4)) && (0 != (iyear % 100)) || (0 == (iyear % 400))) {  
                day = 29;  
            } else {  
                day = 28;  
            }  
            return day;  
        } catch (Exception e) {  
            return 1;
        }  
    }  
  
    /** 
     * 格式化日期 
     * @author dylan_xu 
     * @date Mar 11, 2012 
     * @param orgDate 
     * @param Type 
     * @param Span 
     * @return 
     */  
    @SuppressWarnings("static-access")  
    public String rollDate(String orgDate, int Type, int Span) {  
        try {  
            String temp = "";  
            int iyear, imonth, iday;  
            int iPos = 0;  
            char seperater = '-';  
            if (orgDate == null || orgDate.length() < 6) {  
                return "";  
            }  
  
            iPos = orgDate.indexOf(seperater);  
            if (iPos > 0) {  
                iyear = Integer.parseInt(orgDate.substring(0, iPos));  
                temp = orgDate.substring(iPos + 1);  
            } else {  
                iyear = Integer.parseInt(orgDate.substring(0, 4));  
                temp = orgDate.substring(4);  
            }  
  
            iPos = temp.indexOf(seperater);  
            if (iPos > 0) {  
                imonth = Integer.parseInt(temp.substring(0, iPos));  
                temp = temp.substring(iPos + 1);  
            } else {  
                imonth = Integer.parseInt(temp.substring(0, 2));  
                temp = temp.substring(2);  
            }  
  
            imonth--;  
            if (imonth < 0 || imonth > 11) {  
                imonth = 0;  
            }  
  
            iday = Integer.parseInt(temp);  
            if (iday < 1 || iday > 31)  
                iday = 1;  
  
            Calendar orgcale = Calendar.getInstance();  
            orgcale.set(iyear, imonth, iday);  
            temp = this.rollDate(orgcale, Type, Span);  
            return temp;  
        } catch (Exception e) {  
            return "";  
        }  
    }  
  
    public static String rollDate(Calendar cal, int Type, int Span) {  
        try {  
            String temp = "";  
            Calendar rolcale;  
            rolcale = cal;  
            rolcale.add(Type, Span);  
            temp = sdf_date_format.format(rolcale.getTime());  
            return temp;  
        } catch (Exception e) {  
            return "";  
        }  
    }  
  
    /** 
     * 返回默认的日期格式 
     * @author dylan_xu 
     * @date Mar 11, 2012 
     * @return 
     */  
    public static synchronized String getDatePattern() {  
        defaultDatePattern = "yyyy-MM-dd";  
        return defaultDatePattern;  
    }  
  
    /** 
     * 返回默认的日期格式 
     * @date Mar 11, 2012 
     * @return 
     */  
    public static  String getStringFormatTime() {  
		Date date = new Date();
		SimpleDateFormat sdf = new SimpleDateFormat("YYYYMMddHHmmssSSSSS");
		String aa=sdf.format(date);
		return aa;
    }
    /** 
     * 将指定日期按默认格式进行格式代化成字符串后输出如：yyyy-MM-dd 
     * @author dylan_xu 
     * @date Mar 11, 2012 
     * @param aDate 
     * @return 
     */  
    public static final String getDate(Date aDate) {  
        SimpleDateFormat df = null;  
        String returnValue = "";  
        if (aDate != null) {  
            df = new SimpleDateFormat(getDatePattern());  
            returnValue = df.format(aDate);  
        }  
        return (returnValue);  
    }  
  
    /** 
     * 取得给定日期的时间字符串，格式为当前默认时间格式 
     * @author dylan_xu 
     * @date Mar 11, 2012 
     * @param theTime 
     * @return 
     */  
    public static String getTimeNow(Date theTime) {  
        return getDateTime(timePattern, theTime);  
    }  
  
    /** 
     * 取得当前时间的Calendar日历对象 
     * @author dylan_xu 
     * @date Mar 11, 2012 
     * @return 
     * @throws ParseException 
     */  
    public Calendar getToday() throws ParseException {  
        Date today = new Date();  
        SimpleDateFormat df = new SimpleDateFormat(getDatePattern());  
        String todayAsString = df.format(today);  
        Calendar cal = new GregorianCalendar();  
        cal.setTime(convertStringToDate(todayAsString));  
        return cal;  
    }  
  
    /** 
     * 将日期类转换成指定格式的字符串形式 
     * @author dylan_xu 
     * @date Mar 11, 2012 
     * @param aMask 
     * @param aDate 
     * @return 
     */  
    public static final String getDateTime(String aMask, Date aDate) {  
        SimpleDateFormat df = null;  
        String returnValue = "";  
  
        if (aDate == null) {  
        } else {
            df = new SimpleDateFormat(aMask);  
            returnValue = df.format(aDate);  
        }  
        return (returnValue);  
    }  
  
    /** 
     * 将指定的日期转换成默认格式的字符串形式 
     * @author dylan_xu 
     * @date Mar 11, 2012 
     * @param aDate 
     * @return 
     */  
    public static final String convertDateToString(Date aDate) {  
        return getDateTime(getDatePattern(), aDate);  
    }  
  
    /** 
     * 将日期字符串按指定格式转换成日期类型 
     * @author dylan_xu 
     * @date Mar 11, 2012 
     * @param aMask 指定的日期格式，如:yyyy-MM-dd 
     * @param strDate 待转换的日期字符串 
     * @return 
     * @throws ParseException 
     */  
    public static final Date convertStringToDate(String aMask, String strDate)  
            throws ParseException {  
        SimpleDateFormat df = null;  
        Date date = null;  
        df = new SimpleDateFormat(aMask);  
  
        try {
            date = df.parse(strDate);  
        } catch (ParseException pe) {  
            throw pe;
        }  
        return (date);  
    }  
  
    /** 
     * 将日期字符串按默认格式转换成日期类型 
     * @author dylan_xu 
     * @date Mar 11, 2012 
     * @param strDate 
     * @return 
     * @throws ParseException 
     */  
    public static Date convertStringToDate(String strDate)  
            throws ParseException {  
        Date aDate = null;  
  
        try {  
            aDate = convertStringToDate(getDatePattern(), strDate);
        } catch (ParseException pe) {  
            throw new ParseException(pe.getMessage(), pe.getErrorOffset());
        }  
        return aDate;  
    }  
  
    /** 
     * 返回一个JAVA简单类型的日期字符串 
     * @author dylan_xu 
     * @date Mar 11, 2012 
     * @return 
     */  
    public static String getSimpleDateFormat() {  
        SimpleDateFormat formatter = new SimpleDateFormat();  
        String NDateTime = formatter.format(new Date());  
        return NDateTime;  
    }  
//      
//    /** 
//     * 将指定字符串格式的日期与当前时间比较 
//     * @author DYLAN 
//     * @date Feb 17, 2012 
//     * @param strDate 需要比较时间 
//     * @return  
//     *      <p> 
//     *      int code 
//     *      <ul> 
//     *      <li>-1 当前时间 < 比较时间 </li> 
//     *      <li> 0 当前时间 = 比较时间 </li> 
//     *      <li>>=1当前时间 > 比较时间 </li> 
//     *      </ul> 
//     *      </p> 
//     */  
//    public static int compareToCurTime (String strDate) {  
//        if (StringUtils.isBlank(strDate)) {  
//            return -1;  
//        }  
//        Date curTime = cale.getTime();  
//        String strCurTime = null;  
//        try {  
//            strCurTime = sdf_datetime_format.format(curTime);  
//        } catch (Exception e) {  
//            if (logger.isDebugEnabled()) {  
//                logger.debug("[Could not format '" + strDate + "' to a date, throwing exception:" + e.getLocalizedMessage() + "]");  
//            }  
//        }  
//        if (StringUtils.isNotBlank(strCurTime)) {  
//            return strCurTime.compareTo(strDate);  
//        }  
//        return -1;  
//    }  
      
    /** 
     * 为查询日期添加最小时间 
     *  
     * @param 目标类型Date 
     * @param 转换参数Date 
     * @return 
     */  
    @SuppressWarnings("deprecation")  
    public static Date addStartTime(Date param) {  
        Date date = param;  
        try {  
            date.setHours(0);  
            date.setMinutes(0);  
            date.setSeconds(0);  
            return date;  
        } catch (Exception ex) {  
            return date;  
        }  
    }  
  
    /** 
     * 为查询日期添加最大时间 
     *  
     * @param 目标类型Date 
     * @param 转换参数Date 
     * @return 
     */  
    @SuppressWarnings("deprecation")  
    public static Date addEndTime(Date param) {  
        Date date = param;  
        try {  
            date.setHours(23);  
            date.setMinutes(59);  
            date.setSeconds(0);  
            return date;  
        } catch (Exception ex) {  
            return date;  
        }  
    }  
  
    /** 
     * 返回系统现在年份中指定月份的天数 
     *  
     * @param 月份month 
     * @return 指定月的总天数 
     */  
    @SuppressWarnings("deprecation")  
    public static String getMonthLastDay(int month) {  
        Date date = new Date();  
        int[][] day = { { 0, 30, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31 },  
                { 0, 31, 29, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31 } };  
        int year = date.getYear() + 1900;  
        if (year % 4 == 0 && year % 100 != 0 || year % 400 == 0) {  
            return day[1][month] + "";  
        } else {  
            return day[0][month] + "";  
        }  
    }  
  
    /** 
     * 返回指定年份中指定月份的天数 
     *  
     * @param 年份year 
     * @param 月份month 
     * @return 指定月的总天数 
     */  
    public static String getMonthLastDay(int year, int month) {  
        int[][] day = { { 0, 30, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31 },  
                { 0, 31, 29, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31 } };  
        if (year % 4 == 0 && year % 100 != 0 || year % 400 == 0) {  
            return day[1][month] + "";  
        } else {  
            return day[0][month] + "";  
        }  
    }  
  
    /** 
     * 判断是平年还是闰年 
     * @author dylan_xu 
     * @date Mar 11, 2012 
     * @param year 
     * @return 
     */   
    public static boolean isLeapyear(int year) {  
        if ((year % 4 == 0 && year % 100 != 0) || (year % 400) == 0) {  
            return true;  
        } else {  
            return false;  
        }  
    }  
  
    /** 
     * 取得当前时间的日戳 
     * @author dylan_xu 
     * @date Mar 11, 2012 
     * @return 
     */  
    @SuppressWarnings("deprecation")  
    public static String getTimestamp() {  
        Date date = cale.getTime();  
        String timestamp = "" + (date.getYear() + 1900) + date.getMonth()  
                + date.getDate() + date.getMinutes() + date.getSeconds()  
                + date.getTime();  
        return timestamp;  
    }  
  
    /** 
     * 取得指定时间的日戳 
     *  
     * @return 
     */  
    @SuppressWarnings("deprecation")  
    public static String getTimestamp(Date date) {  
        String timestamp = "" + (date.getYear() + 1900) + date.getMonth()  
                + date.getDate() + date.getMinutes() + date.getSeconds()  
                + date.getTime();  
        return timestamp;  
    }
    /**
     * 加减 年月日时分秒
     * @param nowDate 需计算的日期
     * @param ti 	月份:cal.add(2, i);
     * 				星期:cal.add(3, i);
     * 				每日:cal.add(5, i);
     * 				小时:cal.add(10, i);
     * 				分钟:cal.add(12, i);
     * 				秒     :cal.add(13, i);
     * @param i 比如后i=1，取前i=-1
     * @return
     * @throws Exception
     */
    public static String getDateTimeAddOrMinusYear(String nowDate,int ti, int i) throws Exception {  
        GregorianCalendar cal = new GregorianCalendar();  
        Date date = sdf_datetime_format.parse(nowDate);  
        cal.setTime(date);
        cal.add(ti, i);
        return sdf_datetime_format.format(cal.getTime());  
    }  
  
    /**
     * 返回日期段内所有日期
     * @param start 开始日期
     * @param end 结束日期
     * @return
     */
    public static List<String> findDates(String start, String end) {
    	
		List<String> lDate = new ArrayList<>();
		try {
			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
			Date dBegin = sdf.parse(start);
			Date dEnd = sdf.parse(end);
			lDate.add(sdf.format(dBegin));
			Calendar calBegin = Calendar.getInstance();
			// 使用给定的 Date 设置此 Calendar 的时间
			calBegin.setTime(dBegin);
			Calendar calEnd = Calendar.getInstance();
			// 使用给定的 Date 设置此 Calendar 的时间
			calEnd.setTime(dEnd);
			// 测试此日期是否在指定日期之后
			while (dEnd.after(calBegin.getTime())) {
				// 根据日历的规则，为给定的日历字段添加或减去指定的时间量
				calBegin.add(Calendar.DAY_OF_MONTH, 1);
				lDate.add(sdf.format(calBegin.getTime()));
			}
		} catch (ParseException e) {
			e.printStackTrace();
		}
		return lDate;
	}

    
    /**
     * 返回调用方指定格式的给定日期的字符串
     * @param date 日期，null时用系统默认当前时间
     * @param pattern 日期格式，null时用yyyyMMdd
     * @return 日期的字符串
     */
    public static String getDateStringByCustomParam(Date date, String pattern) {
    	
    	if(pattern==null || "".equals(pattern.trim())){
    		pattern = "yyyyMMdd";
    	}
    	
    	if(date==null){
    		date = Calendar.getInstance().getTime();
    	}
    	
    	SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
		return sdf.format(date);
	}
    
    
  //由出生日期获得年龄
    public static  int getAge(String data){
        try {
			Calendar cal = Calendar.getInstance();
			Date birthDay=sdf_date_format.parse(data);
			if (cal.before(birthDay)) {
			    throw new IllegalArgumentException(
			            "The birthDay is before Now.It's unbelievable!");
			}
			int yearNow = cal.get(Calendar.YEAR);
			int monthNow = cal.get(Calendar.MONTH);
			int dayOfMonthNow = cal.get(Calendar.DAY_OF_MONTH);
			cal.setTime(birthDay);
 
			int yearBirth = cal.get(Calendar.YEAR);
			int monthBirth = cal.get(Calendar.MONTH);
			int dayOfMonthBirth = cal.get(Calendar.DAY_OF_MONTH);
 
			int age = yearNow - yearBirth;
 
//			if (monthNow <= monthBirth) {
//			    if (monthNow == monthBirth) {
//			        if (dayOfMonthNow < dayOfMonthBirth) age--;
//			    }else{
//			        age--;
//			    }
//			}
			return age;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        return 0;
    }

    /**
     * 获取当前日期的前一天
     * @return
     */
    public static String getPreDate(){
        Date date = new Date();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.add(Calendar.DAY_OF_MONTH, -1);
        date = calendar.getTime();
        String endDate = sdf_date_format.format(date);
        return endDate;
    }

  /**
   * 根据年 月 获取对应的月份 天数
   * */
  public static int getDaysByYearMonth(int year, int month) {

    Calendar a = Calendar.getInstance();
    a.set(Calendar.YEAR, year);
    a.set(Calendar.MONTH, month - 1);
    a.set(Calendar.DATE, 1);
    a.roll(Calendar.DATE, -1);
    int maxDate = a.get(Calendar.DATE);
    return maxDate;
  }



  public static  List<Map<String,String>>  getTjDayList(String type){
    Calendar calendar= Calendar.getInstance();
    DateFormat sm = new SimpleDateFormat("yyyy-MM-dd");
    int now_day = calendar.get(Calendar.DAY_OF_MONTH);
    int now_month = calendar.get(Calendar.MONTH) + 1;
    int now_year = calendar.get(Calendar.YEAR );
    java.text.DecimalFormat df = new java.text.DecimalFormat();
    df.applyPattern("00;00");

    List<Map<String,String>> tempList = new ArrayList<>();
    //月度
    if("yd".equals(type)){
      for (int year=now_year-1;year<=now_year;year++){
        if(year!=now_year){
          for(int month=1;month<=12;month++){
            String startDate=String.valueOf(year)+"-"+ df.format(month)+"-01";
            String endDate=String.valueOf(year)+"-"+ df.format(month)+"-"+getDaysByYearMonth(year,month);
            HashMap<String, String> map = new HashMap<>();
            map.put("startDate", startDate);
            map.put("endDate",endDate );
            tempList.add(map);
          }
        }else{
          for(int month=1;month<=now_month;month++){
            if(month!=now_month){
              String startDate=String.valueOf(year)+"-"+ df.format(month)+"-01";
              String endDate=String.valueOf(year)+"-"+ df.format(month)+"-"+getDaysByYearMonth(year,month);
              HashMap<String, String> map = new HashMap<>();
              map.put("startDate", startDate);
              map.put("endDate",endDate );
              tempList.add(map);
            }else{
              String startDate=String.valueOf(year)+"-"+ df.format(month)+"-01";
              String endDate=String.valueOf(year)+"-"+ df.format(month)+"-"+df.format((calendar.get(Calendar.DAY_OF_MONTH)));
              HashMap<String, String> map = new HashMap<>();
              map.put("startDate", startDate);
              map.put("endDate",endDate );
              tempList.add(map);
            }

          }
        }

      }
    }else if("jd".equals(type)){
      //季度
      int[] arr={1,4,7,10};
      for (int year=now_year-1;year<=now_year;year++){
            if(year!=now_year){
              for(int a=0;a<arr.length;a++) {
                String startDate = String.valueOf(year) + "-" + df.format(arr[a]) + "-01";
                String endDate =
                    String.valueOf(year) + "-" + df.format(arr[a] + 2) + "-" + getDaysByYearMonth(year,
                        arr[a] + 2);
                HashMap<String, String> map = new HashMap<>();
                map.put("startDate", startDate);
                map.put("endDate", endDate);
                tempList.add(map);
              }

            }else{
              double temp = Math.ceil((double)  now_month/ (double)3 );
              for (int i=0;i<new Double(temp).intValue();i++){
                String startDate=String.valueOf(year)+"-"+ df.format(arr[i])+"-01";
                String endDate=String.valueOf(year)+"-"+ df.format(arr[i]+2)+"-"+getDaysByYearMonth(year,arr[i]+2);
                HashMap<String, String> map = new HashMap<>();
                map.put("startDate", startDate);
                map.put("endDate",endDate );
                tempList.add(map);
              }
            }
        }

    }else if("nd".equals(type)){
      //年度
      for (int year=now_year-1;year<=now_year;year++){
        String startDate=String.valueOf(year)+"-01-01";
        String endDate=String.valueOf(year)+"-12-31";
        HashMap<String, String> map = new HashMap<>();
        map.put("startDate", startDate);
        map.put("endDate",endDate );
        tempList.add(map);

      }

    }

     return tempList;
  }

    public static void main(String[] args) throws Exception {
      List<Map<String,String>> list= getTjDayList("jd");
      for(Map<String,String> map:list){
        System.out.println(map.get("startDate"));
        System.out.println(map.get("endDate"));
      }

    }
}