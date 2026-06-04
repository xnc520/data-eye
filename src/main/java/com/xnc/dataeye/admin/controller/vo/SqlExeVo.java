package com.xnc.dataeye.admin.controller.vo;

/**
 * @description
 * @auth xuecx
 * @Version 1.0
 * @date 2023-01-24 16:33:03
 */
public class SqlExeVo {
    String sqlText;
    Integer dataSourceId;

    public String getSqlText() {
        return sqlText;
    }

    public void setSqlText(String sqlText) {
        this.sqlText = sqlText;
    }

    public Integer getDataSourceId() {
        return dataSourceId;
    }

    public void setDataSourceId(Integer dataSourceId) {
        this.dataSourceId = dataSourceId;
    }
}
