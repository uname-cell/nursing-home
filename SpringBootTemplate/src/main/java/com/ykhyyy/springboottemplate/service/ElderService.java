package com.ykhyyy.springboottemplate.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.ykhyyy.springboottemplate.domain.dto.ElderDTO;
import com.ykhyyy.springboottemplate.domain.dto.ElderQueryDTO;
import com.ykhyyy.springboottemplate.domain.vo.ElderVO;
import com.ykhyyy.springboottemplate.utils.Result;

import java.util.List;

/**
 * 老人服务接口
 */
public interface ElderService {

    /**
     * 分页查询老人
     */
    IPage<ElderVO> pageList(ElderQueryDTO dto);

    /**
     * 获取所有在住老人列表
     */
    List<ElderVO> getInElders();

    /**
     * 根据ID获取老人
     */
    ElderVO getById(Long id);

    /**
     * 入住登记（新增老人）
     */
    void checkIn(ElderDTO dto);

    /**
     * 更新老人信息
     */
    void update(ElderDTO dto);

    /**
     * 更新老人健康信息
     */
    void updateHealth(ElderDTO dto);

    /**
     * 退住办理
     */
    void checkOut(Long id);

    /**
     * 删除老人
     */
    void delete(Long id);

    /**
     * 发送短信验证码（需先验证身份）
     */
    Result<String> sendSmsCode(String idCard, String phone);

    /**
     * 验证身份并发送验证码
     */
    Result<String> verifyAndSendCode(String idCard, String phone);

    /**
     * 老人登录
     */
    Result<ElderVO> elderLogin(String idCard, String phone, String code);
}
