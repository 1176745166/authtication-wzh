package com.wzh.annotation;

import com.wzh.config.DataSourceType;

import java.lang.annotation.*;

/**
 * @Auther: wzh
 * @Date: 2025/12/24
 * @Description: 多数据源注解
 * @version: 1.0
 */
@Target({ElementType.METHOD, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface DataSource {
    /**
     * 切换数据源名称
     */
    DataSourceType value() default DataSourceType.SYS;
}