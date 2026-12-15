package com.bmsoft.analysis.zlfxjcjy.common.handler;


import com.alibaba.fastjson.JSONObject;
import com.bmsoft.analysis.common.model.BasicResponse;
import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.BindingResult;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;

@ResponseBody
@Slf4j
@ControllerAdvice(value = "com.bmsoft.analysis.zlfxjcjy.jcjyadopt")
public class QualAnalyExceptionHandler {

  @ExceptionHandler(MethodArgumentNotValidException.class)
  public BasicResponse validationBodyException(MethodArgumentNotValidException exp) {
    log.error(exp.toString());
    BindingResult res = exp.getBindingResult();
    StringBuilder resMeg = new StringBuilder();
    resMeg.append("当前参数异常：");
    if (res.hasErrors()) {
      log.error("当前请求入参为：{}", JSONObject.toJSONString(res.getTarget()));
      List<ObjectError> errors = res.getAllErrors();
      for (ObjectError e : errors) {
        String name = e.getObjectName();
        String message = e.getDefaultMessage();
        resMeg.append(message).append("。");
        log.error("error ObjectName:{},error Message:{}", name, message);
      }
    }

    return BasicResponse.builder().reCode(1).reMsg(resMeg.toString()).build();
  }


  @ExceptionHandler(HttpMessageNotReadableException.class)
  public BasicResponse dateMethodException(HttpMessageNotReadableException exp) {
    String res = exp.getMessage();
    log.error(res);
    String resMeg = "当前参数异常：" + res;
    return BasicResponse.builder().reCode(1).reMsg(resMeg).build();
  }

}
