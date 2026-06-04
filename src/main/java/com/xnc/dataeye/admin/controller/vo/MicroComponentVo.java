package com.xnc.dataeye.admin.controller.vo;

import com.xnc.dataeye.common.vo.BaseVo;

/**
 * @description
 * @auth xuecx
 * @Version 1.0
 * @date 2023-01-20 21:23:14
 */
public class MicroComponentVo extends BaseVo {
    private String name;
    private MicroDataVo microDataVo;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public MicroDataVo getMicroDataVo() {
        return microDataVo;
    }

    public void setMicroDataVo(MicroDataVo microDataVo) {
        this.microDataVo = microDataVo;
    }
}
