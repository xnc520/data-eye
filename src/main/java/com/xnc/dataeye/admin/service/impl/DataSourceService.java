package com.xnc.dataeye.admin.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.xnc.dataeye.admin.controller.vo.DataSourceParamVo;
import com.xnc.dataeye.admin.controller.vo.DataSourceVo;
import com.xnc.dataeye.admin.controller.vo.DsGroupParamVo;
import com.xnc.dataeye.admin.controller.vo.GroupVo;
import com.xnc.dataeye.admin.dao.DataSourceMapper;
import com.xnc.dataeye.admin.dao.DsGroupMapper;
import com.xnc.dataeye.admin.entity.DataSource;
import com.xnc.dataeye.admin.entity.DataSourceExample;
import com.xnc.dataeye.admin.entity.DsGroup;
import com.xnc.dataeye.admin.entity.DsGroupExample;
import com.xnc.dataeye.admin.service.BaseService;
import com.xnc.dataeye.calcite.util.CalciteUtil;
import com.xnc.dataeye.calcite.util.DataSourceUtil;
import com.xnc.dataeye.common.util.AppContext;
import com.xnc.dataeye.common.vo.Page;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.sql.SQLException;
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
public class DataSourceService extends BaseService<GroupVo, DsGroupParamVo, DsGroup, DsGroupMapper> {
    private DataSourceMapper dataSourceMapper;

    public DataSourceService(DsGroupMapper dsGroupMapper, DataSourceMapper dataSourceMapper) {
        super(dsGroupMapper);
        this.dataSourceMapper = dataSourceMapper;
    }


    @Override
    public Page<GroupVo> page(DsGroupParamVo dsGroupParamVo) {

        DsGroupExample dsGroupExample = new DsGroupExample();
        DsGroupExample.Criteria criteria = dsGroupExample.createCriteria();
        if (StringUtils.isNotBlank(dsGroupParamVo.getName())) {
            criteria.andNameLike(dsGroupParamVo.getName() + "%");
        }
        PageHelper.startPage(dsGroupParamVo.getCurrentPage(), dsGroupParamVo.getPageSize());
        PageInfo<DsGroup> pageInfo = new PageInfo<>(mapper.selectByExample(dsGroupExample));
        List<GroupVo> collect = pageInfo.getList().stream().map(group -> {
            GroupVo groupVo = new GroupVo();
            BeanUtils.copyProperties(group, groupVo);
            groupVo.setDataSourceVos(getDataSourceVo(group.getId()));
            return groupVo;
        }).collect(Collectors.toList());
        return new Page<>(dsGroupParamVo.getCurrentPage(), dsGroupParamVo.getPageSize(), collect,pageInfo.getTotal());
    }

    private List<DataSourceVo> getDataSourceVo(Integer groupId) {
        DataSourceExample dataSourceExample = new DataSourceExample();
        DataSourceExample.Criteria criteria = dataSourceExample.createCriteria();
        criteria.andGroupIdEqualTo(groupId);
        List<DataSource> dataSources = dataSourceMapper.selectByExample(dataSourceExample);
        List<DataSourceVo> dataSourceVos = dataSources.stream().map(dataSource -> {
            DataSourceVo dataSourceVo = new DataSourceVo();
            BeanUtils.copyProperties(dataSource, dataSourceVo);
            return dataSourceVo;
        }).collect(Collectors.toList());
        return dataSourceVos;
    }

    @Override
    public void delete(Integer id) {
        mapper.deleteByPrimaryKey(id);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void save(GroupVo groupVo) {
        DsGroup dsGroup = new DsGroup();
        BeanUtils.copyProperties(groupVo, dsGroup);
        dsGroup.setCreateUserId(AppContext.currentUserId());
        dsGroup.setCreateDate(new Date());
        mapper.insert(dsGroup);
        groupVo.setId(dsGroup.getId());
        saveDataSource(groupVo);
    }

    @Override
    public void update(Integer id, GroupVo groupVo)  {
        DsGroup dsGroup = mapper.selectByPrimaryKey(id);
        if (dsGroup == null) {
            throw new RuntimeException("数据不存在");
        }
        BeanUtils.copyProperties(groupVo, dsGroup, "id","createDate","createUserId");
        dsGroup.setUpdateDate(new Date());
        dsGroup.setUpdateUserId(AppContext.currentUserId());
        mapper.updateByPrimaryKey(dsGroup);
        DataSourceExample dataSourceExample = new DataSourceExample();
        DataSourceExample.Criteria criteria = dataSourceExample.createCriteria();
        criteria.andGroupIdEqualTo(dsGroup.getId());
        dataSourceMapper.deleteByExample(dataSourceExample);
        groupVo.setId(id);
        saveDataSource(groupVo);


    }

    private void saveDataSource(GroupVo groupVo)  {
        for (DataSourceVo dataSourceVo : groupVo.getDataSourceVos()) {
            DataSource dataSource = new DataSource();
            BeanUtils.copyProperties(dataSourceVo, dataSource);
            dataSource.setCreateUserId(AppContext.currentUserId());
            dataSource.setCreateDate(new Date());
            dataSource.setGroupId(groupVo.getId());
            dataSourceMapper.insert(dataSource);
            if(dataSource.getDbType().intValue()!=1) {
                DataSourceUtil.createDataSource(dataSourceVo.getUrl(),
                        dataSourceVo.getDbUserName(),
                        dataSourceVo.getDbUserPassword(),
                        dataSourceVo.getDbType());
            }

        }
        try {
            CalciteUtil.getConnection(groupVo.getId(), true);
        }catch (Exception e){
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public GroupVo getById(Integer id) {
        DsGroup dsGroup = mapper.selectByPrimaryKey(id);
        if (dsGroup == null) {
            throw new RuntimeException("数据不存在");
        }
        GroupVo groupVo = new GroupVo();
        BeanUtils.copyProperties(dsGroup, groupVo);
        groupVo.setDataSourceVos(getDataSourceVo(id));
        return groupVo;
    }
}
