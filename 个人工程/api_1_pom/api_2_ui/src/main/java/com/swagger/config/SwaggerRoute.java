package com.swagger.config;

import com.jfinal.config.Routes;
import com.swagger.controller.SwaggerController;

/**
 * swagger 路由
 */
public class SwaggerRoute extends Routes {

    @Override
    public void config() {
        add("/swagger", SwaggerController.class, "swagger");
    }
}
