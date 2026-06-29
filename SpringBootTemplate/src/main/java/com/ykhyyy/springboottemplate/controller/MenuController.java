package com.ykhyyy.springboottemplate.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.ykhyyy.springboottemplate.annotation.OperationLog;
import com.ykhyyy.springboottemplate.domain.dto.MenuDTO;
import com.ykhyyy.springboottemplate.domain.dto.MenuQueryDTO;
import com.ykhyyy.springboottemplate.domain.vo.MenuVO;
import com.ykhyyy.springboottemplate.service.MenuService;
import com.ykhyyy.springboottemplate.utils.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 餐饮菜单控制器
 */
@Tag(name = "餐饮菜单管理")
@RestController
@RequestMapping("/api/menu")
public class MenuController {

    @Autowired
    private MenuService menuService;

    @Operation(summary = "分页查询菜单")
    @GetMapping("/page")
    public Result<IPage<MenuVO>> pageList(MenuQueryDTO dto) {
        return Result.success(menuService.pageList(dto));
    }

    @Operation(summary = "获取本周菜单")
    @GetMapping("/week")
    public Result<List<MenuVO>> getWeekMenus() {
        return Result.success(menuService.getWeekMenus());
    }

    @Operation(summary = "获取菜单列表")
    @GetMapping("/list")
    public Result<List<MenuVO>> getMenuList() {
        return Result.success(menuService.getWeekMenus());
    }

    @Operation(summary = "获取今日菜单")
    @GetMapping("/today")
    public Result<List<MenuVO>> getTodayMenus() {
        return Result.success(menuService.getTodayMenus());
    }

    @Operation(summary = "根据ID获取菜单")
    @GetMapping("/{id}")
    public Result<MenuVO> getById(@PathVariable Long id) {
        return Result.success(menuService.getById(id));
    }

    @OperationLog(module = "餐饮管理", operation = "新增菜单")
    @Operation(summary = "新增菜单")
    @PostMapping("/add")
    public Result<Void> add(@RequestBody MenuDTO dto) {
        menuService.add(dto);
        return Result.success();
    }

    @OperationLog(module = "餐饮管理", operation = "更新菜单")
    @Operation(summary = "更新菜单")
    @PutMapping("/update")
    public Result<Void> update(@RequestBody MenuDTO dto) {
        menuService.update(dto);
        return Result.success();
    }

    @OperationLog(module = "餐饮管理", operation = "删除菜单")
    @Operation(summary = "删除菜单")
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        menuService.delete(id);
        return Result.success();
    }
}
