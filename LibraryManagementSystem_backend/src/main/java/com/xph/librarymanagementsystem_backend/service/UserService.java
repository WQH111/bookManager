package com.xph.librarymanagementsystem_backend.service;

import com.xph.librarymanagementsystem_backend.dto.LoginDTO;
import com.xph.librarymanagementsystem_backend.vo.LoginVO;

/**
 * 用户Service接口
 * @author xph
 * @date 2024-01-01
 */
public interface UserService {
    
    /**
     * 用户登录
     * @param loginDTO 登录信息
     * @param loginIp 登录IP
     * @return 登录结果
     */
    LoginVO login(LoginDTO loginDTO, String loginIp);
}