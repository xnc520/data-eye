package com.xnc.dataeye.admin.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.xnc.dataeye.admin.controller.vo.EyeConfigParamVo;
import com.xnc.dataeye.admin.controller.vo.EyeConfigVo;
import com.xnc.dataeye.admin.dao.EyeConfigMapper;
import com.xnc.dataeye.admin.entity.EyeConfig;
import com.xnc.dataeye.admin.entity.EyeConfigExample;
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
public class EyeConfigService extends BaseService<EyeConfigVo, EyeConfigParamVo, EyeConfig, EyeConfigMapper> {

    public EyeConfigService(EyeConfigMapper eyeConfigMapper) {
        super(eyeConfigMapper);
    }

    @Override
    public Page<EyeConfigVo> page(EyeConfigParamVo eyeConfigParamVo) {

        EyeConfigExample eyeConfigExample = new EyeConfigExample();
        EyeConfigExample.Criteria criteria = eyeConfigExample.createCriteria();
        if (StringUtils.isNotBlank(eyeConfigParamVo.getName())) {
            criteria.andNameLike(eyeConfigParamVo.getName() + "%");
        }
        PageHelper.startPage(eyeConfigParamVo.getCurrentPage(), eyeConfigParamVo.getPageSize());
        PageInfo<EyeConfig> pageInfo = new PageInfo<>(mapper.selectByExample(eyeConfigExample));
        List<EyeConfigVo> collect = pageInfo.getList().stream().map(eyeConfig -> {
            EyeConfigVo eyeConfigVo = new EyeConfigVo();
            BeanUtils.copyProperties(eyeConfig, eyeConfigVo);
            return eyeConfigVo;
        }).collect(Collectors.toList());
        return new Page<>(eyeConfigParamVo.getCurrentPage(), eyeConfigParamVo.getPageSize(), collect,pageInfo.getTotal());


    }

    @Override
    public void delete(Integer id) {
        mapper.deleteByPrimaryKey(id);
    }

    @Override
    @Transactional
    public void save(EyeConfigVo eyeConfigVo) {
        EyeConfig eyeConfig = new EyeConfig();
        BeanUtils.copyProperties(eyeConfigVo, eyeConfig);
        eyeConfig.setCreateUserId(AppContext.currentUserId());
        eyeConfig.setCreateDate(new Date());
        mapper.insert(eyeConfig);
    }

    @Override
    public void update(Integer id, EyeConfigVo eyeConfigVo) {
        EyeConfig eyeConfig = mapper.selectByPrimaryKey(id);
        if(eyeConfig==null){
            throw new RuntimeException("数据不存在");
        }
        BeanUtils.copyProperties(eyeConfigVo, eyeConfig, "id","createDate","createUserId");
        eyeConfig.setUpdateDate(new Date());
        eyeConfig.setUpdateUserId(AppContext.currentUserId());
        mapper.updateByPrimaryKey(eyeConfig);

    }

    @Override
    @Transactional
    public EyeConfigVo getById(Integer id) {
        EyeConfig eyeConfig = mapper.selectByPrimaryKey(id);
        if(eyeConfig==null){
            throw new RuntimeException("数据不存在");
        }
        EyeConfigVo eyeConfigVo = new EyeConfigVo();
        BeanUtils.copyProperties(eyeConfig, eyeConfigVo);
        return eyeConfigVo;
    }
}
