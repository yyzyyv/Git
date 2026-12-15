package com.config.jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


/**
 * 存储连接池中对象属性
 */
public class CommPool {

	// 例：  SELECT COUNT(1) FROM BASE_ZTFX_AJXX
	public int count(String sql) {
		
		PreparedStatement pstmt;
		ResultSet rs = null;
		try {
			System.out.println(sql);
			pstmt = getConn().prepareStatement(sql);
			// 建立一个结果集，用来保存查询出来的结果
			rs = pstmt.executeQuery();
			if (rs.next()) {
				ResultSetMetaData metaData = rs.getMetaData();
				String key = metaData.getColumnName(1);
				return Integer.parseInt(rs.getString(key));
			}
			rs.close();
			pstmt.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return 0;
	}

	// 执行查询语句
	public Map<String, String> queryMap(String sql) {
		PreparedStatement pstmt;
		ResultSet rs = null;
		Map<String, String> map = new HashMap<String, String>();
		try {
			System.out.println(sql);
			pstmt = getConn().prepareStatement(sql);
			// 建立一个结果集，用来保存查询出来的结果
			rs = pstmt.executeQuery();
			if (rs.next()) {
				ResultSetMetaData metaData = rs.getMetaData();
				for (int i = 1; i <= metaData.getColumnCount(); i++) {
					String key = metaData.getColumnName(i);
					map.put(key, rs.getString(key) == null ? "" : rs.getString(key));
				}
			}
			rs.close();
			pstmt.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return map;
	}

	// 执行查询语句
	public List<Map<String, String>> queryListMap(String sql) {
		PreparedStatement pstmt;
		ResultSet rs = null;
		List<Map<String, String>> li = new ArrayList<Map<String, String>>();
		try {
			System.out.println(sql);
			pstmt = getConn().prepareStatement(sql);
			// 建立一个结果集，用来保存查询出来的结果
			rs = pstmt.executeQuery();
			while (rs.next()) {
				Map<String, String> map = new HashMap<String, String>();
				ResultSetMetaData metaData = rs.getMetaData();
				for (int i = 1; i <= metaData.getColumnCount(); i++) {
					String key = metaData.getColumnName(i);
					map.put(key, rs.getString(key) == null ? "" : rs.getString(key));
				}
				li.add(map);
			}
			System.out.println("queryList 返回记录数 ：   "+li.size());
			rs.close();
			pstmt.execute();
			pstmt.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return li;
	}
	// 执行查询语句
	public List<String> queryList(String sql) {
		PreparedStatement pstmt;
		ResultSet rs = null;
		List<String> li = new ArrayList<String>();
		try {
			System.out.println(sql);
			pstmt = getConn().prepareStatement(sql);
			// 建立一个结果集，用来保存查询出来的结果
			rs = pstmt.executeQuery();
			while (rs.next()) {
				ResultSetMetaData metaData = rs.getMetaData();
				String key = metaData.getColumnName(0);
				li.add(rs.getString(key));
			}
			System.out.println("queryList 返回记录数 ：   "+li.size());
			rs.close();
			pstmt.execute();
			pstmt.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return li;
	}

	public void inBatch(String sql, List<List<String>> dataLi) {

		System.out.println("批量插入      start     记录数:   "+dataLi.size());
		try {
			getConn().setAutoCommit(false);
			PreparedStatement prest = getConn().prepareStatement(sql, ResultSet.TYPE_SCROLL_SENSITIVE,ResultSet.CONCUR_READ_ONLY);
	
			for (List<String> list : dataLi) {
				for (int i = 0; i < list.size(); i++) {
					prest.setString(i+1, list.get(i));
				}
				prest.addBatch();
			}
			prest.executeBatch();
			getConn().commit();
			prest.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		System.out.println("批量插入      end     记录数:   "+dataLi.size());
	}
	
	SimpleDateFormat sdf = new SimpleDateFormat( "yyyy-MM-dd" );
	public void in_batch(String table_name, Map<String, String> inSql, Map<String, List<Map<String, String>>> tables, List<List<String>> datas) {

		System.out.println("批量插入      "+table_name+"  start   记录数:   "+datas.size());
		
		String sql = inSql.get(table_name+"_in1")+")"+inSql.get(table_name+"_in2")+")";
		try {
			getConn().setAutoCommit(false);
			PreparedStatement prest = getConn().prepareStatement(sql, ResultSet.TYPE_SCROLL_SENSITIVE,ResultSet.CONCUR_READ_ONLY);
			Date date;
			long lg;
			String DATA_TYPE;
			List<Map<String, String>> columns = tables.get(table_name);
			for (List<String> data : datas) {

				for (int i = 0; i < columns.size(); i++) {
//					if(columns.get(i).get("COLUMN_NAME").equals("SFSC"))
//						System.err.println("");
					DATA_TYPE = columns.get(i).get("DATA_TYPE");
					switch (DATA_TYPE) {
						case "DATE": 
							date = sdf.parse( data.get(i) );
							lg = date.getTime(); // 日期 转 时间戳
							prest.setDate(i+1, new java.sql.Date( lg ));
							break;
						case "TIMESTAMP": 
							date = sdf.parse( data.get(i) );
							lg = date.getTime(); // 日期 转 时间戳
							prest.setTimestamp(i+1, new Timestamp(lg));
							break;
						default:
							prest.setString(i+1, data.get(i));
					}
				}
				prest.addBatch();
			}
			prest.executeBatch();
			getConn().commit();
			prest.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		System.out.println("批量插入      end     记录数:   "+datas.size());
	}
	public void inBatchObj(String sql, List<List<Object>> dataLi){

		System.out.println("批量插入      start     记录数:   "+dataLi.size());
		try {
			getConn().setAutoCommit(false);
			PreparedStatement prest = getConn().prepareStatement(sql, ResultSet.TYPE_SCROLL_SENSITIVE,ResultSet.CONCUR_READ_ONLY);

			for (List<Object> list : dataLi) {
				for (int i = 0; i < list.size(); i++) {
					SimpleDateFormat sdf = new SimpleDateFormat( "yyyy-MM-dd HH:mm:ss" );
					java.util.Date date = sdf.parse( "2015-5-6 10:30:00" );
					long lg = date.getTime(); // 日期 转 时间戳
					prest.setDate(i+1, new java.sql.Date( lg ));
				}
				prest.addBatch();
			}
			prest.executeBatch();
			getConn().commit();
			prest.close();
		} catch (SQLException | ParseException e) {
			e.printStackTrace();
		}
		System.out.println("批量插入      end     记录数:   "+dataLi.size());
	}
	public void execute(String sql) {
		System.out.println("execute 执行  start  "+sql);
		PreparedStatement pstmt;
		try {
			pstmt = getConn().prepareStatement(sql);
			pstmt.execute();
			pstmt.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		System.out.println("execute 执行  end  "+sql);
	}
	public PreparedStatement executeBatch1(String sql) throws SQLException, ParseException {

		System.out.println("批量插入      start     记录数:   ");
		getConn().setAutoCommit(false);
		PreparedStatement prest = getConn().prepareStatement(sql, ResultSet.TYPE_SCROLL_SENSITIVE,ResultSet.CONCUR_READ_ONLY);
		return prest;
	}
	public void executeBatch2(PreparedStatement prest) throws SQLException, ParseException {

		System.out.println("批量插入      start     记录数:   ");
		getConn().setAutoCommit(false);
//		PreparedStatement prest = getConn().prepareStatement(sql, ResultSet.TYPE_SCROLL_SENSITIVE,ResultSet.CONCUR_READ_ONLY);
//
//		for (List<Object> list : dataLi) {
//			for (int i = 0; i < list.size(); i++) {
//				SimpleDateFormat sdf = new SimpleDateFormat( "yyyy-MM-dd HH:mm:ss" );
//				java.util.Date date = sdf.parse( "2015-5-6 10:30:00" );
//				long lg = date.getTime(); // 日期 转 时间戳
//				prest.setDate(i+1, new java.sql.Date( lg ));
//			}
//			prest.addBatch();
//		}
		prest.executeBatch();
		getConn().commit();
		prest.close();
		System.out.println("批量插入      end     记录数:   ");
	}
	public void update(String sql) throws SQLException {

		System.out.println(sql);
		PreparedStatement pstmt;
		pstmt = getConn().prepareStatement(sql);
		pstmt.execute();
		pstmt.close();
	}

	// 连接管道对象
	private Connection conn;

	// 连接状态，true-繁忙，false-空闲
	private boolean isBusy = false;

	public CommPool(Connection conn, boolean isBusy) {
		this.conn = conn;
		this.isBusy = isBusy;
	}

	public void close() {
		this.isBusy = false;
	}

	public Connection getConn() {
		return conn;
	}

	public void setConn(Connection conn) {
		this.conn = conn;
	}

	public boolean isBusy() {
		return isBusy;
	}

	public void setBusy(boolean isBusy) {
		this.isBusy = isBusy;
	}
}
