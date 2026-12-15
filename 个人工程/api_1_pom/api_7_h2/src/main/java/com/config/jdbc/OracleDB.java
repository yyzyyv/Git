package com.config.jdbc;

import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Vector;

import org.springframework.stereotype.Service;

@Service
public class OracleDB {
	// 数据库连接对象
	private String driverStr = "oracle.jdbc.driver.OracleDriver";
	private String url = "jdbc:oracle:thin:@//10.10.53.3:1521/ORCL"; // 连接字符串
	private String username = "TYYW"; // 用户名	RBK   GJ_TJFX     RBK1   TYYW1
	private String password = "TYYW"; // 密码
	private int initCount = 1;
	private int poolMaxSize=20; // 最大连接数
	private int stepSize=1; // 步进数
	// 连接池容器
	private static Vector<CommPool> pooledConnections = new Vector<CommPool>();

	public OracleDB() {
		System.out.println("*******      初始化数据库连接池     "+initCount+" 个连接       ********");
		init();
	}
	// 获得连接对象
	private void init() {

		try {
			Driver driver = (Driver) Class.forName(driverStr).newInstance();
			// 将driver注册
			DriverManager.registerDriver(driver);
		} catch (Exception e) {
			e.printStackTrace();
		}

		createConnection(initCount);
	}

	// 创建连接
	public void createConnection(int count) {
		try {
			// 循环创建连接
			for (int i = 1; i <= count; i++) {
				System.err.println("新建 Oracle 连接   "+(pooledConnections.size()+1)+" url: "+url+" username: "+username+" password: "+password);
				// 创建连接
				Connection conn = DriverManager.getConnection(url, username, password);
				// 实例化连接池中的连接
				CommPool pooledConnection = new CommPool(conn, false);
				// 存入连接池容器
				pooledConnections.add(pooledConnection);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}

	}

	// 获取连接
	public synchronized CommPool getConn() {
		
		if (poolMaxSize <= 0) {
			createConnection(stepSize);
		}
		CommPool connection = getRealConnection();
		// 判断是否为空
		while (connection == null) {
			// 创建connection，步进数
			if (pooledConnections.size() + stepSize < poolMaxSize) {
				createConnection(stepSize);
			}
			// 重新获取连接，有可能获取的还为空,采用while循环判断
			connection = getRealConnection();
			// 防止其他线程过来拿连接
			try {
				Thread.sleep(200);	//0.2秒
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
		return connection;
	}

	// 判断我们是否拿到有效的连接对象
	private synchronized CommPool getRealConnection() {
		// 先判断连接池是不是有我们需要的空闲连接对象
		for (CommPool connection : pooledConnections) {
			//未处于繁忙状态
			if(!connection.isBusy()){
				try {
					Connection conn = connection.getConn();
					//判断这个连接是不是有效，isValid就是创建了一个statement，执行sql语句，看是否成功
					if(!conn.isValid(2000)){
						conn.close();
						Connection validConn = DriverManager.getConnection(url, username, password);
						connection.setConn(validConn);
					}
				} catch (SQLException e) {
					e.printStackTrace();
				}
				//设置为繁忙
				connection.setBusy(true);
				return connection;
			}
		}
		return null;
	}
	
	// 释放所有连接
	public void connFree() {

		System.err.println("释放数据库连接池：    "+pooledConnections.size());
		for (CommPool conn : pooledConnections) {
			try {
				conn.getConn().close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		pooledConnections.clear();
	}
}