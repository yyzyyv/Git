package com.bmsoft.analysis.wjztoncase.model;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @Classname ExportExcelModel
 * @Description TODO
 * @Date 2019/8/13 17:06
 * @Created by lxh
 */
@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ExportExcelModel implements Comparable<ExportExcelModel> {

  private String name;
  private Integer count;
  private String description;
  private Integer stage;
  private List<ExportExcelModel> child;
  private Integer curColSize;
  private Integer colSize;

  @Override
  public int compareTo(ExportExcelModel o) {

    if (child.size() > 0 || o.getChild().size() > 0) {

      if (child.size() > 0 && o.getChild().size() > 0) {
        if (child.size() > o.getChild().size()) {
          return -9999;
        } else if (child.size() == o.getChild().size()) {
          return 0;
        } else {
          return 9999;
        }
      } else if (child.size() > 0 && o.getChild().size() == 0) {
        return -9999;
      } else {
        return 9999;
      }
    } else {
      return toUTF_8(name).compareTo(toUTF_8(o.getName()));
    }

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
