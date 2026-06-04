package com.xnc.dataeye.admin.controller.vo;

import com.xnc.dataeye.admin.entity.DataSource;
import com.xnc.dataeye.common.vo.BaseVo;

import java.util.List;

/**
 * @description
 * @auth xuecx
 * @Version 1.0
 * @date 2023-01-24 23:37:20
 */
public class GroupVo extends BaseVo {
    private String name;
    private String defaultSchema;

    private List<DataSourceVo> dataSourceVos;

    public String getDefaultSchema() {
        return defaultSchema;
    }

    public void setDefaultSchema(String defaultSchema) {
        this.defaultSchema = defaultSchema;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<DataSourceVo> getDataSourceVos() {
        return dataSourceVos;
    }

    public void setDataSourceVos(List<DataSourceVo> dataSourceVos) {
        this.dataSourceVos = dataSourceVos;
    }
}
