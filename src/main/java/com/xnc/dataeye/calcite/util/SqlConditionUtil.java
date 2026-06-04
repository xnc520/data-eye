package com.xnc.dataeye.calcite.util;


import com.xnc.dataeye.calcite.sqlParse.DataEyeTemplateLoader;
import com.xnc.dataeye.calcite.sqlParse.FreeMarkFactory;
import freemarker.cache.StringTemplateLoader;
import freemarker.template.Configuration;
import freemarker.template.Template;
import freemarker.template.TemplateException;

import java.io.IOException;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * @author Hello
 * @description
 * @auth xuecx
 * @Version 1.0
 * @date 2023-02-14 08:56:33
 */
public class SqlConditionUtil {
    public static void main(String[] args) throws IOException, TemplateException {
        Configuration cfg = new Configuration();
        StringTemplateLoader stl = new StringTemplateLoader();
        //String sql ="select * from where 1=1 <#if id!=''> and id='${id}' </#if>";
        String sql ="select\n" +
                "  *\n" +
                "from\n" +
                "  v5.cap_form_definition where 1=1\n" +
                "  <#if name!''=='员工'>\n" +
                "  and name='员工培训申请档案'\n" +
                "  </#if> limit 10 ";
        stl.putTemplate("test",sql);
        cfg.setTemplateLoader(stl);
        Template template = cfg.getTemplate("test");
        Map<String,String> map = new HashMap<>(16);
       // map.put("name","123");
        StringWriter sw = new StringWriter();
        template.process(map,sw);
        System.out.println(sw);
        System.out.println( FreeMarkFactory.getInstance().sqlParse(sql, map));
        String pattern = "\\$\\{[^}(?!{)]*\\}";
        Pattern p = Pattern.compile(pattern);
        Matcher m = p.matcher(sql);
        List<String> vars = new ArrayList<>();
        while(m.find()){
            // ${}和 里面的内容
            String var = m.group(0)
                    .replace("{","")
                    .replace("}","")
                    .replace("$","");
            vars.add(var);
        }
        System.out.println(vars);

    }
}
