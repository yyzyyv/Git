package org.api_test;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SqlTest {

    public static void main(String[] args) {

        MysqlConnPool cp = new MysqlConnPool(3);
        Connection conn = cp.getConnection();

        // 执行查询
        System.out.println(" 实例化Statement对象...");
        try {
            String fromSql = "SELECT * FROM YX_LC_SL";
            String toSql   = "SELECT * FROM YX_LC_SL";

            String sql = "SELECT DISTINCT CBDW_BM FROM TYYW_ZJ_SCDB";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            // 展开结果集数据库
            while(rs.next()){
                String CBDW_BM = rs.getString("CBDW_BM");
                Statement stmt1 = conn.createStatement();
                ResultSet rs1 = stmt1.executeQuery("SELECT * FROM TYYW_ZJ_SCDB WHERE CBDW_BM='"+CBDW_BM+"' LIMIT 12,3");

                while (rs1.next()){
                    String BMSAH = rs1.getString("BMSAH");
                    String updateSql = "UPDATE TYYW_ZJ_SCDB SET SJCLJG_DM='0201101202033',SJCLJG_MC='不批准逮捕' WHERE BMSAH='"+BMSAH+"' AND CBDW_BM='"+CBDW_BM+"'";
                    Statement stmt2 = conn.createStatement();
                    stmt2.executeUpdate(updateSql);
                    System.out.println(updateSql);
                    stmt2.close();
                }
                cp.closeRsStmt(rs1,stmt1);
            }
            rs.close();
            stmt.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        cp.returnConnection(conn);
        System.out.println("Goodbye!");
    }
}

class MysqlConnPool {

    // MySQL 8.0 以下版本 - JDBC 驱动名及数据库 URL
    static final String JDBC_DRIVER = "com.mysql.jdbc.Driver";
    static final String DB_URL = "jdbc:mysql://os.rbk:3306/test?useUnicode=true&characterEncoding=UTF-8&useSSL=false&allowMultiQueries=true";

    // MySQL 8.0 以上版本 - JDBC 驱动名及数据库 URL
    //static final String JDBC_DRIVER = "com.mysql.cj.jdbc.Driver";
    //static final String DB_URL = "jdbc:mysql://localhost:3306/RUNOOB?useSSL=false&serverTimezone=UTC";

    // 数据库的用户名与密码，需要根据自己的设置
    static final String USER = "root";
    static final String PASS = "root";

    List<Connection> cs = new ArrayList<Connection>();
    int size;

    public MysqlConnPool(int size) {
        this.size = size;
        init();
    }

    public void init() {
        //这里恰恰不能使用try-with-resource的方式，因为这些连接都需要是"活"的，不要被自动关闭了
        try {
            Class.forName(JDBC_DRIVER);
            for (int i = 0; i < size; i++) {
                Connection c = DriverManager.getConnection(DB_URL,USER,PASS);
                System.out.println("完成第"+ ( i + 1 ) +"个连接");
                cs.add(c);
            }
        } catch (ClassNotFoundException e) {  e.printStackTrace();
        } catch (SQLException e) { e.printStackTrace();
        }
    }
    //synchronized 线程安全性
    public synchronized Connection getConnection() {
        while (cs.isEmpty()) {
            try {
                //如果连接池中没有连接可用则等待
                this.wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        //移除第一个连接池
        Connection c = cs.remove(0);
        return c;
    }

    public synchronized void returnConnection(Connection c) {
        //使用完给回连接池中
        cs.add(c);
        //唤醒wait告诉它有新的连接池可用
        this.notifyAll();
    }
    public void closeConn(Connection c){
        try {
            c.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public void closeStmt(Statement s){
        try {
            s.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public void closeRs(ResultSet r){
        try {
            r.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public void closeRsStmt(ResultSet r,Statement s){
        closeRs(r);
        closeStmt(s);
    }
}