package com.bmsoft.analysis.common.aspect;

import com.bmsoft.analysis.common.annotations.TargetDataSource;
import com.bmsoft.analysis.common.config.DynamicDataSourceHolder;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.lang.reflect.Method;

@Aspect
@Component
// 优先级, 1标识最先执行
@Order(1)
public class DataSourceAspect {

    private final String DEFAULT_DATA_SOURCE = "datasourcegjtjfx";

    @Pointcut("(execution(public * com.bmsoft.analysis.*.mapper.*.*(..)))")
    public void dataSourcePoint() {
    }

    @Before("dataSourcePoint()")
    public void before(JoinPoint joinPoint) {
        Object target = joinPoint.getTarget();
        MethodSignature methodSignature = (MethodSignature) joinPoint.getSignature();
        // 执行方法名
        String methodName = methodSignature.getName();
        // 方法参数
        Class[] parameterTypes = methodSignature.getParameterTypes();
        try {
            // 获取方法, 直接getClass获取对象可能为代理对象
//            Method method = target.getClass().getInterfaces()[0].getMethod(methodName, parameterTypes);
            Method method = target.getClass().getInterfaces()[0].getMethod(methodName, parameterTypes);
            
            // 添加默认数据源
            String dataSource = DEFAULT_DATA_SOURCE;
            if (null != method && method.isAnnotationPresent(TargetDataSource.class)) {
                TargetDataSource targetDataSource = method.getAnnotation(TargetDataSource.class);
                dataSource = targetDataSource.value();
            }
            // 此处添加线程对应的数据源到上下文
            // 在AbstractRoutingDataSource子类中拿到数据源, 加载后进行配置
            DynamicDataSourceHolder.setDataSource(dataSource);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    /**
     * 清除数据源, 方法执行完成后, 清除数据源
     */
    @After("dataSourcePoint()")
    public void after(JoinPoint joinPoint) {
        DynamicDataSourceHolder.clear();
    }


}