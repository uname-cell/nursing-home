package com.ykhyyy.springboottemplate.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ykhyyy.springboottemplate.domain.entity.Bill;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.math.BigDecimal;

/**
 * 费用账单Mapper
 */
@Mapper
public interface BillMapper extends BaseMapper<Bill> {

    /**
     * 统计未缴金额总和
     * @return 未缴金额
     */
    @Select("SELECT COALESCE(SUM(amount), 0) FROM t_bill WHERE status = 0 AND deleted = 0")
    BigDecimal sumUnpaidAmount();
}
