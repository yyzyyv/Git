package com.api;

import java.sql.SQLException;
import java.util.Arrays;
import java.util.List;

import javax.sql.DataSource;

import com.jfinal.core.Controller;
import com.jfinal.kit.Kv;
import com.jfinal.kit.PathKit;
import com.jfinal.kit.PropKit;
import com.jfinal.plugin.activerecord.Db;
import com.jfinal.plugin.activerecord.IAtom;
import com.jfinal.plugin.activerecord.Page;
import com.jfinal.plugin.activerecord.Record;
import com.jfinal.plugin.activerecord.generator.Generator;
import com.jfinal.plugin.druid.DruidPlugin;
import com.model.User;
import com.swagger.annotation.ActionApi;
import com.swagger.annotation.Api;
import com.swagger.annotation.Param;
import com.swagger.annotation.Params;
import com.swagger.enums.InType;

@SuppressWarnings("unused")
@Api(tag = "/", remark = "DemoController，通过sort将其顺序调整到最后", sort = 999999, outerRemark = "查看更多关于首页", outerUrl = "https://www.baidu.com/s?wd=JFinal")
public class DemoApi extends Controller {

	@ActionApi(tag = "/", summary = "首页", remark = "IndexController首页Action", sort = 1)
	public void index() {
		redirect("/swagger/layui/index.html");
	}

	@ActionApi(summary = "输出文本", remark = "输出文本。。。。。。。", sort = 2)
	public void text() {
		renderText("JFinal Awesome!");
	}

	@ActionApi(tag = "/", summary = "俱乐部", remark = "欢迎加入JFinal俱乐部", httpMethod = "post", consumes = "application/json", url = "/club_test", sort = 3)
	@Params({
			@Param(name = "memberName", remark = "会员", dataType = "string", defaultValue = "James", required = true, in = InType.QUERY, format = "", schema = "http"),
			@Param(name = "memberId", remark = "会员ID", dataType = "integer", defaultValue = "88888", required = true, minimum = "1", maximum = "999999"),
			@Param(name = "level", remark = "会员等级", dataType = "integer", defaultValue = "8") })
	public void club() {
		String memberName = get("memberName");
		int memberId = getInt("memberId");
		int level = getInt("level");
		Kv cnKv = Kv.by("welcome", memberName + ":欢迎加入JFinal俱乐部!").set("memberId", memberId).set("level", level);
		Kv enKv = Kv.by("welcome", memberName + ":Welcome to JFinal club!").set("memberId", memberId).set("level",
				level);
		renderJson(Arrays.asList(cnKv, enKv));
	}

	@ActionApi(summary = "test sql", remark = "sql操作", sort = 6)
	@Param(name = "sql", remark = "sql操作")
	public void sql() {

		// 创建name属性为James,age属性为25的User对象并添加到数据库
		new User().set("name", "James").set("age", 25).save();

		// 删除id值为25的User
		User.dao.deleteById(25);
		// 查询id值为25的User将其name属性改为James并更新到数据库
		User.dao.findById(25).set("name", "James").update();
		// 查询id值为25的user, 且仅仅取name与age两个字段的值
		User user = User.dao.findByIdLoadColumns(25, "name, age");
		// 获取user的name属性
		user.getStr("name");
		// 获取user的age属性
		user.getInt("age");
		// 查询所有年龄大于18岁的user
		List<User> users = User.dao.find("select * from user where age>18");
		// 分页查询年龄大于18的user,当前页号为1,每页10个user
		Page<User> userPage = User.dao.paginate(1, 10, "select *", "from user where age > ?", 18);
	}

	@ActionApi(summary = "独创DB", remark = "独创Db + Record模式", sort = 7)
	@Param(name = "select", remark = "sql 查询语句")
	public void dcDbSql() {

		// 查询所有年龄大于18岁的user
		List<Record> userList = Db.find(get("select"));
		
		// 创建name属性为James,age属性为25的record对象并添加到数据库
		Record user = new Record().set("name", "James").set("age", 25);
		Db.save("user", user);

		// 删除id值为25的user表中的记录
		Db.deleteById("user", 25);

		// 查询id值为25的Record将其name属性改为James并更新到数据库
		user = Db.findById("user", 25).set("name", "James");
		Db.update("user", user);

		// 获取user的name属性
		user.getStr("name");
		// 获取user的age属性
		user.getInt("age");
		// 查询所有年龄大于18岁的user
		List<Record> users = Db.find("select * from user where age > 18");
		// 分页查询年龄大于18的user,当前页号为1,每页10个user
		Page<Record> userPage = Db.paginate(1, 10, "select *", "from user where age > ?", 18);
		// 两次数据库更新操作在一个事务中执行，如果执行过程中发生异常或者run()方法返回false，则自动回滚事务
		IAtom iatom = new IAtom() {
			public boolean run() throws SQLException {
				int count = Db.update("update account set cash = cash - ? where id = ?", 100, 123);
				int count2 = Db.update("update account set cash = cash + ? where id = ?", 100, 456);
				return count == 1 && count2 == 1;
			}
		};
		boolean succeed = Db.tx(iatom);
	}

	@ActionApi(summary = "main", remark = "测试", sort = 8)
	@Param(name = "test", remark = "测试方法")
	public void test() {
		// base model 所使用的包名
		String baseModelPkg = "model.base";
		// base model 文件保存路径
		String baseModelDir = PathKit.getWebRootPath() + "/../src/model/base";

		// model 所使用的包名
		String modelPkg = "model";
		// model 文件保存路径
		String modelDir = baseModelDir + "/..";

		DataSource dataSource = new DruidPlugin(PropKit.get("db.app.url"), PropKit.get("db.app.user"),
				PropKit.get("db.app.password"), PropKit.get("db.app.driver")).getDataSource();
		Generator gernerator = new Generator(dataSource, baseModelPkg, baseModelDir, modelPkg, modelDir);
		// 在 getter、setter 方法上生成字段备注内容
		gernerator.setGenerateRemarks(true);
		gernerator.generate();
	}
}
