package com.ykhyyy.springboottemplate.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.ykhyyy.springboottemplate.annotation.OperationLog;
import com.ykhyyy.springboottemplate.domain.dto.RepairDTO;
import com.ykhyyy.springboottemplate.domain.dto.RepairQueryDTO;
import com.ykhyyy.springboottemplate.domain.vo.RepairVO;
import com.ykhyyy.springboottemplate.service.RepairService;
import com.ykhyyy.springboottemplate.utils.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 维修记录控制器
 */
@Tag(name = "维修管理")
@RestController
@RequestMapping("/api/repair")
public class RepairController {

    @Autowired
    private RepairService repairService;

    @Operation(summary = "分页查询维修记录")
    @GetMapping("/page")
    public Result<IPage<RepairVO>> pageList(RepairQueryDTO dto) {
        return Result.success(repairService.pageList(dto));
    }

    @Operation(summary = "获取待处理维修列表")
    @GetMapping("/pending")
    public Result<List<RepairVO>> getPendingRepairs() {
        return Result.success(repairService.getPendingRepairs());
    }

    @Operation(summary = "根据ID获取维修记录")
    @GetMapping("/{id}")
    public Result<RepairVO> getById(@PathVariable Long id) {
        return Result.success(repairService.getById(id));
    }

    @Operation(summary = "根据房间ID或报修人ID获取维修记录列表")
    @GetMapping("/list")
    public Result<List<RepairVO>> getList(@RequestParam(required = false) Long roomId, @RequestParam(required = false) Long reporterId) {
        if (reporterId != null) {
            return Result.success(repairService.getByReporterId(reporterId));
        }
        return Result.success(repairService.getByRoomId(roomId));
    }

    @OperationLog(module = "维修管理", operation = "报修登记")
    @Operation(summary = "报修登记")
    @PostMapping("/add")
    public Result<Void> add(@RequestBody RepairDTO dto) {
        repairService.add(dto);
        return Result.success();
    }

    @Operation(summary = "更新维修记录")
    @PutMapping("/update")
    public Result<Void> update(@RequestBody RepairDTO dto) {
        repairService.update(dto);
        return Result.success();
    }

    @OperationLog(module = "维修管理", operation = "接单处理")
    @Operation(summary = "接单处理")
    @PutMapping("/handle/{id}")
    public Result<Void> handle(@PathVariable Long id, @RequestParam(required = false) String handleNote) {
        repairService.handle(id, handleNote);
        return Result.success();
    }

    @OperationLog(module = "维修管理", operation = "完成维修")
    @Operation(summary = "完成维修")
    @PutMapping("/finish/{id}")
    public Result<Void> finish(@PathVariable Long id, @RequestParam(required = false) String handleNote) {
        repairService.finish(id, handleNote);
        return Result.success();
    }

    @OperationLog(module = "维修管理", operation = "删除维修记录")
    @Operation(summary = "删除维修记录")
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        repairService.delete(id);
        return Result.success();
    }

    @Operation(summary = "获取维修统计汇总")
    @GetMapping("/statistics")
    public Result<Map<String, Object>> getStatistics() {
        return Result.success(repairService.getStatistics());
    }
}
