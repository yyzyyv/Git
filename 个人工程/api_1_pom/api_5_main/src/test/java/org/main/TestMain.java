package org.main;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.jdbc.CommSql;
import com.jdbc.OracleDB;

/**
 * Hello world!
 *
 */
public class TestMain 
{
	public OracleDB odb = new OracleDB();
	CommSql cs = new CommSql(odb.getConn());
    public static void main( String[] args ) throws Exception
    {
    	TestMain t = new TestMain();
    	
    	t.exec();

        t.odb.connFree();
    }
    private void exec() throws Exception {

    	List<String> aa = cs.getColNames("test");
    	System.out.println(aa);

    	List<String> a1 = cs.getColTypes("test");
    	System.out.println(a1);
    	
    	String insertSql = "INSERT INTO TEST VALUES (?)";
    	List<List<Object>> dataLi = new ArrayList<List<Object>>();
    	List<Object> data = new ArrayList<Object>();
    	data.add(new Date());
    	System.err.println(data.get(0));
    	dataLi.add(data);
    	cs.inBatchObj(insertSql, dataLi);
    	
    	
    	String table = Thread.currentThread().getStackTrace()[1].getFileName().replace(".java", "");
        System.out.println(table);
	}
}
