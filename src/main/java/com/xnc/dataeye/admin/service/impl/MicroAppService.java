package com.xnc.dataeye.admin.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.xnc.dataeye.admin.controller.vo.MicroAppParamVo;
import com.xnc.dataeye.admin.controller.vo.MicroAppVo;
import com.xnc.dataeye.admin.controller.vo.MicroComponentVo;
import com.xnc.dataeye.admin.dao.AppComponentMapper;
import com.xnc.dataeye.admin.dao.MicroAppMapper;
import com.xnc.dataeye.admin.entity.AppComponent;
import com.xnc.dataeye.admin.entity.AppComponentExample;
import com.xnc.dataeye.admin.entity.MicroApp;
import com.xnc.dataeye.admin.entity.MicroAppExample;
import com.xnc.dataeye.admin.service.BaseService;
import com.xnc.dataeye.common.util.AppContext;
import com.xnc.dataeye.common.vo.Page;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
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
public class MicroAppService extends BaseService<MicroAppVo, MicroAppParamVo, MicroApp, MicroAppMapper> {
    private AppComponentMapper appComponentMapper;
    private MicroComponentService microComponentService;

    public MicroAppService(MicroAppMapper microAppMapper,
                           AppComponentMapper appComponentMapper,
                           MicroComponentService microComponentService) {
        super(microAppMapper);
        this.appComponentMapper = appComponentMapper;
        this.microComponentService = microComponentService;
    }

    @Override
    public Page<MicroAppVo> page(MicroAppParamVo microAppParamVo) {

        MicroAppExample microAppExample = new MicroAppExample();
        MicroAppExample.Criteria criteria = microAppExample.createCriteria();
        criteria.andCreateUserIdEqualTo(AppContext.currentUserId());
        if (StringUtils.isNotBlank(microAppParamVo.getName())) {
            criteria.andNameLike(microAppParamVo.getName() + "%");
        }
        PageHelper.startPage(microAppParamVo.getCurrentPage(), microAppParamVo.getPageSize());
        PageInfo<MicroApp> pageInfo = new PageInfo<>(mapper.selectByExample(microAppExample));
        List<MicroAppVo> collect = pageInfo.getList().stream().map(microApp -> {
            MicroAppVo microAppVo = new MicroAppVo();
            BeanUtils.copyProperties(microApp, microAppVo);
            return microAppVo;
        }).collect(Collectors.toList());
        return new Page<>(microAppParamVo.getCurrentPage(), microAppParamVo.getPageSize(), collect,pageInfo.getTotal());


    }

    @Override
    public void delete(Integer id) {
        mapper.deleteByPrimaryKey(id);
        AppComponentExample appComponentExample = new AppComponentExample();
        AppComponentExample.Criteria criteria = appComponentExample.createCriteria();
        criteria.andAppIdEqualTo(id);
        appComponentMapper.deleteByExample(appComponentExample);
    }

    @Override
    @Transactional
    public void save(MicroAppVo microAppVo) {
        MicroApp microApp = new MicroApp();
        BeanUtils.copyProperties(microAppVo, microApp);
        microApp.setCreateUserId(AppContext.currentUserId());
        microApp.setCreateDate(new Date());
        mapper.insert(microApp);
        List<MicroComponentVo> componentVoList = microAppVo.getComponentVoList();
        saveAppComponent(microApp.getId(), componentVoList);
    }

    @Override
    public void update(Integer id, MicroAppVo microAppVo) {
        MicroApp microApp = mapper.selectByPrimaryKey(id);
        if(microApp==null){
            throw new RuntimeException("数据不存在");
        }
        BeanUtils.copyProperties(microAppVo, microApp, "id","createDate","createUserId");
        microApp.setUpdateDate(new Date());
        microApp.setUpdateUserId(AppContext.currentUserId());
        mapper.updateByPrimaryKey(microApp);
        AppComponentExample appComponentExample = new AppComponentExample();
        AppComponentExample.Criteria criteria = appComponentExample.createCriteria();
        criteria.andAppIdEqualTo(id);
        appComponentMapper.deleteByExample(appComponentExample);
        List<MicroComponentVo> componentVoList = microAppVo.getComponentVoList();
        saveAppComponent(id, componentVoList);
    }

    private void saveAppComponent(Integer appId, List<MicroComponentVo> componentVoList) {
        for (MicroComponentVo microComponentVo : componentVoList) {
            AppComponent appComponent = new AppComponent();
            appComponent.setAppId(appId);
            appComponent.setComId(microComponentVo.getId());
            appComponent.setCreateDate(new Date());
            appComponent.setCreateUserId(AppContext.currentUserId());
            appComponentMapper.insert(appComponent);
        }
    }

    @Override
    public MicroAppVo getById(Integer id) {
        MicroApp microApp = mapper.selectByPrimaryKey(id);
        if(microApp==null){
            throw new RuntimeException("数据不存在");
        }
        MicroAppVo microAppVo = new MicroAppVo();
        BeanUtils.copyProperties(microApp, microAppVo);
        AppComponentExample appComponentExample = new AppComponentExample();
        AppComponentExample.Criteria criteria = appComponentExample.createCriteria();
        criteria.andAppIdEqualTo(id);
        List<AppComponent> appComponents = appComponentMapper.selectByExample(appComponentExample);
        List<MicroComponentVo> ls = new ArrayList<>();
        for (AppComponent appComponent : appComponents) {
            ls.add(microComponentService.getById(appComponent.getComId()));
        }
        microAppVo.setComponentVoList(ls);
        return microAppVo;
    }
}
