package com.bmsoft.analysis.zlfxjcjy.jcjyadopt.dto.responseDto;


import com.bmsoft.analysis.zlfxjcjy.jcjyadopt.entity.JCJYBaseBean;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 检察建议 数据总览模块返回对象
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class JcjyOverViewDto extends JCJYBaseBean {

  //提出 检察建议数 同期数据 去年数据
  private Integer tichushuTQ;
  //提出 同比数 乘以100后
  private Double tichuTB;
  //采纳 检察建议数 同期数据 去年数据
  private Integer cainashuTQ;
  //采纳 同比数 乘以100后
  private Double cainaTB;
  //采纳建议率  同期数据 去年数据
  private Double cainalvTQ;
  //采纳率 同比 乘以100后
  private Double cainalvTB;
}
