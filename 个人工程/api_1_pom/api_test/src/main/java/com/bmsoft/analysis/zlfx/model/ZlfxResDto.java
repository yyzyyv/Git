package com.bmsoft.analysis.zlfx.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class ZlfxResDto {

	//属性名
	private String name;
	//案件率
	private String ajl;
	//分流占比
	@Builder.Default
	private String flzb="";
	//占总比
	@Builder.Default
	private String zzb="";
	//value
	@Builder.Default
	private String value="";
	
	
}











