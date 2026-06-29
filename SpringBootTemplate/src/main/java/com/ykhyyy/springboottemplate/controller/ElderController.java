package com.ykhyyy.springboottemplate.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.ykhyyy.springboottemplate.annotation.OperationLog;
import com.ykhyyy.springboottemplate.domain.dto.ElderDTO;
import com.ykhyyy.springboottemplate.domain.dto.ElderLoginRequest;
import com.ykhyyy.springboottemplate.domain.dto.ElderQueryDTO;
import com.ykhyyy.springboottemplate.domain.vo.ElderVO;
import com.ykhyyy.springboottemplate.service.ElderService;
import com.ykhyyy.springboottemplate.utils.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 老人管理控制器
 */
@Tag(name = "老人管理")
@RestController
@RequestMapping("/api/elder")
public class ElderController {

    @Autowired
    private ElderService elderService;

    @Operation(summary = "分页查询老人")
    @GetMapping("/page")
    public Result<IPage<ElderVO>> pageList(ElderQueryDTO dto) {
        return Result.success(elderService.pageList(dto));
    }

    @Operation(summary = "获取所有在住老人列表")
    @GetMapping("/in-list")
    public Result<List<ElderVO>> getInElders() {
        return Result.success(elderService.getInElders());
    }

    @Operation(summary = "根据ID获取老人")
    @GetMapping("/{id}")
    public Result<ElderVO> getById(@PathVariable Long id) {
        return Result.success(elderService.getById(id));
    }

    @OperationLog(module = "老人档案", operation = "入住登记")
    @Operation(summary = "入住登记")
    @PostMapping("/check-in")
    public Result<Void> checkIn(@RequestBody ElderDTO dto) {
        elderService.checkIn(dto);
        return Result.success();
    }

    @Operation(summary = "更新老人信息")
    @PutMapping("/update")
    public Result<Void> update(@RequestBody ElderDTO dto) {
        elderService.update(dto);
        return Result.success();
    }

    @Operation(summary = "更新老人健康信息")
    @PutMapping("/health")
    public Result<Void> updateHealth(@RequestBody ElderDTO dto) {
        elderService.updateHealth(dto);
        return Result.success();
    }

    @OperationLog(module = "老人档案", operation = "退住办理")
    @Operation(summary = "退住办理")
    @PutMapping("/check-out/{id}")
    public Result<Void> checkOut(@PathVariable Long id) {
        elderService.checkOut(id);
        return Result.success();
    }

    @OperationLog(module = "老人档案", operation = "删除老人")
    @Operation(summary = "删除老人")
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        elderService.delete(id);
        return Result.success();
    }

    @Operation(summary = "发送短信验证码")
    @PostMapping("/send-code")
    public Result<String> sendCode(@RequestBody ElderLoginRequest request) {
        return elderService.sendSmsCode(request.getIdCard(), request.getPhone());
    }

    @Operation(summary = "老人登录")
    @PostMapping("/login")
    public Result<ElderVO> login(@RequestBody ElderLoginRequest request) {
        return elderService.elderLogin(request.getIdCard(), request.getPhone(), request.getCode());
    }
}
