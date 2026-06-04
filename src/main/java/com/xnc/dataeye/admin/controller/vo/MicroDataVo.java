package com.xnc.dataeye.admin.controller.vo;

import com.xnc.dataeye.common.vo.BaseVo;

/**
 * @description
 * @auth xuecx
 * @Version 1.0
 * @date 2023-01-20 21:23:14
 */
public class MicroDataVo extends BaseVo {
    private String name;

    private GroupVo groupVo;

    private String conditionText;

    private String sqlText;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public GroupVo getGroupVo() {
        return groupVo;
    }

    public void setGroupVo(GroupVo groupVo) {
        this.groupVo = groupVo;
    }

    public String getConditionText() {
        return conditionText;
    }

    public void setConditionText(String conditionText) {
        this.conditionText = conditionText;
    }

    public String getSqlText() {
        return sqlText;
    }

    public void setSqlText(String sqlText) {
        this.sqlText = sqlText;
    }
}
