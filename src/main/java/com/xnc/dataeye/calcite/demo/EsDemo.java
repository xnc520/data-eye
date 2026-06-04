package com.xnc.dataeye.calcite.demo;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.xnc.dataeye.calcite.util.ResultSetUtil;
import org.apache.calcite.adapter.elasticsearch.ElasticsearchSchema;
import org.apache.calcite.jdbc.CalciteConnection;
import org.apache.calcite.schema.SchemaPlus;
import org.apache.http.HttpHost;
import org.elasticsearch.client.RestClient;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;
import java.util.Properties;

/**
 * @author xuecx
 * @description
 * @Version 1.0
 * @date 2023-02-24 23:03:00
 */
public class EsDemo {
    public static void main(String[] args) throws SQLException, IOException {
        RestClient restClient = RestClient
                .builder(new HttpHost("192.168.37.128", 9200))
                .build();
        ElasticsearchSchema esSchema = new ElasticsearchSchema(restClient, new ObjectMapper(), "products");
        Properties info = new Properties();
        info.setProperty("caseSensitive", "false");
        // 建立连接
        Connection connection = DriverManager.getConnection("jdbc:calcite:", info);
        // 取得Calcite连接
        CalciteConnection calciteConnection = connection.unwrap(CalciteConnection.class);
        // 取得RootScheam RootSchema是所有Schema的父Schema
        SchemaPlus rootSchema = calciteConnection.getRootSchema();
        // 添加schema
        rootSchema.add("es", esSchema);
        connection.setSchema("es");
        // 编写SQL
        String sql = "select * from products";
        Statement statement = connection.createStatement();
        ResultSet resultSet = statement.executeQuery(sql);
        List<List<Object>> lists = ResultSetUtil.resultList(resultSet);
        System.out.println(lists);
        resultSet.close();
        statement.close();
        connection.close();
        restClient.close();
    }
}
