package com.config;

import com.alibaba.druid.filter.stat.StatFilter;
import com.alibaba.druid.util.JdbcConstants;
import com.alibaba.druid.wall.WallFilter;
import com.api.Es2_3Api;
import com.api.DemoApi;
import com.api.Es5_6Api;
import com.jfinal.config.Constants;
import com.jfinal.config.Handlers;
import com.jfinal.config.Interceptors;
import com.jfinal.config.JFinalConfig;
import com.jfinal.config.Plugins;
import com.jfinal.config.Routes;
import com.jfinal.kit.PropKit;
import com.jfinal.plugin.activerecord.ActiveRecordPlugin;
import com.jfinal.plugin.druid.DruidPlugin;
import com.jfinal.template.Engine;
import com.model.User;
import com.swagger.config.SwaggerRoute;

import java.text.SimpleDateFormat;
import java.util.Date;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 项目全局配置
 */
public class AppConfig extends JFinalConfig {

	public void configRoute(Routes me) {
		
		// 配置项目访问路由
		me.add("Es2_", Es2_3Api.class);
		me.add("Es5_", Es5_6Api.class);
		me.add("/", DemoApi.class);
		
		// 配置Swagger UI访问路由
		me.add(new SwaggerRoute());
	}

	/**
	 * 配置插件(注意：依赖于数据库的插件尽量放在后面，避免数据库未初始化就进行调用)
	 * @param me
	 */
	public void configPlugin(Plugins me) {
		if(PropKit.get("db.onOff").equals("on")) {
			DruidPlugin druidPlugin = new DruidPlugin(PropKit.get("db.url"), PropKit.get("db.user"),
					PropKit.get("db.password"), PropKit.get("db.driver"));
			// StatFilter提供JDBC层的统计信息
			druidPlugin.addFilter(new StatFilter());
			// WallFilter的功能是防御SQL注入攻击
			WallFilter wallFilter = new WallFilter();
			wallFilter.setDbType(JdbcConstants.MYSQL);

			druidPlugin.addFilter(wallFilter);

			druidPlugin.setInitialSize(PropKit.getInt("db.initialSize"));
			druidPlugin.setMaxPoolPreparedStatementPerConnectionSize(PropKit.getInt("db.maxPoolPreparedStatementPerConnectionSize"));
			druidPlugin.setTimeBetweenConnectErrorMillis(PropKit.getInt("db.timeBetweenEvictionRunsMillis"));
			me.add(druidPlugin);
			// mysql ActiveRecrodPlugin 实例，并指定configName为 mysql
			ActiveRecordPlugin arpMysql = new ActiveRecordPlugin("mysql",druidPlugin);
			// 添加与表的映射关系 *******
			me.add(arpMysql);
			arpMysql.addMapping("user",User.class);
		}
	}

	/**
	 * JFinal启动完成后的操作
	 */
	@Override
	public void onStart() {
//		SwaggerConfig.addGlobalParam("x-access-token", "token令牌", "string", "jfinal-awesome-token", true, "", InType.HEADER);
		logger.info(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS").format(new Date()) + " - 服务启动完成！");
	}

	/** JFinal停止前的操作  */
	@Override
	public void onStop() {
		logger.info(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS").format(new Date()) + " - 服务即将停止！");
	}
	/**
	 * 配置常量
	 * @param me
	 */
	@Override
	public void configConstant(Constants me) {
		me.setDevMode(true);// 是否开发模式
		me.setInjectDependency(true);// 开启Inject依赖注入
        PropKit.use("config.properties"); //读取文件
	}

	/**
	 * 配置模板引擎
	 * @param me
	 */
	@Override
	public void configEngine(Engine me) {
		me.setDevMode(true);
		me.setBaseTemplatePath("views");
		me.setToClassPathSourceFactory();
	}
	/** 配置处理器  */
	public void configHandler(Handlers me) {}

	/** 配置拦截器  */
	public void configInterceptor(Interceptors me) {}
	public Logger logger = LoggerFactory.getLogger(this.getClass());
}