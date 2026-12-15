package com.bmsoft.analysis.zlfxchqs.service;

import com.bmsoft.analysis.common.model.ZlfxRequstDto;
import com.github.pagehelper.PageInfo;

import java.util.List;
import java.util.Map;

public interface ChqsService {
    Map<String,Object> queryChqsajqk(ZlfxRequstDto zr);

    List<Map<String,Object>> queryChqsqxfb(ZlfxRequstDto zr);

    List<Map<String, Object>> queryChqsdb(ZlfxRequstDto zr);

    Map queryChqsqs(ZlfxRequstDto zr);

    Map<String, Object> queryChqshxcl(ZlfxRequstDto zr);

    PageInfo<Map<String, Object>> queryChqssfpm(ZlfxRequstDto zr);

    PageInfo<Map<String, Object>> queryChqsaypm(ZlfxRequstDto zr);

    PageInfo<Map<String, Object>> queryChqsHclsfpm(ZlfxRequstDto zr);

    PageInfo<Map<String, Object>> queryChqsHclaypm(ZlfxRequstDto zr);

    Map<String,Object> queryChqshclqs(ZlfxRequstDto zr);

    PageInfo<Map<String, Object>> queryChqsajlist(ZlfxRequstDto zr);

    PageInfo<Map<String, Object>> queryChqsajhcllist(ZlfxRequstDto zr);

    PageInfo<Map<String, Object>> queryChqsrylist(ZlfxRequstDto zr);

    PageInfo<Map<String, Object>> queryChqshclrylist(ZlfxRequstDto zr);

    PageInfo<Map<String, Object>> queryChqsqsrylist(ZlfxRequstDto zr);

    Map<String, Object> queryChqsallrylist(ZlfxRequstDto zr);

    Map<String, Object> queryChqsallAjlist(ZlfxRequstDto zr);
}
