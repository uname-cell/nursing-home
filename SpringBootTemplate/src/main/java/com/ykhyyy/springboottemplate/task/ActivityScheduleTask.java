package com.ykhyyy.springboottemplate.task;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.ykhyyy.springboottemplate.domain.entity.Activity;
import com.ykhyyy.springboottemplate.mapper.ActivityMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 活动定时任务
 */
@Component
@Slf4j
public class ActivityScheduleTask {

    @Autowired
    private ActivityMapper activityMapper;

    /**
     * 活动自动下架任务
     * 每2分钟执行一次，将结束时间已过的活动自动下架
     */
    @Scheduled(fixedRate = 120000)
    public void autoOfflineExpiredActivities() {
        log.info("开始执行活动自动下架任务...");

        try {
            // 查询已过期但仍发布中的活动
            LambdaQueryWrapper<Activity> wrapper = new LambdaQueryWrapper<>();
            wrapper.eq(Activity::getStatus, 1)
                    .lt(Activity::getEndTime, LocalDateTime.now());

            List<Activity> expiredActivities = activityMapper.selectList(wrapper);

            if (!expiredActivities.isEmpty()) {
                // 批量更新状态为已下架
                for (Activity activity : expiredActivities) {
                    activity.setStatus(0);
                    activityMapper.updateById(activity);
                }
                log.info("已下架{}个过期活动", expiredActivities.size());
            }
        } catch (Exception e) {
            log.error("活动自动下架任务执行失败", e);
        }
    }
}
