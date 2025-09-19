package com.xph.librarymanagementsystem_backend.vo;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 登录响应VO
 * @author xph
 * @date 2024-01-01
 */
@Data
@Accessors(chain = true)
public class LoginVO {
    
    /** Token */
    private String token;
    
    /** 用户ID */
    private Long userId;
    
    /** 用户名 */
    private String username;
    
    /** 真实姓名 */
    private String realName;
    
    /** 用户类型（1-系统管理员 2-图书管理员 3-读者） */
    private Integer userType;
    
    /** 用户头像 */
    private String avatar;
}