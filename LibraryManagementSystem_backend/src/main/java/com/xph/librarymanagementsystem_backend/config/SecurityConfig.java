package com.xph.librarymanagementsystem_backend.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

/**
 * Spring Security配置类
 * @author xph
 * @date 2024-01-01
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig extends WebSecurityConfigurerAdapter {
    
    /**
     * 密码加密器
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
    
    @Override
    protected void configure(HttpSecurity http) throws Exception {
        http
            // 禁用CSRF（因为使用JWT，不需要CSRF防护）
            .csrf().disable()
            // 禁用session
            .sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS)
            .and()
            // 配置权限
            .authorizeRequests()
            // 登录接口允许匿名访问
            .antMatchers("/api/auth/login", "/api/auth/register").permitAll()
            // druid监控页面
            .antMatchers("/druid/**").permitAll()
            // 其他请求暂时全部放行（后续会添加JWT认证）
            .anyRequest().permitAll()
            .and()
            // 禁用表单登录
            .formLogin().disable()
            // 禁用httpBasic
            .httpBasic().disable();
    }
}