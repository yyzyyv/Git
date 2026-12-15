package com.bmsoft.analysis.wjztoncase.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @Classname CodeVsCount
 * @Description TODO
 * @Date 2019/8/7 14:26
 * @Created by lxh
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CodeVsCount implements Comparable<CodeVsCount> {

  //当前group by 的code
  private String code;
  //当前group by 的count
  private Integer count;
  //上一次group by的code
  private String lastCode;

  @Override
  public int compareTo(CodeVsCount o) {
    return toUTF_8(code).compareTo(toUTF_8(o.getCode()));

  }

  //中文进行比较 需要把字符串转换编码为iso-8859-1
  private static String toUTF_8(String str) {
    try {
      return new String(str.getBytes(), "ISO-8859-1");
    } catch (Exception e) {
      e.printStackTrace();
      throw new RuntimeException(e);
    }
  }
}
