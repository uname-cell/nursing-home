package com.ykhyyy.springboottemplate.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ykhyyy.springboottemplate.domain.dto.*;
import com.ykhyyy.springboottemplate.domain.entity.Repair;
import com.ykhyyy.springboottemplate.domain.entity.User;
import com.ykhyyy.springboottemplate.domain.vo.LoginVO;
import com.ykhyyy.springboottemplate.domain.vo.UserVO;
import com.ykhyyy.springboottemplate.exception.BusinessException;
import com.ykhyyy.springboottemplate.mapper.RepairMapper;
import com.ykhyyy.springboottemplate.mapper.UserMapper;
import com.ykhyyy.springboottemplate.service.UserService;
import com.ykhyyy.springboottemplate.utils.JwtUtils;
import com.ykhyyy.springboottemplate.utils.UserContext;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

/**
 * 用户服务实现
 */
@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private RepairMapper repairMapper;

    @Override
    public LoginVO login(LoginDTO dto) {
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(User::getUsername, dto.getUsername());
        User user = userMapper.selectOne(wrapper);
        if (user == null) {
            throw new BusinessException("用户名不存在");
        }
        if (!user.getPassword().equals(dto.getPassword())) {
            throw new BusinessException("密码错误");
        }
        if (user.getStatus() == 0) {
            throw new BusinessException("账号已被禁用");
        }
        LoginVO vo = new LoginVO();
        BeanUtils.copyProperties(user, vo);
        vo.setRoleText(getRoleText(user.getRole()));
        vo.setToken(JwtUtils.generateToken(user.getId(), user.getUsername(), user.getRole()));
        return vo;
    }

    @Override
    public void register(RegisterDTO dto) {
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(User::getUsername, dto.getUsername());
        if (userMapper.selectCount(wrapper) > 0) {
            throw new BusinessException("用户名已存在");
        }
        User user = new User();
        BeanUtils.copyProperties(dto, user);
        user.setStatus(1);
        userMapper.insert(user);
    }

    @Override
    public UserVO getCurrentUser() {
        Long userId = UserContext.getCurrentUserId();
        User user = userMapper.selectById(userId);
        if (user == null) {
            throw new BusinessException("用户不存在");
        }
        return convertToVO(user);
    }

    @Override
    public void updatePassword(PasswordDTO dto) {
        Long userId = UserContext.getCurrentUserId();
        User user = userMapper.selectById(userId);
        if (!user.getPassword().equals(dto.getOldPassword())) {
            throw new BusinessException("原密码错误");
        }
        user.setPassword(dto.getNewPassword());
        userMapper.updateById(user);
    }

    @Override
    public void updateUser(UserDTO dto) {
        //Long userId = UserContext.getCurrentUserId();
        User user = userMapper.selectById(dto.getId());
        if (StringUtils.hasText(dto.getNickname())) {
            user.setNickname(dto.getNickname());
        }
        if (StringUtils.hasText(dto.getAvatar())) {
            user.setAvatar(dto.getAvatar());
        }
        if (StringUtils.hasText(dto.getPhone())) {
            user.setPhone(dto.getPhone());
        }
        if (StringUtils.hasText(dto.getRole())) {
            user.setRole(dto.getRole());
        }
        if (StringUtils.hasText(dto.getPassword())) {
            user.setPassword(dto.getPassword());
        }
        userMapper.updateById(user);
    }


    // ... existing code ...

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void editUser(UserDTO dto) {
        // 参数校验
        if (dto == null) {
            throw new BusinessException("请求参数不能为空");
        }

        if (dto.getId() == null) {
            throw new BusinessException("用户ID不能为空");
        }

        User user = userMapper.selectById(dto.getId());
        if (user == null) {
            throw new BusinessException("用户不存在，ID: " + dto.getId());
        }

        // 如果修改了用户名，检查是否重复
        if (StringUtils.hasText(dto.getUsername()) && !dto.getUsername().equals(user.getUsername())) {
            LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
            wrapper.eq(User::getUsername, dto.getUsername());
            if (userMapper.selectCount(wrapper) > 0) {
                throw new BusinessException("用户名已存在");
            }
            user.setUsername(dto.getUsername());
        }

        // 更新其他字段（只更新传入的非空字段）
        if (StringUtils.hasText(dto.getNickname())) {
            user.setNickname(dto.getNickname());
        }
        if (StringUtils.hasText(dto.getAvatar())) {
            user.setAvatar(dto.getAvatar());
        }
        if (StringUtils.hasText(dto.getPhone())) {
            user.setPhone(dto.getPhone());
        }
        if (StringUtils.hasText(dto.getRole())) {
            user.setRole(dto.getRole());
        }
        if (StringUtils.hasText(dto.getPassword())) {
            user.setPassword(dto.getPassword());
        }
        if (dto.getStatus() != null) {
            user.setStatus(dto.getStatus());
        }

        userMapper.updateById(user);
    }



    @Override
    public IPage<UserVO> pageList(UserQueryDTO dto) {
        Page<User> page = new Page<>(dto.getPageNum(), dto.getPageSize());
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(dto.getKeyword())) {
            wrapper.and(w -> w.like(User::getUsername, dto.getKeyword())
                    .or().like(User::getNickname, dto.getKeyword())
                    .or().like(User::getPhone, dto.getKeyword()));
        }
        if (StringUtils.hasText(dto.getRole())) {
            wrapper.eq(User::getRole, dto.getRole());
        }
        if (dto.getStatus() != null) {
            wrapper.eq(User::getStatus, dto.getStatus());
        }
        wrapper.orderByDesc(User::getCreateTime);
        IPage<User> userPage = userMapper.selectPage(page, wrapper);
        return userPage.convert(this::convertToVO);
    }

    @Override
    public UserVO getById(Long id) {
        User user = userMapper.selectById(id);
        if (user == null) {
            throw new BusinessException("用户不存在");
        }
        return convertToVO(user);
    }

    @Override
    public void add(UserDTO dto) {
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(User::getUsername, dto.getUsername());
        if (userMapper.selectCount(wrapper) > 0) {
            throw new BusinessException("用户名已存在");
        }
        User user = new User();
        BeanUtils.copyProperties(dto, user);
        if (!StringUtils.hasText(user.getPassword())) {
            user.setPassword("123456");
        }
        user.setStatus(1);
        userMapper.insert(user);
    }

    @Override
    public void delete(Long id) {
        User user = userMapper.selectById(id);
        if (user == null) {
            throw new BusinessException("用户不存在");
        }
        // 前置检查：无进行中的维修任务
        LambdaQueryWrapper<Repair> repairWrapper = new LambdaQueryWrapper<>();
        repairWrapper.eq(Repair::getHandlerId, id)
                .eq(Repair::getStatus, 1);
        if (repairMapper.selectCount(repairWrapper) > 0) {
            throw new BusinessException("该用户有处理中的维修任务，请先完成后再删除");
        }
        userMapper.deleteById(id);
    }

    @Override
    public void updateStatus(Long id, Integer status) {
        User user = userMapper.selectById(id);
        if (user == null) {
            throw new BusinessException("用户不存在");
        }
        // 禁用时检查是否有处理中的维修任务
        if (status == 0) {
            LambdaQueryWrapper<Repair> repairWrapper = new LambdaQueryWrapper<>();
            repairWrapper.eq(Repair::getHandlerId, id)
                    .eq(Repair::getStatus, 1);
            if (repairMapper.selectCount(repairWrapper) > 0) {
                throw new BusinessException("该用户有处理中的维修任务，请先完成后再禁用");
            }
        }
        user.setStatus(status);
        userMapper.updateById(user);
    }

    private UserVO convertToVO(User user) {
        UserVO vo = new UserVO();
        BeanUtils.copyProperties(user, vo);
        vo.setRoleText(getRoleText(user.getRole()));
        vo.setStatusText(user.getStatus() != null && user.getStatus() == 1 ? "正常" : "禁用");
        return vo;
    }

    private String getRoleText(String role) {
        if (role == null) return "";
        switch (role) {
            case "admin": return "管理员";
            case "nurse": return "护理员";
            case "logistics": return "后勤员";
            case "reception": return "前台";
            default: return role;
        }
    }
}
