package com.xnc.dataeye.calcite.sqlParse.parse;

import com.xnc.dataeye.calcite.sqlParse.NodeParse;
import com.xnc.dataeye.calcite.sqlParse.dto.SelectField;
import org.apache.calcite.sql.SqlNode;
import org.apache.calcite.sql.SqlNodeList;
import org.apache.calcite.sql.SqlOrderBy;
import org.apache.calcite.sql.SqlSelect;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

/**
 * @author xuecx
 * @description
 * @Version 1.0
 * @date 2023-02-18 21:39:53
 */
@Component
public class SelectParse implements NodeParse {
    @Override
    public List<SelectField> handler(SqlNode node) {
        if(node instanceof SqlOrderBy){
            node = ((SqlOrderBy) node).query;
        }
        SqlSelect sqlSelect = (SqlSelect) node;
        //SELECT的字段信息
        SqlNodeList selectList = sqlSelect.getSelectList();
        //字段信息
        List<SelectField> ls = new ArrayList<>();
        selectList.getList().forEach(nd -> {
            ls.add(handlerField(nd));
        });
        return ls;
    }
}
