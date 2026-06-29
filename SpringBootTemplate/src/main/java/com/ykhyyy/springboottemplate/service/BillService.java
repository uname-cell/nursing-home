package com.ykhyyy.springboottemplate.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.ykhyyy.springboottemplate.domain.dto.BillDTO;
import com.ykhyyy.springboottemplate.domain.dto.BillQueryDTO;
import com.ykhyyy.springboottemplate.domain.vo.BillVO;

import java.util.List;

/**
 * 费用账单服务接口
 */
public interface BillService {

    /**
     * 分页查询账单
     */
    IPage<BillVO> pageList(BillQueryDTO dto);

    /**
     * 获取未缴账单列表
     */
    List<BillVO> getUnpaidBills();

    /**
     * 根据ID获取账单
     */
    BillVO getById(Long id);

    /**
     * 新增账单
     */
    void add(BillDTO dto);

    /**
     * 更新账单
     */
    void update(BillDTO dto);

    /**
     * 根据老人ID获取账单列表
     */
    List<BillVO> getByElderId(Long elderId);

    /**
     * 缴费
     */
    void pay(Long id);

    /**
     * 批量生成月度账单
     */
    void generateMonthlyBills(String billMonth);

    /**
     * 删除账单
     */
    void delete(Long id);

    /**
     * 导出账单列表
     */
    List<BillVO> exportList(BillQueryDTO dto);
}
