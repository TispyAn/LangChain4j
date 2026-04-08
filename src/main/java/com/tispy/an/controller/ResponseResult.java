package com.tispy.an.controller;

import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * This is Description
 *
 * @author Tipsy Ann_
 * @date: 2025/2/24 15:36
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ResponseResult<R> {

    public static int SUCCESS = 200;
    public static int ERROR = 500;
    public static int NOT_FOUND = 404;
    public static int UNAUTHORIZED = 401;
    public static int REDIRECT = 302;

    /**
     * 响应码
     */
    private int code;

    /**
     * 信息
     */
    private String message;

    /**
     * 数据
     */
    private R data;

    public ResponseResult() {}

    public ResponseResult(int code, String message) {
        this.code = code;
        this.message = message;
    }

    public ResponseResult(int code, String message, R data) {
        this.code = code;
        this.message = message;
        this.data = data;
    }

    public static ResponseResult<Void> success() {
        return success(null);
    }

    public static ResponseResult<Void> error() {
        return error(null);
    }

    public static ResponseResult<Void> unauthorized() {
        return unauthorized(null);
    }

    public static <R> ResponseResult<R> success(R data) {
        return new ResponseResult<>(SUCCESS, "success", data);
    }

    public static ResponseResult<Void> success(String message) {
        return new ResponseResult<>(SUCCESS, message, null);
    }

    public static <R> ResponseResult<R> success(R data, String message) {
        return new ResponseResult<>(SUCCESS, message, data);
    }

    public static <R> ResponseResult<R> error(R data) {
        return new ResponseResult<>(ERROR, "error", data);
    }

    public static ResponseResult<Void> error(String message) {
        return new ResponseResult<>(ERROR, message, null);
    }

    public static <R> ResponseResult<R> error(R data, String message) {
        return new ResponseResult<>(ERROR, message, data);
    }

    public static <R> ResponseResult<R> unauthorized(R data) {
        return new ResponseResult<>(UNAUTHORIZED, "unauthorized", data);
    }

    public ResponseResult<R> code(int code) {
        this.code = code;
        return this;
    }

    public ResponseResult<R> message(String message) {
        this.message = message;
        return this;
    }

    public int getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }

    public R getData() {
        return data;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setData(R data) {
        this.data = data;
    }
}
