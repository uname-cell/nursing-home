package com.ykhyyy.springboottemplate.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.ykhyyy.springboottemplate.domain.dto.*;
import com.ykhyyy.springboottemplate.domain.vo.LoginVO;
import com.ykhyyy.springboottemplate.domain.vo.UserVO;

/**
 * 用户服务接口
 */
public interface UserService {

    /**
     * 用户登录
     */
    LoginVO login(LoginDTO dto);

    /**
     * 用户注册
     */
    void register(RegisterDTO dto);

    /**
     * 获取当前用户信息
     */
    UserVO getCurrentUser();

    /**
     * 修改密码
     */
    void updatePassword(PasswordDTO dto);

    /**
     * 更新用户信息
     */
    void updateUser(UserDTO dto);
    /**
     * 校长更新用户信息
     */
    void editUser(UserDTO dto);
    /**
     * 分页查询用户
     */
    IPage<UserVO> pageList(UserQueryDTO dto);

    /**
     * 根据ID获取用户
     */
    UserVO getById(Long id);

    /**
     * 新增用户
     */
    void add(UserDTO dto);

    /**
     * 删除用户
     */
    void delete(Long id);

    /**
     * 更新用户状态
     */
    void updateStatus(Long id, Integer status);
}
