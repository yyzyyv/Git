package com.bmsoft.analysis.sdAnalysisserver.controller;

import com.bmsoft.analysis.common.controller.BaseController;
import com.bmsoft.analysis.common.model.BasicResponse;
import com.bmsoft.analysis.common.model.SdBasicRequestDto;
import com.bmsoft.analysis.sdAnalysisserver.service.TsfxWjService;
import com.bmsoft.analysis.utils.DateUtil;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@CrossOrigin("*")
@RequestMapping("/tsfxwj")
public class TsfxWjController extends BaseController {

    @Autowired
    private TsfxWjService service;
//    @Autowired
//    private RedisUtil redisUtil;


    /**
     * 未成年人相对不起诉、适用附条件不起诉情况 : 未成年人相对不起诉侵害客体
     *
     * @return
     */
    @RequestMapping("xyr")
    public BasicResponse wcnrpbs(@RequestBody SdBasicRequestDto sdBasicRequestDto) {
        String bmId = sdBasicRequestDto.getBmId();
        String startDate = sdBasicRequestDto.getStartDate();
        String endDate = sdBasicRequestDto.getEndDate();
        String fdwbm = sdBasicRequestDto.getFdwbm();
        String dwbm = sdBasicRequestDto.getDwbm();
        if (StringUtils.isBlank(sdBasicRequestDto.getBmId())) {
            bmId = "09";
        }
        String type = "wj";
        if (StringUtils.isBlank(sdBasicRequestDto.getStartDate())) {
            startDate = DateUtil.getStartDate();
        }
        if (StringUtils.isBlank(sdBasicRequestDto.getEndDate())) {
            endDate = DateUtil.getPreDate();
        }
        if (StringUtils.isBlank(sdBasicRequestDto.getFdwbm())) {
            fdwbm = "100000";
            dwbm = "370000";
        }
        Map<String, Object> map = service.wcnrxyr(startDate, endDate, bmId, dwbm, fdwbm);
        return toResponseSuccess(map);
    }

    /**
     * 未成年人不捕情况----不捕未成年人侵害客体分析
     *
     * @return
     */
    @RequestMapping("wcnrqss")
    public BasicResponse wcnrqss(@RequestBody SdBasicRequestDto sdBasicRequestDto) {
        String bmId = sdBasicRequestDto.getBmId();
        String startDate = sdBasicRequestDto.getStartDate();
        String endDate = sdBasicRequestDto.getEndDate();
        String fdwbm = sdBasicRequestDto.getFdwbm();
        String dwbm = sdBasicRequestDto.getDwbm();
        if (StringUtils.isBlank(sdBasicRequestDto.getBmId())) {
            bmId = "09";
        }
        String type = "wj";
        if (StringUtils.isBlank(sdBasicRequestDto.getStartDate())) {
            startDate = DateUtil.getStartDate();
        }
        if (StringUtils.isBlank(sdBasicRequestDto.getEndDate())) {
            endDate = DateUtil.getPreDate();
        }
        if (StringUtils.isBlank(sdBasicRequestDto.getFdwbm())) {
            fdwbm = "100000";
            dwbm = "370000";
        }
        Map<String, Object> map = service.wcnrqhkt(startDate, endDate, bmId, dwbm, fdwbm);
        return toResponseSuccess(map);
    }

    /**
     * 数据查询接口
     *
     * @return
     */
    @RequestMapping("queryAll")
    public BasicResponse queryAll(@RequestBody SdBasicRequestDto sdBasicRequestDto) {
        String bmId = sdBasicRequestDto.getBmId();
        String startDate = sdBasicRequestDto.getStartDate();
        String endDate = sdBasicRequestDto.getEndDate();
        String fdwbm = sdBasicRequestDto.getFdwbm();
        String dwbm = sdBasicRequestDto.getDwbm();
        if (StringUtils.isBlank(sdBasicRequestDto.getBmId())) {
            bmId = "09";
        }
        String type = "wj";
        if (StringUtils.isBlank(sdBasicRequestDto.getStartDate())) {
            startDate = DateUtil.getStartDate();
        }
        if (StringUtils.isBlank(sdBasicRequestDto.getEndDate())) {
            endDate = DateUtil.getPreDate();
        }
        if (StringUtils.isBlank(sdBasicRequestDto.getFdwbm())) {
            fdwbm = "100000";
            dwbm = "370000";
        }
        Map<String, Object> resultMap = service.queryWjAll(type, startDate, endDate, bmId, dwbm, fdwbm);
        resultMap.put("startDate", startDate);
        resultMap.put("endDate", endDate);
        return toResponseSuccess(resultMap);
    }

    /**
     * 第一次加载时走缓存
     *
     * @return
     */
//    @RequestMapping("queryInit")
//    @CrossOrigin(value = "*")
//    public Result queryAll() {
//        Map<String, Object> resultMap = (Map<String, Object>) redisUtil.get("wj");
//        String startDate = DateUtil.getStartDate();
//        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
//        Date date = new Date();
//        Calendar calendar = Calendar.getInstance();
//        calendar.setTime(date);
//        calendar.add(Calendar.DAY_OF_MONTH, -1);
//        date = calendar.getTime();
//        String endDate = sdf.format(date);
//
//        resultMap.put("startDate", startDate);
//        resultMap.put("endDate", endDate);
//
//        return Result.success(resultMap);
//    }
}
