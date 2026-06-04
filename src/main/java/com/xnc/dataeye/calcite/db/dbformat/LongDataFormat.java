package com.xnc.dataeye.calcite.db.dbformat;

import com.xnc.dataeye.calcite.db.DbDataFormat;
import org.springframework.stereotype.Component;

/**
 * @description
 * @auth xuecx
 * @Version 1.0
 * @date 2023-01-27 21:45:22
 */
@Component
public class LongDataFormat implements DbDataFormat {
    @Override
    public String format(Object value) {
        return value.toString();
    }

    @Override
    public boolean dbDataType(Object value) {
        if (value == null) {
            return false;
        }
        return value instanceof Long;
    }
}
