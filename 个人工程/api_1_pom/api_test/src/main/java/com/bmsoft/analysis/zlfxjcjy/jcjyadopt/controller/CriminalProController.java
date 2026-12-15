package com.bmsoft.analysis.zlfxjcjy.jcjyadopt.controller;


import com.bmsoft.analysis.common.model.BasicResponse;
import com.bmsoft.analysis.zlfxjcjy.jcjyadopt.constants.Constant;
import com.bmsoft.analysis.zlfxjcjy.jcjyadopt.dto.requestDto.JcjyPageReqDto;
import com.bmsoft.analysis.zlfxjcjy.jcjyadopt.dto.requestDto.JcjyReqDto;
import com.bmsoft.analysis.zlfxjcjy.jcjyadopt.dto.responseDto.JcjyHistogramDetails;
import com.bmsoft.analysis.zlfxjcjy.jcjyadopt.dto.responseDto.JcjyMapDetails;
import com.bmsoft.analysis.zlfxjcjy.jcjyadopt.dto.responseDto.JcjyOverViewDto;
import com.bmsoft.analysis.zlfxjcjy.jcjyadopt.dto.responseDto.JcjyXsPie;
import com.bmsoft.analysis.zlfxjcjy.jcjyadopt.entity.JCJYRankBean;
import com.bmsoft.analysis.zlfxjcjy.jcjyadopt.service.CriminalProService;
import com.github.pagehelper.PageInfo;
import java.util.List;
import javax.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 检察建议采纳情况 刑事检察模块 审查批捕 页面
 *
 * scpb = 审查批捕 scqs = 审查起诉
 */

@Slf4j
@RestController
@RequestMapping(value = "/criminalPro")
public class CriminalProController extends JcjyBaseController {

  @Autowired
  private CriminalProService criminal;

  //总览情况
  @RequestMapping(value = "/overview/{type}")
  public BasicResponse zonglan(@Valid @RequestBody JcjyReqDto req,
      @PathVariable("type") String type) {
    if (req == null) {
      log.error("当前请求的入参为空");
      return super.toResponseMsgFail("检察建议采纳情况 刑事检察模块 总览 接口请求入参为空！");
    }
    if (!Constant.pathList.containsKey(type)) {
      log.error("当前请求的url匹配的类型异常，type:{}", type);
      return super.toResponseMsgFail("检察建议采纳情况 刑事检察模块 总览 审查类型不匹配");
    }

    JcjyOverViewDto res = criminal.zonglan(req, type);
    return super.toResponseSuccess(res);
  }

  //地图数据
  @RequestMapping(value = "/mapDetails/{type}")
  public BasicResponse mapDetails(@Valid @RequestBody JcjyReqDto req,
      @PathVariable("type") String type) {
    if (req == null) {
      log.error("当前请求的入参为空");
      return super.toResponseMsgFail("检察建议采纳情况 刑事检察模块 地图数据 接口请求入参为空！");
    }
    if (!Constant.pathList.containsKey(type)) {
      log.error("当前请求的url匹配的类型异常，type:{}", type);
      return super.toResponseMsgFail("检察建议采纳情况 刑事检察模块 地图数据 审查类型不匹配");
    }

    List<JcjyMapDetails> res = criminal.mapDetails(req, type);
    return super.toResponseSuccess(res);
  }

  //柱状图数据
  @RequestMapping(value = "/histogramDetails/{type}")
  public BasicResponse histogramDetails(@Valid @RequestBody JcjyReqDto req,
      @PathVariable("type") String type) {
    if (req == null) {
      log.error("当前请求的入参为空");
      return super.toResponseMsgFail("检察建议采纳情况 刑事检察模块 柱状图 接口请求入参为空！");
    }
    if (!Constant.pathList.containsKey(type)) {
      log.error("当前请求的url匹配的类型异常，type:{}", type);
      return super.toResponseMsgFail("检察建议采纳情况 刑事检察模块 柱状图 审查类型不匹配");
    }

    JcjyHistogramDetails res = criminal.histogramDetails(req, type);
    return super.toResponseSuccess(res);
  }


  //地市排名
  @RequestMapping(value = "/cityRank/{type}")
  public BasicResponse cityRank(@Valid @RequestBody JcjyPageReqDto req,
      @PathVariable("type") String type) {
    if (req == null) {
      log.error("当前请求的入参为空");
      return super.toResponseMsgFail("检察建议采纳情况 刑事检察模块 地市排名 接口请求入参为空！");
    }
    if (!Constant.pathList.containsKey(type)) {
      log.error("当前请求的url匹配的类型异常，type:{}", type);
      return super.toResponseMsgFail("检察建议采纳情况 刑事检察模块 地市排名 审查类型不匹配");
    }

    PageInfo<JCJYRankBean> res = criminal.cityRank(req, type);
    return super.toResponseSuccess(res);
  }

  //案由排名
  @RequestMapping(value = "/causeRank/{type}")
  public BasicResponse causeRank(@Valid @RequestBody JcjyPageReqDto req,
      @PathVariable("type") String type) {
    if (req == null) {
      log.error("当前请求的入参为空");
      return super.toResponseMsgFail("检察建议采纳情况 刑事检察模块 案由排名 接口请求入参为空！");
    }
    if (!Constant.pathList.containsKey(type)) {
      log.error("当前请求的url匹配的类型异常，type:{}", type);
      return super.toResponseMsgFail("检察建议采纳情况 刑事检察模块 案由排名 审查类型不匹配");
    }

    PageInfo<JCJYRankBean> res = criminal.causeRank(req, type);
    return super.toResponseSuccess(res);
  }

  //饼图 提出与采纳的检察建议性质  占比
  @RequestMapping(value = "/pie/{type}")
  public BasicResponse pie(@Valid @RequestBody JcjyReqDto req,
      @PathVariable("type") String type) {
    if (req == null) {
      log.error("当前请求的入参为空");
      return super.toResponseMsgFail("检察建议采纳情况 刑事检察模块 提出与采纳的检察建议性质  占比 接口请求入参为空！");
    }
    if (!Constant.pathList.containsKey(type)) {
      log.error("当前请求的url匹配的类型异常，type:{}", type);
      return super.toResponseMsgFail("检察建议采纳情况 刑事检察模块 提出与采纳的检察建议性质  占比 审查类型不匹配");
    }

    JcjyXsPie res = criminal.pie(req, type);
    return super.toResponseSuccess(res);
  }


}
