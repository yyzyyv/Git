package com.bmsoft.analysis.zlfxjcjy.jcjyadopt.dto.requestDto;

import com.bmsoft.analysis.zlfxjcjy.jcjyadopt.dto.JcjyBaseReqDto;
import javax.validation.constraints.NotEmpty;
import lombok.Data;
import lombok.EqualsAndHashCode;


@EqualsAndHashCode(callSuper = true)
@Data
public class JcjyReqDto extends JcjyBaseReqDto {

  @NotEmpty(message = "地市编码不允许为空")
  private String cityCode;

}
