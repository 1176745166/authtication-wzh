package com.wzh.aspect;

import com.wzh.annotation.DataSource;
import com.wzh.config.DynamicDataSource;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

/**
 * @Auther: wzh
 * @Date: 2025/12/24
 * @Description: 多数据源切换切面
 * @version: 1.0
 */
@Aspect
@Order(1) // 值越小，优先级越高
@Component
public class DataSourceAspect {

    @Pointcut("@annotation(com.wzh.annotation.DataSource) || @within(com.wzh.annotation.DataSource)")
    public void dataSourcePointCut() {
    }

    @Before("dataSourcePointCut()")
    public void before( org.aspectj.lang.ProceedingJoinPoint point) {
        DataSource dataSource = getDataSource(point);
        if (dataSource != null) {
            DynamicDataSource.setDataSource(dataSource.value().name());
        }
    }

    /**
     * 获取需要切换的数据源
     */
    public DataSource getDataSource(org.aspectj.lang.ProceedingJoinPoint point) {
        // 先从方法上获取注解
        DataSource dataSource = point.getTarget().getClass().getMethod(point.getSignature().getName(),
                point.getSignature().getParameterTypes()).getAnnotation(DataSource.class);
        if (dataSource != null) {
            return dataSource;
        }

        // 再从类上获取注解
        dataSource = point.getTarget().getClass().getAnnotation(DataSource.class);
        if (dataSource != null) {
            return dataSource;
        }

        return null;
    }
}