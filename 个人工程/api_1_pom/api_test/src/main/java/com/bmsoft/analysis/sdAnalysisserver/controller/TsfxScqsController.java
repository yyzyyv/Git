
package com.bmsoft.analysis.sdAnalysisserver.controller;

import com.bmsoft.analysis.common.controller.BaseController;
import com.bmsoft.analysis.common.model.BasicResponse;
import com.bmsoft.analysis.common.model.SdBasicRequestDto;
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
@CrossOrigin("*")
@RequestMapping("/tsfxscqs")
public class TsfxScqsController extends BaseController {
    @Autowired
    private TsfxScqsService tsfxscqsservice;
//    @Autowired
//    private RedisUtil redisUtil;
    @Autowired
    private TsfxScdbService testService;
    @Autowired
    private TsfxScdbService scdbService;

    private SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");


    /**
     * 起诉地图数据
     *
     * @param type
     */
    @RequestMapping("queryQsDituData")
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
        String type = "qs";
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
        List<Map<String, Object>> dituDataList = tsfxscqsservice.queryDituData(bmId, dwbm, fdwbm, type, startDate, endDate);
        resultMap.put("ditudata", dituDataList);
        return toResponseSuccess(resultMap);
    }

    /**
     * 地图下方饼图
     *
     * @param bmId
     * @param dwbm
     * @param fdwbm
     * @param type
     * @param startDate
     * @param endDate
     * @return
     */
    @RequestMapping("queryKtfx")
    @CrossOrigin(value = "*")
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
        String type = "qs";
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
        Map<String, Object> ktfxMap = scdbService.queryKtfx(bmId, dwbm, fdwbm, type, startDate, endDate, null);
        //Map<String, Object> map = tsfxscqsservice.queryScheduledTask(bmId, dwbm, fdwbm, type, startDate, endDate);
        resultMap.put("scqs_qsdata", ktfxMap);
        return toResponseSuccess(resultMap);
    }


    /**
     * 地图右边数据
     *
     */
    @CrossOrigin(value = "*")
    @RequestMapping("queryQsqsfx")
    public BasicResponse queryDitu(@RequestBody SdBasicRequestDto sdBasicRequestDto) {
        String bmId = sdBasicRequestDto.getBmId();
        String startDate = sdBasicRequestDto.getStartDate();
        String endDate = sdBasicRequestDto.getEndDate();
        String fdwbm = sdBasicRequestDto.getFdwbm();
        String dwbm = sdBasicRequestDto.getDwbm();
        if (StringUtils.isBlank(sdBasicRequestDto.getBmId())) {
            bmId = "00";
        }
        String type = "qs";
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
        Map getqsajdata = tsfxscqsservice.getqsajdata(bmId, dwbm, fdwbm, type, startDate, endDate);
        resultMap.put("qsfxmap", getqsajdata);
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
        String type = "qs";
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

        Map<String, Object> resultMap = tsfxscqsservice.queryPie(bmId, dwbm, fdwbm, type, startDate, endDate);
        return toResponseSuccess(resultMap);
    }




    /**
     * 数据查询接口
     *
     * @return
     */
    @RequestMapping("queryAll")
    public BasicResponse queryAll(@RequestBody SdBasicRequestDto sdBasicRequestDto) {
        Map<String, Object> resultMap = new HashMap<>();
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
        String type = "qs";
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
        resultMap = tsfxscqsservice.queryAll(bmId, dwbm, fdwbm, type, startDate, endDate);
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
//    public Result queryAll(String bmId, String dwbm, String fdwbm, String type) {
//        Map<String, Object> resultMap= new HashMap<String, Object>();
//        if("01".equals(bmId)){
//            resultMap = (Map<String, Object>) redisUtil.get("qsfirst");
//        }else{
//            resultMap = (Map<String, Object>) redisUtil.get("qs");
//        }
//        String startDate = DateUtil.getStartDate();
//        String endDate = getEndDate();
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

