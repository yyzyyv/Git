package com.bmsoft.analysis.zlfxjcjy.jcjyadopt.dto;


import java.util.Date;
import javax.validation.constraints.NotNull;
import lombok.Data;

/**
 * 检查建议采纳情况 基础请求映射对象
 */
@Data
public class JcjyBaseReqDto {

  @NotNull(message = "开始时间不允许为空")
  protected Date startDate;
  @NotNull(message = "结束时间不允许为空")
  protected Date endDate;
}
