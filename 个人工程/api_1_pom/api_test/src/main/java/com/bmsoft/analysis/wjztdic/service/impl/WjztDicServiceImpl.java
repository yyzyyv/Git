package com.bmsoft.analysis.wjztdic.service.impl;

import com.bmsoft.analysis.wjztdic.mapper.WjztDicMapper;
import com.bmsoft.analysis.wjztdic.model.ProvinceDTO;
import com.bmsoft.analysis.wjztdic.model.ProvinceTreeDTO;
import com.bmsoft.analysis.wjztdic.model.TimeTargetDTO;
import com.bmsoft.analysis.wjztdic.service.WjztDicService;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class WjztDicServiceImpl implements WjztDicService {

  @Autowired
  private WjztDicMapper wjztDicMapper;

  @Override
  public List<ProvinceTreeDTO> getProvinceTree() {
    List<ProvinceDTO> provinceList = wjztDicMapper.getProvinceList();
    List<ProvinceDTO> cityList = wjztDicMapper.getCityList();
    List<ProvinceDTO> regionList = wjztDicMapper.getRegionList();
    List<ProvinceTreeDTO> returnList = new ArrayList<>();

    for (ProvinceDTO cityDTO : cityList) {
      List<ProvinceTreeDTO> cityChildren = new ArrayList<>();
      String cityCode = cityDTO.getCityCode();

      for (ProvinceDTO regionDTO : regionList) {

        if (cityCode.equals(regionDTO.getCityCode())) {

          if (cityCode.equals(regionDTO.getRegionCode())) {
            cityChildren.add(ProvinceTreeDTO.builder().value(regionDTO.getRegionCode() + "3")
                .label(regionDTO.getRegionName()).build());
          } else {
            cityChildren.add(ProvinceTreeDTO.builder().value(regionDTO.getRegionCode())
                .label(regionDTO.getRegionName()).build());
          }

        }
      }
      cityDTO.setChildren(cityChildren);
//      System.out.println(cityChildren.size());
//      if (cityChildren.size() > 1) {
//
//      }

    }

    for (ProvinceDTO provinceDTO : provinceList) {
      List<ProvinceTreeDTO> provinceChildren = new ArrayList<>();
      String provinceCode = provinceDTO.getProvinceCode();
      for (ProvinceDTO cityDTO : cityList) {
        if (provinceCode.equals(cityDTO.getProvinceCode())) {
          if (provinceCode.equals(cityDTO.getCityCode())) {

            ProvinceTreeDTO cityChildren = ProvinceTreeDTO.builder()
                .value(cityDTO.getCityCode() + "2")
                .label(cityDTO.getCityName()).children(cityDTO.getChildren()).build();
            provinceChildren.add(cityChildren);
          } else {
            ProvinceTreeDTO cityChildren = ProvinceTreeDTO.builder().value(cityDTO.getCityCode())
                .label(cityDTO.getCityName()).children(cityDTO.getChildren()).build();
            provinceChildren.add(cityChildren);
          }

        }
      }
      returnList.add(ProvinceTreeDTO.builder().value(provinceDTO.getProvinceCode())
          .label(provinceDTO.getProvinceName()).children(provinceChildren).build());

    }

    return returnList;
  }

  @Override
  public List<TimeTargetDTO> getTimeTarget() {

    return wjztDicMapper.getTimeTarget();

  }


}
