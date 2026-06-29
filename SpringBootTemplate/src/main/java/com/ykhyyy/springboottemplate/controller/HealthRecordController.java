package com.ykhyyy.springboottemplate.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.ykhyyy.springboottemplate.annotation.OperationLog;
import com.ykhyyy.springboottemplate.domain.dto.HealthRecordDTO;
import com.ykhyyy.springboottemplate.domain.dto.HealthRecordQueryDTO;
import com.ykhyyy.springboottemplate.domain.vo.CheckupStatsVO;
import com.ykhyyy.springboottemplate.domain.vo.HealthRecordVO;
import com.ykhyyy.springboottemplate.service.HealthRecordService;
import com.ykhyyy.springboottemplate.utils.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 健康记录控制器
 */
@Tag(name = "健康记录管理")
@RestController
@RequestMapping("/api/health-record")
public class HealthRecordController {

    @Autowired
    private HealthRecordService healthRecordService;

    @Operation(summary = "获取体检统计数据")
    @GetMapping("/checkup/stats")
    public Result<CheckupStatsVO> getCheckupStats() {
        return Result.success(healthRecordService.getCheckupStats());
    }

    @Operation(summary = "分页查询健康记录")
    @GetMapping("/page")
    public Result<IPage<HealthRecordVO>> pageList(HealthRecordQueryDTO dto) {
        return Result.success(healthRecordService.pageList(dto));
    }

    @Operation(summary = "获取老人体检记录")
    @GetMapping("/checkup/{elderId}")
    public Result<List<HealthRecordVO>> getCheckupList(@PathVariable Long elderId) {
        return Result.success(healthRecordService.getCheckupList(elderId));
    }

    @Operation(summary = "获取老人用药记录")
    @GetMapping("/medication/{elderId}")
    public Result<List<HealthRecordVO>> getMedicationList(@PathVariable Long elderId) {
        return Result.success(healthRecordService.getMedicationList(elderId));
    }

    @Operation(summary = "获取老人护理记录")
    @GetMapping("/care/{elderId}")
    public Result<List<HealthRecordVO>> getCareList(@PathVariable Long elderId) {
        return Result.success(healthRecordService.getCareList(elderId));
    }

    @Operation(summary = "根据ID获取记录")
    @GetMapping("/{id}")
    public Result<HealthRecordVO> getById(@PathVariable Long id) {
        return Result.success(healthRecordService.getById(id));
    }

    @OperationLog(module = "健康管理", operation = "新增体检记录")
    @Operation(summary = "新增体检记录")
    @PostMapping("/checkup")
    public Result<Void> addCheckup(@RequestBody HealthRecordDTO dto) {
        healthRecordService.addCheckup(dto);
        return Result.success();
    }

    @OperationLog(module = "健康管理", operation = "新增用药记录")
    @Operation(summary = "新增用药记录")
    @PostMapping("/medication")
    public Result<Void> addMedication(@RequestBody HealthRecordDTO dto) {
        healthRecordService.addMedication(dto);
        return Result.success();
    }

    @OperationLog(module = "健康管理", operation = "新增护理记录")
    @Operation(summary = "新增护理记录")
    @PostMapping("/care")
    public Result<Void> addCare(@RequestBody HealthRecordDTO dto) {
        healthRecordService.addCare(dto);
        return Result.success();
    }

    @OperationLog(module = "健康管理", operation = "更新健康记录")
    @Operation(summary = "更新记录")
    @PutMapping("/update")
    public Result<Void> update(@RequestBody HealthRecordDTO dto) {
        healthRecordService.update(dto);
        return Result.success();
    }

    @OperationLog(module = "健康管理", operation = "删除健康记录")
    @Operation(summary = "删除记录")
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        healthRecordService.delete(id);
        return Result.success();
    }
}
