package com.xnc.dataeye.common.exception;

import com.xnc.dataeye.common.vo.ResultVo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * @description
 * @auth xuecx
 * @Version 1.0
 * @date 2023-01-20 10:50:04
 */

@ControllerAdvice
@ResponseBody
public class GlobalExceptionHandler {
    private Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(Exception.class)
    @ResponseBody
    public ResultVo exceptionHandler(HttpServletRequest request,
                                     HttpServletResponse response,
                                     Exception e) {
        logger.error("系统错误",e);
        return ResultVo.ok(-1, e.getMessage());
    }
}
