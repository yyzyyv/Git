package com.bmsoft.analysis.zwfzzt.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.bmsoft.analysis.wjztoncase.model.TargetResultMap;
import com.bmsoft.analysis.wjztoncase.model.WjztoncaseRequestDTO;
import com.bmsoft.analysis.wjztoncase.model.WxjsRequestDTO;

@Mapper
public interface ZwfzCaseMapper {

	int getRecallActionCaseCount(WjztoncaseRequestDTO wjztoncaseRequestDTO);

	int getKssCaseCount(WjztoncaseRequestDTO wjztoncaseRequestDTO);

	int getYcthbczcsCaseCount(WjztoncaseRequestDTO wjztoncaseRequestDTO);

	int getResultMapEcthbczcs(WjztoncaseRequestDTO wjztoncaseRequestDTO);

	int getActionCaseCount(WjztoncaseRequestDTO wjztoncaseRequestDTO);

	int getAcceptCaseCount(WjztoncaseRequestDTO wjztoncaseRequestDTO);

	int getNoActionCaseCount(WjztoncaseRequestDTO wjztoncaseRequestDTO);


	List<TargetResultMap> getAcceptCaseCountAnalysis(WxjsRequestDTO wxjsRequestDTO);

	List<TargetResultMap> getActionCaseCountAnalysis(WxjsRequestDTO wxjsRequestDTO);

	List<TargetResultMap> getTargetViewActionCountBQS(WxjsRequestDTO wxjsRequestDTO);

	List<TargetResultMap> getChqsajs(WxjsRequestDTO wxjsRequestDTO);
	
	List<TargetResultMap> getResultMapKss(WxjsRequestDTO wxjsRequestDTO);
	
	List<TargetResultMap> getResultMapYcthbczcs(WxjsRequestDTO wxjsRequestDTO);

	List<TargetResultMap> getResultMapTqjrajs(WxjsRequestDTO wxjsRequestDTO);

	

}
