package com.bmsoft.analysis.zlfxjcjy.jcjyadopt.dto.responseDto;


import com.bmsoft.analysis.zlfxjcjy.jcjyadopt.entity.JCJYBaseBean;
import com.bmsoft.analysis.zlfxjcjy.jcjyadopt.entity.KVBean;
import java.util.List;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 检察建议 提出与采纳 检察建议性质  占比 分布
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class JcjyXsPie extends JCJYBaseBean {


  //检察建议性质 名称列表
  private List<String> names;

  //提出shu占比情况
  private List<KVBean> tichuPie;
  //采纳数占比情况
  private List<KVBean> cainaPie;


}
