package com.annotations;


import java.lang.annotation.*;

@Target({ ElementType.METHOD,ElementType.TYPE })
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface DS {
    // 数据源名称
    String value() default "";
}
