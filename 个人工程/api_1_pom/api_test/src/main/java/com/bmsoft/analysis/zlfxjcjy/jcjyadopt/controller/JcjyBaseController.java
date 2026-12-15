package com.bmsoft.analysis.zlfxjcjy.jcjyadopt.controller;

import com.bmsoft.analysis.common.controller.BaseController;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.springframework.beans.propertyeditors.CustomDateEditor;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.InitBinder;

public class JcjyBaseController extends BaseController {

  @InitBinder
  protected void initBinder(WebDataBinder binder) {
    binder.registerCustomEditor(
        Date.class, new CustomDateEditor(new SimpleDateFormat("yyyy-MM-dd"), true));
  }

}
