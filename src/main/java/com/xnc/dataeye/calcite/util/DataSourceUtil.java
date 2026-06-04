package com.xnc.dataeye.calcite.util;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import org.apache.tomcat.util.security.ConcurrentMessageDigest;
import org.apache.tomcat.util.security.MD5Encoder;

import javax.sql.DataSource;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * @description
 * @auth xuecx
 * @Version 1.0
 * @date 2023-01-24 15:15:29
 */
public class DataSourceUtil {
    private static Map<String, DataSource> dataSourceMap = new ConcurrentHashMap<>(32);

    public static DataSource getDataSource(String id) {
        return dataSourceMap.get(id);
    }

    public static DataSource createDataSource(String url, String name, String password, Integer dbType) {
        String keyStr = dbType + name + url;
        String encode = MD5Encoder.encode(ConcurrentMessageDigest.digestMD5(keyStr.getBytes()));
        DataSource dataSource = getDataSource(encode);
        if (dataSource != null) {
            return dataSource;
        }
        HikariConfig hikariConfig = new HikariConfig();
        hikariConfig.setUsername(name);
        hikariConfig.setJdbcUrl(url);
        hikariConfig.setPassword(password);
        hikariConfig.setMaximumPoolSize(10);
       // hikariConfig.setKeepaliveTime(10*60*1000);
        hikariConfig.setAutoCommit(false);
        HikariDataSource ds = new HikariDataSource(hikariConfig);
        dataSourceMap.put(encode,ds);
        return ds;
    }
}
