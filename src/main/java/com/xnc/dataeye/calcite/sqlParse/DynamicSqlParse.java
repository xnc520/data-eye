package com.xnc.dataeye.calcite.sqlParse;

import com.xnc.dataeye.calcite.sqlParse.dto.ConditionField;
import com.xnc.dataeye.calcite.sqlParse.dto.DynamicSql;
import com.xnc.dataeye.calcite.sqlParse.dto.SelectField;
import com.xnc.dataeye.calcite.sqlParse.parse.SelectParse;
import org.apache.calcite.sql.SqlNode;
import org.apache.calcite.sql.parser.SqlParser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * @author xuecx
 * @description
 * @Version 1.0
 * @date 2023-02-18 22:07:20
 */
@Service
public class DynamicSqlParse {
    @Autowired
    private SelectParse selectParse;
    String pattern = "\\$\\{[^}(?!{)]*\\}";
    Pattern p = Pattern.compile(pattern);

    public DynamicSql sqlParse(String sql, Map<String, String> map) {
        Matcher m = p.matcher(sql);
        List<ConditionField> vars = new ArrayList<>();
        while (m.find()) {
            String var = m.group(0)
                    .replace("{", "")
                    .replace("}", "")
                    .replace("$", "");
            ConditionField conditionField = new ConditionField();
            conditionField.setCode(var);
            vars.add(conditionField);
        }
        for (ConditionField var : vars) {
            if(map==null){
                map = new HashMap<>(16);
            }
            map.put(var.getCode(),"");
        }
        String s = FreeMarkFactory.getInstance().sqlParse(sql, map);
        try {
            SqlParser sqlParser = SqlParser.create(s, SqlParser.Config.DEFAULT);
            SqlNode sqlNode = sqlParser.parseQuery();
            List<SelectField> selectFields = selectParse.handler(sqlNode);
            return DynamicSql.builder().sql(s).conditionFields(vars).selects(selectFields).build();
        } catch (Exception e) {
            throw new RuntimeException("sql解析异常" + s, e);
        }
    }
}
