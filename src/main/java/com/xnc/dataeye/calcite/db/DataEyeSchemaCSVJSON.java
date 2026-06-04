package com.xnc.dataeye.calcite.db;

import com.xnc.dataeye.admin.controller.vo.DataSourceVo;
import com.xnc.dataeye.calcite.enums.DBType;
import com.xnc.dataeye.calcite.util.DataSourceUtil;
import org.apache.calcite.adapter.csv.CsvSchema;
import org.apache.calcite.adapter.csv.CsvTable;
import org.apache.calcite.adapter.jdbc.JdbcSchema;
import org.apache.calcite.schema.Schema;
import org.apache.calcite.schema.SchemaPlus;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.io.File;

/**
 * @description
 * @auth xuecx
 * @Version 1.0
 * @date 2023-01-25 15:39:55
 */
@Component
public class DataEyeSchemaCSVJSON implements DataEyeSchema{
    @Override
    public void addSchema(DataSourceVo dataSourceVo, SchemaPlus rootSchema) {
        CsvSchema csvSchema = new CsvSchema(new File(dataSourceVo.getUrl()), CsvTable.Flavor.FILTERABLE);
        rootSchema.add("csv", csvSchema);
    }

    @Override
    public Integer dbType() {
        return DBType.CSV_JSON.ordinal();
    }
}
