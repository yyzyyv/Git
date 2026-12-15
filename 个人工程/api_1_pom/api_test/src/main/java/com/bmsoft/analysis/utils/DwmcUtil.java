package com.bmsoft.analysis.utils;

import org.apache.commons.lang.StringUtils;

import java.math.BigDecimal;
import java.text.NumberFormat;

public class DwmcUtil {

    /**
     * 单位编码与单位名称对应
     * @param dwbm
     * @return
     */
    public static String queryDwmc(String dwbm){
        String dwmc = "";
        switch (dwbm) {
            case "370000":
                dwmc = "山东省";
                break;
            case "370100":
                dwmc = "济南市";
                break;
            case "370200":
                dwmc = "青岛市";
                break;
            case "370300":
                dwmc = "淄博市";
                break;
            case "370400":
                dwmc = "枣庄市";
                break;
            case "370500":
                dwmc = "东营市";
                break;
            case "370600":
                dwmc = "烟台市";
                break;
            case "370700":
                dwmc = "潍坊市";
                break;
            case "370800":
                dwmc = "济宁市";
                break;
            case "370900":
                dwmc = "泰安市";
                break;
            case "371000":
                dwmc = "威海市";
                break;
            case "371100":
                dwmc = "日照市";
                break;
            case "371300":
                dwmc = "临沂市";
                break;
            case "371400":
                dwmc = "德州市";
                break;
            case "371500":
                dwmc = "聊城市";
                break;
            case "371600":
                dwmc = "滨州市";
                break;
            case "371700":
                dwmc = "菏泽市";
                break;
            case "379200":
                dwmc = "济铁";
                break;
        }
        return dwmc;
    }
    /**
     * 计算同比
     * @param tq
     * @param bq
     * @return
     */
    public static String jstb(String tq,String bq){
        //判断同期是否为0，为0则同比上升或下降为0
        if("0".equals(tq)){
            return "0";
        }
        double tqDouble = Double.parseDouble(tq);//
        double bqDouble = Double.parseDouble(bq);
        double result = (bqDouble - tqDouble)/tqDouble*100;
        BigDecimal bg = new BigDecimal(result);
        double f1 = bg.setScale(2, BigDecimal.ROUND_HALF_UP).doubleValue();
        /*NumberFormat nf = NumberFormat.getNumberInstance();
        nf.setMaximumFractionDigits(1);*/
        //String upOrDown = nf.format(result);
        String  upOrDown = String.valueOf(f1);
        return upOrDown;
    }
    /**
     * 计算占比
     */
    public static String jszb(String all,String part){
        if("0".equals(all)|| StringUtils.isEmpty(all)){
            return "0";
        }
        //总共
        double a = Double.parseDouble(all);

        //部分
        double b = Double.parseDouble(part);
        //比值
        double c = b/a*100;
        NumberFormat nf = NumberFormat.getNumberInstance();
        // 保留两位小数
        nf.setMaximumFractionDigits(1);
        String result  = nf.format(c);
        return  result;
    }
    /**
     * 相对去年同期高（低）的百分点(方法一)： 求占据的百分比
     */
    public static double jsbfd(String tq,String bq){
        if("0".equals(tq)){
            return 0;
        }
        //总共
        double a = Double.parseDouble(tq);
        //部分
        double b = Double.parseDouble(bq);
        //比值
        double c = b/a;
        return (double)Math.round(c*1000)/1000;
    }


}
