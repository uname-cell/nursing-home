package com.ykhyyy.springboottemplate.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.ykhyyy.springboottemplate.annotation.OperationLog;
import com.ykhyyy.springboottemplate.domain.dto.InventoryDTO;
import com.ykhyyy.springboottemplate.domain.dto.InventoryQueryDTO;
import com.ykhyyy.springboottemplate.domain.vo.InventoryVO;
import com.ykhyyy.springboottemplate.service.InventoryService;
import com.ykhyyy.springboottemplate.utils.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 物资库存控制器
 */
@Tag(name = "物资库存管理")
@RestController
@RequestMapping("/api/inventory")
public class InventoryController {

    @Autowired
    private InventoryService inventoryService;

    @Operation(summary = "分页查询库存")
    @GetMapping("/page")
    public Result<IPage<InventoryVO>> pageList(InventoryQueryDTO dto) {
        return Result.success(inventoryService.pageList(dto));
    }

    @Operation(summary = "获取库存列表")
    @GetMapping("/stock-list")
    public Result<List<InventoryVO>> getStockList() {
        return Result.success(inventoryService.getStockList());
    }

    @Operation(summary = "获取预警库存列表")
    @GetMapping("/warning")
    public Result<List<InventoryVO>> getWarningList() {
        return Result.success(inventoryService.getWarningList());
    }

    @Operation(summary = "根据ID获取库存")
    @GetMapping("/{id}")
    public Result<InventoryVO> getById(@PathVariable Long id) {
        return Result.success(inventoryService.getById(id));
    }

    @OperationLog(module = "库存管理", operation = "新增物资")
    @Operation(summary = "新增库存物资")
    @PostMapping("/add")
    public Result<Void> add(@RequestBody InventoryDTO dto) {
        inventoryService.add(dto);
        return Result.success();
    }

    @OperationLog(module = "库存管理", operation = "更新物资")
    @Operation(summary = "更新库存物资")
    @PutMapping("/update")
    public Result<Void> update(@RequestBody InventoryDTO dto) {
        inventoryService.update(dto);
        return Result.success();
    }

    @OperationLog(module = "库存管理", operation = "物资入库")
    @Operation(summary = "入库操作")
    @PostMapping("/stock-in/{id}")
    public Result<Void> stockIn(@PathVariable Long id, @RequestParam Integer quantity, @RequestParam(required = false) String note) {
        inventoryService.stockIn(id, quantity, note);
        return Result.success();
    }

    @OperationLog(module = "库存管理", operation = "物资出库")
    @Operation(summary = "出库操作")
    @PostMapping("/stock-out/{id}")
    public Result<Void> stockOut(@PathVariable Long id, @RequestParam Integer quantity, @RequestParam(required = false) String note) {
        inventoryService.stockOut(id, quantity, note);
        return Result.success();
    }

    @OperationLog(module = "库存管理", operation = "删除物资")
    @Operation(summary = "删除物资")
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        inventoryService.delete(id);
        return Result.success();
    }
}
