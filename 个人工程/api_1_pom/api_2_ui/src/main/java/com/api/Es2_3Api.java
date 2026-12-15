package com.api;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.controller.Es2_3Controller;
import com.entity.BaseTerms;
import com.jfinal.core.Controller;
import com.swagger.annotation.ActionApi;
import com.swagger.annotation.Api;
import com.swagger.annotation.Param;
import com.swagger.annotation.Params;

@Api(remark = "BaseApi，通过sort将其顺序调整到最前", sort = 1)
public class Es2_3Api extends Controller {

	@ActionApi(summary= "html转txt", httpMethod = "get", sort = 1, consumes = "application/json")
	@Params({ @Param(name = "htmlPath", remark = "html地址", defaultValue = "/data/jwwj/html/2019/news"),
			@Param(name = "toPath", remark = "目标地址", defaultValue = "/data/jwwj/txt/news/txt"),
			@Param(name = "err", remark = "错误地址", defaultValue = "/data/jwwj/err"),
			@Param(name = "httpUrl", remark = "语义平台", defaultValue = "http://141.3.119.45:8815/analysisfinal/api/analysisTxt") })
	public void html2Text() {

		BaseTerms eat = new BaseTerms();
		eat.setFilePath(get("htmlPath"));
		eat.setToPath(get("toPath"));
		eat.setErr(get("err"));
		eat.setHttpUrl(get("httpUrl"));
		new Es2_3Controller(eat).html2Text();
	}

	@ActionApi(summary = "将txt数据插入ES", httpMethod = "get", sort = 2, consumes = "application/json")
	@Params({ @Param(name = "esIp", remark = "ES IP地址", defaultValue = "127.0.0.1"),
			@Param(name = "esPort", remark = "ES端口号", defaultValue = "9387"),
			@Param(name = "clusterName", remark = "ES集群名", defaultValue = "elasticsearchZgy"),
			@Param(name = "index", remark = "index", defaultValue = "newadd"),
			@Param(name = "type", remark = "type", defaultValue = "jwwj"),
			@Param(name = "filePath", remark = "txt文件地址", defaultValue = "/data/jwwj/txt/news/txt"),
			@Param(name = "err", remark = "错误日志地址", defaultValue = "jwwj"),
			@Param(name = "httpUrl", remark = "语义平台", defaultValue = "http://141.3.119.45:8815/analysisfinal/api/analysisTxt") })
	public void insertTxt() {

		BaseTerms eat = new BaseTerms();
		eat.setEsIp(get("esIp"));
		eat.setEsPort(get("esPort"));
		eat.setClusterName(get("clusterName"));
		eat.setIndex(get("index"));
		eat.setType(get("type"));
		eat.setFilePath(get("filePath"));
		eat.setErr(get("err"));
		eat.setHttpUrl(get("httpUrl"));
		new Es2_3Controller(eat).insertTxt();
	}

	@ActionApi(summary = "将html数据插入ES", httpMethod = "get", sort = 2, consumes = "application/json")
	@Params({ @Param(name = "esIp", remark = "ES IP地址", defaultValue = "127.0.0.1"),
			@Param(name = "esPort", remark = "ES端口号", defaultValue = "9387"),
			@Param(name = "clusterName", remark = "ES集群名", defaultValue = "elasticsearchZgy"),
			@Param(name = "index", remark = "index", defaultValue = "newadd"),
			@Param(name = "type", remark = "type", defaultValue = "jwwj"),
			@Param(name = "htmlPath", remark = "html文件地址", defaultValue = "/data/jwwj/html/2019/news"),
			@Param(name = "err", remark = "错误日志地址", defaultValue = "jwwj"),
			@Param(name = "httpUrl", remark = "语义平台", defaultValue = "http://141.3.119.45:8815/analysisfinal/api/analysisTxt") })
	public void insertHtml() {

		BaseTerms eat = new BaseTerms();
		eat.setEsIp(get("esIp"));
		eat.setEsPort(get("esPort"));
		eat.setClusterName(get("clusterName"));
		eat.setIndex(get("index"));
		eat.setType(get("type"));
		eat.setFilePath(get("htmlPath"));
		eat.setErr(get("err"));
		eat.setHttpUrl(get("httpUrl"));
		new Es2_3Controller(eat).insertHtml();
	}

	@ActionApi(summary = "从index拷贝到index2", httpMethod = "get", sort = 2, consumes = "application/json")
	@Params({ @Param(name = "esIp", remark = "ES IP地址", defaultValue = "127.0.0.1"),
			@Param(name = "esPort", remark = "ES端口号", defaultValue = "9387"),
			@Param(name = "clusterName", remark = "ES集群名", defaultValue = "elasticsearchZgy"),
			@Param(name = "index", remark = "源index", defaultValue = "newadd"),
			@Param(name = "type", remark = "源type", defaultValue = "jwwj"),
			@Param(name = "index2", remark = "目标index", defaultValue = "newadd"),
			@Param(name = "type2", remark = "目标type", defaultValue = "jwwj"),
			@Param(name = "err", remark = "错误日志地址", defaultValue = "jwwj") })
	public void esCopy() {

		BaseTerms eat = new BaseTerms();
		eat.setEsIp(get("esIp"));
		eat.setEsPort(get("esPort"));
		eat.setClusterName(get("clusterName"));
		eat.setIndex(get("index"));
		eat.setType(get("type"));
		eat.setIndex2(get("index2"));
		eat.setType2(get("type2"));
		eat.setErr(get("err"));
		new Es2_3Controller(eat).esCopy();
	}
	@ActionApi(summary="index清空操作", httpMethod="get", sort=2, consumes="application/json")
	@Params({
		@Param(name="esIp", remark="ES IP地址", defaultValue="127.0.0.1"),
		@Param(name="esPort", remark="ES端口号", defaultValue="9387"),
		@Param(name="clusterName", remark="ES集群名", defaultValue="elasticsearchZgy"),
		@Param(name="index", remark="源index", defaultValue="newadd"),
		@Param(name="type", remark="源type", defaultValue="jwwj"),
		@Param(name="err", remark="错误日志地址", defaultValue="jwwj")
	})
	public void clearIndex() {

		BaseTerms eat = new BaseTerms();
		eat.setEsIp(get("esIp"));
		eat.setEsPort(get("esPort"));
		eat.setClusterName(get("clusterName"));
		eat.setIndex(get("index"));
		eat.setType(get("type"));
		eat.setErr(get("err"));
		new Es2_3Controller(eat).clearIndex();
		logger.info("index清空完成");
	}

	public Logger logger = LoggerFactory.getLogger(Es2_3Api.class);
}
