package com.xnc.dataeye.calcite.util;

import com.xnc.dataeye.admin.controller.vo.SqlResultVo;
import com.xnc.dataeye.calcite.db.DbDataFormat;
import com.xnc.dataeye.common.util.AppContext;

import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * @description
 * @auth xuecx
 * @Version 1.0
 * @date 2023-01-22 21:46:30
 */
public class ResultSetUtil {
    public static String resultString(ResultSet resultSet) throws SQLException {
        return resultString(resultSet, false);
    }

    public static String resultString(ResultSet resultSet, boolean printHeader) throws SQLException {
        List<List<Object>> resultList = resultList(resultSet, printHeader);
        return resultString(resultList);
    }

    public static List<List<Object>> resultList(ResultSet resultSet) throws SQLException {
        return resultList(resultSet, false);
    }

    public static String resultString(List<List<Object>> resultList) throws SQLException {
        StringBuilder builder = new StringBuilder();
        resultList.forEach(row -> {
            String rowStr = row.stream()
                    .map(columnValue -> columnValue + ", ")
                    .collect(Collectors.joining());
            rowStr = rowStr.substring(0, rowStr.lastIndexOf(", ")) + "\n";
            builder.append(rowStr);
        });
        return builder.toString();
    }

    public static List<List<Object>> resultList(ResultSet resultSet, boolean printHeader) throws SQLException {
        ArrayList<List<Object>> results = new ArrayList<>();
        final ResultSetMetaData metaData = resultSet.getMetaData();
        final int columnCount = metaData.getColumnCount();
        if (printHeader) {
            ArrayList<Object> header = new ArrayList<>();
            for (int i = 1; i <= columnCount; i++) {
                header.add(metaData.getColumnName(i));
            }
            results.add(header);
        }
        while (resultSet.next()) {
            ArrayList<Object> row = new ArrayList<>();
            for (int i = 1; i <= columnCount; i++) {
                row.add(resultSet.getObject(i));
            }
            results.add(row);
        }
        return results;
    }

    public static SqlResultVo resultListVo(ResultSet resultSet) throws SQLException {
        List<Map<String, Object>> results = new ArrayList<>();
        final ResultSetMetaData metaData = resultSet.getMetaData();
        final int columnCount = metaData.getColumnCount();
        List<String> columns = new ArrayList<>();
        for (int i = 1; i <= columnCount; i++) {
            columns.add(metaData.getColumnName(i));
        }
        while (resultSet.next()) {
            Map<String, Object> row = new HashMap<>();
            for (int i = 1; i <= columnCount; i++) {
                Object object = resultSet.getObject(i);
                Map<String, DbDataFormat> dataFormatMap = AppContext.getBeanOfType(DbDataFormat.class);
                Object finalObject = object;
                DbDataFormat dbDataFormat = dataFormatMap.values().stream().filter(bean -> bean.dbDataType(finalObject)).findFirst().orElse(null);
                if (dbDataFormat != null) {
                    object = dbDataFormat.format(object);
                }
                row.put(metaData.getColumnName(i), object);
            }
            results.add(row);
        }
        SqlResultVo sqlResultVo = new SqlResultVo();
        sqlResultVo.setColumns(columns);
        sqlResultVo.setData(results);
        return sqlResultVo;
    }
}
