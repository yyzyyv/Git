package com.util;

import java.util.List;
import java.util.Map;

public class SqlFormat {
	
//	单表插入sql
	public String insertSql(String table, Map<String, String> map) {

		StringBuffer sql = new StringBuffer("INSERT INTO ");
		sql.append(table).append(" (");
		
		boolean first = true;
		for (String key : map.keySet()) {
			if(first) {
				sql.append(key);
				first = false;
			}else {
				sql.append(",").append(key);
			}
		}
		sql.append(") VALUES (");
		first = true;
		for (String value : map.values()) {
			if(first) {
				sql.append("'").append(value).append("'");
				first = false;
			}else {
				sql.append(",'").append(value).append("'");
			}
		}
		sql.append(")");
		return sql.toString();
	}

	public String toValues(List<Object> data) {

		StringBuffer sql = new StringBuffer(" (");
		boolean first = true;
		first = true;
		for (Object value : data) {
			if(first) {
				sql.append("'").append(value).append("'");
				first = false;
			}else {
				sql.append(",'").append(value).append("'");
			}
		}
		sql.append(")");
		return sql.toString();
	}
}
