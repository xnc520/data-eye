package com.xnc.dataeye.admin.controller;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.xnc.dataeye.admin.controller.vo.EyeConfigVo;
import com.xnc.dataeye.admin.controller.vo.MicroDataParamVo;
import com.xnc.dataeye.admin.controller.vo.MicroDataVo;
import com.xnc.dataeye.admin.controller.vo.SqlExeVo;
import com.xnc.dataeye.admin.controller.vo.SqlResultVo;
import com.xnc.dataeye.admin.service.impl.MicroDataService;
import com.xnc.dataeye.calcite.sqlParse.DynamicSqlParse;
import com.xnc.dataeye.calcite.sqlParse.NodeParse;
import com.xnc.dataeye.calcite.sqlParse.dto.DynamicSql;
import com.xnc.dataeye.calcite.util.CalciteUtil;
import com.xnc.dataeye.calcite.util.DataSourceUtil;
import com.xnc.dataeye.calcite.util.ResultSetUtil;
import com.xnc.dataeye.common.vo.Page;
import com.xnc.dataeye.common.vo.ResultVo;
import com.zaxxer.hikari.HikariDataSource;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.apache.calcite.adapter.jdbc.JdbcSchema;
import org.apache.calcite.jdbc.CalciteConnection;
import org.apache.calcite.schema.Schema;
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
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;

/**
 * @description
 * @auth xuecx
 * @Version 1.0
 * @date 2023-01-19 22:57:17
 */
@Api(value = "微数据管理", tags = "微数据管理")
@RestController
@RequestMapping("microData")
public class MicroDataController {
    private Logger logger = LoggerFactory.getLogger(MicroDataController.class);
    private MicroDataService microDataService;
    private DynamicSqlParse dynamicSqlParse;
    public MicroDataController(MicroDataService microDataService,DynamicSqlParse dynamicSqlParse) {
        this.microDataService = microDataService;
        this.dynamicSqlParse =  dynamicSqlParse;
    }

    @PostMapping("/page")
    @ApiOperation(value = "分页查询微数据")
    public ResultVo<Page<EyeConfigVo>> page(@Validated @RequestBody MicroDataParamVo microDataParamVo) {
        return ResultVo.ok(microDataService.page(microDataParamVo));
    }

    @PostMapping("/")
    @ApiOperation(value = "保存微数据")
    public ResultVo<Void> save(@Validated @RequestBody MicroDataVo microDataVo) {
        microDataService.save(microDataVo);
        return ResultVo.ok("保存成功");
    }

    @PutMapping("/{id}")
    @ApiOperation(value = "更新微数据")
    public ResultVo<Void> update(@PathVariable("id") Integer id, @Validated @RequestBody MicroDataVo microDataVo) {
        microDataService.update(id, microDataVo);
        return ResultVo.ok("更新成功");
    }

    @GetMapping("/{id}")
    @ApiOperation(value = "查询单个微数据")
    public ResultVo<MicroDataVo> getById(@PathVariable("id") Integer id) {
        return ResultVo.ok(microDataService.getById(id));
    }

    @PostMapping("/execute")
    @ApiOperation(value = "执行sql")
    public ResultVo<SqlResultVo> execute(@Validated @RequestBody SqlExeVo sqlExeVo) throws SQLException {
        CalciteConnection calciteConnection = CalciteUtil.getConnection(sqlExeVo.getDataSourceId(), false);
        String sqlText = sqlExeVo.getSqlText();
        String lowerSqlText = sqlText.toLowerCase();
        if (!lowerSqlText.contains("limit")) {
            sqlText = sqlText + " limit 10 ";
        }
        Statement statement = calciteConnection.createStatement();
        long start = System.currentTimeMillis();
        try {
            DynamicSql sqlParse = dynamicSqlParse.sqlParse(sqlText, new HashMap<>(16));
            ResultSet resultSet = statement.executeQuery(sqlParse.getSql());
            SqlResultVo sqlResultVo = ResultSetUtil.resultListVo(resultSet);
            sqlResultVo.setTotal(sqlResultVo.getData().size());
            sqlResultVo.setConditionFields(sqlParse.getConditionFields());
            long time = System.currentTimeMillis() - start;
            if (time >= 1000) {
                double t = time / 1000.0;
                DecimalFormat decimalFormat = new DecimalFormat(".000");
                sqlResultVo.setTakeUpTime("耗时:" + decimalFormat.format(t) + "s");
            } else {
                sqlResultVo.setTakeUpTime("耗时:" + time + "ms");
            }
            return ResultVo.ok(sqlResultVo);
        } catch (Exception e) {
            logger.error("",e);
            throw new RuntimeException(e.getMessage());
        }finally {
            statement.close();
            //不需要关闭，缓存中只有一个
           // calciteConnection.close();
        }

    }

}
