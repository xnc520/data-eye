package com.xnc.dataeye.admin.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.xnc.dataeye.admin.controller.vo.MicroComponentParamVo;
import com.xnc.dataeye.admin.controller.vo.MicroComponentVo;
import com.xnc.dataeye.admin.controller.vo.MicroDataParamVo;
import com.xnc.dataeye.admin.controller.vo.MicroDataVo;
import com.xnc.dataeye.admin.dao.AppComponentMapper;
import com.xnc.dataeye.admin.dao.MicroComponentMapper;
import com.xnc.dataeye.admin.dao.MicroDataMapper;
import com.xnc.dataeye.admin.entity.MicroComponent;
import com.xnc.dataeye.admin.entity.MicroComponentExample;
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
public class MicroComponentService extends BaseService<MicroComponentVo, MicroComponentParamVo, MicroComponent, MicroComponentMapper> {
    private MicroDataService microDataService;
    private AppComponentMapper appComponentMapper;
    public MicroComponentService(MicroComponentMapper microComponentMapper,
                                 MicroDataService microDataService,
                                 AppComponentMapper appComponentMapper ) {
        super(microComponentMapper);
        this.microDataService = microDataService;
        this.appComponentMapper = appComponentMapper;
    }

    @Override
    public Page<MicroComponentVo> page(MicroComponentParamVo microComponentParamVo) {

        MicroComponentExample microComponentExample = new MicroComponentExample();
        MicroComponentExample.Criteria criteria = microComponentExample.createCriteria();
        criteria.andCreateUserIdEqualTo(AppContext.currentUserId());
        if (StringUtils.isNotBlank(microComponentParamVo.getName())) {
            criteria.andNameLike(microComponentParamVo.getName() + "%");
        }
        PageHelper.startPage(microComponentParamVo.getCurrentPage(), microComponentParamVo.getPageSize());
        PageInfo<MicroComponent> pageInfo = new PageInfo<>(mapper.selectByExample(microComponentExample));
        List<MicroComponentVo> collect = pageInfo.getList().stream().map(microComponent -> {
            MicroComponentVo microComponentVo = new MicroComponentVo();
            BeanUtils.copyProperties(microComponent, microComponentVo);
            microComponentVo.setMicroDataVo(microDataService.getById(microComponent.getMicroDataId()));
            return microComponentVo;
        }).collect(Collectors.toList());
        return new Page<>(microComponentParamVo.getCurrentPage(), microComponentParamVo.getPageSize(), collect,pageInfo.getTotal());
    }

    @Override
    public void delete(Integer id) {
        mapper.deleteByPrimaryKey(id);
    }

    @Override
    @Transactional
    public void save(MicroComponentVo microComponentVo) {
        MicroComponent microComponent = new MicroComponent();
        BeanUtils.copyProperties(microComponentVo, microComponent);
        microComponent.setCreateUserId(AppContext.currentUserId());
        microComponent.setCreateDate(new Date());
        mapper.insert(microComponent);
    }

    @Override
    public void update(Integer id, MicroComponentVo microComponentVo) {
        MicroComponent microComponent = mapper.selectByPrimaryKey(id);
        if(microComponent==null){
            throw new RuntimeException("数据不存在");
        }
        BeanUtils.copyProperties(microComponentVo, microComponent, "id","createDate","createUserId");
        microComponent.setUpdateDate(new Date());
        microComponent.setUpdateUserId(AppContext.currentUserId());
        mapper.updateByPrimaryKey(microComponent);
    }

    @Override
    public MicroComponentVo getById(Integer id) {
        MicroComponent microComponent = mapper.selectByPrimaryKey(id);
        if(microComponent==null){
            throw new RuntimeException("数据不存在");
        }
        MicroComponentVo microComponentVo = new MicroComponentVo();
        BeanUtils.copyProperties(microComponent, microComponentVo);
        microComponentVo.setMicroDataVo(microDataService.getById(microComponent.getMicroDataId()));
        return microComponentVo;
    }
}
