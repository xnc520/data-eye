package com.xnc.dataeye.admin.controller;

import com.github.xiaoymin.knife4j.annotations.ApiOperationSupport;
import com.xnc.dataeye.admin.controller.vo.EyeConfigParamVo;
import com.xnc.dataeye.admin.controller.vo.EyeConfigVo;
import com.xnc.dataeye.admin.service.BaseService;
import com.xnc.dataeye.common.vo.Page;
import com.xnc.dataeye.common.vo.ResultVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.sql.SQLException;
import java.util.List;

/**
 * @description
 * @auth xuecx
 * @Version 1.0
 * @date 2023-01-19 22:57:17
 */
@Api(value = "系统参数配置", tags = "系统参数配置")
@RestController
@RequestMapping("eyeConfig")
public class EyeConfigController {

    private BaseService eyeConfigService;

    public EyeConfigController(BaseService eyeConfigService) {
        this.eyeConfigService = eyeConfigService;
    }
    @ApiOperation(value = "分页查询配置")
    @PostMapping("/page")
    public ResultVo<Page<EyeConfigVo>> page(@Validated @RequestBody EyeConfigParamVo eyeConfigParamVo) {
        return ResultVo.ok(eyeConfigService.page(eyeConfigParamVo));
    }

    @PostMapping("/")
    @ApiOperation(value = "保存配置")
    public ResultVo<Void> save(@Validated @RequestBody EyeConfigVo eyeConfigVo) {
        eyeConfigService.save(eyeConfigVo);
        return ResultVo.ok("保存成功");
    }
    @ApiOperation(value = "更新单个配置")
    @PutMapping("/{id}")
    public ResultVo<Void> update(@PathVariable("id") Integer id, @Validated @RequestBody EyeConfigVo eyeConfigVo) throws SQLException {
        eyeConfigService.update(id, eyeConfigVo);
        return ResultVo.ok("更新成功");
    }

    @ApiOperation(value = "查询单个配置")
    @GetMapping("/{id}")
    public ResultVo<EyeConfigVo> getById(@PathVariable("id") Integer id) {
        return ResultVo.ok(eyeConfigService.getById(id));
    }
}
