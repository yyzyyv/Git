package com.bmsoft.analysis.sdAnalysisserver.controller;

import com.bmsoft.analysis.common.controller.BaseController;
import com.bmsoft.analysis.common.model.BasicResponse;
import com.bmsoft.analysis.sdAnalysisserver.service.TsfxZwzhService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@CrossOrigin("*")
@RequestMapping("/zwzh")
public class TsfxZwzhController extends BaseController {

    @Autowired
    private TsfxZwzhService ts;
    @GetMapping("/getAll")
    public BasicResponse getAll(){
        Map<String, Object> map  =ts.queryAll();
        return toResponseSuccess(map);
    }
}
