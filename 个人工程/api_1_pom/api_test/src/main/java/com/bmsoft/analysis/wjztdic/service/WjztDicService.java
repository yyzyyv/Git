package com.bmsoft.analysis.wjztdic.service;

import com.bmsoft.analysis.wjztdic.model.ProvinceTreeDTO;
import com.bmsoft.analysis.wjztdic.model.TimeTargetDTO;
import java.util.List;

public interface WjztDicService {

  List<ProvinceTreeDTO> getProvinceTree();

  List<TimeTargetDTO> getTimeTarget();
}
