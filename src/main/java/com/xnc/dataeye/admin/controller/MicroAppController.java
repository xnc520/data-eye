package com.xnc.dataeye.admin.controller;

import com.xnc.dataeye.admin.controller.vo.EyeConfigVo;
import com.xnc.dataeye.admin.controller.vo.MicroAppParamVo;
import com.xnc.dataeye.admin.controller.vo.MicroAppVo;
import com.xnc.dataeye.admin.controller.vo.MicroDataParamVo;
import com.xnc.dataeye.admin.controller.vo.MicroDataVo;
import com.xnc.dataeye.admin.service.impl.MicroAppService;
import com.xnc.dataeye.admin.service.impl.MicroDataService;
import com.xnc.dataeye.common.vo.Page;
import com.xnc.dataeye.common.vo.ResultVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @description
 * @auth xuecx
 * @Version 1.0
 * @date 2023-01-19 22:57:17
 */
@Api(value = "微应用管理", tags = "微应用管理")
@RestController
@RequestMapping("microApp")
public class MicroAppController {
    private MicroAppService microAppService;

    public MicroAppController(MicroAppService microAppService) {
        this.microAppService = microAppService;
    }

    @PostMapping("/page")
    @ApiOperation(value = "分页查询应用")
    public ResultVo<Page<EyeConfigVo>> page(@Validated @RequestBody MicroAppParamVo microAppParamVo) {
        return ResultVo.ok(microAppService.page(microAppParamVo));
    }

    @PostMapping("/")
    @ApiOperation(value = "保存应用")
    public ResultVo<Void> save(@Validated @RequestBody MicroAppVo microAppVo) {
        microAppService.save(microAppVo);
        return ResultVo.ok("保存成功");
    }

    @PutMapping("/{id}")
    @ApiOperation(value = "更新应用")
    public ResultVo<Void> update(@PathVariable("id") Integer id,@Validated @RequestBody MicroAppVo microAppVo) {
        microAppService.update(id, microAppVo);
        return ResultVo.ok("更新成功");
    }

    @GetMapping("/{id}")
    @ApiOperation(value = "查询单个应用")
    public ResultVo<MicroAppVo> getById(@PathVariable("id") Integer id) {
        return ResultVo.ok(microAppService.getById(id));
    }
}
