package com.xnc.dataeye.admin.service;

import com.xnc.dataeye.admin.controller.vo.EyeConfigVo;
import com.xnc.dataeye.common.vo.BasePageParam;
import com.xnc.dataeye.common.vo.BaseVo;
import com.xnc.dataeye.common.vo.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

import java.sql.SQLException;

/**
 * @description
 * @auth xuecx
 * @Version 1.0
 * @date 2023-01-21 18:50:15
 */
public abstract class BaseService<V extends BaseVo, VP extends BasePageParam, P, M> {
    public M mapper;
    public BaseService(M mapper){
        this.mapper = mapper;
    }
    @Transactional
    public abstract void save(V v);
    @Transactional
    public abstract void update(Integer id, V v) ;

    @Transactional
    public abstract V getById(Integer id);

    public abstract Page<V> page(VP param);
    @Transactional
    public abstract void delete(Integer id);

}
