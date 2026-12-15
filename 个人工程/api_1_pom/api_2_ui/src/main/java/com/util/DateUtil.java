package com.util;

import java.io.File;
import java.io.FileWriter;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DateUtil{  

	public Logger logger = LoggerFactory.getLogger(DateUtil.class);
	public final char[] upper = "零一二三四五六七八九十".toCharArray();
    public final char[] lower = "1234567890".toCharArray();
    
    public DateFormat yyyy_MM_dd = new SimpleDateFormat("yyyy-MM-dd");  
    public String timePattern = "HH:mm";  
    public Calendar cale = Calendar.getInstance();  
    public String MONTH_FORMAT = "yyyy-MM";  
    public String DATE_FORMAT = "yyyy-MM-dd";  
    public String HOUR_FORMAT = "HH:mm:ss";  
    public String DATETIME_FORMAT = "yyyy-MM-dd HH:mm:ss";  
    public String TS_FORMAT = "yyyy-MM-dd HH:mm:ss.S";
    public String DAY_BEGIN_STRING_HHMMSS = " 00:00:00";  
    public String DAY_END_STRING_HHMMSS = " 23:59:59";  
    public SimpleDateFormat sdf_date_format = new SimpleDateFormat(DATE_FORMAT);  
    public SimpleDateFormat sdf_hour_format = new SimpleDateFormat(HOUR_FORMAT);  
    public SimpleDateFormat sdf_datetime_format = new SimpleDateFormat(DATETIME_FORMAT);  
  /**
   * date to String 
   * @param date date 
   * @param type dateType 1yyyy-MM-dd   2HH:mm:ss   3yyyy-MM-dd HH:mm:ss   
   * @return
   */
    public String getDateToString(Date date,Integer type){
    	switch (type) {
			case 1: return sdf_date_format.format(date);
			case 2: return sdf_hour_format.format(date);
			case 3: return sdf_datetime_format.format(date);
		}
    	return null;
    }
    
    /**
     * String to Date
     * @param date date 
     * @param type dateType 1yyyy-MM-dd   2HH:mm:ss   3yyyy-MM-dd HH:mm:ss    4yyyy年mm月dd日
     */
      public Date getStringToDate(String date,Integer type) throws ParseException{
      	switch (type) {
	  		case 1: return sdf_date_format.parse(date);
	  		case 2: return sdf_hour_format.parse(date);
	  		case 3: return sdf_datetime_format.parse(date);
  		}
      	return null;
      }
    
    /** 
     * 获得服务器当前日期及时间，以格式为：yyyy-MM-dd HH:mm:ss的日期字符串形式返回 
     * @author renbaokun
     */  
    public String getDateTime() {  
        try {  
            return sdf_datetime_format.format(new Date());  
        } catch (Exception e) {  
            System.err.println("dateUtil.getDateTime(): \n" + e.getMessage());  
            return "";  
        }  
    }  
  
    /** 
     * 获得服务器当前日期，以格式为：yyyy-MM-dd的日期字符串形式返回 
     * @author renbaokun
     */  
    public String getDate() {  
        try {  
            return sdf_date_format.format(cale.getTime());  
        } catch (Exception e) {  
        	System.err.println("dateUtil.getDate():" + e.getMessage());  
            return "";  
        }  
    }  
  
    /** 
     * 获得服务器当前时间，以格式为：HH:mm:ss的日期字符串形式返回 
     * @author renbaokun 
     */  
    public String getTime() {  
        String temp = " ";  
        try {  
            temp += sdf_hour_format.format(cale.getTime());  
            return temp;  
        } catch (Exception e) {  
            System.err.println("dateUtil.getTime():" + e.getMessage());  
            return "";  
        }  
    }  
  
    /** 
     * 统计时开始日期的默认值 
     * @author renbaokun 
     */  
    public String getStartDate() {  
        try {  
            return getYear() + "-01-01";  
        } catch (Exception e) {  
            System.err.println("dateUtil.getStartDate():" + e.getMessage());  
            return "";  
        }  
    }  
  
    /** 
     * 统计时结束日期的默认值 
     * @author renbaokun 
     */  
    public String getEndDate() {  
        try {  
            return getDate();  
        } catch (Exception e) {  
            System.err.println("dateUtil.getEndDate():" + e.getMessage());  
            return "";  
        }  
    }  
  
    /** 
     * 获得服务器当前日期的年份 
     * @author renbaokun 
     */  
    public String getYear() {  
        try {  
            return String.valueOf(cale.get(Calendar.YEAR));  
        } catch (Exception e) {  
            System.err.println("dateUtil.getYear():" + e.getMessage());  
            return "";  
        }  
    }  
  
    /** 
     * 获得服务器当前日期的月份 
     * @author renbaokun 
     */  
    public String getMonth() {  
        try {  
            java.text.DecimalFormat df = new java.text.DecimalFormat();  
            df.applyPattern("00;00");  
            return df.format((cale.get(Calendar.MONTH) + 1));  
        } catch (Exception e) {  
            System.err.println("dateUtil.getMonth():" + e.getMessage());  
            return "";  
        }  
    }  
  
    /** 
     * 获得服务器在当前月中天数 
     * @author renbaokun 
     */  
    public String getDay() {  
        try {  
            return String.valueOf(cale.get(Calendar.DAY_OF_MONTH));  
        } catch (Exception e) {  
            System.err.println("dateUtil.getDay():" + e.getMessage());  
            return "";  
        }  
    }  
  
    /** 
     * 比较两个日期相差的天数 
     * @author renbaokun 
     * @param date1 
     * @param date2 
     */  
    public int getMargin(String date1, String date2) {  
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
            System.err.println("dateUtil.getMargin():" + e.toString());  
            return 0;  
        }  
    }  
  
    /** 
     * 比较两个日期相差的天数 
     * @author renbaokun 
     * @param date1 
     * @param date2 
     */  
    public double getDoubleMargin(String date1, String date2) {  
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
            System.err.println("dateUtil.getMargin():" + e.toString());  
            return 0;  
        }  
    }  
  
    /** 
     * 比较两个日期相差的月数 
     * @author renbaokun 
     * @param date1 
     * @param date2 
     */  
    public int getMonthMargin(String date1, String date2) {  
        int margin;  
        try {  
            margin = (Integer.parseInt(date2.substring(0, 4)) - Integer.parseInt(date1.substring(0, 4))) * 12;  
            margin += (Integer.parseInt(date2.substring(4, 7).replaceAll("-0",  
                    "-")) - Integer.parseInt(date1.substring(4, 7).replaceAll("-0", "-")));  
            return margin;  
        } catch (Exception e) {  
            System.err.println("dateUtil.getMargin():" + e.toString());  
            return 0;  
        }  
    }  
  
    /** 
     * 返回日期加X天后的日期 
     * @author renbaokun 
     * @param date 
     * @param i 
     */  
    public String addDay(String date, int i) {  
        try {  
            GregorianCalendar gCal = new GregorianCalendar(  
                    Integer.parseInt(date.substring(0, 4)),   
                    Integer.parseInt(date.substring(5, 7)) - 1,   
                    Integer.parseInt(date.substring(8, 10)));  
            gCal.add(GregorianCalendar.DATE, i);  
            return sdf_date_format.format(gCal.getTime());  
        } catch (Exception e) {  
            System.err.println("dateUtil.addDay():" + e.toString());  
            return getDate();  
        }  
    }
  
    /** 
     * 返回日期加X月后的日期 
     * @author renbaokun 
     * @param date 
     * @param i 
     */  
    public String addMonth(String date, int i) {  
        try {  
            GregorianCalendar gCal = new GregorianCalendar(  
                    Integer.parseInt(date.substring(0, 4)),   
                    Integer.parseInt(date.substring(5, 7)) - 1,   
                    Integer.parseInt(date.substring(8, 10)));  
            gCal.add(GregorianCalendar.MONTH, i);  
            return sdf_date_format.format(gCal.getTime());  
        } catch (Exception e) {  
            System.err.println("dateUtil.addMonth():" + e.toString());  
            return getDate();  
        }  
    }  

    /** 
     * 返回日期加X年后的日期 
     * @author renbaokun 
     * @param date 
     * @param i 
     */  
    public String addYear(String date, int i) {  
        try {  
            GregorianCalendar gCal = new GregorianCalendar(  
                    Integer.parseInt(date.substring(0, 4)),   
                    Integer.parseInt(date.substring(5, 7)) - 1,   
                    Integer.parseInt(date.substring(8, 10)));  
            gCal.add(GregorianCalendar.YEAR, i);  
            return sdf_date_format.format(gCal.getTime());  
        } catch (Exception e) {  
            System.err.println("dateUtil.addYear():" + e.toString());  
            return "";  
        }  
    }  
  
    /** 
     * 返回某年某月中的最大天 
     * @author renbaokun 
     * @param
     * @param
     */  
    public int getMaxDay(int iyear, int imonth) {  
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
            System.err.println("dateUtil.getMonthDay():" + e.toString());  
            return 1;  
        }  
    }  
  
    /** 
     * 格式化日期 
     * @author renbaokun 
     * @param orgDate 
     * @param Type 
     * @param Span 
     */  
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
  
    public String rollDate(Calendar cal, int Type, int Span) {  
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
     * 将指定日期按默认格式进行格式代化成字符串后输出如：yyyy-MM-dd 
     * @author renbaokun 
     * @param aDate 
     */  
    public final String getDate(Date aDate) {  
        SimpleDateFormat df = null;  
        String returnValue = "";  
        if (aDate != null) {  
            df = new SimpleDateFormat(TS_FORMAT);  
            returnValue = df.format(aDate);  
        }  
        return (returnValue);  
    }  
  
    /** 
     * 取得给定日期的时间字符串，格式为当前默认时间格式 
     * @author renbaokun 
     * @param theTime 
     */  
    public String getTimeNow(Date theTime) {  
        return getDateTime(timePattern, theTime);  
    }  
  
    /** 
     * 取得当前时间的Calendar日历对象 
     * @author renbaokun 
     */  
    public Calendar getToday() throws ParseException {  
        Date today = new Date();  
        SimpleDateFormat df = new SimpleDateFormat(TS_FORMAT);  
        String todayAsString = df.format(today);  
        Calendar cal = new GregorianCalendar();  
        cal.setTime(convertStringToDate(todayAsString));  
        return cal;  
    }  
  
    /** 
     * 将日期类转换成指定格式的字符串形式 
     * @author renbaokun 
     * @param aMask 
     * @param aDate 
     */  
    public final String getDateTime(String aMask, Date aDate) {  
        SimpleDateFormat df = null;  
        String returnValue = "";  
  
        if (aDate == null) {  
            System.err.println("aDate is null!");  
        } else {  
            df = new SimpleDateFormat(aMask);  
            returnValue = df.format(aDate);  
        }  
        return (returnValue);  
    }  
  
    /** 
     * 将指定的日期转换成默认格式的字符串形式 
     * @author renbaokun 
     * @param aDate 
     */  
    public final String convertDateToString(Date aDate) {  
        return getDateTime(TS_FORMAT, aDate);  
    }  
  
    /** 
     * 将日期字符串按指定格式转换成日期类型 
     * @author renbaokun 
     * @param aMask 指定的日期格式，如:yyyy-MM-dd 
     * @param strDate 待转换的日期字符串 
     */  
    public final Date convertStringToDate(String aMask, String strDate)  
            throws ParseException {  
        SimpleDateFormat df = null;  
        Date date = null;  
        df = new SimpleDateFormat(aMask);  
  
        try {  
            date = df.parse(strDate);  
        } catch (ParseException pe) {  
            System.err.println("ParseException: " + pe);  
            throw pe;  
        }  
        return (date);  
    }  
  
    /** 
     * 将日期字符串按默认格式转换成日期类型 
     * @author renbaokun 
     * @param strDate 
     */  
    public Date convertStringToDate(String strDate)  
            throws ParseException {  
        Date aDate = null;  
  
        try {  
            aDate = convertStringToDate(TS_FORMAT, strDate);  
        } catch (ParseException pe) {  
            System.err.println("Could not convert '" + strDate + "' to a date, throwing exception");  
            throw new ParseException(pe.getMessage(), pe.getErrorOffset());  
        }  
        return aDate;  
    }  
  
    /** 
     * 返回一个JAVA简单类型的日期字符串 
     * @author renbaokun 
     */  
    public String getSimpleDateFormat() {  
        SimpleDateFormat formatter = new SimpleDateFormat();  
        String NDateTime = formatter.format(new Date());  
        return NDateTime;  
    }  

    /** 
     * 为查询日期添加最小时间 
     */  
    @SuppressWarnings("deprecation")  
    public Date addStartTime(Date param) {  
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
     */  
    @SuppressWarnings("deprecation")  
    public Date addEndTime(Date param) {  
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
     * @return 指定月的总天数 
     */  
    @SuppressWarnings("deprecation")  
    public String getMonthLastDay(int month) {  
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
     * @return 指定月的总天数
     */  
    public String getMonthLastDay(int year, int month) {  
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
     * @author renbaokun 
     * @param year 
     */   
    public boolean isLeapyear(int year) {  
        if ((year % 4 == 0 && year % 100 != 0) || (year % 400) == 0) {  
            return true;  
        } else {  
            return false;  
        }  
    }  
  
    /** 
     * 取得当前时间的日戳 
     * @author renbaokun 
     */  
    @SuppressWarnings("deprecation")  
    public String getTimestamp() {  
        Date date = cale.getTime();  
        String timestamp = "" + (date.getYear() + 1900) + date.getMonth()  
                + date.getDate() + date.getMinutes() + date.getSeconds()  
                + date.getTime();  
        return timestamp;  
    }  
  
    /** 
     * 取得指定时间的日戳 
     */  
    @SuppressWarnings("deprecation")  
    public String getTimestamp(Date date) {  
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
     */
    public String getDateTimeAddOrMinusYear(String nowDate,int ti, int i) throws Exception {  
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
     */
    public List<String> findDates(String start, String end) {
    	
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
     * 根据小写数字格式的日期转换成大写格式的日期
     * @param date
     */
    public String getUpperDate(String date) {
        //支持yyyy-MM-dd、yyyy/MM/dd、yyyyMMdd等格式
        if(date == null) return null;
        //非数字的都去掉
        date = date.replaceAll("\\D", "");
        if(date.length() != 8) return null;
        StringBuilder sb = new StringBuilder();
        for (int i=0;i<4;i++) {//年
            sb.append(upper[Integer.parseInt(date.substring(i, i+1))]);
        }
        sb.append("年");//拼接年
        int month = Integer.parseInt(date.substring(4, 6));
        if(month <= 10) {
            sb.append(upper[month]);
        } else {
            sb.append("十").append(upper[month%10]);
        }
        sb.append("月");//拼接月

        int day = Integer.parseInt(date.substring(6));
        if (day <= 10) {
            sb.append(upper[day]);
        } else if(day < 20) {
            sb.append("十").append(upper[day % 10]);
        } else {
            sb.append(upper[day / 10]).append("十");
            int tmp = day % 10;
            if (tmp != 0) sb.append(upper[tmp]);
        }
        sb.append("日");//拼接日
        return sb.toString();
    }

    public void writeToText(String fileName, String txt) {
        FileWriter fr = null;
        try {
            //保存txt的位置
            String dir = File.separator+"opt"+File.separator+"jwwj20180504"+File.separator+"copyText";

            if(!new File(dir).exists()){
                new File(dir).mkdirs();
            }
            String path = dir + File.separator + fileName + ".txt";
            if (!new File(dir).exists()) {
                new File(dir).mkdirs();
            }

            File file = new File(path);
            fr = new FileWriter(file);
            fr.write(txt);
            fr.close();
        } catch (Exception e) {
            return;
        }finally {
            if (fr!=null){
                try{
                    fr.close();
                }catch (Exception e){
                }
            }
        }
    }

    public boolean isDate(String date)
    {
        String rexp = "^((\\d{2}(([02468][048])|([13579][26]))[\\-\\/\\s]?((((0?[13578])|(1[02]))[\\-\\/\\s]?((0?[1-9])|([1-2][0-9])|(3[01])))|(((0?[469])|(11))[\\-\\/\\s]?((0?[1-9])|([1-2][0-9])|(30)))|(0?2[\\-\\/\\s]?((0?[1-9])|([1-2][0-9])))))|(\\d{2}(([02468][1235679])|([13579][01345789]))[\\-\\/\\s]?((((0?[13578])|(1[02]))[\\-\\/\\s]?((0?[1-9])|([1-2][0-9])|(3[01])))|(((0?[469])|(11))[\\-\\/\\s]?((0?[1-9])|([1-2][0-9])|(30)))|(0?2[\\-\\/\\s]?((0?[1-9])|(1[0-9])|(2[0-8]))))))";
        Pattern pat = Pattern.compile(rexp);
        Matcher mat = pat.matcher(date);
        return mat.matches();
    }
    
    public String strTo_yyyy_MM_dd(String[] dates,String errPath) {

    	StringBuffer newDate = new StringBuffer("");
    	
		for (int i = 0; i < dates.length; i++) {
			
			switch (i) {
				case 0:	dates[i].toLowerCase();	//年
						newDate.append(toNumYear(dates[i],errPath));	break;
				case 1:	newDate.append("-"+toNumMonth(dates[i],errPath));	break;	//月
				case 2:	newDate.append("-"+toNumDay(dates[i],errPath));	break;		//日
			}
		}
		return newDate.toString();
	}
    private String toNumYear(String arg, String errPath) {
    	arg = StringUtils.trimToEmpty(arg).trim().replace(" ", "").replace(" ","");
		StringBuffer sb = new StringBuffer();
		String arg0 = arg.substring(0, 1);
		int i=0;
		switch (arg0) {
			case "o":
			case "零":
			case "○":
			case "O":
			case "〇":
			case "Ｏ":
			case "0":
			case "О":
			case "Ο":	++i; break;
		}
		for (; i < arg.length(); i++) {
			switch (arg.substring(i, i+1)) {
				case "o":
				case "零":
				case "○":
				case "O":
				case "〇":
				case "Ｏ":
				case "0":
				case "О":
				case "Ο":	sb.append("0"); break;
				case "1":
				case "一":	sb.append("1"); break;
				case "2":
				case "二":	sb.append("2"); break;
				case "3":
				case "三":	sb.append("3"); break;
				case "4":
				case "四":	sb.append("4"); break;
				case "5":
				case "五":	sb.append("5"); break;
				case "6":
				case "六":	sb.append("6"); break;
				case "7":
				case "七":	sb.append("7"); break;
				case "8":
				case "八":	sb.append("8"); break;
				case "9":
				case "九":	sb.append("9"); break;
				default:	logger.info("year数字转换格式不存在	"+errPath+"      "+arg); 
							break;
			}
		}
    	return sb.toString();
	}
    private String toNumMonth(String arg, String errPath) {
    	arg = StringUtils.trimToEmpty(arg).trim().replace(" ", "").replace(" ","");
		switch (arg) {
			case "1":
			case "01":
			case "一":	arg = "01"; break;
			case "2":
			case "02":
			case "二":	arg = "02"; break;
			case "3":
			case "03":
			case "三":	arg = "03"; break;
			case "4":
			case "04":
			case "四":	arg = "04"; break;
			case "5":
			case "05":
			case "五":	arg = "05"; break;
			case "6":
			case "06":
			case "六":	arg = "06"; break;
			case "7":
			case "07":
			case "七":	arg = "07"; break;
			case "8":
			case "08":
			case "八":	arg = "08"; break;
			case "9":
			case "09":
			case "九":	arg = "09"; break;
			case "10":
			case "十":	arg = "10"; break;
			case "11":
			case "十一":	arg = "11"; break;
			case "12":
			case "十二":	arg = "12"; break;
			default:	logger.info("month数字转换格式不存在	"+errPath+"      "+arg); 
						break;
		}
    	return arg;
	}
    
    //判断是否符合 月份 格式
    public boolean isMonth(String month) {

    	if(month==null)
    		return false;
    	
    	switch (month) {
			case "32月":
			case "21月":
			case "**月":
			case "*月":
			case "XX月":
			case "x月":
			case "X月":
			case "九二月":
			case "xx月":
			case "七7月":
			case "89月":
			case "八九月":
			case "6六月":
			case "一一月":
			case "76月":
			case "47":
			case "68":
			case "××月":
			return false;
		}
    	
    	switch (month) {
			case "1月":
			case "2月":
			case "3月":
			case "4月":
			case "5月":
			case "6月":
			case "7月":
			case "8月":
			case "9月":
			case "10月":
			case "11月":
			case "12月":
			return false;
		}
		return true;
	}
    public String toNumMonth1(String arg) {
    	arg = StringUtils.trimToEmpty(arg).trim().replace(" ", "").replace(" ","");
		switch (arg) {
			case "1":
			case "01":
			case "一":	 return arg = "1"; 
			case "2":
			case "02":
			case "二":	 return arg = "2"; 
			case "3":
			case "03":
			case "三":	 return arg = "3"; 
			case "4":
			case "04":
			case "四":	 return arg = "4"; 
			case "5":
			case "05":
			case "五":	 return arg = "5"; 
			case "6":
			case "06":
			case "六":	 return arg = "6"; 
			case "7":
			case "07":
			case "七":	 return arg = "7"; 
			case "8":
			case "08":
			case "八":	 return arg = "8"; 
			case "9":
			case "09":
			case "九":	 return arg = "9"; 
			case "10":
			case "十":	 return arg = "10"; 
			case "11":
			case "十一": return	arg = "11"; 
			case "12":
			case "十二":	 return arg = "12"; 
			default:	logger.info("month数字转换格式不存在	"+arg); 
						break;
		}
    	return null;
	}
	private String toNumDay(String arg, String errPath) {
		arg = StringUtils.trimToEmpty(arg).trim().replace(" ", "").replace(" ","");
    	switch (arg) {
    		case "1":
    		case "01":
			case "一":	arg = "01"; break;
			case "2":
    		case "02":
			case "二":	arg = "02"; break;
			case "3":
    		case "03":
			case "三":	arg = "03"; break;
			case "4":
    		case "04":
			case "四":	arg = "04"; break;
			case "5":
    		case "05":
			case "五":	arg = "05"; break;
			case "6":
    		case "06":
			case "六":	arg = "06"; break;
			case "7":
    		case "07":
			case "七":	arg = "07"; break;
			case "8":
    		case "08":
			case "八":	arg = "08"; break;
			case "9":
    		case "09":
			case "九":	arg = "09"; break;
    		case "10":
			case "十":	arg = "10"; break;
    		case "11":
			case "十一":	arg = "11"; break;
    		case "12":
			case "十二":	arg = "12"; break;
    		case "13":
			case "十三":	arg = "13"; break;
    		case "14":
			case "十四":	arg = "14"; break;
    		case "15":
			case "十五":	arg = "15"; break;
    		case "16":
			case "十六":	arg = "16"; break;
    		case "17":
			case "十七":	arg = "17"; break;
    		case "18":
			case "十八":	arg = "18"; break;
    		case "19":
			case "十九":	arg = "19"; break;
    		case "20":
			case "二十":	arg = "20"; break;
    		case "21":
			case "二十一":	arg = "21"; break;
    		case "22":
			case "二十二":	arg = "22"; break;
    		case "23":
			case "二十三":	arg = "23"; break;
    		case "24":
			case "二十四":	arg = "24"; break;
    		case "25":
			case "二十五":	arg = "25"; break;
    		case "26":
			case "二十六":	arg = "26"; break;
    		case "27":
			case "二十七":	arg = "27"; break;
    		case "28":	
			case "二十八":	arg = "28"; break;
    		case "29":
			case "二十九":	arg = "29"; break;
    		case "30":
			case "三十":		arg = "30"; break;
    		case "31":
			case "三十一":	arg = "31"; break;
			default:	logger.info("day 数字转换格式不存在	"+errPath+"      "+arg); 
						break;
		}
    	return arg;
	}
}