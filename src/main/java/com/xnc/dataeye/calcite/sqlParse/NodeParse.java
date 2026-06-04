package com.xnc.dataeye.calcite.sqlParse;

import com.xnc.dataeye.calcite.sqlParse.dto.SelectField;
import org.apache.calcite.sql.SqlBasicCall;
import org.apache.calcite.sql.SqlIdentifier;
import org.apache.calcite.sql.SqlKind;
import org.apache.calcite.sql.SqlNode;

import java.util.List;

/**
 * @author xuecx
 * @description
 * @Version 1.0
 * @date 2023-02-18 20:38:39
 */
public interface NodeParse {
    /**
     * sql节点处理
     *
     * @param node
     * @return
     */
    Object handler(SqlNode node);

    /**
     * 解析sql字段
     *
     * @param field 字段节点
     * @param asNode 结果
     * @return
     */

    default SelectField handlerField(SqlNode field) {
        SqlKind kind = field.getKind();
        switch (kind) {
            case AS:
                List<SqlNode> operandList1 = ((SqlBasicCall) field).getOperandList();
                SqlNode leftNode = operandList1.get(0);
                SqlNode rightNode = operandList1.get(1);
                return SelectField.builder().code(leftNode.toString()).showName(rightNode.toString()).build();
            case IDENTIFIER:
                //表示当前为子节点
                SqlIdentifier sqlIdentifier = (SqlIdentifier) field;
                return SelectField.builder().code(sqlIdentifier.toString()).showName(sqlIdentifier.toString()).build();
            default:
                return null;
        }
    }
}
