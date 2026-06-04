package com.xnc.dataeye.admin.controller.vo;

import com.xnc.dataeye.calcite.sqlParse.dto.ConditionField;

import java.util.List;
import java.util.Map;

/**
 * @description
 * @author xuecx
 * @Version 1.0
 * @date 2023-01-26 17:04:20
 */
public class SqlResultVo {
    private List<Map<String, Object>> data;
    private List<String> columns;
    private String takeUpTime;
    private Integer total;
    private List<ConditionField> conditionFields;

    public List<ConditionField> getConditionFields() {
        return conditionFields;
    }

    public void setConditionFields(List<ConditionField> conditionFields) {
        this.conditionFields = conditionFields;
    }

    public String getTakeUpTime() {
        return takeUpTime;
    }

    public void setTakeUpTime(String takeUpTime) {
        this.takeUpTime = takeUpTime;
    }

    public Integer getTotal() {
        return total;
    }

    public void setTotal(Integer total) {
        this.total = total;
    }

    public List<Map<String, Object>> getData() {
        return data;
    }

    public void setData(List<Map<String, Object>> data) {
        this.data = data;
    }

    public List<String> getColumns() {
        return columns;
    }

    public void setColumns(List<String> columns) {
        this.columns = columns;
    }
}
