package com.ykhyyy.springboottemplate.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ykhyyy.springboottemplate.domain.entity.Menu;
import org.apache.ibatis.annotations.Mapper;

/**
 * 餐饮菜单Mapper
 */
@Mapper
public interface MenuMapper extends BaseMapper<Menu> {
}
