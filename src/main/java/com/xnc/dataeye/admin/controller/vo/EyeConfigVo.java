package com.xnc.dataeye.admin.controller.vo;

import com.xnc.dataeye.common.vo.BaseVo;

import java.util.Date;

/**
 * @description
 * @auth xuecx
 * @Version 1.0
 * @date 2023-01-20 21:23:14
 */
public class EyeConfigVo extends BaseVo {
    private String name;
    private String config;
    private String descText;
    private Integer enable;


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getConfig() {
        return config;
    }

    public void setConfig(String config) {
        this.config = config;
    }

    public String getDescText() {
        return descText;
    }

    public void setDescText(String descText) {
        this.descText = descText;
    }

    public Integer getEnable() {
        return enable;
    }

    public void setEnable(Integer enable) {
        this.enable = enable;
    }

}
