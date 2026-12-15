package com.bmsoft.analysis.utils;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.Map;

/**
 * 实体处理类
 */
public class BeanUtil {

    /**
     * map转实体类
     *
     * @return
     */
    public static Object map2Object(Map<String, Object> map, Class<?> clazz) {
        if (map == null) {
            return null;
        }
        Object obj = null;
        try {
            obj = clazz.newInstance();
            Field[] fields = obj.getClass().getDeclaredFields();
            for (Field field : fields) {
                int mod = field.getModifiers();
                if (Modifier.isStatic(mod) || Modifier.isFinal(mod)) {
                    continue;
                }
                field.setAccessible(true);
                field.set(obj, map.get(field.getName()));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return obj;
    }

    /**
     * 实体对象转map
     * @param obj
     */
    public static Map<String,Object> object2Map(Object obj){
        Map<String,Object> map=new HashMap<>();
        if(obj==null){
            return map;
        }
        Class clazz=obj.getClass();
        Field[] fields=clazz.getDeclaredFields();
        try{
            for(Field field:fields){
                field.setAccessible(true);
                if(field.get(obj)==null){
                    map.put(field.getName(),"");
                }else{
                    map.put(field.getName(),field.get(obj));
                }
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return map;
    }

    public static void beanNull2Str(Object obj) {
        Class c = obj.getClass();
        Field[] field = c.getDeclaredFields();
        try {
            for (Field f : field) {
                f.setAccessible(true);
                if (f.get(obj) == null) {
                    f.set(obj, "");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static Map mapNull2Str(Map<String, Object> map) {
        Map<String,Object> handleMap=new HashMap<>();
        for (String str:map.keySet()) {
            if(map.get(str)==null){
                handleMap.put(str,"--");
            }
        }
        map.putAll(handleMap);
        return map;
    }

}
