package com.xnc.dataeye.calcite.demo;

import com.xnc.dataeye.calcite.util.ResultSetUtil;
import com.zaxxer.hikari.HikariDataSource;
import org.apache.calcite.adapter.jdbc.JdbcSchema;
import org.apache.calcite.jdbc.CalciteConnection;
import org.apache.calcite.schema.Schema;
import org.apache.calcite.schema.SchemaPlus;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Properties;

/**
 * @description
 * @auth xuecx
 * @Version 1.0
 * @date 2023-01-23 18:04:53
 */
public class MysqlDemo {
    public static void main(String[] args) throws SQLException {
        //保证环境中有mysql驱动，无需手动加载
       // Class.forName("com.mysql.jdbc.Driver");

        Properties info = new Properties();
        info.setProperty("caseSensitive", "false");
        // SqlParserImpl can analysis sql dialect for sql parse
        info.setProperty("parserFactory","org.apache.calcite.sql.parser.impl.SqlParserImpl#FACTORY");
        Connection connection = DriverManager.getConnection("jdbc:calcite:", info);
        CalciteConnection calciteConnection = connection.unwrap(CalciteConnection.class);
        System.out.println(calciteConnection.getProperties());
        SchemaPlus rootSchema = calciteConnection.getRootSchema();
        HikariDataSource dataSource = new HikariDataSource();
        dataSource.setJdbcUrl("jdbc:mysql://localhost:3306/dataeye");
        dataSource.setUsername("root");
        dataSource.setPassword("xue881120");
        // mysql schema, the sub schema for rootSchema, "test" is a schema in mysql
        //name ‘de’ is calcite schema
        Schema schema = JdbcSchema.create(rootSchema, "de", dataSource, null, "dataeye");
        rootSchema.add("de", schema);
        String sql = "select * from de.eye_config";
        Statement statement = calciteConnection.createStatement();
        ResultSet resultSet = statement.executeQuery(sql);
        // 6.遍历打印查询结果集
        System.out.println(ResultSetUtil.resultString(resultSet));
    }
}
