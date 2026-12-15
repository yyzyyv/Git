package com.bmsoft.analysis.wjztoncase.mapper;

import com.bmsoft.analysis.wjztoncase.model.Test;
import com.bmsoft.analysis.wjztoncase.model.WxjsOrgnatition;
import java.util.List;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface WxjsOrgnazitionMapper {

  List<WxjsOrgnatition> getAllOrgnatition();

  void insertAJJCXX(Test test);

  void insertXYRJBXX(Test xyr1);

  void insertXYRQKXX(Test xyr1);

  void insertSCQS(Test xyr1);

  void insertLajd(Test test1);
}
