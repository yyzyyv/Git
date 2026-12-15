package com.bmsoft.analysis.sdAnalysisserver.controller;

import com.bmsoft.analysis.common.controller.BaseController;
import com.bmsoft.analysis.common.model.BasicResponse;
import com.bmsoft.analysis.common.model.SdBasicRequestDto;
import com.bmsoft.analysis.sdAnalysisserver.mapper.tsfxScdb194Dao;
import com.bmsoft.analysis.sdAnalysisserver.service.TsfxScdbService;
import com.bmsoft.analysis.sdAnalysisserver.service.TsfxScqsService;
import com.bmsoft.analysis.utils.DateUtil;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import java.text.SimpleDateFormat;
import java.util.*;

@RestController
@RequestMapping("/tsfxScdb")
@CrossOrigin(value = "*")
public class TsfxScdbController extends BaseController {

    @Autowired
    private TsfxScdbService testService;

    @Autowired
    private TsfxScqsService scqsService;

    @Autowired
    private tsfxScdb194Dao testdao;

//    @Autowired
//    private RedisUtil redisUtil;
    @Autowired
    private com.bmsoft.analysis.sdAnalysisserver.mapper.TyyhDao TyyhDao;

    private SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

    /**
     * 地图右边数据
     *
     * @param type 地图的类型，审查逮捕地图，编码为S0058，审查起诉地图，编码为S0060
     */
    @CrossOrigin(value = "*")
    @RequestMapping("queryPbqsfx")
    public BasicResponse queryDitu(@RequestBody SdBasicRequestDto sdBasicRequestDto) {
        String bmId = sdBasicRequestDto.getBmId();
        String startDate = sdBasicRequestDto.getStartDate();
        String endDate = sdBasicRequestDto.getEndDate();
        String fdwbm = sdBasicRequestDto.getFdwbm();
        String dwbm = sdBasicRequestDto.getDwbm();
        if (StringUtils.isBlank(sdBasicRequestDto.getBmId())) {
            bmId = "00";
        }
        String type = "pb";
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
        Map<String, Object> resultMap = new HashMap<>();
        Map getqsajdata = scqsService.getqsajdata(bmId, dwbm, fdwbm, type, startDate, endDate);
        resultMap.put("qsfxmap", getqsajdata);
        return toResponseSuccess(resultMap);
    }

    /**
     * 客体分析  罪名分析 嫌疑人身份分析
     *
     * @param type 审查逮捕，S0002，审查起诉，S0015
     */
    @CrossOrigin(value = "*")
    @RequestMapping("queryKtfx")
    public BasicResponse queryKtfx(@RequestBody SdBasicRequestDto sdBasicRequestDto) {
        Map<String, Object> resultMap = new HashMap<>();
        String bmId = sdBasicRequestDto.getBmId();
        String startDate = sdBasicRequestDto.getStartDate();
        String endDate = sdBasicRequestDto.getEndDate();
        String fdwbm = sdBasicRequestDto.getFdwbm();
        String dwbm = sdBasicRequestDto.getDwbm();
        if (StringUtils.isBlank(sdBasicRequestDto.getBmId())) {
            bmId = "00";
        }
        String type = "pb";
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
        Map<String, Object> ktfxMap = testService.queryKtfx(bmId, dwbm, fdwbm, type, startDate, endDate, null);
       // Map<String, Object> ktfxMap = new HashMap<>();
        //Map getqsajdata = scqsService.getqsajdata(bmId, dwbm, fdwbm, type, startDate, endDate);
        resultMap.put("ktfxmap", ktfxMap);
        //resultMap.put("qsfxmap",getqsajdata);
        return toResponseSuccess(resultMap);
    }

    /**
     * 不批捕（起诉）涉及罪名分析   不批捕（起诉）身份情况  不批捕（起诉）情形分析
     *
     * @param type 审查逮捕，S0003，审查起诉，S0016
     */
    @RequestMapping("queryDituData")
    @CrossOrigin(value = "*")
    public BasicResponse queryZmfx(@RequestBody SdBasicRequestDto sdBasicRequestDto) {
        Map<String, Object> resultMap = new HashMap<>();
        String bmId = sdBasicRequestDto.getBmId();
        String startDate = sdBasicRequestDto.getStartDate();
        String endDate = sdBasicRequestDto.getEndDate();
        String fdwbm = sdBasicRequestDto.getFdwbm();
        String dwbm = sdBasicRequestDto.getDwbm();
        if (StringUtils.isBlank(sdBasicRequestDto.getBmId())) {
            bmId = "00";
        }
        String type = "pb";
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
        List<Map<String, Object>> dituDataList = testService.queryDituData(bmId, dwbm, fdwbm, type, startDate, endDate);
        resultMap.put("ditudata", dituDataList);
        return toResponseSuccess(resultMap);
    }

    @RequestMapping("queryAll")
    @CrossOrigin(value = "*")
    public BasicResponse queryAll(HttpServletRequest request, @RequestBody SdBasicRequestDto sdBasicRequestDto) {
        //如果单位编码为空，则查询全省数据，从redis中获取
        //如果单位编码不为空，则查询全省下面的数据，直接查询
        String bmId = sdBasicRequestDto.getBmId();
        String startDate = sdBasicRequestDto.getStartDate();
        String endDate = sdBasicRequestDto.getEndDate();
        String fdwbm = sdBasicRequestDto.getFdwbm();
        String dwbm = sdBasicRequestDto.getDwbm();
        if (StringUtils.isBlank(sdBasicRequestDto.getBmId())) {
            bmId = "00";
        }
        String type = "pb";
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
        Map<String, Object> resultMap = testService.queryAll(bmId, dwbm, fdwbm, type, startDate, endDate);
        resultMap.put("startDate", startDate);
        resultMap.put("endDate", endDate);
        return toResponseSuccess(resultMap);
    }


    /**
     * 查询所有饼图数据
     */
    @RequestMapping("queryPie")
    @CrossOrigin(value = "*")
    public BasicResponse queryPie(HttpServletRequest request, @RequestBody SdBasicRequestDto sdBasicRequestDto) {
        String bmId = sdBasicRequestDto.getBmId();
        String startDate = sdBasicRequestDto.getStartDate();
        String endDate = sdBasicRequestDto.getEndDate();
        String fdwbm = sdBasicRequestDto.getFdwbm();
        String dwbm = sdBasicRequestDto.getDwbm();
        if (StringUtils.isBlank(sdBasicRequestDto.getBmId())) {
            bmId = "00";
        }
        String type = "pb";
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

        Map<String, Object> resultMap = testService.queryPie(bmId, dwbm, fdwbm, type, startDate, endDate);
        return toResponseSuccess(resultMap);
    }


    /**
     * 第一次加载时走缓存
     *
     * @return
     */
//    @RequestMapping("queryInit")
//    @CrossOrigin(value = "*")
//    public Result queryAll(String bmId, String dwbm, String fdwbm, String type) {
//        Map<String, Object> resultMap= new HashMap<String, Object>();
//        if("01".equals(bmId)){
//            resultMap = (Map<String, Object>) redisUtil.get("pbfirst");
//        }else{
//            resultMap = (Map<String, Object>) redisUtil.get("pb");
//        }
//        String startDate = DateUtil.getStartDate();
//        String endDate = getEndDate();
//
//        resultMap.put("startDate", startDate);
//        resultMap.put("endDate", endDate);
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
