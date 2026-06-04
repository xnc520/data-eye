package com.xnc.dataeye.common.vo;

import java.io.Serializable;
import java.util.List;

/**
 * @description
 * @auth xuecx
 * @Version 1.0
 * @date 2023-01-20 21:07:05
 */
public class Page<T> implements Serializable {
    private Integer currentPage = 1;
    private Integer pageSize = 10;
    private List<T> data;
    private Long total;
    public Page(){}
    public Page(Integer currentPage, Integer pageSize, List<T> data,Long total) {
        this.currentPage = currentPage;
        this.pageSize = pageSize;
        this.data = data;
        this.total = total;
    }

    public Long getTotal() {
        return total;
    }

    public void setTotal(Long total) {
        this.total = total;
    }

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

    public List<T> getData() {
        return data;
    }

    public void setData(List<T> data) {
        this.data = data;
    }
}
