package com.bmsoft.analysis.zlfxjcjy.jcjyadopt.dto.responseDto;

import com.bmsoft.analysis.zlfxjcjy.jcjyadopt.entity.JCJYBaseBean;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 地图返回数据对象
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class JcjyMapDetails extends JCJYBaseBean {


  //地市编码
  private String code;
  //地市名称
  private String name;
  //偏差率
  private Double pianchalv;


}
