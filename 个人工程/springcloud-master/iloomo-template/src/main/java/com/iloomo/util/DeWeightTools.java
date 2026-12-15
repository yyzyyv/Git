package com.iloomo.util;

import java.util.HashSet;
import java.util.List;
import java.util.Map;

public class DeWeightTools {
    /**
     * notes:使用HashSet实现List去重
     * @param list
     * @return
     */
    public static List repeatListWayTwo(List<Map> list){
        //初始化HashSet对象，并把list对象元素赋值给HashSet对象
        HashSet set = new HashSet(list);
        //把List集合所有元素清空
        list.clear();
        //把HashSet对象添加至List集合
        list.addAll(set);
        return list;
    }

}
