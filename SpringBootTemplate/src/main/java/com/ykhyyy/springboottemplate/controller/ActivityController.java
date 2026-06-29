package com.ykhyyy.springboottemplate.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.ykhyyy.springboottemplate.annotation.OperationLog;
import com.ykhyyy.springboottemplate.domain.dto.ActivityDTO;
import com.ykhyyy.springboottemplate.domain.dto.ActivityQueryDTO;
import com.ykhyyy.springboottemplate.domain.vo.ActivityVO;
import com.ykhyyy.springboottemplate.service.ActivityService;
import com.ykhyyy.springboottemplate.utils.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 活动公告控制器
 */
@Tag(name = "活动公告管理")
@RestController
@RequestMapping("/api/activity")
public class ActivityController {

    @Autowired
    private ActivityService activityService;

    @Operation(summary = "分页查询活动")
    @GetMapping("/page")
    public Result<IPage<ActivityVO>> pageList(ActivityQueryDTO dto) {
        return Result.success(activityService.pageList(dto));
    }

    @Operation(summary = "获取近期活动列表")
    @GetMapping("/recent")
    public Result<List<ActivityVO>> getRecentActivities() {
        return Result.success(activityService.getRecentActivities());
    }

    @Operation(summary = "获取活动列表")
    @GetMapping("/list")
    public Result<List<ActivityVO>> getActivityList() {
        return Result.success(activityService.getRecentActivities());
    }

    @Operation(summary = "根据ID获取活动")
    @GetMapping("/{id}")
    public Result<ActivityVO> getById(@PathVariable Long id) {
        return Result.success(activityService.getById(id));
    }

    @OperationLog(module = "活动公告", operation = "发布活动")
    @Operation(summary = "新增活动")
    @PostMapping("/add")
    public Result<Void> add(@RequestBody ActivityDTO dto) {
        activityService.add(dto);
        return Result.success();
    }

    @Operation(summary = "更新活动")
    @PutMapping("/update")
    public Result<Void> update(@RequestBody ActivityDTO dto) {
        activityService.update(dto);
        return Result.success();
    }

    @OperationLog(module = "活动公告", operation = "删除活动")
    @Operation(summary = "删除活动")
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        activityService.delete(id);
        return Result.success();
    }

    @OperationLog(module = "活动公告", operation = "下架活动")
    @Operation(summary = "下架活动")
    @PutMapping("/offline/{id}")
    public Result<Void> offline(@PathVariable Long id) {
        activityService.offline(id);
        return Result.success();
    }
}
