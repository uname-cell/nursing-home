package com.ykhyyy.springboottemplate.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ykhyyy.springboottemplate.domain.dto.BillDTO;
import com.ykhyyy.springboottemplate.domain.dto.BillQueryDTO;
import com.ykhyyy.springboottemplate.domain.entity.Bill;
import com.ykhyyy.springboottemplate.domain.entity.Elder;
import com.ykhyyy.springboottemplate.domain.entity.Room;
import com.ykhyyy.springboottemplate.domain.vo.BillVO;
import com.ykhyyy.springboottemplate.exception.BusinessException;
import com.ykhyyy.springboottemplate.mapper.BillMapper;
import com.ykhyyy.springboottemplate.mapper.ElderMapper;
import com.ykhyyy.springboottemplate.mapper.RoomMapper;
import com.ykhyyy.springboottemplate.service.BillService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 费用账单服务实现
 */
@Service
public class BillServiceImpl implements BillService {

    @Autowired
    private BillMapper billMapper;

    @Autowired
    private ElderMapper elderMapper;

    @Autowired
    private RoomMapper roomMapper;

    @Override
    public IPage<BillVO> pageList(BillQueryDTO dto) {
        Page<Bill> page = new Page<>(dto.getPageNum(), dto.getPageSize());
        LambdaQueryWrapper<Bill> wrapper = new LambdaQueryWrapper<>();
        if (dto.getElderId() != null) {
            wrapper.eq(Bill::getElderId, dto.getElderId());
        }
        // 按老人姓名模糊查询
        if (StringUtils.hasText(dto.getElderName())) {
            LambdaQueryWrapper<Elder> elderWrapper = new LambdaQueryWrapper<>();
            elderWrapper.like(Elder::getName, dto.getElderName());
            List<Elder> elders = elderMapper.selectList(elderWrapper);
            if (!elders.isEmpty()) {
                List<Long> elderIds = elders.stream().map(Elder::getId).collect(Collectors.toList());
                wrapper.in(Bill::getElderId, elderIds);
            } else {
                // 没有匹配的老人，返回空结果
                wrapper.eq(Bill::getElderId, -1);
            }
        }
        if (StringUtils.hasText(dto.getBillType())) {
            wrapper.eq(Bill::getBillType, dto.getBillType());
        }
        if (StringUtils.hasText(dto.getBillMonth())) {
            wrapper.eq(Bill::getBillMonth, dto.getBillMonth());
        }
        if (dto.getStatus() != null) {
            wrapper.eq(Bill::getStatus, dto.getStatus());
        }
        wrapper.orderByDesc(Bill::getCreateTime);
        IPage<Bill> billPage = billMapper.selectPage(page, wrapper);
        return billPage.convert(this::convertToVO);
    }

