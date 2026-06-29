package com.ykhyyy.springboottemplate.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ykhyyy.springboottemplate.domain.entity.Activity;
import org.apache.ibatis.annotations.Mapper;

/**
 * 活动公告Mapper
 */
@Mapper
public interface ActivityMapper extends BaseMapper<Activity> {
}
