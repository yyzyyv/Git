package com.bmsoft.analysis.zlfxjcjy.jcjyadopt.dto.requestDto;

import javax.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class JcjyPageReqDto extends JcjyReqDto{

  //当前页
  @NotNull(message = "当前页不能为空")
  private Integer pageNum;
  //每页大小
  @NotNull(message = "每页大小不能为空")
  private Integer pageSize;
}
