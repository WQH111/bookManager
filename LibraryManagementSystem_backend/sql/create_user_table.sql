-- 创建图书馆管理系统数据库
CREATE DATABASE IF NOT EXISTS library_db DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;

USE library_db;

-- 用户表
DROP TABLE IF EXISTS sys_user;
CREATE TABLE sys_user (
    user_id BIGINT NOT NULL AUTO_INCREMENT COMMENT '用户ID',
    username VARCHAR(50) NOT NULL COMMENT '用户名',
    password VARCHAR(100) NOT NULL COMMENT '密码（加密后）',
    real_name VARCHAR(50) NOT NULL COMMENT '真实姓名',
    gender TINYINT DEFAULT 0 COMMENT '性别（0-未知 1-男 2-女）',
    age INT DEFAULT NULL COMMENT '年龄',
    phone VARCHAR(20) DEFAULT NULL COMMENT '手机号',
    email VARCHAR(100) DEFAULT NULL COMMENT '邮箱',
    id_card VARCHAR(20) DEFAULT NULL COMMENT '身份证号',
    user_type TINYINT NOT NULL DEFAULT 3 COMMENT '用户类型（1-系统管理员 2-图书管理员 3-读者）',
    reader_type TINYINT DEFAULT NULL COMMENT '读者类别（1-学生 2-教师 3-职工 4-外来人员）',
    user_code VARCHAR(50) DEFAULT NULL COMMENT '学号/工号',
    department VARCHAR(100) DEFAULT NULL COMMENT '所属部门/班级',
    avatar VARCHAR(255) DEFAULT NULL COMMENT '用户头像',
    status TINYINT NOT NULL DEFAULT 1 COMMENT '账户状态（0-禁用 1-正常）',
    max_borrow_num INT DEFAULT 5 COMMENT '最大借阅数量',
    current_borrow_num INT DEFAULT 0 COMMENT '当前借阅数量',
    violation_count INT DEFAULT 0 COMMENT '违规次数',
    fine_amount DECIMAL(10,2) DEFAULT 0.00 COMMENT '欠款金额',
    last_login_time DATETIME DEFAULT NULL COMMENT '最后登录时间',
    last_login_ip VARCHAR(50) DEFAULT NULL COMMENT '最后登录IP',
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    remark VARCHAR(500) DEFAULT NULL COMMENT '备注',
    PRIMARY KEY (user_id),
    UNIQUE KEY uk_username (username),
    KEY idx_user_type (user_type),
    KEY idx_status (status),
    KEY idx_create_time (create_time)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- 插入初始管理员账号
-- 默认密码为 admin123（这里使用BCrypt加密后的密码）
INSERT INTO sys_user (username, password, real_name, user_type, status) VALUES 
('admin', '$2a$10$7JB720yubVSZvUI0rEqK/.VqGOZTH.ulu33dHOiBE8ByOhJIrdAu2', '系统管理员', 1, 1),
('librarian', '$2a$10$7JB720yubVSZvUI0rEqK/.VqGOZTH.ulu33dHOiBE8ByOhJIrdAu2', '图书管理员', 2, 1),
('reader', '$2a$10$7JB720yubVSZvUI0rEqK/.VqGOZTH.ulu33dHOiBE8ByOhJIrdAu2', '测试读者', 3, 1);

-- 注意：上面的密码 '$2a$10$7JB720yubVSZvUI0rEqK/.VqGOZTH.ulu33dHOiBE8ByOhJIrdAu2' 
-- 对应的明文密码是 '123456'
-- 在实际使用时，请修改默认密码