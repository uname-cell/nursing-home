package com.ykhyyy.springboottemplate.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.ykhyyy.springboottemplate.domain.dto.OperationLogQueryDTO;
import com.ykhyyy.springboottemplate.domain.entity.OperationLog;
import com.ykhyyy.springboottemplate.domain.vo.OperationLogVO;

/**
 * 操作日志服务接口
 */
public interface OperationLogService {

    /**
     * 分页查询操作日志
     */
    IPage<OperationLogVO> pageList(OperationLogQueryDTO dto);

    /**
     * 保存操作日志
     */
    void save(OperationLog operationLog);

    /**
     * 删除操作日志
     */
    void delete(Long id);

    /**
     * 清空操作日志
     */
    void clear();
}
