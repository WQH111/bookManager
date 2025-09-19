package com.xph.librarymanagementsystem_backend.mapper;

import com.xph.librarymanagementsystem_backend.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * 用户Mapper接口
 * @author xph
 * @date 2024-01-01
 */
@Mapper
public interface UserMapper {
    
    /**
     * 根据用户名查询用户
     * @param username 用户名
     * @return 用户信息
     */
    User selectByUsername(@Param("username") String username);
    
    /**
     * 根据用户ID查询用户
     * @param userId 用户ID
     * @return 用户信息
     */
    User selectById(@Param("userId") Long userId);
    
    /**
     * 更新最后登录信息
     * @param userId 用户ID
     * @param loginIp 登录IP
     * @return 影响行数
     */
    int updateLastLoginInfo(@Param("userId") Long userId, @Param("loginIp") String loginIp);
}