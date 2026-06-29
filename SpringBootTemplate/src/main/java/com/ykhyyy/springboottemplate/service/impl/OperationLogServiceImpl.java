package com.ykhyyy.springboottemplate.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ykhyyy.springboottemplate.domain.dto.OperationLogQueryDTO;
import com.ykhyyy.springboottemplate.domain.entity.OperationLog;
import com.ykhyyy.springboottemplate.domain.entity.User;
import com.ykhyyy.springboottemplate.domain.vo.OperationLogVO;
import com.ykhyyy.springboottemplate.mapper.OperationLogMapper;
import com.ykhyyy.springboottemplate.mapper.UserMapper;
import com.ykhyyy.springboottemplate.service.OperationLogService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

/**
 * 操作日志服务实现
 */
@Service
public class OperationLogServiceImpl implements OperationLogService {

    @Autowired
    private OperationLogMapper operationLogMapper;

    @Autowired
    private UserMapper userMapper;

    private static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    @Override
    public IPage<OperationLogVO> pageList(OperationLogQueryDTO dto) {
        Page<OperationLog> page = new Page<>(dto.getPageNum(), dto.getPageSize());
        LambdaQueryWrapper<OperationLog> wrapper = new LambdaQueryWrapper<>();
        
        // 模块筛选
        if (StringUtils.hasText(dto.getModule())) {
            wrapper.like(OperationLog::getModule, dto.getModule());
        }
        // 操作人筛选（按用户昵称筛选）
        if (StringUtils.hasText(dto.getOperatorName())) {
            // 先查询匹配昵称的用户ID列表
            LambdaQueryWrapper<User> userWrapper = new LambdaQueryWrapper<>();
            userWrapper.like(User::getNickname, dto.getOperatorName());
            userWrapper.select(User::getId);
            java.util.List<Long> userIds = userMapper.selectList(userWrapper).stream()
                    .map(User::getId)
                    .collect(java.util.stream.Collectors.toList());
            if (!userIds.isEmpty()) {
                wrapper.in(OperationLog::getOperatorId, userIds);
            } else {
                // 没有匹配的用户，返回空结果
                wrapper.eq(OperationLog::getId, -1);
            }
        }
        // 状态筛选
        if (dto.getStatus() != null) {
            wrapper.eq(OperationLog::getStatus, dto.getStatus());
        }
        // 日期范围筛选
        if (StringUtils.hasText(dto.getStartDate())) {
            LocalDate startDate = LocalDate.parse(dto.getStartDate());
            wrapper.ge(OperationLog::getCreateTime, LocalDateTime.of(startDate, LocalTime.MIN));
        }
        if (StringUtils.hasText(dto.getEndDate())) {
            LocalDate endDate = LocalDate.parse(dto.getEndDate());
            wrapper.le(OperationLog::getCreateTime, LocalDateTime.of(endDate, LocalTime.MAX));
        }
        
        // 只显示护理员和后勤员的操作日志，排除管理员
        wrapper.and(w -> w.eq(OperationLog::getOperatorRole, "nurse")
                .or().eq(OperationLog::getOperatorRole, "logistics")).or().eq(OperationLog::getOperatorRole, "reception");
        
        // 按创建时间倒序
        wrapper.orderByDesc(OperationLog::getCreateTime);
        
        IPage<OperationLog> result = operationLogMapper.selectPage(page, wrapper);
        
        return result.convert(this::convertToVO);
    }

    @Async
    @Override
    public void save(OperationLog operationLog) {
        operationLog.setCreateTime(LocalDateTime.now());
        operationLogMapper.insert(operationLog);
    }

    @Override
    public void delete(Long id) {
        operationLogMapper.deleteById(id);
    }

    @Override
    public void clear() {
        operationLogMapper.delete(null);
    }

    /**
     * 转换为VO
     */
    private OperationLogVO convertToVO(OperationLog entity) {
        OperationLogVO vo = new OperationLogVO();
        BeanUtils.copyProperties(entity, vo);
        
        // 状态文本（防止空指针）
        vo.setStatusText(entity.getStatus() != null && entity.getStatus() == 1 ? "成功" : "失败");
        
        // 格式化时间
        if (entity.getCreateTime() != null) {
            vo.setCreateTime(entity.getCreateTime().format(DATE_TIME_FORMATTER));
        }
        
        // 角色文本
        vo.setOperatorRoleText(getRoleText(entity.getOperatorRole()));
        
        // 查询用户昵称替代用户名
        if (entity.getOperatorId() != null) {
            User user = userMapper.selectById(entity.getOperatorId());
            if (user != null && user.getNickname() != null) {
                vo.setOperatorName(user.getNickname());
            }
        }
        
        return vo;
    }

    private String getRoleText(String role) {
        if (role == null) return "-";
        switch (role) {
            case "admin": return "管理员";
            case "nurse": return "护理员";
            case "logistics": return "后勤员";
            default: return role;
        }
    }
}
