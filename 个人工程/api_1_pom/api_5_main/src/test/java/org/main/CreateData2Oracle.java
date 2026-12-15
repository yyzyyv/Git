package org.main;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CreateData2Oracle {

	public static void main(String[] args) throws SQLException{

//		odb = new OracleDataBase();
		
//		odb.queryMap("SELECT * FROM	DM_TYYW_BB_AJXX");
	}
	
	public static void exec() throws SQLException {

//		1、单表主键生成数据
		insertKey();
		
//		2、主键同步关联表 - 插入
		syncInsertKey();
		
//		3、依据主键更新字段
		batchUpdate();

//		4、表关联验证
//		String sql ="";
//		List<Map<String, String>> rs = odb.queryList(sql);
//		System.out.println(rs);
	}
	
//	根据主表同步插入关联表的关联字段
	private static void insertKey() throws SQLException{

		//TODO 主表
//		String table = "";
		
		for (int i = 0; i < 100; i++) {
			Map<String, String> map = new HashMap<String, String>();
			//TODO  字段 + 随机数据
			map.put("MC3", "");
			
//			odb.insert(insertSql(table, map)); 
//			odb.close();
		}
	}
	
//	根据主表同步更新关联表的关联字段
	private static void syncInsertKey() throws SQLException {

		//TODO 关联表 + 关联字段 + 条件
		Set<String> set = new HashSet<String>();
		set.add("DIM_AY"); 	// 主表
		set.add("DM_TYYW_BB_AJXX");
//		List<String> tables = new ArrayList<>(set);
		
		List<String> fields = new ArrayList<String>();
		fields.add("");
		
//		String where = "";
		
		
//		List<Map<String, String>> rs = odb.queryList(selectSql(fields, tables.get(0), where));
//		while (rs.next()) {
//
//			Map<String, String> map = new HashMap<String, String>();
//			for (String field : fields) { map.put(field, rs.getString(field));	}
//			
//			for (String table : tables) { 
//				boolean first = true;
//				StringBuffer factor = new StringBuffer(" WHERE ");
//				for (String key : map.keySet()) {
//					if(first) {
//						factor.append(key).append("=").append(map.get(key));
//						first = false;
//					}else {
//						factor.append(" AND ").append(key).append("=").append(map.get(key));
//					}
//				}
//				if(existData(fields, table, factor.toString())) {
//					odb.update(updateSql(table,map,where));		
//				}else {
//					odb.insert(insertSql(table,map));
//				}
//			}
//		}
//		odb.close();
	}
	
//	单表 - 依据主键更新字段，生成数据
	public static void batchUpdate() throws SQLException {

		//TODO	更新表名 + 字段 + 条件
//		String table = "";
//		List<String> fields = new ArrayList<String>();
//		String where = "";
		
//		ResultSet rs = odb.query(selectSql(fields, table, where));
//		while (rs.next()) {
//
//			Map<String, String> map = new HashMap<String, String>();
//			for (String field : fields) { map.put(field, rs.getString(field));	}
//
//			boolean first = true;
//			if(!where.equals("")) {
//				first = false;
//			}else {
//				where = " WHERE ";
//			}
//			for (String key : map.keySet()) {
//				if(first) {
//					where += key + "=" + map.get(key);
//					first = false;
//				}else {
//					where += " AND " + key + "=" + map.get(key);
//				}
//			}
//			//TODO	字段+随机数据
//			Map<String, String> rdMap = new HashMap<String, String>();
//			
//			odb.update(updateSql(table,rdMap,where));		
//		}
//		odb.close();
	}
	
//	数据是否存在
	public static boolean existData(List<String> fields, String table, String where) throws SQLException {

//		Map<String, String> rs = odb.queryMap(countSql(fields, table, where));
//		System.err.println(rs.get(0));
		return true;
	}
	
//	单表插入sql
	public static String insertSql(String table, Map<String, String> map) {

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
//	单表查询sql
	public static String selectSql(List<String> selectFields, String tableName, String where) {

		StringBuffer sql = new StringBuffer("SLECT ");
		boolean first = true;
		for (String field : selectFields) {
			if(first) {
				sql.append(field);
				first = false;
			}else {
				sql.append(",").append(field);
			}
		}
		sql.append(" FROM "+tableName).append(where);
		return sql.toString();
	}
//	单表更新sql
	public static String updateSql(String tableName, Map<String, String> data, String where) throws SQLException {

		StringBuffer sql = new StringBuffer("UPDATE ").append(tableName).append(" SET ");
		boolean first = true;
		
		for (String key : data.keySet()) {
			if(first) {
				sql.append(key).append("=").append(data.get(key));
				first = false;
			}else {
				sql.append(", ").append(key).append("=").append(data.get(key));
			}
		}
		sql.append(where);
		return sql.toString();
	}
//	是否存在数据
	public static String countSql(List<String> selectFields, String tableName, String where) {

		StringBuffer sql = new StringBuffer("SLECT COUNT(1) FROM ").append(tableName).append(where);
		return sql.toString();
	}
	
//	static OracleDataBase odb;
}








