package com.xnc.dataeye.calcite.sqlParse.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author xuecx
 * @description
 * @Version 1.0
 * @date 2023-02-18 22:08:20
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DynamicSql {
    private String sql;
    private List<SelectField> selects;
    private List<ConditionField> conditionFields;
}
