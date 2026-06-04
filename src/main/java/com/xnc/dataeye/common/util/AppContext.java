package com.xnc.dataeye.common.util;

import com.xnc.dataeye.common.entity.User;
import org.springframework.beans.BeansException;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * @description
 * @auth xuecx
 * @Version 1.0
 * @date 2023-01-21 20:10:34
 */
@Component
public class AppContext implements ApplicationContextAware {
    private static ApplicationContext applicationContext;
    @Override
    public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
        this.applicationContext = applicationContext;
    }
    public static <T> T getBean(Class clazz){
       return (T) applicationContext.getBean(clazz);
    }
    public static <T> Map<String, T> getBeanOfType(Class<T> clazz){
        return applicationContext.getBeansOfType(clazz);
    }
    public static User getCurrentUser(){
        //todo shiro
        return new User();
    }
    public static Integer currentUserId(){
        //todo
        return 1;
    }

}
