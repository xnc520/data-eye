package com.xnc.dataeye.admin.controller.vo;

import com.xnc.dataeye.common.vo.BaseVo;

import java.util.List;

/**
 * @description
 * @auth xuecx
 * @Version 1.0
 * @date 2023-01-20 21:23:14
 */
public class MicroAppVo extends BaseVo {
    private String name;
    private Integer appType;
    private String appUrl;
    private Integer pid;
    private List<MicroComponentVo> componentVoList;

    public List<MicroComponentVo> getComponentVoList() {
        return componentVoList;
    }

    public void setComponentVoList(List<MicroComponentVo> componentVoList) {
        this.componentVoList = componentVoList;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getAppType() {
        return appType;
    }

    public void setAppType(Integer appType) {
        this.appType = appType;
    }

    public String getAppUrl() {
        return appUrl;
    }

    public void setAppUrl(String appUrl) {
        this.appUrl = appUrl;
    }

    public Integer getPid() {
        return pid;
    }

    public void setPid(Integer pid) {
        this.pid = pid;
    }
}
