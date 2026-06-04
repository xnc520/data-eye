package com.xnc.dataeye.calcite.db;

/**
 * @description
 * @auth xuecx
 * @Version 1.0
 * @date 2023-01-27 21:41:21
 */
public interface DbDataFormat {
    String format(Object value);

    boolean dbDataType(Object value);
}
