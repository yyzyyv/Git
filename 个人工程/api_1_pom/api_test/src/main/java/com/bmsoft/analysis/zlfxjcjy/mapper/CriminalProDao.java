package com.bmsoft.analysis.zlfxjcjy.mapper;

import com.bmsoft.analysis.zlfxjcjy.jcjyadopt.dto.responseDto.JcjyMapDetails;
import com.bmsoft.analysis.zlfxjcjy.jcjyadopt.dto.responseDto.JcjyOverViewDto;
import com.bmsoft.analysis.zlfxjcjy.jcjyadopt.entity.JCJYBaseBean;
import com.bmsoft.analysis.zlfxjcjy.jcjyadopt.entity.JCJYRankBean;
import com.bmsoft.analysis.zlfxjcjy.jcjyadopt.entity.JCJYHistogrBean;
import com.bmsoft.analysis.zlfxjcjy.jcjyadopt.entity.JCJYSelBean;
import java.util.List;
import org.apache.ibatis.annotations.Mapper;


@Mapper
public interface CriminalProDao {
  //@TargetDataSource(Constant.DStyyw)
  JcjyOverViewDto selJcjyOverView(JCJYSelBean sel);
  //@TargetDataSource(Constant.DStyyw)
  List<JcjyMapDetails> mapDetails(JCJYSelBean mapDetails);

  List<JCJYHistogrBean> histogramDetails(JCJYSelBean sel);

  List<JCJYRankBean> cityRank(JCJYSelBean sel);

  JCJYBaseBean selCount(JCJYSelBean sel);

  List<JCJYRankBean> causeRank(JCJYSelBean sel);

  List<JCJYRankBean> pie(JCJYSelBean sel);
}
