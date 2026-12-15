package com.bmsoft.analysis.wjztoncase.model;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class DataShowDetail {

  private String name;
  private String type ;
  private String stack;
  private List<Integer> data;
//  private ItemStyle itemStyle;
  private Integer barWidth;

  public DataShowDetail(String name, List<Integer> data, String a) {

    this.type="bar";
    this.stack="wxjs";
    this.data =data;
    this.name=name;
    if(a!=null){
      this.barWidth=50;
    }
  }

}