    @Override
    public List<BillVO> getUnpaidBills() {
        LambdaQueryWrapper<Bill> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Bill::getStatus, 0);
        wrapper.orderByDesc(Bill::getCreateTime);
        return billMapper.selectList(wrapper).stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
    }

    @Override
    public BillVO getById(Long id) {
        Bill bill = billMapper.selectById(id);
        if (bill == null) {
            throw new BusinessException("账单不存在");
        }
        return convertToVO(bill);
    }

    @Override
    public void add(BillDTO dto) {
        // 验证老人存在
        if (dto.getElderId() == null) {
            throw new BusinessException("请选择老人");
        }
        Elder elder = elderMapper.selectById(dto.getElderId());
        if (elder == null) {
            throw new BusinessException("老人不存在");
        }
        Bill bill = new Bill();
        BeanUtils.copyProperties(dto, bill);
        bill.setBillNo(generateBillNo());
        bill.setStatus(0);
        billMapper.insert(bill);
    }

    @Override
    public void update(BillDTO dto) {
        Bill bill = billMapper.selectById(dto.getId());
        if (bill == null) {
            throw new BusinessException("账单不存在");
        }
        if (bill.getStatus() != null && bill.getStatus() == 1) {
            throw new BusinessException("已缴费账单无法修改");
        }
        BeanUtils.copyProperties(dto, bill);
        billMapper.updateById(bill);
    }

    @Override
    public void pay(Long id) {
        Bill bill = billMapper.selectById(id);
        if (bill == null) {
            throw new BusinessException("账单不存在");
        }
        if (bill.getStatus() != null && bill.getStatus() == 1) {
            throw new BusinessException("该账单已缴费");
        }
        bill.setStatus(1);
        bill.setPayTime(LocalDateTime.now());
        billMapper.updateById(bill);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void generateMonthlyBills(String billMonth) {
        // 查询所有在住老人
        LambdaQueryWrapper<Elder> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Elder::getStatus, 1);
        List<Elder> elders = elderMapper.selectList(wrapper);
        if (elders.isEmpty()) {
            throw new BusinessException("无在住老人，无法生成账单");
        }
        int generatedCount = 0;
        for (Elder elder : elders) {
            // 生成床位费
            if (elder.getRoomId() != null) {
                // 检查是否已生成该月账单（防止重复生成）
                LambdaQueryWrapper<Bill> existWrapper = new LambdaQueryWrapper<>();
                existWrapper.eq(Bill::getElderId, elder.getId())
                        .eq(Bill::getBillType, "bed")
                        .eq(Bill::getBillMonth, billMonth);
                if (billMapper.selectCount(existWrapper) > 0) {
                    continue; // 已有账单，跳过
                }
                Room room = roomMapper.selectById(elder.getRoomId());
                if (room != null && room.getPrice() != null) {
                    Bill bill = new Bill();
                    bill.setBillNo(generateBillNo());
                    bill.setElderId(elder.getId());
                    bill.setBillType("bed");
                    bill.setAmount(room.getPrice());
                    bill.setBillMonth(billMonth);
                    bill.setStatus(0);
                    bill.setRemark(billMonth + " 床位费");
                    billMapper.insert(bill);
                    generatedCount++;
                }
            }
        }
        if (generatedCount == 0) {
            throw new BusinessException("所有在住老人该月账单已生成，无需重复生成");
        }
    }

    @Override
    public void delete(Long id) {
        Bill bill = billMapper.selectById(id);
        if (bill == null) {
            throw new BusinessException("账单不存在");
        }
        billMapper.deleteById(id);
    }

    @Override
    public List<BillVO> exportList(BillQueryDTO dto) {
        LambdaQueryWrapper<Bill> wrapper = new LambdaQueryWrapper<>();
        if (dto.getElderId() != null) {
            wrapper.eq(Bill::getElderId, dto.getElderId());
        }
        // 按老人姓名模糊查询
        if (StringUtils.hasText(dto.getElderName())) {
            LambdaQueryWrapper<Elder> elderWrapper = new LambdaQueryWrapper<>();
            elderWrapper.like(Elder::getName, dto.getElderName());
            List<Elder> elders = elderMapper.selectList(elderWrapper);
            if (!elders.isEmpty()) {
                List<Long> elderIds = elders.stream().map(Elder::getId).collect(Collectors.toList());
                wrapper.in(Bill::getElderId, elderIds);
            } else {
                wrapper.eq(Bill::getElderId, -1);
            }
        }
        if (StringUtils.hasText(dto.getBillType())) {
            wrapper.eq(Bill::getBillType, dto.getBillType());
        }
        if (StringUtils.hasText(dto.getBillMonth())) {
            wrapper.eq(Bill::getBillMonth, dto.getBillMonth());
        }
        if (dto.getStatus() != null) {
            wrapper.eq(Bill::getStatus, dto.getStatus());
        }
        wrapper.orderByDesc(Bill::getCreateTime);
        return billMapper.selectList(wrapper).stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
    }

    private static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private BillVO convertToVO(Bill bill) {
        BillVO vo = new BillVO();
        BeanUtils.copyProperties(bill, vo);
        vo.setBillTypeText(getBillTypeText(bill.getBillType()));
        vo.setStatusText(bill.getStatus() != null && bill.getStatus() == 1 ? "已缴" : "未缴");
        // 格式化时间
        if (bill.getPayTime() != null) {
            vo.setPayTime(bill.getPayTime().format(DATE_TIME_FORMATTER));
        }
        if (bill.getCreateTime() != null) {
            vo.setCreateTime(bill.getCreateTime().format(DATE_TIME_FORMATTER));
        }
        // 查询老人姓名和房间信息
        if (bill.getElderId() != null) {
            Elder elder = elderMapper.selectById(bill.getElderId());
            if (elder != null) {
                vo.setElderName(elder.getName());
                // 查询房间信息
                if (elder.getRoomId() != null) {
                    Room room = roomMapper.selectById(elder.getRoomId());
                    if (room != null) {
                        vo.setRoomInfo(room.getRoomNo() + "-" + room.getBedNo() + "床");
                    }
                }
            }
        }
        return vo;
    }

    private String getBillTypeText(String billType) {
        if (billType == null) return "";
        switch (billType) {
            case "bed": return "床位费";
            case "meal": return "餐饮费";
            case "care": return "护理费";
            case "other": return "其他";
            default: return billType;
        }
    }

    private String generateBillNo() {
        return "BILL" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss")) +
                String.format("%03d", (int)(Math.random() * 1000));
    }

    @Override
    public List<BillVO> getByElderId(Long elderId) {
        LambdaQueryWrapper<Bill> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Bill::getElderId, elderId);
        wrapper.orderByDesc(Bill::getCreateTime);
        return billMapper.selectList(wrapper).stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
    }
}
