package com.bmsoft.analysis.zlfxjcjy.jcjyadopt.service;

import com.bmsoft.analysis.zlfxjcjy.jcjyadopt.dto.requestDto.JcjyPageReqDto;
import com.bmsoft.analysis.zlfxjcjy.jcjyadopt.dto.requestDto.JcjyReqDto;
import com.bmsoft.analysis.zlfxjcjy.jcjyadopt.dto.responseDto.JcjyHistogramDetails;
import com.bmsoft.analysis.zlfxjcjy.jcjyadopt.dto.responseDto.JcjyMapDetails;
import com.bmsoft.analysis.zlfxjcjy.jcjyadopt.dto.responseDto.JcjyOverViewDto;
import com.bmsoft.analysis.zlfxjcjy.jcjyadopt.dto.responseDto.JcjyXsPie;
import com.bmsoft.analysis.zlfxjcjy.jcjyadopt.entity.JCJYRankBean;
import com.github.pagehelper.PageInfo;
import java.util.List;

public interface CriminalProService {

  JcjyOverViewDto zonglan(JcjyReqDto req, String type);

  List<JcjyMapDetails> mapDetails(JcjyReqDto req, String type);

  JcjyHistogramDetails histogramDetails(JcjyReqDto req, String type);

  PageInfo<JCJYRankBean> cityRank(JcjyPageReqDto req, String type);

  PageInfo<JCJYRankBean> causeRank(JcjyPageReqDto req, String type);

  JcjyXsPie pie(JcjyReqDto req, String type);
}
