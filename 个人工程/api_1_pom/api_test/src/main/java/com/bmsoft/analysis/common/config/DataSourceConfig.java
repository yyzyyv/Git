package com.bmsoft.analysis.common.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.transaction.PlatformTransactionManager;

import javax.sql.DataSource;
import java.util.HashMap;
import java.util.Map;

/**
 * p配置数据源
 */
@Configuration
public class DataSourceConfig {

	@Bean(name = "datasource")
	@ConfigurationProperties(prefix = "spring.datasource")
	public DataSource datasource() {
		return DataSourceBuilder.create().build();
	}

  
    @Bean(name = "datasourcegjtjfx")
    @ConfigurationProperties(prefix = "spring.datasourcegjtjfx")
    public DataSource datasourcegjtjfx(){
        return DataSourceBuilder.create().build();
    }

    @Bean(name = "datasourceTyyw")
    @ConfigurationProperties(prefix = "spring.datasourcetyyw")
    public DataSource datasourceTyyw(){
        return DataSourceBuilder.create().build();
    }
    @Bean(name = "datasourceBmsoftdata")
    @ConfigurationProperties(prefix = "spring.datasourcebmsoftdata")
    public DataSource datasourceBmsoftdata(){
    return DataSourceBuilder.create().build();
}

    @Bean(name = "datasourceDwgl")
    @ConfigurationProperties(prefix = "spring.datasourcedwgl")
    public DataSource datasourceDwgl(){
        return DataSourceBuilder.create().build();
    }

    @Bean(name = "datasourceOa")
    @ConfigurationProperties(prefix = "spring.datasourceoa")
    public DataSource datasourceOa(){
        return DataSourceBuilder.create().build();
    }
    /**
     * 获取动态数据源
     */
    @Bean(name = "dynamicDataSource")
    @Primary
    public DataSource dynamicDataSource() {
        DynamicDataSource dynamicDataSource = new DynamicDataSource();
        // 设置默认数据源为first数据源
        dynamicDataSource.setDefaultTargetDataSource(datasourceTyyw());
        // 配置多数据源,
        // 添加数据源标识和DataSource引用到目标源映射
        Map<Object, Object> dataSourceMap = new HashMap<>();
        dataSourceMap.put("datasourcegjtjfx", datasourcegjtjfx());
        dataSourceMap.put("datasourceTyyw", datasourceTyyw());
        dataSourceMap.put("datasourceBmsoftdata", datasourceBmsoftdata());
        dataSourceMap.put("datasourceDwgl", datasourceDwgl());
        dataSourceMap.put("datasourceOa", datasourceOa());
        dataSourceMap.put("datasource", datasource());
        dynamicDataSource.setTargetDataSources(dataSourceMap);
        return dynamicDataSource;
    }

    @Bean
    public PlatformTransactionManager transactionManager() {
        return new DataSourceTransactionManager(dynamicDataSource());
    }

}
