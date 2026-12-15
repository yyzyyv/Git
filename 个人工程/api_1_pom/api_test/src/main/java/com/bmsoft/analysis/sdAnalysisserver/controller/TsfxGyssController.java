package com.bmsoft.analysis.sdAnalysisserver.controller;

import com.bmsoft.analysis.common.controller.BaseController;
import com.bmsoft.analysis.common.model.BasicResponse;
import com.bmsoft.analysis.common.model.SdBasicRequestDto;
import com.bmsoft.analysis.sdAnalysisserver.service.TsfxGyssService;
import com.bmsoft.analysis.utils.DateUtil;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Map;

@RestController
@CrossOrigin("*")
@RequestMapping("/gyss")
public class TsfxGyssController extends BaseController {
    @Autowired
    private TsfxGyssService service;
//    @Autowired
//    private RedisUtil redisUtil;
    private SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
    /**
     * 数据查询接口
     * @return
     */
    @RequestMapping("queryAll")
    public BasicResponse queryAll(@RequestBody SdBasicRequestDto sdBasicRequestDto){
        String bmId = sdBasicRequestDto.getBmId();
        String startDate = sdBasicRequestDto.getStartDate();
        String endDate = sdBasicRequestDto.getEndDate();
        String fdwbm = sdBasicRequestDto.getFdwbm();
        String dwbm = sdBasicRequestDto.getDwbm();
        if (StringUtils.isBlank(sdBasicRequestDto.getBmId())) {
            bmId = "08";
        }
        String type = "gyss";
        if (StringUtils.isBlank(sdBasicRequestDto.getStartDate())) {
            startDate = DateUtil.getStartDate();
        }
        if (StringUtils.isBlank(sdBasicRequestDto.getEndDate())) {
            endDate = getEndDate();
        }
        if (StringUtils.isBlank(sdBasicRequestDto.getFdwbm())) {
            fdwbm = "100000";
            dwbm = "370000";
        }
        Map<String, Object> resultMap = service.queryGyssAll(bmId, dwbm, fdwbm, type, startDate, endDate);
        resultMap.put("startDate",startDate);
        resultMap.put("endDate",endDate);
        return toResponseSuccess(resultMap);
    }

    /**
     * 第一次加载时走缓存
     * @return
     */
//    @RequestMapping("queryInit")
//    @CrossOrigin(value = "*")
//    public Result queryAll() {
//        Map<String, Object> resultMap = (Map<String, Object>)redisUtil.get("gyss");
//        String startDate = DateUtil.getStartDate();
//        String endDate = getEndDate();
//
//        resultMap.put("startDate",startDate);
//        resultMap.put("endDate",endDate);
//
//        return Result.success(resultMap);
//    }
    /**
     * 获取当前日期的前一天
     * @return
     */
    private String getEndDate(){
        Date date = new Date();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.add(Calendar.DAY_OF_MONTH, -1);
        date = calendar.getTime();
        String endDate = sdf.format(date);
        return endDate;
    }
}
