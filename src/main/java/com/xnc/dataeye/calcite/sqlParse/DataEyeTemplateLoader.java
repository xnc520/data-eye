package com.xnc.dataeye.calcite.sqlParse;

import freemarker.cache.StringTemplateLoader;
import freemarker.cache.TemplateLoader;

import java.io.Reader;
import java.io.StringReader;
import java.util.HashMap;
import java.util.Map;

/**
 * @author xuecx
 * @description
 * @Version 1.0
 * @date 2023-02-18 20:59:18
 */
public class DataEyeTemplateLoader implements TemplateLoader {
    private final Map templates = new HashMap();

    public DataEyeTemplateLoader() {
    }

    public void putTemplate(String name, String templateSource) {
        this.putTemplate(name, templateSource, System.currentTimeMillis());
    }

    public void putTemplate(String name, String templateSource, long lastModified) {
        this.templates.put(name, new DataEyeTemplateLoader.StringTemplateSource(name, templateSource, lastModified));
    }

    public void closeTemplateSource(Object templateSource) {
    }

    public void removeTemplate(String key){
        this.templates.remove(key);
    }

    public Object findTemplateSource(String name) {
        return this.templates.get(name);
    }

    public long getLastModified(Object templateSource) {
        return ((DataEyeTemplateLoader.StringTemplateSource)templateSource).lastModified;
    }

    public Reader getReader(Object templateSource, String encoding) {
        return new StringReader(((DataEyeTemplateLoader.StringTemplateSource)templateSource).source);
    }

    private static class StringTemplateSource {
        private final String name;
        private final String source;
        private final long lastModified;

        StringTemplateSource(String name, String source, long lastModified) {
            if (name == null) {
                throw new IllegalArgumentException("name == null");
            } else if (source == null) {
                throw new IllegalArgumentException("source == null");
            } else if (lastModified < -1L) {
                throw new IllegalArgumentException("lastModified < -1L");
            } else {
                this.name = name;
                this.source = source;
                this.lastModified = lastModified;
            }
        }

        public boolean equals(Object obj) {
            return obj instanceof DataEyeTemplateLoader.StringTemplateSource ? this.name.equals(((DataEyeTemplateLoader.StringTemplateSource)obj).name) : false;
        }

        public int hashCode() {
            return this.name.hashCode();
        }
    }
}
