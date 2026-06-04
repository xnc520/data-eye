package com.xnc.dataeye.calcite.sqlParse;

import freemarker.cache.StringTemplateLoader;
import freemarker.template.Configuration;
import freemarker.template.Template;
import freemarker.template.TemplateException;

import java.io.IOException;
import java.io.StringWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * @author xuecx
 * @description
 * @Version 1.0
 * @date 2023-02-18 20:43:19
 */
public class FreeMarkFactory {
    private static Configuration cfg = new Configuration();
    private static DataEyeTemplateLoader stl = new DataEyeTemplateLoader();
    private static volatile FreeMarkFactory factory;
    private final static String IF = "<#if";

    private FreeMarkFactory() {

    }

    public static FreeMarkFactory getInstance() {
        if (factory == null) {
            synchronized (FreeMarkFactory.class) {
                if (factory == null) {
                    factory = new FreeMarkFactory();
                    cfg.setTemplateLoader(stl);
                }
            }
        }
        return factory;
    }

    public String sqlParse(String sql, Map<String, String> params) {
        if (!sql.contains(IF)) {
            return sql;
        }
        String key = UUID.randomUUID().toString();
        stl.putTemplate(key, sql);
        try {
            Template template = cfg.getTemplate(key);
            StringWriter sw = new StringWriter();
            template.process(params, sw);
            return sw.toString();
        } catch (IOException | TemplateException e) {
            throw new RuntimeException("Sql解析异常:" + sql, e);
        } finally {
            stl.removeTemplate(key);
        }
    }
}
