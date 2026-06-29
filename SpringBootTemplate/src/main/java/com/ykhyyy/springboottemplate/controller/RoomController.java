package com.ykhyyy.springboottemplate.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.ykhyyy.springboottemplate.domain.dto.RoomDTO;
import com.ykhyyy.springboottemplate.domain.dto.RoomQueryDTO;
import com.ykhyyy.springboottemplate.domain.vo.RoomVO;
import com.ykhyyy.springboottemplate.service.RoomService;
import com.ykhyyy.springboottemplate.utils.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 房间管理控制器
 */
@Tag(name = "房间管理")
@RestController
@RequestMapping("/api/room")
public class RoomController {

    @Autowired
    private RoomService roomService;

    @Operation(summary = "分页查询房间")
    @GetMapping("/page")
    public Result<IPage<RoomVO>> pageList(RoomQueryDTO dto) {
        return Result.success(roomService.pageList(dto));
    }

    @Operation(summary = "获取所有空床位列表")
    @GetMapping("/empty-beds")
    public Result<List<RoomVO>> getEmptyBeds() {
        return Result.success(roomService.getEmptyBeds());
    }

    @Operation(summary = "根据ID获取房间")
    @GetMapping("/{id}")
    public Result<RoomVO> getById(@PathVariable Long id) {
        return Result.success(roomService.getById(id));
    }

    @Operation(summary = "新增房间")
    @PostMapping("/add")
    public Result<Void> add(@RequestBody RoomDTO dto) {
        roomService.add(dto);
        return Result.success();
    }

    @Operation(summary = "更新房间")
    @PutMapping("/update")
    public Result<Void> update(@RequestBody RoomDTO dto) {
        roomService.update(dto);
        return Result.success();
    }

    @Operation(summary = "删除房间")
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        roomService.delete(id);
        return Result.success();
    }

    @Operation(summary = "更新房间状态")
    @PutMapping("/status/{id}")
    public Result<Void> updateStatus(@PathVariable Long id, @RequestParam Integer status) {
        roomService.updateStatus(id, status);
        return Result.success();
    }
}
