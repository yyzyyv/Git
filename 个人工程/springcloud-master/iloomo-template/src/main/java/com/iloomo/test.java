package com.iloomo;

import com.iloomo.util.JsonUtil;
import net.sf.json.JSONArray;
import net.sf.json.JSONObject;

import java.util.Map;

public class test {
    public static void main(String[] args) {
        String a = "[{interface_id':1274,'table_name':'id','table_column':'int','parameter_explain':''},{'interface_id':1274,'table_name':'user_id','table_column':'int','parameter_explain':''},{'interface_id':1274,'table_name':'sex','table_column':'int','parameter_explain':'性别1:男,2:女'},{'interface_id':1274,'table_name':'address','table_column':'varchar','parameter_explain':'所在地址'},{'interface_id':1274,'table_name':'qq','table_column':'int','parameter_explain':''},{'interface_id':1274,'table_name':'email','table_column':'varch…mark','table_column':'varchar','parameter_explain':'备注'},{'interface_id':1274,'table_name':'type','table_column':'int','parameter_explain':''},{'interface_id':1274,'table_name':'add_time','table_column':'int','parameter_explain':''},{'interface_id':1274,'table_name':'update_time','table_column':'int','parameter_explain':''},{'interface_id':1274,'table_name':'business_id','table_column':'int','parameter_explain':''},{'interface_id':1274,'table_name':'is_deleted','table_column':'int','parameter_explain':''}]";
//        JSONObject json = JSONObject.fromObject(a);
        JsonUtil jsonUtil = new JsonUtil();
        JSONArray jay = JSONArray.fromObject(a);
        for(int i =0;i<jay.size();i++){
            Map<String, String> parameterMaps =jsonUtil.jsonObjToMap((JSONObject) jay.get(i));
        }

        System.out.println(a);

    }
}
