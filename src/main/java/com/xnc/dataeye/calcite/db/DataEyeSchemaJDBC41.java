package com.xnc.dataeye.calcite.db;

import com.xnc.dataeye.admin.controller.vo.DataSourceVo;
import com.xnc.dataeye.calcite.enums.DBType;
import com.xnc.dataeye.calcite.util.DataSourceUtil;
import org.apache.calcite.adapter.jdbc.JdbcSchema;
import org.apache.calcite.schema.Schema;
import org.apache.calcite.schema.SchemaPlus;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;

/**
 * @description
 * @auth xuecx
 * @Version 1.0
 * @date 2023-01-25 15:39:55
 */
@Component
public class DataEyeSchemaJDBC41 implements DataEyeSchema{
    @Override
    public void addSchema(DataSourceVo dataSourceVo, SchemaPlus rootSchema) {
        DataSource dataSource = DataSourceUtil.createDataSource(dataSourceVo.getUrl(),
                dataSourceVo.getDbUserName(), dataSourceVo.getDbUserPassword(),
                dataSourceVo.getDbType());
        // mysql schema, the sub schema for rootSchema, "test" is a schema in mysql
        //name ‘de’ is calcite schema
        Schema schema = JdbcSchema.create(rootSchema, dataSourceVo.getSchemaName(), dataSource, null, dataSourceVo.getSchemaName());
        rootSchema.add(dataSourceVo.getSchemaName(), schema);

    }

    @Override
    public Integer dbType() {
        return DBType.JDBC_41.ordinal();
    }
}
