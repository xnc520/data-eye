package com.xnc.dataeye.admin.controller;

import com.xnc.dataeye.admin.controller.vo.EyeConfigVo;
import com.xnc.dataeye.admin.controller.vo.MicroComponentParamVo;
import com.xnc.dataeye.admin.controller.vo.MicroComponentVo;
import com.xnc.dataeye.admin.controller.vo.MicroDataParamVo;
import com.xnc.dataeye.admin.controller.vo.MicroDataVo;
import com.xnc.dataeye.admin.service.impl.MicroComponentService;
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
@Api(value = "微组件管理", tags = "微组件管理")
@RestController
@RequestMapping("microComponent")
public class MicroComponentController {
    private MicroComponentService microComponentService;

    public MicroComponentController(MicroComponentService microComponentService) {
        this.microComponentService = microComponentService;
    }

    @PostMapping("/page")
    @ApiOperation(value = "分页查询组件")
    public ResultVo<Page<EyeConfigVo>> page(@Validated @RequestBody MicroComponentParamVo microComponentParamVo) {
        return ResultVo.ok(microComponentService.page(microComponentParamVo));
    }

    @PostMapping("/")
    @ApiOperation(value = "保存组件")
    public ResultVo<Void> save(@Validated @RequestBody MicroComponentVo componentVo) {
        microComponentService.save(componentVo);
        return ResultVo.ok("保存成功");
    }

    @PutMapping("/{id}")
    @ApiOperation(value = "更新组件")
    public ResultVo<Void> update(@PathVariable("id") Integer id,@Validated @RequestBody MicroComponentVo componentVo) {
        microComponentService.update(id, componentVo);
        return ResultVo.ok("更新成功");
    }

    @GetMapping("/{id}")
    @ApiOperation(value = "查询带个组件")
    public ResultVo<MicroComponentVo> getById(@PathVariable("id") Integer id) {
        return ResultVo.ok(microComponentService.getById(id));
    }
}
