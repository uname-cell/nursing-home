package com.ykhyyy.springboottemplate.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.ykhyyy.springboottemplate.domain.dto.HealthRecordDTO;
import com.ykhyyy.springboottemplate.domain.dto.HealthRecordQueryDTO;
import com.ykhyyy.springboottemplate.domain.vo.CheckupStatsVO;
import com.ykhyyy.springboottemplate.domain.vo.HealthRecordVO;

import java.util.List;

/**
 * 健康记录服务接口
 */
public interface HealthRecordService {

    /**
     * 获取体检统计数据
     */
    CheckupStatsVO getCheckupStats();

    /**
     * 分页查询健康记录
     */
    IPage<HealthRecordVO> pageList(HealthRecordQueryDTO dto);

    /**
     * 获取老人体检记录
     */
    List<HealthRecordVO> getCheckupList(Long elderId);

    /**
     * 获取老人用药记录
     */
    List<HealthRecordVO> getMedicationList(Long elderId);

    /**
     * 获取老人护理记录
     */
    List<HealthRecordVO> getCareList(Long elderId);

    /**
     * 根据ID获取记录
     */
    HealthRecordVO getById(Long id);

    /**
     * 新增体检记录
     */
    void addCheckup(HealthRecordDTO dto);

    /**
     * 新增用药记录
     */
    void addMedication(HealthRecordDTO dto);

    /**
     * 新增护理记录
     */
    void addCare(HealthRecordDTO dto);

    /**
     * 更新记录
     */
    void update(HealthRecordDTO dto);

    /**
     * 删除记录
     */
    void delete(Long id);
}
