package com.bmsoft.analysis.zlfxjcjy.jcjyadopt.constants;

import java.util.HashMap;
import java.util.Map;

public class Constant {

  public static final String LastYear = "LastYear";
  public static final String curMonthFristDay = "curMonthFristDay";
  public static final String curMonthLastDay = "curMonthLastDay";
  public static final String DStyyw = "datasourcetyyw";

  //标识全国编码 最高检权限
  public static final String CCode = "000000";

  public static Map<String, String> pathList = new HashMap<>();

  static {
    //key 代表路径，value 代表数据库编码
    pathList.put("scpb", "0201");//审查批捕
    pathList.put("scqs", "0301");//审查起诉
  }


}
