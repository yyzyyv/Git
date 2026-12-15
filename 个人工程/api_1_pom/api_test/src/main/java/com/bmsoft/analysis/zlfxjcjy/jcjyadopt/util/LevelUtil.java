package com.bmsoft.analysis.zlfxjcjy.jcjyadopt.util;

import com.bmsoft.analysis.zlfxjcjy.jcjyadopt.constants.Constant;
import org.apache.commons.lang.StringUtils;

public class LevelUtil {

  /**
   * 根据用户的单位编码 判断当前用户所属几级单位
   *
   * @return level  返回登录用户的level "0"  :  全国 "1"  :  省级 "2"  :  市级 "3"  :  地市区县 ""   :  异常情况
   */
  public static Byte getLevelByCode(String code) {
    if (Constant.CCode.equals(code)) {
      return 99;
    }
    if (StringUtils.isNotBlank(code) && code.length() == 6) {
      byte level;
      // 区县,最后两位不为0
      if (!"00".equals(code.substring(4, 6))) {
        level = 3;
      } else {
        // 如果中间两位不为0,市级
        if (!"00".equals(code.substring(2, 4))) {
          level = 2;
        } else
        // 中间两位也为0,省级
        {
          level = 1;
        }
      }
      return level;
    }

    return null;
  }

  /**
   * 根据行政编码和当前单位等级计算模糊查询内容
   */
  public static String getLikeCode(Byte level, String cityCode) {
    String result;
    switch (level) {
      case 0:
        result = "%";
        break;
      case 1:
        result = cityCode.substring(0,2)+"____";
        break;
      case 2:
        result = cityCode.substring(0,4)+"__";
        break;
      case 3:
        result = cityCode;
        break;
      default:
        return "xxxxxx";
    }
    return result;
  }

  public static void main(String[] s) {
    String c = "370000";
    Byte l = 0;
    String aaa = getLikeCode(l,c);
    System.out.println(aaa);

  }

}
