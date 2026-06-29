package com.ykhyyy.springboottemplate.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ykhyyy.springboottemplate.domain.dto.MenuDTO;
import com.ykhyyy.springboottemplate.domain.dto.MenuQueryDTO;
import com.ykhyyy.springboottemplate.domain.entity.Menu;
import com.ykhyyy.springboottemplate.domain.entity.User;
import com.ykhyyy.springboottemplate.domain.vo.MenuVO;
import com.ykhyyy.springboottemplate.exception.BusinessException;
import com.ykhyyy.springboottemplate.mapper.MenuMapper;
import com.ykhyyy.springboottemplate.mapper.UserMapper;
import com.ykhyyy.springboottemplate.service.MenuService;
import com.ykhyyy.springboottemplate.utils.UserContext;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 餐饮菜单服务实现
 */
@Service
public class MenuServiceImpl implements MenuService {

    @Autowired
    private MenuMapper menuMapper;

    @Autowired
    private UserMapper userMapper;

    @Override
    public IPage<MenuVO> pageList(MenuQueryDTO dto) {
        Page<Menu> page = new Page<>(dto.getPageNum(), dto.getPageSize());
        LambdaQueryWrapper<Menu> wrapper = new LambdaQueryWrapper<>();
        if (dto.getWeekDay() != null) {
            wrapper.eq(Menu::getWeekDay, dto.getWeekDay());
        }
        if (dto.getMealType() != null && !dto.getMealType().isEmpty()) {
            wrapper.eq(Menu::getMealType, dto.getMealType());
        }
        wrapper.orderByAsc(Menu::getWeekDay).orderByAsc(Menu::getMealType);
        IPage<Menu> menuPage = menuMapper.selectPage(page, wrapper);
        return menuPage.convert(this::convertToVO);
    }

    @Override
    public List<MenuVO> getWeekMenus() {
        LambdaQueryWrapper<Menu> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByAsc(Menu::getWeekDay).orderByAsc(Menu::getMealType);
        return menuMapper.selectList(wrapper).stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
    }

    @Override
    public List<MenuVO> getTodayMenus() {
        // 获取今天是星期几（1-7）
        int todayWeekDay = LocalDate.now().getDayOfWeek().getValue();
        LambdaQueryWrapper<Menu> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Menu::getWeekDay, todayWeekDay);
        wrapper.orderByAsc(Menu::getMealType);
        return menuMapper.selectList(wrapper).stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
    }

    @Override
    public MenuVO getById(Long id) {
        Menu menu = menuMapper.selectById(id);
        if (menu == null) {
            throw new BusinessException("菜单不存在");
        }
        return convertToVO(menu);
    }

    @Override
    public void add(MenuDTO dto) {
        Menu menu = new Menu();
        BeanUtils.copyProperties(dto, menu);
        menu.setOperatorId(UserContext.getCurrentUserId());
        menuMapper.insert(menu);
    }

    @Override
    public void update(MenuDTO dto) {
        Menu menu = menuMapper.selectById(dto.getId());
        if (menu == null) {
            throw new BusinessException("菜单不存在");
        }
        BeanUtils.copyProperties(dto, menu);
        menuMapper.updateById(menu);
    }

    @Override
    public void delete(Long id) {
        menuMapper.deleteById(id);
    }

    private MenuVO convertToVO(Menu menu) {
        MenuVO vo = new MenuVO();
        BeanUtils.copyProperties(menu, vo);
        // 转换星期文本
        vo.setWeekDayText(getWeekDayText(menu.getWeekDay()));
        // 转换餐次文本
        vo.setMealTypeText(getMealTypeText(menu.getMealType()));
        // 查询操作人
        if (menu.getOperatorId() != null) {
            User user = userMapper.selectById(menu.getOperatorId());
            if (user != null) {
                vo.setOperatorName(user.getNickname());
            }
        }
        return vo;
    }

    private String getWeekDayText(Integer weekDay) {
        if (weekDay == null) return "";
        String[] days = {"", "周一", "周二", "周三", "周四", "周五", "周六", "周日"};
        return weekDay >= 1 && weekDay <= 7 ? days[weekDay] : "";
    }

    private String getMealTypeText(String mealType) {
        if (mealType == null) return "";
        switch (mealType) {
            case "breakfast": return "早餐";
            case "lunch": return "午餐";
            case "dinner": return "晚餐";
            default: return mealType;
        }
    }
}
