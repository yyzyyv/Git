package com.util;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.LinkedList;

import org.elasticsearch.client.Client;
import org.elasticsearch.client.transport.TransportClient;
import org.elasticsearch.common.settings.Settings;
import org.elasticsearch.common.transport.InetSocketTransportAddress;
import org.elasticsearch.transport.client.PreBuiltTransportClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Es5_6Pool{
    
	private Logger logger = LoggerFactory.getLogger(Es5_6Pool.class);
    private LinkedList<Client> clientPool;
    private Settings settings = null;
    private String esIp;
    private String esPort;
    private String clusterName;
    
    public Es5_6Pool(String esIp,String esPort, String clusterName){
    	this.esIp = esIp;
    	this.esPort = esPort;
    	this.clusterName = clusterName;
    	readConfig();
        clientPool = new LinkedList<Client>();		//连接池   使用linkedList集合存储   存放初始化的连接
        createConnection();		 				// 初始化连接池
    }
    //设置连接池的配置
    private void readConfig(){
    	
    	settings = Settings.builder()
    			.put("cluster.name",clusterName)
    			.put("client.transport.ping_timeout", "60s") //防止 节点通信响应超时
    			.put("client.transport.sniff", true)
    			.build(); //嗅探集群加入;
    }
   
	private Client createConnection() {
    	TransportClient client = null;
    	logger.info("加载 es5.6.8 client 连接");

		try {
			client = new PreBuiltTransportClient(settings);
			client.addTransportAddress(new InetSocketTransportAddress(InetAddress.getByName(esIp), Integer.parseInt(esPort)));
		} catch (NumberFormatException e) {
			e.printStackTrace();
			System.err.println("----------------------es连接参数格式异常----------------------");
		} catch (UnknownHostException e) {
			e.printStackTrace();
			System.err.println("----------------------es连接地址异常----------------------");
		} 
		clientPool.add(client);	
		return client;
	}
    /** 获取连接的方法 */
    int currentCount = 0;	//记录当前使用 的连接数目
    int maxCount = 10;
    
    public synchronized Client getClient(){
        
        //1.判断，池中若有连接直接使用
        if(clientPool.size()>0){
            //把这个链接移出集合并返回当前连接对象。
            currentCount++;
            return clientPool.removeFirst();
            
        }
        return createConnection();
    }
    
    /** 释放连接的方法 */
    public synchronized void releaseClient(Client client){
    	
        //如果池中的数目小于初始化连接就放回连接池中
        if(currentCount<=maxCount){
        	clientPool.addLast(client);
            //当前连接-1
            currentCount--;
        }else{
            //关闭连接
            try {
                client.close();
                currentCount--;
            } catch (Exception e) {
                e.printStackTrace();
                System.err.println("----------------------es client连接关闭异常----------------------");
            }
        }
    }
}