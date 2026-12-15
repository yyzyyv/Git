package com.bmsoft.analysis.sdAnalysisserver.controller;

import com.bmsoft.analysis.common.controller.BaseController;
import com.bmsoft.analysis.common.model.BasicResponse;
import com.bmsoft.analysis.common.model.SdBasicRequestDto;
import com.bmsoft.analysis.sdAnalysisserver.service.TsfxXsssjdService;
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
@RequestMapping("/tsfxxsssjd")
public class TsfxXsssjdController extends BaseController {

    @Autowired
    private TsfxXsssjdService service;
//    @Autowired
//    private RedisUtil redisUtil;


    @RequestMapping("queryAll")
    public BasicResponse queryAll(@RequestBody SdBasicRequestDto sdBasicRequestDto){
        String bmId = sdBasicRequestDto.getBmId();
        String startDate = sdBasicRequestDto.getStartDate();
        String endDate = sdBasicRequestDto.getEndDate();
        String fdwbm = sdBasicRequestDto.getFdwbm();
        String dwbm = sdBasicRequestDto.getDwbm();
        if (StringUtils.isBlank(sdBasicRequestDto.getBmId())) {
            bmId = "00";
        }
        String type = "xsss";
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
        Map<String, Object> resultMap  = service.queryXsssjdAll(bmId, dwbm, fdwbm, type, startDate, endDate);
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
//    public Result queryAll(String bmId, String dwbm, String fdwbm, String type) {
//        Map<String, Object> resultMap= new HashMap<String, Object>();
//        if("01".equals(bmId)){
//            resultMap = (Map<String, Object>) redisUtil.get("xsssfirst");
//        }else{
//            resultMap =  (Map<String, Object>)redisUtil.get("xsss");
//        }
//        String startDate = DateUtil.getStartDate();
//        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
//        Date date = new Date();
//        Calendar calendar = Calendar.getInstance();
//        calendar.setTime(date);
//        calendar.add(Calendar.DAY_OF_MONTH,-1);
//        date = calendar.getTime();
//        String endDate = sdf.format(date);
//
//        resultMap.put("startDate",startDate);
//        resultMap.put("endDate",endDate);
//
//        return Result.success(resultMap);
//    }
}
