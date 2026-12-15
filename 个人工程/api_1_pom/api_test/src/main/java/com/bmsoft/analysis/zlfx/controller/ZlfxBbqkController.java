package com.bmsoft.analysis.zlfx.controller;

import com.bmsoft.analysis.common.controller.BaseController;
import com.bmsoft.analysis.common.model.BasicResponse;
import com.bmsoft.analysis.zlfx.service.ZlfxBbqkService;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.HashMap;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/test")
@JsonInclude(JsonInclude.Include.ALWAYS)
public class ZlfxBbqkController extends BaseController{
	@Autowired
	private ZlfxBbqkService zlfxBbqkService;

	@JsonInclude(JsonInclude.Include.ALWAYS)
	@RequestMapping(value = "/test", method = RequestMethod.POST)
	public BasicResponse test() {
	
		List<HashMap<String, Object>> result = zlfxBbqkService.test();
		BasicResponse res = toResponseSuccess(result);
		return res;
	}
}







