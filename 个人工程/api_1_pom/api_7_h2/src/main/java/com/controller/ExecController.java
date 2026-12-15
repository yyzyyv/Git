package com.controller;


import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.req_res.Exec_Req;
import com.service.ExecService;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
public class ExecController {

	@Autowired
	ExecService es;
	
	@RequestMapping(value = "/test", method = RequestMethod.POST)
    private void test() {
		
		log.info("begin");
		
		es.test();
		
		log.info("end");
	}
	
	@RequestMapping(value = "/in_batch", method = RequestMethod.POST)
    private void in_batch(@Valid @RequestBody Exec_Req er) {
		
		log.info("begin");
		
		es.in_batch(er);
		
		log.info("end");
	}
	@RequestMapping(value = "/get_tables", method = RequestMethod.POST)
    private void get_tables(@Valid @RequestBody Exec_Req er) {
		
		log.info("begin");
		
		es.get_tables(er);
		
		log.info("end");
	}
	@RequestMapping(value = "/update_COMMENTS", method = RequestMethod.POST)
    public void update_COMMENTS() {
		
		log.info("begin");
		
		es.update_COMMENTS();
		
		log.info("end");
	}
	
	@RequestMapping(value = "/update_TYPE", method = RequestMethod.POST)
    private void update_TYPE() {
		
		log.info("begin");
		
		es.update_TYPE();
		
		log.info("end");
	}
}







