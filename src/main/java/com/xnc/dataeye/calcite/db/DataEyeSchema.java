package com.xnc.dataeye.calcite.db;

import com.xnc.dataeye.admin.controller.vo.DataSourceVo;
import org.apache.calcite.schema.Schema;
import org.apache.calcite.schema.SchemaPlus;

/**
 * @description
 * @auth xuecx
 * @Version 1.0
 * @date 2023-01-25 15:34:21
 */
public interface DataEyeSchema {
    /**
     *
     * @param dataSourceVo
     * @param rootSchema
     * @return
     */
    void addSchema(DataSourceVo dataSourceVo, SchemaPlus rootSchema);

    /**
     * dbType
     * @return
     */
    Integer dbType();
}
