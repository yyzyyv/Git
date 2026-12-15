package com.bmsoft.analysis.wjztdic.mapper;

import com.bmsoft.analysis.wjztdic.model.DicDTO;
import com.bmsoft.analysis.wjztdic.model.ProvinceDTO;
import com.bmsoft.analysis.wjztdic.model.TimeTargetDTO;
import java.util.List;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface WjztDicMapper {

  List<ProvinceDTO> getProvinceList();

  List<ProvinceDTO> getCityList();

  List<ProvinceDTO> getRegionList();

  List<TimeTargetDTO> getTimeTarget();

  List<DicDTO> getDic(String parentCode);

  DicDTO getOneDic(String parentCode, String codeName);
}
