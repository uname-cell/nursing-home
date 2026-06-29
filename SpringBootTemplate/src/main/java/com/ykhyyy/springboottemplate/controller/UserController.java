package com.ykhyyy.springboottemplate.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.ykhyyy.springboottemplate.annotation.OperationLog;
import com.ykhyyy.springboottemplate.domain.dto.*;
import com.ykhyyy.springboottemplate.domain.vo.LoginVO;
import com.ykhyyy.springboottemplate.domain.vo.UserVO;
import com.ykhyyy.springboottemplate.service.OperationLogService;
import com.ykhyyy.springboottemplate.service.UserService;
import com.ykhyyy.springboottemplate.utils.Result;
import jakarta.servlet.http.HttpServletRequest;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 用户控制器
 */
@Tag(name = "用户管理")
@RestController
@RequestMapping("/api/user")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private OperationLogService operationLogService;

    @Operation(summary = "用户登录")
    @PostMapping("/login")
    public Result<LoginVO> login(@RequestBody LoginDTO dto, HttpServletRequest request) {
        long startTime = System.currentTimeMillis();
        LoginVO loginVO = userService.login(dto);
        // 手动记录登录日志（因为登录时无token，AOP无法获取用户信息）
        com.ykhyyy.springboottemplate.domain.entity.OperationLog log = new com.ykhyyy.springboottemplate.domain.entity.OperationLog();
        log.setModule("系统登录");
        log.setOperation("用户登录");
        log.setMethod("POST");
        log.setRequestUrl("/api/user/login");
        log.setRequestParams("{\"username\":\"" + dto.getUsername() + "\",\"password\":\"******\"}");
        log.setOperatorId(loginVO.getId());
        log.setOperatorName(loginVO.getUsername());
        log.setOperatorRole(loginVO.getRole());
        log.setOperatorIp(getIpAddress(request));
        log.setDuration(System.currentTimeMillis() - startTime);
        log.setStatus(1);
        operationLogService.save(log);
        return Result.success(loginVO);
    }

    private String getIpAddress(HttpServletRequest request) {
        String ip = request.getHeader("X-Forwarded-For");
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("Proxy-Client-IP");
        }
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("WL-Proxy-Client-IP");
        }
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getRemoteAddr();
        }
        if (ip != null && ip.contains(",")) {
            ip = ip.split(",")[0].trim();
        }
        if ("0:0:0:0:0:0:0:1".equals(ip) || "::1".equals(ip)) {
            ip = "127.0.0.1";
        }
        return ip;
    }

    @Operation(summary = "用户注册")
    @PostMapping("/register")
    public Result<Void> register(@RequestBody RegisterDTO dto) {
        userService.register(dto);
        return Result.success();
    }

    @Operation(summary = "获取当前用户信息")
    @GetMapping("/current")
    public Result<UserVO> getCurrentUser() {
        return Result.success(userService.getCurrentUser());
    }

    @OperationLog(module = "个人中心", operation = "修改密码")
    @Operation(summary = "修改密码")
    @PostMapping("/password")
    public Result<Void> updatePassword(@RequestBody PasswordDTO dto) {
        userService.updatePassword(dto);
        return Result.success();
    }

    @Operation(summary = "更新用户信息")
    @PutMapping("/update")
    public Result<Void> updateUser(@RequestBody UserDTO dto) {
        userService.updateUser(dto);
        return Result.success();
    }        
    @OperationLog(module = "用户管理", operation = "编辑用户")
    @Operation(summary = "编辑用户（管理员）")
    @PutMapping("/edit")
    public Result<Void> editUser(@RequestBody UserDTO dto) {
        userService.editUser(dto);
        return Result.success();
    }

    @Operation(summary = "分页查询用户")
    @GetMapping("/page")
    public Result<IPage<UserVO>> pageList(UserQueryDTO dto) {
        return Result.success(userService.pageList(dto));
    }

    @Operation(summary = "根据ID获取用户")
    @GetMapping("/{id}")
    public Result<UserVO> getById(@PathVariable Long id) {
        return Result.success(userService.getById(id));
    }

    @OperationLog(module = "用户管理", operation = "新增用户")
    @Operation(summary = "新增用户")
    @PostMapping("/add")
    public Result<Void> add(@RequestBody UserDTO dto) {
        userService.add(dto);
        return Result.success();
    }

    @OperationLog(module = "用户管理", operation = "删除用户")
    @Operation(summary = "删除用户")
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        userService.delete(id);
        return Result.success();
    }

    @OperationLog(module = "用户管理", operation = "更新用户状态")
    @Operation(summary = "更新用户状态")
    @PutMapping("/status/{id}")
    public Result<Void> updateStatus(@PathVariable Long id, @RequestParam Integer status) {
        userService.updateStatus(id, status);
        return Result.success();
    }
}
