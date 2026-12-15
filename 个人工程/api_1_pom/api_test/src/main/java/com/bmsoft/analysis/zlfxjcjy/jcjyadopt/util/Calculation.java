package com.bmsoft.analysis.zlfxjcjy.jcjyadopt.util;

import java.math.BigDecimal;

public class Calculation {


  private static Calculation c = new Calculation();

  private Calculation() {
  }

  public static Calculation getInstance() {
    return c;
  }


  public Double getRatio(BigDecimal preNum,BigDecimal sufNum){
    boolean preBoolean = verifyNum(preNum);
    boolean sufBoolean = verifyNum(sufNum);
    if (!preBoolean || !sufBoolean) {
      return 0.0D;
    }
    BigDecimal bigDecimal = sufNum.divide(preNum,3, BigDecimal.ROUND_HALF_UP).multiply(new BigDecimal("100"));
    if (bigDecimal.compareTo(BigDecimal.ZERO) !=0){
      return  bigDecimal.doubleValue();
    }
    return 0.0D;
  }


  /**
   * 根据本期和同期数 计算同比
   */
  public String strDoPercent(BigDecimal preNum,BigDecimal sufNum){
    double result = countDecimal(preNum,sufNum);
    if(result>0){
      return "+"+result+"%";
    }
    if(result<0){
      return result+"%";
    }
    if(result==0){
      return "+"+0+"%";
    }
    return null;
  }
    public double  percentBigDecimal(BigDecimal preNum,BigDecimal sufNum){
      return countDecimal(preNum,sufNum);
    }
    private   double countDecimal(BigDecimal preNum,BigDecimal sufNum){
      boolean preBoolean = verifyNum(preNum);
      boolean sufBoolean = verifyNum(sufNum);
      //同时为true计算
      if(preBoolean && sufBoolean){
        boolean b = verifyEqual(preNum, sufNum);
        if (!b){
          return realCountDecimal(preNum,sufNum);
        }
        return 0;
      }
      if(!preBoolean && !sufBoolean){
        return 0;
      }
      if(!sufBoolean){
        return 100;
      }
      return  0;
    }
    //验证数字是否为零和null
    private boolean verifyNum(BigDecimal num){
      if(null !=num && num.compareTo(BigDecimal.ZERO)!=0 ){
        return true;
      }
      return false;
    }

    //验证两个数字是否相等
    private boolean verifyEqual(BigDecimal preNum,BigDecimal sufNum){
      int n = preNum.compareTo(sufNum);
      //比较 -1 小于   0 等于    1 大于
      if(n==0){
        return true;
      }
      return false;
    }
    //真正计算
    private double realCountDecimal(BigDecimal preNum,BigDecimal sufNum){
      //(前面的数字-后面的数字)/后面的数字*100
      BigDecimal bigDecimal = (preNum.subtract(sufNum)).divide(sufNum,3, BigDecimal.ROUND_HALF_UP).multiply(new BigDecimal("100")).setScale(2, BigDecimal.ROUND_UP);
      if (bigDecimal.compareTo(BigDecimal.ZERO) !=0){
        return  bigDecimal.doubleValue();
      }
      return 0;
    }


  public static void main(String[] args) {
    Calculation p = Calculation.getInstance();
    BigDecimal a = new BigDecimal(156);
    BigDecimal b = new BigDecimal(166);
    //double percent = p.percentBigDecimal(a, b);
    double percent = p.getRatio(a,b);
    System.out.println(percent);
  }
}
