package com.ykhyyy.springboottemplate.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.ykhyyy.springboottemplate.annotation.OperationLog;
import com.ykhyyy.springboottemplate.domain.dto.BillDTO;
import com.ykhyyy.springboottemplate.domain.dto.BillQueryDTO;
import com.ykhyyy.springboottemplate.domain.vo.BillVO;
import com.ykhyyy.springboottemplate.service.BillService;
import com.ykhyyy.springboottemplate.utils.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 费用账单控制器
 */
@Tag(name = "费用账单管理")
@RestController
@RequestMapping("/api/bill")
public class BillController {

    @Autowired
    private BillService billService;

    @Operation(summary = "分页查询账单")
    @GetMapping("/page")
    public Result<IPage<BillVO>> pageList(BillQueryDTO dto) {
        return Result.success(billService.pageList(dto));
    }

    @Operation(summary = "获取未缴账单列表")
    @GetMapping("/unpaid")
    public Result<List<BillVO>> getUnpaidBills() {
        return Result.success(billService.getUnpaidBills());
    }

    @Operation(summary = "根据ID获取账单")
    @GetMapping("/{id}")
    public Result<BillVO> getById(@PathVariable Long id) {
        return Result.success(billService.getById(id));
    }

    @Operation(summary = "根据老人ID获取账单列表")
    @GetMapping("/list")
    public Result<List<BillVO>> getListByElderId(@RequestParam Long elderId) {
        return Result.success(billService.getByElderId(elderId));
    }

    @OperationLog(module = "费用账单", operation = "新增账单")
    @Operation(summary = "新增账单")
    @PostMapping("/add")
    public Result<Void> add(@RequestBody BillDTO dto) {
        billService.add(dto);
        return Result.success();
    }

    @Operation(summary = "更新账单")
    @PutMapping("/update")
    public Result<Void> update(@RequestBody BillDTO dto) {
        billService.update(dto);
        return Result.success();
    }

    @OperationLog(module = "费用账单", operation = "缴费登记")
    @Operation(summary = "缴费")
    @PutMapping("/pay/{id}")
    public Result<Void> pay(@PathVariable Long id) {
        billService.pay(id);
        return Result.success();
    }

    @OperationLog(module = "费用账单", operation = "批量生成月度账单")
    @Operation(summary = "批量生成月度账单")
    @PostMapping("/generate")
    public Result<Void> generateMonthlyBills(@RequestParam String billMonth) {
        billService.generateMonthlyBills(billMonth);
        return Result.success();
    }

    @OperationLog(module = "费用账单", operation = "删除账单")
    @Operation(summary = "删除账单")
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        billService.delete(id);
        return Result.success();
    }

    @OperationLog(module = "费用账单", operation = "导出账单报表")
    @Operation(summary = "导出账单列表")
    @GetMapping("/export")
    public Result<List<BillVO>> exportList(BillQueryDTO dto) {
        return Result.success(billService.exportList(dto));
    }
}
