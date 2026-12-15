package com.config.jdbc;

import java.sql.PreparedStatement;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * 存储连接池中对象属性
 */
public class CommSql {
	
	CommPool cp;
	public CommSql(CommPool cp) {
		this.cp = cp;
	}
	//count table
	public int countTable(String tableName) {
		String sql = "SELECT COUNT(1) FROM "+tableName;
		return Integer.parseInt(cp.queryList(sql).get(0).toString());
	}
	//清空表
	public void truncate(String tableName) throws SQLException {
		String sql = "TRUNCATE TABLE "+tableName;
		cp.execute(sql);
	}
	//清空表
	public void rmDup(String tableName,String column) {
		String sql = "DELETE FROM "+tableName+" WHERE "+column+" IN ( SELECT "+column+" FROM "+tableName+" GROUP BY "+column+" HAVING COUNT("+column+")>1 )";
		cp.execute(sql);
	}
	 /**
     * 获取用户中所有表名
     * @param tableName    RBK  TYYW    GJ_TJFX
     * @return
     */
	public List<String> getTables(String user) {
		String sql = "SELECT A.TABLE_NAME FROM ALL_TABLES A WHERE A.OWNER = '"+user+"' ORDER BY TABLE_NAME";
		return cp.queryList(sql);
	}
	 /**
     * 获取表中所有字段
     * @param tableName
     * @return
     */
	public List<String> getColNames(String tableName) {
		
		List<String> columnNames = new ArrayList<>();
		String sql = "SELECT * FROM " + tableName + " WHERE ROWNUM<1";
		PreparedStatement pstmt;
		try {
			System.out.println(sql);
			pstmt = cp.getConn().prepareStatement(sql);
			ResultSetMetaData rsmd = pstmt.getMetaData();
			// 表列数
			int size = rsmd.getColumnCount();
			for (int i = 0; i < size; i++) {
				columnNames.add(rsmd.getColumnName(i + 1));
			}
			pstmt.execute();
			pstmt.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return columnNames;
	}
	 /**
     * 获取表中所有字段类型
     * @param tableName
     * @return
     */
    public List<String> getColTypes(String tableName) {
        List<String> columnTypes = new ArrayList<>();
        String sql = "SELECT * FROM " + tableName + " WHERE ROWNUM<1";
        PreparedStatement pstmt;
        try {
        	System.out.println(sql);
			pstmt = cp.getConn().prepareStatement(sql);
			ResultSetMetaData rsmd = pstmt.getMetaData();
			// 表列数
			int size = rsmd.getColumnCount();
			for (int i = 0; i < size; i++) {
				columnTypes.add(rsmd.getColumnTypeName(i + 1));
			}
			pstmt.execute();
			pstmt.close();
        } catch (SQLException e) {
        }
        return columnTypes;
    }
    public void inBatch(String sql, List<List<String>> dataLi){
    	cp.inBatch(sql, dataLi);
	}
    public void inBatchObj(String sql, List<List<Object>> dataLi) {
    	cp.inBatchObj(sql, dataLi);
	}
    public List<Map<String, String>> queryListMap(String sql) {
        return cp.queryListMap(sql);
    }
    public void execute(String sql) {
		cp.execute(sql);
	}
    public void close() {
    	cp.close();
	}
}
