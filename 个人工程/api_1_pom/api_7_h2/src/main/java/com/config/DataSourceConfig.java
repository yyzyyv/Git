package com.config;

//import org.h2.tools.Server;
//import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.transaction.PlatformTransactionManager;

import lombok.extern.slf4j.Slf4j;

import javax.sql.DataSource;

//import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

/**
 * p配置数据源
 */
@Slf4j
@Configuration
public class DataSourceConfig {

//	@Value("${spring.h2.server.port}")
//	private String spring_h2_server_port;
//	@Bean(name = "h2")
//    @ConfigurationProperties(prefix = "spring.h2")
//    public DataSource h2(){
//		log.info("正在启动 h2 server ...");
//		Server server = null;
//		try {
//			server = Server
//						.createTcpServer( new String[] { "-tcp", "-tcpAllowOthers", "-tcpPort", spring_h2_server_port })
//						.start();
//		} catch (SQLException e) {
//			log.info("启动 h2 server 出错：" + e.toString());
//		}
//		log.info("启动成功：" + server.getStatus());
//		
//        return DataSourceBuilder.create().build();
//    }
	
    @Bean(name = "ds1")
    @ConfigurationProperties(prefix = "spring.ds1")
    public DataSource ds1(){
        return DataSourceBuilder.create().build();
    }
    @Bean(name = "ds2")
    @ConfigurationProperties(prefix = "spring.ds2")
    public DataSource ds2(){
        return DataSourceBuilder.create().build();
    }
   
    @Bean(name = "dynamicDataSource")
    @Primary
    public DataSource dynamicDataSource() {
    	log.info("获取动态数据源");
        DynamicDataSource dynamicDataSource = new DynamicDataSource();
        // 设置默认数据源为first数据源
        dynamicDataSource.setDefaultTargetDataSource(ds1());
        // 配置多数据源,
        // 添加数据源标识和DataSource引用到目标源映射
        Map<Object, Object> dataSourceMap = new HashMap<>();
//        dataSourceMap.put("h2", h2());
        dataSourceMap.put("ds1", ds1());
        dataSourceMap.put("ds2", ds2());
        dynamicDataSource.setTargetDataSources(dataSourceMap);
        return dynamicDataSource;
    }

    @Bean
    public PlatformTransactionManager transactionManager() {
        return new DataSourceTransactionManager(dynamicDataSource());
    }

}
