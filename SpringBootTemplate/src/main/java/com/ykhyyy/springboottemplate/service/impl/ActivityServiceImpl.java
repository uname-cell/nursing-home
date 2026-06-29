package com.ykhyyy.springboottemplate.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ykhyyy.springboottemplate.domain.dto.ActivityDTO;
import com.ykhyyy.springboottemplate.domain.dto.ActivityQueryDTO;
import com.ykhyyy.springboottemplate.domain.entity.Activity;
import com.ykhyyy.springboottemplate.domain.entity.User;
import com.ykhyyy.springboottemplate.domain.vo.ActivityVO;
import com.ykhyyy.springboottemplate.exception.BusinessException;
import com.ykhyyy.springboottemplate.mapper.ActivityMapper;
import com.ykhyyy.springboottemplate.mapper.UserMapper;
import com.ykhyyy.springboottemplate.service.ActivityService;
import com.ykhyyy.springboottemplate.utils.UserContext;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 活动公告服务实现
 */
@Slf4j
@Service
public class ActivityServiceImpl implements ActivityService {

    @Autowired
    private ActivityMapper activityMapper;

    @Autowired
    private UserMapper userMapper;

    @Override
    public IPage<ActivityVO> pageList(ActivityQueryDTO dto) {
        Page<Activity> page = new Page<>(dto.getPageNum(), dto.getPageSize());
        LambdaQueryWrapper<Activity> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(dto.getKeyword())) {
            wrapper.like(Activity::getTitle, dto.getKeyword());
        }
        if (dto.getStatus() != null) {
            wrapper.eq(Activity::getStatus, dto.getStatus());
        }
        wrapper.orderByDesc(Activity::getCreateTime);
        IPage<Activity> activityPage = activityMapper.selectPage(page, wrapper);
        return activityPage.convert(this::convertToVO);
    }

    @Override
    public List<ActivityVO> getRecentActivities() {
        LambdaQueryWrapper<Activity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Activity::getStatus, 1);
        wrapper.ge(Activity::getEndTime, LocalDateTime.now());
        wrapper.orderByAsc(Activity::getStartTime);
        wrapper.last("LIMIT 5");
        return activityMapper.selectList(wrapper).stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
    }

    @Override
    public ActivityVO getById(Long id) {
        Activity activity = activityMapper.selectById(id);
        if (activity == null) {
            throw new BusinessException("活动不存在");
        }
        return convertToVO(activity);
    }

    @Override
    public void add(ActivityDTO dto) {
        if (dto.getStartTime() == null || dto.getEndTime() == null) {
            throw new BusinessException("请填写开始时间和结束时间");
        }
        if (dto.getEndTime().isBefore(dto.getStartTime()) || dto.getEndTime().isEqual(dto.getStartTime())) {
            throw new BusinessException("结束时间必须晚于开始时间");
        }
        Long currentUserId = UserContext.getCurrentUserId();
        if (currentUserId == null) {
            log.error("发布活动失败：用户未登录");
            throw new BusinessException("请先登录");
        }
        log.info("发布活动：用户ID={}, 活动标题={}", currentUserId, dto.getTitle());
        Activity activity = new Activity();
        BeanUtils.copyProperties(dto, activity);
        activity.setPublisherId(currentUserId);
        activity.setStatus(1);
        try {
            activityMapper.insert(activity);
            log.info("发布活动成功：活动ID={}", activity.getId());
        } catch (Exception e) {
            log.error("发布活动失败：{}", e.getMessage(), e);
            throw new BusinessException("发布活动失败：" + e.getMessage());
        }
    }

    @Override
    public void update(ActivityDTO dto) {
        Activity activity = activityMapper.selectById(dto.getId());
        if (activity == null) {
            throw new BusinessException("活动不存在");
        }
        if (dto.getStartTime() != null && dto.getEndTime() != null) {
            if (dto.getEndTime().isBefore(dto.getStartTime()) || dto.getEndTime().isEqual(dto.getStartTime())) {
                throw new BusinessException("结束时间必须晚于开始时间");
            }
        }
        BeanUtils.copyProperties(dto, activity);
        activityMapper.updateById(activity);
    }

    @Override
    public void delete(Long id) {
        activityMapper.deleteById(id);
    }

    @Override
    public void offline(Long id) {
        Activity activity = activityMapper.selectById(id);
        if (activity == null) {
            throw new BusinessException("活动不存在");
        }
        // 状态流转校验：只能下架发布中的活动
        if (activity.getStatus() == null || activity.getStatus() != 1) {
            throw new BusinessException("活动已下架");
        }
        activity.setStatus(0);
        activityMapper.updateById(activity);
    }

    private ActivityVO convertToVO(Activity activity) {
        ActivityVO vo = new ActivityVO();
        BeanUtils.copyProperties(activity, vo);
        vo.setStatusText(activity.getStatus() != null && activity.getStatus() == 1 ? "发布中" : "已下架");
        // 查询发布人
        if (activity.getPublisherId() != null) {
            User user = userMapper.selectById(activity.getPublisherId());
            if (user != null) {
                vo.setPublisherName(user.getNickname());
            }
        }
        return vo;
    }
}
