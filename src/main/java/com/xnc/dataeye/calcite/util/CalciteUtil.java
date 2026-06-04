package com.xnc.dataeye.calcite.util;

import com.xnc.dataeye.admin.controller.MicroDataController;
import com.xnc.dataeye.admin.controller.vo.DataSourceVo;
import com.xnc.dataeye.admin.controller.vo.GroupVo;
import com.xnc.dataeye.admin.service.impl.DataSourceService;
import com.xnc.dataeye.calcite.db.DataEyeSchema;
import com.xnc.dataeye.common.util.AppContext;
import io.swagger.models.auth.In;
import org.apache.calcite.adapter.csv.CsvSchema;
import org.apache.calcite.adapter.csv.CsvTable;
import org.apache.calcite.adapter.jdbc.JdbcSchema;
import org.apache.calcite.jdbc.CalciteConnection;
import org.apache.calcite.schema.Schema;
import org.apache.calcite.schema.SchemaPlus;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.sql.DataSource;
import java.io.File;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;

/**
 * @author xuecx
 * @description
 * @Version 1.0
 * @date 2023-01-24 15:58:37
 */
public class CalciteUtil {
    private static Logger logger = LoggerFactory.getLogger(MicroDataController.class);
    private static Map<Integer, CalciteConnection> connectionMap = new ConcurrentHashMap<>(1024);

    public static CalciteConnection getConnection(Integer groupId, Boolean reBuild) throws SQLException {
        CalciteConnection ccConnection = connectionMap.get(groupId);
        if (ccConnection != null && !reBuild) {
            return ccConnection;
        } else {
            DataSourceService dataSourceService = AppContext.getBean(DataSourceService.class);
            GroupVo groupVo = dataSourceService.getById(groupId);
            Properties info = new Properties();
            info.setProperty("caseSensitive", "false");
            info.setProperty("lex", "JAVA");
            //druidFetch 在执行SELECT查询时，Druid适配器一次应获取10000行。
            info.setProperty("druidFetch", "10000");
            info.setProperty("remarks", "true");
            // SqlParserImpl can analysis sql dialect for sql parse
            info.setProperty("parserFactory", "org.apache.calcite.sql.parser.impl.SqlParserImpl#FACTORY");
            Connection connection = DriverManager.getConnection("jdbc:calcite:", info);
            CalciteConnection calciteConnection = connection.unwrap(CalciteConnection.class);
            logger.info(String.valueOf(calciteConnection.getProperties()));
            SchemaPlus rootSchema = calciteConnection.getRootSchema();
            for (DataSourceVo dataSourceVo : groupVo.getDataSourceVos()) {
                Map<String, DataEyeSchema> beanMap = AppContext.getBeanOfType(DataEyeSchema.class);
                DataEyeSchema dataEyeSchema = beanMap.values().stream()
                        .filter(bean -> bean.dbType()==dataSourceVo.getDbType().intValue())
                        .findFirst().orElse(null);
                if(dataEyeSchema==null){
                    continue;
                }
                dataEyeSchema.addSchema(dataSourceVo,rootSchema);
            }
            connection.setSchema(groupVo.getDefaultSchema());
            connectionMap.put(groupId, calciteConnection);
            return calciteConnection;
        }
    }
}
