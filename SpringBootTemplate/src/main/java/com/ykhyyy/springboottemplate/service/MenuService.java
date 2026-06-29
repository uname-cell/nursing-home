package com.ykhyyy.springboottemplate.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.ykhyyy.springboottemplate.domain.dto.MenuDTO;
import com.ykhyyy.springboottemplate.domain.dto.MenuQueryDTO;
import com.ykhyyy.springboottemplate.domain.vo.MenuVO;

import java.util.List;

/**
 * 餐饮菜单服务接口
 */
public interface MenuService {

    /**
     * 分页查询菜单
     */
    IPage<MenuVO> pageList(MenuQueryDTO dto);

    /**
     * 获取本周菜单
     */
    List<MenuVO> getWeekMenus();

    /**
     * 获取今日菜单
     */
    List<MenuVO> getTodayMenus();

    /**
     * 根据ID获取菜单
     */
    MenuVO getById(Long id);

    /**
     * 新增菜单
     */
    void add(MenuDTO dto);

    /**
     * 更新菜单
     */
    void update(MenuDTO dto);

    /**
     * 删除菜单
     */
    void delete(Long id);
}
