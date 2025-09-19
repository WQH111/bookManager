package com.xph.librarymanagementsystem_backend.service.impl;

import com.xph.librarymanagementsystem_backend.dto.LoginDTO;
import com.xph.librarymanagementsystem_backend.entity.User;
import com.xph.librarymanagementsystem_backend.exception.BusinessException;
import com.xph.librarymanagementsystem_backend.mapper.UserMapper;
import com.xph.librarymanagementsystem_backend.service.UserService;
import com.xph.librarymanagementsystem_backend.utils.JwtUtil;
import com.xph.librarymanagementsystem_backend.vo.LoginVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 用户Service实现类
 * @author xph
 * @date 2024-01-01
 */
@Slf4j
@Service
public class UserServiceImpl implements UserService {
    
    @Autowired
    private UserMapper userMapper;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Autowired
    private JwtUtil jwtUtil;
    
    @Override
    @Transactional
    public LoginVO login(LoginDTO loginDTO, String loginIp) {
        // 1. 根据用户名查询用户
        User user = userMapper.selectByUsername(loginDTO.getUsername());
        if (user == null) {
            log.warn("用户登录失败，用户名不存在：{}", loginDTO.getUsername());
            throw new BusinessException("用户名或密码错误");
        }
        
        // 2. 验证账户状态
        if (user.getStatus() != 1) {
            log.warn("用户登录失败，账户已禁用：{}", loginDTO.getUsername());
            throw new BusinessException("账户已被禁用，请联系管理员");
        }
        
        // 3. 验证密码
        if (!passwordEncoder.matches(loginDTO.getPassword(), user.getPassword())) {
            log.warn("用户登录失败，密码错误：{}", loginDTO.getUsername());
            throw new BusinessException("用户名或密码错误");
        }
        
        // 4. 生成Token
        String token = jwtUtil.generateToken(user.getUserId(), user.getUsername(), user.getUserType());
        
        // 5. 更新最后登录信息
        userMapper.updateLastLoginInfo(user.getUserId(), loginIp);
        
        // 6. 构建返回结果
        LoginVO loginVO = new LoginVO()
                .setToken(token)
                .setUserId(user.getUserId())
                .setUsername(user.getUsername())
                .setRealName(user.getRealName())
                .setUserType(user.getUserType())
                .setAvatar(user.getAvatar());
        
        log.info("用户登录成功：{}，IP：{}", user.getUsername(), loginIp);
        return loginVO;
    }
}