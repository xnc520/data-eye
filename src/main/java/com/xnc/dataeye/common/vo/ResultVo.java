package com.xnc.dataeye.common.vo;

/**
 * @description
 * @auth xuecx
 * @Version 1.0
 * @date 2023-01-19 22:59:03
 */
public class ResultVo<T> {
    private Integer code;
    private String message;
    private T data;

    public static ResultVo ok(Object data) {
        ResultVo resultVo = new ResultVo(data);
        return resultVo;
    }
    public static ResultVo ok(Integer code, String message) {
        ResultVo resultVo = new ResultVo(code,message);
        return resultVo;
    }
    public ResultVo(Integer code, String message, T data) {
        this.code = code;
        this.message = message;
        this.data = data;
    }

    public ResultVo(T data) {
        this.code = 1;
        this.message = null;
        this.data = data;
    }

    public ResultVo(Integer code, String message) {
        this.code = code;
        this.message = message;
        this.data = null;
    }

    public Integer getCode() {
        return code;
    }

    public void setCode(Integer code) {
        this.code = code;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }
}
