package com.xnc.dataeye.common.vo;

/**
 * @description
 * @auth xuecx
 * @Version 1.0
 * @date 2023-01-20 21:10:57
 */
public class BasePageParam extends BaseVo {
    private Integer currentPage = 1;
    private Integer pageSize = 10;

    public Integer getCurrentPage() {
        return currentPage;
    }

    public void setCurrentPage(Integer currentPage) {
        this.currentPage = currentPage;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
    }
}
