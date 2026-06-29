package com.ykhyyy.springboottemplate.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ykhyyy.springboottemplate.domain.entity.Repair;
import org.apache.ibatis.annotations.Mapper;

/**
 * 维修记录Mapper
 */
@Mapper
public interface RepairMapper extends BaseMapper<Repair> {
}
