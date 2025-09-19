package com.xph.librarymanagementsystem_backend.common;

import lombok.Data;
import java.io.Serializable;

/**
 * 统一响应结果类
 * @param <T> 响应数据类型
 * @author xph
 * @date 2024-01-01
 */
@Data
public class Result<T> implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    /** 响应码 */
    private Integer code;
    
    /** 响应消息 */
    private String message;
    
    /** 响应数据 */
    private T data;
    
    /** 时间戳 */
    private Long timestamp;
    
    /**
     * 构造函数
     */
    public Result() {
        this.timestamp = System.currentTimeMillis();
    }
    
    /**
     * 构造函数
     * @param code 响应码
     * @param message 响应消息
     */
    public Result(Integer code, String message) {
        this();
        this.code = code;
        this.message = message;
    }
    
    /**
     * 构造函数
     * @param code 响应码
     * @param message 响应消息
     * @param data 响应数据
     */
    public Result(Integer code, String message, T data) {
        this();
        this.code = code;
        this.message = message;
        this.data = data;
    }
    
    /**
     * 成功响应（无数据）
     * @return Result
     */
    public static Result<Void> success() {
        return new Result<>(200, "操作成功");
    }
    
    /**
     * 成功响应（自定义消息）
     * @param message 响应消息
     * @return Result
     */
    public static Result<Void> success(String message) {
        return new Result<>(200, message);
    }
    
    /**
     * 成功响应（带数据）
     * @param data 响应数据
     * @return Result
     */
    public static <T> Result<T> success(T data) {
        return new Result<>(200, "操作成功", data);
    }
    
    /**
     * 成功响应（带消息和数据）
     * @param message 响应消息
     * @param data 响应数据
     * @return Result
     */
    public static <T> Result<T> success(String message, T data) {
        return new Result<>(200, message, data);
    }
    
    /**
     * 失败响应
     * @param message 错误消息
     * @return Result
     */
    public static Result<Void> error(String message) {
        return new Result<>(500, message);
    }
    
    /**
     * 失败响应（自定义错误码）
     * @param code 错误码
     * @param message 错误消息
     * @return Result
     */
    public static Result<Void> error(Integer code, String message) {
        return new Result<>(code, message);
    }
    
    /**
     * 参数验证失败
     * @param message 错误消息
     * @return Result
     */
    public static Result<Void> validateFailed(String message) {
        return new Result<>(400, message);
    }
    
    /**
     * 未认证
     * @return Result
     */
    public static Result<Void> unauthorized() {
        return new Result<>(401, "未认证，请先登录");
    }
    
    /**
     * 未授权
     * @return Result
     */
    public static Result<Void> forbidden() {
        return new Result<>(403, "没有相关权限");
    }
}