package com.ykhyyy.springboottemplate.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ykhyyy.springboottemplate.domain.entity.Elder;
import org.apache.ibatis.annotations.Mapper;

/**
 * 老人Mapper
 */
@Mapper
public interface ElderMapper extends BaseMapper<Elder> {
}
