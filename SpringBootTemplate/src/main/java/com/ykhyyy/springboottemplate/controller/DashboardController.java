package com.ykhyyy.springboottemplate.controller;

import com.ykhyyy.springboottemplate.domain.vo.DashboardVO;
import com.ykhyyy.springboottemplate.service.DashboardService;
import com.ykhyyy.springboottemplate.utils.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 首页统计控制器
 */
@Tag(name = "首页统计")
@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    @Autowired
    private DashboardService dashboardService;

    @Operation(summary = "获取管理员首页数据")
    @GetMapping("/admin")
    public Result<DashboardVO> getAdminDashboard() {
        return Result.success(dashboardService.getAdminDashboard());
    }

    @Operation(summary = "获取护理员首页数据")
    @GetMapping("/nurse")
    public Result<DashboardVO> getNurseDashboard() {
        return Result.success(dashboardService.getNurseDashboard());
    }

    @Operation(summary = "获取护理员首页数据")
    @GetMapping("/reception")
    public Result<DashboardVO> getReceptionDashboard() {
        return Result.success(dashboardService.getReceptionDashboard());
    }
    @Operation(summary = "获取后勤员首页数据")
    @GetMapping("/logistics")
    public Result<DashboardVO> getLogisticsDashboard() {
        return Result.success(dashboardService.getLogisticsDashboard());
    }
}
