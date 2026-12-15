package com.bmsoft.analysis.zlfx.service.impl;

import com.bmsoft.analysis.zlfx.mapper.ZlfxBbqkMapper;
import com.bmsoft.analysis.zlfx.service.ZlfxBbqkService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class ZlfxBbqkServiceImpl implements ZlfxBbqkService {

    @Autowired
    private ZlfxBbqkMapper zlfxBbqkMapper;

    @Override
	public List<HashMap<String, Object>> test() {
		
        List<HashMap<String, Object>> li = zlfxBbqkMapper.test(); 
		return li;
	}
}













