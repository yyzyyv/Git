package com.bmsoft.analysis.wjztoncase.converter;

import com.bmsoft.analysis.wjztoncase.model.AnalysisIndexRS;
import com.bmsoft.analysis.wjztoncase.model.AnalysisIndexRS.Series;
import com.bmsoft.analysis.wjztoncase.model.BasicIndexRQ;
import com.bmsoft.analysis.wjztoncase.model.BasicIndexRQ.Area;
import com.bmsoft.analysis.wjztoncase.model.BasicIndexRQ.DateInterval;
import com.bmsoft.analysis.wjztoncase.model.BasicIndexRS;
import com.bmsoft.analysis.wjztoncase.model.BasicIndexRS.BasicIndexInfo;
import com.bmsoft.analysis.wjztoncase.model.WjztoncaseRequestDTO;
import com.google.common.collect.Lists;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * @Classname BasicIndexRQRSConterver
 * @Description 转化类，案件分析和嫌疑人分析由两个人开发，因此接口定义的参数和返回值各不相同，这里做统一化转化
 * @Date 2019/8/12 14:10
 * @Created by lxh
 */
public class BasicIndexRQRSConterver {

  public static BasicIndexRQ transformToBasicIndexRQ(WjztoncaseRequestDTO wjztoncaseRequestDTO) {
    return BasicIndexRQ.builder()
        .topicName("")
        .analysisIndexName("2")
        .basicIndexName(wjztoncaseRequestDTO.getBaseFlagList())
        .area(Area.builder()
            .provinceCode(wjztoncaseRequestDTO.getProvinceCode())
            .cityCode(wjztoncaseRequestDTO.getCityCode())
            .townCode(wjztoncaseRequestDTO.getRegionCode())
            .build())
        .dateInterval(DateInterval.builder()
            .queryName("")
            .from(wjztoncaseRequestDTO.getBeginTime())
            .to(wjztoncaseRequestDTO.getEndTime())
            .build())
        .build();
  }


  /**
   * @param
   * @return
   * @Description x轴不会超过12个，barWidth 属性保留
   * @date 2019/8/16 19:28
   * @author lxh
   */
  public static AnalysisIndexRS transformToAnalysisIndexRS(BasicIndexRS basicIndexRS) {
    List<BasicIndexInfo> basicIndexInfo = basicIndexRS.getBasicIndexInfo();
    List<String> nameList = Lists.transform(basicIndexInfo, BasicIndexInfo::getName);
    List<Integer> countList = Lists.transform(basicIndexInfo, t -> t.getCount().intValue());
    List<Integer> collect = countList.stream().filter(t -> t > 0).collect(Collectors.toList());
    Integer dataCount = 0;
    if (collect.size() > 0) {
      dataCount = 1;
    }
    return AnalysisIndexRS.builder()
        .data(nameList)
        .series(Lists.newArrayList(Series.builder()
            .type("bar")
            .barWidth(50)
            .stack("使用情况")
            .name("全部")
            .data(countList)
            .build())
        )
        .analysisNo(UUID.randomUUID().toString())
        .dataCount(dataCount)
        .build();
  }

}
