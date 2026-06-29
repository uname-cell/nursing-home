package com.ykhyyy.springboottemplate.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.ykhyyy.springboottemplate.domain.dto.ActivityDTO;
import com.ykhyyy.springboottemplate.domain.dto.ActivityQueryDTO;
import com.ykhyyy.springboottemplate.domain.vo.ActivityVO;

import java.util.List;

/**
 * 活动公告服务接口
 */
public interface ActivityService {

    /**
     * 分页查询活动
     */
    IPage<ActivityVO> pageList(ActivityQueryDTO dto);

    /**
     * 获取近期活动列表
     */
    List<ActivityVO> getRecentActivities();

    /**
     * 根据ID获取活动
     */
    ActivityVO getById(Long id);

    /**
     * 新增活动
     */
    void add(ActivityDTO dto);

    /**
     * 更新活动
     */
    void update(ActivityDTO dto);

    /**
     * 删除活动
     */
    void delete(Long id);

    /**
     * 下架活动
     */
    void offline(Long id);
}
