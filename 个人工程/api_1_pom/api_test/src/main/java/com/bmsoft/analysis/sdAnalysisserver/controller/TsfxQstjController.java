package com.bmsoft.analysis.sdAnalysisserver.controller;

import com.bmsoft.analysis.common.controller.BaseController;
import com.bmsoft.analysis.common.model.BasicResponse;
import com.bmsoft.analysis.common.model.SdBasicRequestDto;
import com.bmsoft.analysis.sdAnalysisserver.service.TsfxQstjService;
import com.bmsoft.analysis.utils.DateUtil;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@CrossOrigin("*")
@RequestMapping("/tsfxqstj")
public class TsfxQstjController extends BaseController {
    @Autowired
    private TsfxQstjService tsfxqstjservice;
    @RequestMapping("/queryQstj")
    @CrossOrigin(value = "*")
    public BasicResponse queryQsData(@RequestBody SdBasicRequestDto sdBasicRequestDto) {
        String startDate = "";
        String endDate = "";
        String dwbm = "";
        String fdwbm = "";
        Map<String, Object> resultMap = new HashMap<>();
        if (StringUtils.isBlank(sdBasicRequestDto.getStartDate())) {
            startDate = DateUtil.getStartDate();
        }
        if (StringUtils.isBlank(sdBasicRequestDto.getEndDate())) {
            endDate = DateUtil.getEndDate();
        }
        if (StringUtils.isBlank(sdBasicRequestDto.getFdwbm())) {
            fdwbm = "100000";
            dwbm = "370000";
        }
        Map<String, Object> qsDataMap = tsfxqstjservice.queryQstj(dwbm, fdwbm, startDate, endDate);
        resultMap.put("data", qsDataMap);
        resultMap.put("startDate",startDate);
        resultMap.put("endDate",endDate);
        return toResponseSuccess(resultMap);
    }

    /**
     * 地图数据
     *
     *
     */
    @RequestMapping("queryDituData")
    @CrossOrigin(value = "*")
    public BasicResponse queryDituData(@RequestBody SdBasicRequestDto sdBasicRequestDto) {
        Map<String, Object> resultMap = new HashMap<>();
        String startDate = sdBasicRequestDto.getStartDate();
        String endDate = sdBasicRequestDto.getEndDate();
        String fdwbm = sdBasicRequestDto.getFdwbm();
        String dwbm = sdBasicRequestDto.getDwbm();
        if (StringUtils.isBlank(sdBasicRequestDto.getStartDate())) {
            startDate = DateUtil.getStartDate();
        }
        if (StringUtils.isBlank(sdBasicRequestDto.getEndDate())) {
            endDate = DateUtil.getEndDate();
        }
        if (StringUtils.isBlank(sdBasicRequestDto.getFdwbm())) {
            fdwbm = "100000";
            dwbm = "370000";
        }
        List<Map<String, Object>> dituDataList = tsfxqstjservice.queryDituData("00", dwbm, fdwbm, "S00079", startDate, endDate);
        resultMap.put("ditudata", dituDataList);
        return toResponseSuccess(resultMap);
    }


}
