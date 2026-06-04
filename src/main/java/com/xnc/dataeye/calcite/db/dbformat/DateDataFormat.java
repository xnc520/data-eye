package com.xnc.dataeye.calcite.db.dbformat;

import com.xnc.dataeye.calcite.db.DbDataFormat;
import org.springframework.stereotype.Component;

import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * @description
 * @auth xuecx
 * @Version 1.0
 * @date 2023-01-27 21:45:22
 */
@Component
public class DateDataFormat implements DbDataFormat {
    @Override
    public String format(Object value) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        return sdf.format(value);
    }

    @Override
    public boolean dbDataType(Object value) {
        if (value == null) {
            return false;
        }
        return value instanceof Date;
    }
}
