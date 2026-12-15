package com.bmsoft.analysis.zlfx.model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import com.bmsoft.analysis.utils.DataMachUtil;

import jdk.nashorn.internal.objects.annotations.Setter;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
@SuppressWarnings("unused")
public class ZlfxReq {
	
	@Builder.Default
	private String dwbm="100000";
	@Builder.Default
	private int lvl=1;
	@Builder.Default
	private int nextLvl=2;
	@Builder.Default
	private int upLvl=1;

	@Builder.Default
	private String beginTime=LocalDate.now().getYear() + "-01-01";
	@Builder.Default
	private String endTime=LocalDate.now().format(DateTimeFormatter.ISO_DATE);
	
	@Builder.Default
	private String upBeginTime = new DataMachUtil().getTbDate(LocalDate.now().getYear() + "-01-01");
	@Builder.Default
	private String upEndTime=new DataMachUtil().getTbDate(LocalDate.now().format(DateTimeFormatter.ISO_DATE));
	
	//当前页
	@Builder.Default
	private int pageNum=1;
	//结果数
	@Builder.Default
	private int pageSize=5;
	@Builder.Default
	private String mark = "";
	
	private void setDwbm(String dwbm) {
		this.dwbm = dwbm;
		this.lvl = new DataMachUtil().getCodeLvl(dwbm);
		this.upLvl = new DataMachUtil().getUpLvl(lvl);
		this.nextLvl = new DataMachUtil().getNextLvl(lvl);
	}
	private void setBeginTime(String beginTime) {
		
		this.beginTime = beginTime;
		this.upBeginTime = new DataMachUtil().getTbDate(beginTime);
	}
	private void setEndTime(String endTime) {
		
		this.endTime = endTime;
		this.upEndTime = new DataMachUtil().getTbDate(endTime);
	}
	
}
