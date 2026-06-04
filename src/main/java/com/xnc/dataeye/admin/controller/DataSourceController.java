package com.xnc.dataeye.admin.controller;

import com.xnc.dataeye.admin.controller.vo.DataSourceParamVo;
import com.xnc.dataeye.admin.controller.vo.DataSourceVo;
import com.xnc.dataeye.admin.controller.vo.DsGroupParamVo;
import com.xnc.dataeye.admin.controller.vo.EyeConfigParamVo;
import com.xnc.dataeye.admin.controller.vo.EyeConfigVo;
import com.xnc.dataeye.admin.controller.vo.GroupVo;
import com.xnc.dataeye.admin.controller.vo.SchemaVo;
import com.xnc.dataeye.admin.dao.DataSourceMapper;
import com.xnc.dataeye.admin.service.impl.DataSourceService;
import com.xnc.dataeye.calcite.util.CalciteUtil;
import com.xnc.dataeye.common.vo.Page;
import com.xnc.dataeye.common.vo.ResultVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.apache.calcite.jdbc.CalciteConnection;
import org.apache.calcite.schema.SchemaPlus;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/**
 * @description
 * @auth xuecx
 * @Version 1.0
 * @date 2023-01-19 22:57:17
 */

@Api(value = "数据源管理", tags = "数据源管理")
@RestController
@RequestMapping("dataSource")
public class DataSourceController {
    private static Logger logger = LoggerFactory.getLogger(DataSourceController.class);
    private DataSourceService dataSourceService;

    public DataSourceController(DataSourceService dataSourceService) {
        this.dataSourceService = dataSourceService;
    }

    @PostMapping("/page")
    @ApiOperation(value = "分页查询数据源信息")
    public ResultVo<Page<GroupVo>> page(@Validated @RequestBody DsGroupParamVo dsGroupParamVo) {
        return ResultVo.ok(dataSourceService.page(dsGroupParamVo));
    }

    @PostMapping("/")
    @ApiOperation(value = "保存单个数据源信息")
    public ResultVo<Void> save(@Validated @RequestBody GroupVo groupVo) {
        dataSourceService.save(groupVo);
        return ResultVo.ok("保存成功");
    }

    @PutMapping("/{id}")
    @ApiOperation(value = "更新单个数据源信息")
    public ResultVo<Void> update(@PathVariable("id") Integer id, @Validated @RequestBody GroupVo groupVo) {
        dataSourceService.update(id, groupVo);
        return ResultVo.ok("更新成功");
    }

    @GetMapping("/{id}")
    @ApiOperation(value = "查询单个数据源信息")
    public ResultVo<GroupVo> getById(@PathVariable("id") Integer id) {
        return ResultVo.ok(dataSourceService.getById(id));
    }

    @GetMapping("/schema/{id}")
    @ApiOperation(value = "获取数据源中的Schema信息")
    public ResultVo<List<SchemaVo>> schemaInfo(@PathVariable("id") Integer id) throws SQLException {
        CalciteConnection connection = CalciteUtil.getConnection(id, false);
        SchemaPlus rootSchema = connection.getRootSchema();
        Set<String> subSchemaNames = rootSchema.getSubSchemaNames();
        List<SchemaVo> schemaVos = new ArrayList<>();
        for (String schemaName : subSchemaNames) {
            SchemaVo schemaVo = new SchemaVo();
            schemaVo.setSchemaName(schemaName);
            SchemaPlus subSchema = rootSchema.getSubSchema(schemaName);
            schemaVo.setTableNames(new ArrayList<>(subSchema.getTableNames()));
            schemaVos.add(schemaVo);
        }
        return ResultVo.ok(schemaVos);
    }
}
