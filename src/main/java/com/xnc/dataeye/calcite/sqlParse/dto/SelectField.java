package com.xnc.dataeye.calcite.sqlParse.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author xuecx
 * @description
 * @Version 1.0
 * @date 2023-02-18 21:51:27
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SelectField{
    private String code;
    private String showName;
}
