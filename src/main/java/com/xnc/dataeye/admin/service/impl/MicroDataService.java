package com.xnc.dataeye.admin.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.xnc.dataeye.admin.controller.vo.MicroAppParamVo;
import com.xnc.dataeye.admin.controller.vo.MicroAppVo;
import com.xnc.dataeye.admin.controller.vo.MicroDataParamVo;
import com.xnc.dataeye.admin.controller.vo.MicroDataVo;
import com.xnc.dataeye.admin.dao.MicroAppMapper;
import com.xnc.dataeye.admin.dao.MicroDataMapper;
import com.xnc.dataeye.admin.entity.MicroApp;
import com.xnc.dataeye.admin.entity.MicroAppExample;
import com.xnc.dataeye.admin.entity.MicroData;
import com.xnc.dataeye.admin.entity.MicroDataExample;
import com.xnc.dataeye.admin.service.BaseService;
import com.xnc.dataeye.common.util.AppContext;
import com.xnc.dataeye.common.vo.Page;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @description
 * @auth xuecx
 * @Version 1.0
 * @date 2023-01-20 21:27:21
 */
@Service
public class MicroDataService extends BaseService<MicroDataVo, MicroDataParamVo, MicroData, MicroDataMapper> {
    private DataSourceService dataSourceService;

    public MicroDataService(MicroDataMapper microDataMapper,
                            DataSourceService dataSourceService) {
        super(microDataMapper);
        this.dataSourceService = dataSourceService;
    }

    @Override
    public Page<MicroDataVo> page(MicroDataParamVo dataParamVo) {

        MicroDataExample dataExample = new MicroDataExample();
        MicroDataExample.Criteria criteria = dataExample.createCriteria();
        criteria.andCreateUserIdEqualTo(AppContext.currentUserId());
        if (StringUtils.isNotBlank(dataParamVo.getName())) {
            criteria.andNameLike(dataParamVo.getName() + "%");
        }
        PageHelper.startPage(dataParamVo.getCurrentPage(), dataParamVo.getPageSize());
        PageInfo<MicroData> pageInfo = new PageInfo<>(mapper.selectByExample(dataExample));
        List<MicroDataVo> collect = pageInfo.getList().stream().map(microData -> {
            MicroDataVo microDataVo = new MicroDataVo();
            BeanUtils.copyProperties(microData, microDataVo);
            return microDataVo;
        }).collect(Collectors.toList());
        return new Page<>(dataParamVo.getCurrentPage(), dataParamVo.getPageSize(), collect,pageInfo.getTotal());
    }

    @Override
    @Transactional
    public void save(MicroDataVo microDataVo) {
        MicroData microData = new MicroData();
        BeanUtils.copyProperties(microDataVo, microData);
        microData.setCreateUserId(AppContext.currentUserId());
        microData.setCreateDate(new Date());
        mapper.insert(microData);
    }

    @Override
    public void update(Integer id, MicroDataVo microDataVo) {
        MicroData microData = mapper.selectByPrimaryKey(id);
        if (microData == null) {
            throw new RuntimeException("数据不存在");
        }
        BeanUtils.copyProperties(microDataVo, microData, "id","createDate","createUserId");
        microData.setUpdateDate(new Date());
        microData.setUpdateUserId(AppContext.currentUserId());
        mapper.updateByPrimaryKey(microData);
    }

    @Override
    public MicroDataVo getById(Integer id) {
        MicroData microData = mapper.selectByPrimaryKey(id);
        if (microData == null) {
            throw new RuntimeException("数据不存在");
        }
        MicroDataVo microDataVo = new MicroDataVo();
        BeanUtils.copyProperties(microData, microDataVo);
        microDataVo.setGroupVo(dataSourceService.getById(microData.getDataSourceId()));
        return microDataVo;
    }

    @Override
    public void delete(Integer id) {
        mapper.deleteByPrimaryKey(id);
    }
}
