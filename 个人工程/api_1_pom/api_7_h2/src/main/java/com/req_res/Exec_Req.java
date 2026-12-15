package com.req_res;


import javax.validation.constraints.NotNull;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
// extends DCBaseReqDto
//@EqualsAndHashCode(callSuper = true)
@Data
@Builder
public class Exec_Req {

	@Builder.Default
	public int count=1;
	  //当前页
    @NotNull(message = "类型 1 数据比对、2...")
    @Builder.Default
	private int type=1;
    //单次 insert 数
    @Builder.Default
	private int inStep=1;
    //是否清空表
	@Builder.Default
	private boolean truncate=false;
    //校验缺失字段	0 不限制 ,  1 执行 ->  2 停止  
    @Builder.Default
	private int flg=0;
}

