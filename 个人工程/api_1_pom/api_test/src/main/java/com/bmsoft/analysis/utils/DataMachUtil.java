package com.bmsoft.analysis.utils;

import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

/**
 * 数据处理类
 */
@Service
public class DataMachUtil {

	/**
     * @return 
	 * @description Map<String, Object>按照Key降序排列，jdk1.8版本
     */
	public Map<String, Object> sortMapByKey(Map<String, Object> map) {
	
		Map<String, Object> res = map.entrySet().stream()
					  .sorted(Map.Entry.comparingByKey())
					  .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue,(oldValue, newValu) -> oldValue,LinkedHashMap::new));
		return res;
	}
	/**
     * @return 
	 * @description List<HashMap<String, Object>>按照mapKey降序排列，jdk1.8版本
     */
	public void sortListMapByKey(List<HashMap<String, Object>> li) {
	
		li.sort((s1,s2)-> s1.entrySet().toString().compareTo(s2.entrySet().toString()));
	}
	/**
     * @description 同比计算（保留两位）：		（本期-去年同期）/去年同期*100
     * @param bq 本期
     * @param tq 去年同期
     */
    public String getTb(Object bq,Object tq) {
    	if(bq == null || tq == null) {
    		return "0";
    	}
    	
    	BigDecimal bqBig = new BigDecimal(bq.toString());
    	BigDecimal tqBig = new BigDecimal(tq.toString());
    	if(bqBig.compareTo(BigDecimal.ZERO)==0 || tqBig.compareTo(BigDecimal.ZERO)==0) {
			return "0";
    	}
		return bqBig.subtract(tqBig).divide(tqBig,4,BigDecimal.ROUND_HALF_UP).multiply(new BigDecimal(100)).stripTrailingZeros().toPlainString();
    }
    
	/**
     * @description 占比率计算（保留两位） 	本期当前数值/本期总数值*100
     * @param cur 当前数值（本期当前数值）
     * @param all 总数值
     */
    public String getZbl(Object cur,Object all) {
    	if(cur == null || all == null) {
    		return "0";
    	}
    	
    	BigDecimal curBig = new BigDecimal(cur.toString());
    	BigDecimal allBig = new BigDecimal(all.toString());
    	if(curBig.compareTo(BigDecimal.ZERO)==0 || allBig.compareTo(BigDecimal.ZERO)==0) {
			return "0";
    	}
		return curBig.divide(allBig,4,BigDecimal.ROUND_HALF_UP).multiply(new BigDecimal(100)).stripTrailingZeros().toPlainString();
    }
    
    /**
     * @description1 占比率同比（保留两位）		（本期占比率-去年同期占比率）/去年同期占比率*100
     * @description2 底层数据计算方式：			（本期当前值/本期总值-同期当前值/同期总值）/（同期当前值/同期总值）*100
     * @param bqCur 本期当前值
     * @param bqAll 本期总值
     * @param tqCur 同期当前值
     * @param tqAll 同期总值
     */
    public String getZblTb(Object bqCur,Object bqAll,Object tqCur,Object tqAll) {

    	if(bqCur == null || bqAll == null || tqCur == null || tqAll == null) {
    		return "0";
    	}
    	
    	BigDecimal bqCurBig = new BigDecimal(bqCur.toString());
    	BigDecimal bqAllBig = new BigDecimal(bqAll.toString());
    	
    	BigDecimal tqCurBig = new BigDecimal(tqCur.toString());
    	BigDecimal tqAllBig = new BigDecimal(tqAll.toString());
    	
    	if(bqCurBig.compareTo(BigDecimal.ZERO)==0 || bqAllBig.compareTo(BigDecimal.ZERO)==0 || tqCurBig.compareTo(BigDecimal.ZERO)==0 || tqAllBig.compareTo(BigDecimal.ZERO)==0) {
			return "0";
    	}
    	BigDecimal bq = bqCurBig.divide(bqAllBig,10,BigDecimal.ROUND_HALF_UP).multiply(new BigDecimal(100));
    	BigDecimal tq = tqCurBig.divide(tqAllBig,10,BigDecimal.ROUND_HALF_UP).multiply(new BigDecimal(100));
    	
		return bq.subtract(tq).divide(tq,4,BigDecimal.ROUND_HALF_UP).multiply(new BigDecimal(100)).stripTrailingZeros().toPlainString();
    }
	
	/**
     * 开始日期校验
     */
    public String checkBegintime(String begintime) {

    	if(begintime ==null || begintime.equals("")) {
    		return LocalDate.now().getYear() + "-01-01";
    	}else {
    		return begintime;
    	}
    }
    /**
     * 结束日期校验
     */
    public String checkEndtime(String endtime) {

    	if(endtime ==null || endtime.equals("")) {
    		return LocalDate.now().format(DateTimeFormatter.ISO_DATE);
    	}else {
    		return endtime;
    	}
    }
	/**
     * 计算参数占比
     */
    public String getScale(String a,String b) {
    	if(b.equals("0")) {
    		return "0";
    	}
    	BigDecimal a1 = new BigDecimal(a).multiply(new BigDecimal(100));
    	BigDecimal b1 = new BigDecimal(b);
    	
    	return a1.divide(b1,0,BigDecimal.ROUND_HALF_UP).toString();
    }
    /**
     * 根据code计算lvl
     */
    public int getCodeLvl(String code) {
    	
    	if(code.equals("100000")) {
    		return 1;
    	}else if(code.substring(2).equals("0000")) {
    		return 2;
    	}else if(code.substring(4).equals("00")) {
    		return 3;
    	}else {
    		return 4;
    	}
    }
    /**
     * 获取上层lvl
     */
    public int getUpLvl(int lvl) {
    	return lvl==1?lvl:lvl-1;
    }
    /**
     * 获取下层lvl
     */
    public int getNextLvl(int lvl) {
    	return lvl==4?lvl:lvl+1;
    }
    
    /**
     * @Description: 获取前一天日期
     */
    public String getYesterday(String currentDate) {

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Date date = null;
        String monthFormat;
        String dayFormat;
        try {
            date = sdf.parse(currentDate);
        } catch (ParseException e) {
            e.printStackTrace();
        }
        Calendar c = Calendar.getInstance();
        c.setTime(date);
        c.add(Calendar.DATE, -1);
        int month = c.get(Calendar.MONTH) + 1;
        if (month <= 9) {
            monthFormat = "0" + month;
        } else {
            monthFormat = String.valueOf(month);
        }
        int day = c.get(Calendar.DATE);
        if (day <= 9) {
            dayFormat = "0" + day;
        } else {
            dayFormat = String.valueOf(day);
        }
        String hbDate = c.get(Calendar.YEAR) + "-"
                + monthFormat + "-" + dayFormat;
        return hbDate;
    }

    /**
     * @Description: 获取上个月环比日期
     */
    public String getHbDate(String currentDate) {

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Date date = null;
        String monthFormat;
        String dayFormat;
        try {
            date = sdf.parse(currentDate);
        } catch (ParseException e) {
            e.printStackTrace();
        }
        Calendar c = Calendar.getInstance();
        c.setTime(date);
        c.add(Calendar.MONTH, -1);
        int month = c.get(Calendar.MONTH) + 1;
        if (month <= 9) {
            monthFormat = "0" + month;
        } else {
            monthFormat = String.valueOf(month);
        }
        int day = c.get(Calendar.DATE);
        if (day <= 9) {
            dayFormat = "0" + day;
        } else {
            dayFormat = String.valueOf(day);
        }
        String hbDate = c.get(Calendar.YEAR) + "-"
                + monthFormat + "-" + dayFormat;
        return hbDate;
    }

    /**
     * @Description: 获取去年同比日期
     */
    public String getTbDate(String currentDate) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Date date = null;
        String monthFormat;
        String dayFormat;
        try {
            date = sdf.parse(currentDate);
        } catch (ParseException e) {
            e.printStackTrace();
        }
        Calendar c = Calendar.getInstance();
        c.setTime(date);
        c.add(Calendar.YEAR, -1);
        int month = c.get(Calendar.MONTH) + 1;
        if (month <= 9) {
            monthFormat = "0" + month;
        } else {
            monthFormat = String.valueOf(month);
        }
        int day = c.get(Calendar.DATE);
        if (day <= 9) {
            dayFormat = "0" + day;
        } else {
            dayFormat = String.valueOf(day);
        }
        String tbDate = c.get(Calendar.YEAR) + "-"
                + monthFormat + "-" + dayFormat;
        return tbDate;
    }
    
}
