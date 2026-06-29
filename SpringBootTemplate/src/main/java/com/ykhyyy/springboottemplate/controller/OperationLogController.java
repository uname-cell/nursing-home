package com.ykhyyy.springboottemplate.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.ykhyyy.springboottemplate.domain.dto.OperationLogQueryDTO;
import com.ykhyyy.springboottemplate.domain.vo.OperationLogVO;
import com.ykhyyy.springboottemplate.service.OperationLogService;
import com.ykhyyy.springboottemplate.utils.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 操作日志控制器
 */
@Tag(name = "操作日志")
@RestController
@RequestMapping("/api/operationLog")
public class OperationLogController {

    @Autowired
    private OperationLogService operationLogService;

    @Operation(summary = "分页查询操作日志")
    @GetMapping("/page")
    public Result<IPage<OperationLogVO>> pageList(OperationLogQueryDTO dto) {
        return Result.success(operationLogService.pageList(dto));
    }

    @Operation(summary = "删除操作日志")
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        operationLogService.delete(id);
        return Result.success();
    }

    @Operation(summary = "清空操作日志")
    @DeleteMapping("/clear")
    public Result<Void> clear() {
        operationLogService.clear();
        return Result.success();
    }
}
