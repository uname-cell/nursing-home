package com.ykhyyy.springboottemplate.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.ykhyyy.springboottemplate.domain.dto.RepairDTO;
import com.ykhyyy.springboottemplate.domain.dto.RepairQueryDTO;
import com.ykhyyy.springboottemplate.domain.vo.RepairVO;

import java.util.List;
import java.util.Map;

/**
 * 维修记录服务接口
 */
public interface RepairService {

    /**
     * 分页查询维修记录
     */
    IPage<RepairVO> pageList(RepairQueryDTO dto);

    /**
     * 获取待处理维修列表
     */
    List<RepairVO> getPendingRepairs();

    /**
     * 根据ID获取维修记录
     */
    RepairVO getById(Long id);

    /**
     * 报修登记
     */
    void add(RepairDTO dto);

    /**
     * 更新维修记录
     */
    void update(RepairDTO dto);

    /**
     * 根据房间ID获取维修记录列表
     */
    List<RepairVO> getByRoomId(Long roomId);

    List<RepairVO> getByReporterId(Long reporterId);

    /**
     * 接单处理
     */
    void handle(Long id, String handleNote);

    /**
     * 完成维修
     */
    void finish(Long id, String handleNote);

    /**
     * 删除维修记录
     */
    void delete(Long id);

    /**
     * 获取维修统计汇总
     */
    Map<String, Object> getStatistics();
}
