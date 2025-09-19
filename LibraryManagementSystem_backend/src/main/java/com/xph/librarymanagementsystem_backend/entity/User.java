package com.xph.librarymanagementsystem_backend.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 用户实体类
 * @author xph
 * @date 2024-01-01
 */
@Data
public class User implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    /** 用户ID */
    private Long userId;
    
    /** 用户名 */
    private String username;
    
    /** 密码（加密后） */
    @JsonIgnore  // 序列化时忽略密码
    private String password;
    
    /** 真实姓名 */
    private String realName;
    
    /** 性别（0-未知 1-男 2-女） */
    private Integer gender;
    
    /** 年龄 */
    private Integer age;
    
    /** 手机号 */
    private String phone;
    
    /** 邮箱 */
    private String email;
    
    /** 身份证号 */
    private String idCard;
    
    /** 用户类型（1-系统管理员 2-图书管理员 3-读者） */
    private Integer userType;
    
    /** 读者类别（1-学生 2-教师 3-职工 4-外来人员） */
    private Integer readerType;
    
    /** 学号/工号 */
    private String userCode;
    
    /** 所属部门/班级 */
    private String department;
    
    /** 用户头像 */
    private String avatar;
    
    /** 账户状态（0-禁用 1-正常） */
    private Integer status;
    
    /** 最大借阅数量 */
    private Integer maxBorrowNum;
    
    /** 当前借阅数量 */
    private Integer currentBorrowNum;
    
    /** 违规次数 */
    private Integer violationCount;
    
    /** 欠款金额 */
    private Double fineAmount;
    
    /** 最后登录时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date lastLoginTime;
    
    /** 最后登录IP */
    private String lastLoginIp;
    
    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;
    
    /** 更新时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date updateTime;
    
    /** 备注 */
    private String remark;
}