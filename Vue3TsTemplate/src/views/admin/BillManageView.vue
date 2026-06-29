<template>
  <div class="manage-page">
    <div class="top-stats-grid">
      <div v-for="(item, idx) in topStats" :key="idx" class="top-stat-card">
        <div class="top-stat-info">
          <div class="top-stat-label">{{ item.label }}</div>
          <div class="top-stat-value">{{ item.val }}</div>
          <div class="top-stat-sub">{{ item.sub }}</div>
        </div>
        <div class="top-stat-icon" :class="item.bg">
          <Icon :icon="item.icon" :width="22" :class="item.color" />
        </div>
      </div>
    </div>

    <div class="table-card">
      <div class="table-toolbar">
        <h3 class="table-title">费用账单<span class="table-count">共 {{ total }} 条</span></h3>
        <div class="toolbar-actions">
          <div class="search-box">
            <el-icon class="search-icon"><Search /></el-icon>
            <input v-model="queryParams.elderName" type="text" placeholder="搜索老人姓名..." class="search-input" @keyup.enter="handleSearch" />
          </div>
          <el-select v-model="queryParams.status" placeholder="状态" clearable style="width: 100px" @change="handleSearch">
            <el-option label="未缴" :value="0" />
            <el-option label="已缴" :value="1" />
          </el-select>
          <el-select v-model="queryParams.billType" placeholder="类型" clearable style="width: 100px" @change="handleSearch">
            <el-option label="床位费" value="bed" />
            <el-option label="餐饮费" value="meal" />
            <el-option label="护理费" value="care" />
            <el-option label="其他" value="other" />
          </el-select>
          <button class="add-btn" @click="handleAdd"><Icon icon="mdi:plus" :width="14" /><span>新增账单</span></button>
          <button class="add-btn" style="background: #f59e0b" @click="handleExport"><Icon icon="mdi:file-export" :width="14" /><span>导出报表</span></button>
        </div>
      </div>

      <div class="table-container">
        <el-table :data="tableData" style="width: 100%" v-loading="loading">
          <el-table-column prop="billNo" label="账单编号" width="180" />
          <el-table-column label="老人姓名" width="80">
            <template #default="{ row }">{{ row.elderName || '-' }}</template>
          </el-table-column>
          <el-table-column prop="billTypeText" label="费用类型" width="80" />
          <el-table-column label="金额" width="80">
            <template #default="{ row }">¥{{ row.amount }}</template>
          </el-table-column>
          <el-table-column prop="billMonth" label="账单月份" width="90" />
          <el-table-column label="状态" width="90" align="center">
            <template #default="{ row }">
              <el-tag :type="row.status === 1 ? 'success' : 'danger'" size="small" style="min-width: 50px">{{ row.statusText }}</el-tag>
            </template>
          </el-table-column>
          <el-table-column prop="payTime" label="缴费时间" width="180" />
          <el-table-column prop="remark" label="备注" min-width="80" show-overflow-tooltip />
          <el-table-column label="操作" width="180">
            <template #default="{ row }">
              <div class="action-btns">
                <el-button type="primary" link @click="handleEdit(row)">编辑</el-button>
                <!-- <el-button v-if="row.status === 0" type="success" link @click="handlePay(row)">缴费</el-button> -->
                <el-button type="danger" link @click="handleDelete(row)">删除</el-button>
              </div>
            </template>
          </el-table-column>
        </el-table>
      </div>

      <div class="table-footer">
        <el-pagination v-model:current-page="queryParams.pageNum" v-model:page-size="queryParams.pageSize" :total="total" :page-sizes="[10, 20, 50]" layout="total, sizes, prev, pager, next" @size-change="loadData" @current-change="loadData" />
      </div>
    </div>

    <!-- 新增/编辑弹窗 -->
    <el-dialog v-model="dialogVisible" :title="isEdit ? '编辑账单' : '新增账单'" width="500px">
      <el-form ref="formRef" :model="formData" :rules="formRules" label-width="100px">
        <el-form-item label="老人">
          <el-select v-model="formData.elderId" placeholder="请选择老人" style="width: 100%">
            <el-option v-for="elder in elderList" :key="elder.id" :label="elder.name" :value="elder.id" />
          </el-select>
        </el-form-item>
        <el-form-item label="费用类型">
          <el-select v-model="formData.billType" placeholder="请选择" style="width: 100%">
            <el-option label="床位费" value="bed" />
            <el-option label="餐饮费" value="meal" />
            <el-option label="护理费" value="care" />
            <el-option label="其他" value="other" />
          </el-select>
        </el-form-item>
        <el-form-item label="金额"><el-input-number v-model="formData.amount" :min="0" :precision="2" style="width: 100%" /></el-form-item>
        <el-form-item label="账单月份"><el-date-picker v-model="formData.billMonth" type="month" value-format="YYYY-MM" style="width: 100%" :disabled-date="disabledMonth" /></el-form-item>
        <el-form-item label="备注"><el-input v-model="formData.remark" type="textarea" :rows="2" /></el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" :loading="submitLoading" @click="handleSubmit">确定</el-button>
      </template>
    </el-dialog>

    <!-- 批量生成弹窗 -->
    <el-dialog v-model="generateDialogVisible" title="批量生成月度账单" width="400px">
      <el-form label-width="100px">
        <el-form-item label="账单月份">
          <el-date-picker v-model="generateMonth" type="month" value-format="YYYY-MM" placeholder="请选择月份" style="width: 100%" :disabled-date="disabledMonth" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="generateDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleGenerateSubmit">生成</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted, computed } from 'vue'
import { Search, Plus, Tickets, Money } from '@element-plus/icons-vue'
import { ElMessage, ElMessageBox, type FormInstance, type FormRules } from 'element-plus'
import { getBillPage, addBill, updateBill, deleteBill, payBill, generateMonthlyBills, exportBillList, type BillInfo } from '@/api/bill'
import { getInElders, type ElderInfo } from '@/api/elder'

const queryParams = reactive({ elderName: '', billType: '', status: undefined as number | undefined, billMonth: '', pageNum: 1, pageSize: 10 })
const tableData = ref<BillInfo[]>([])
const total = ref(0)
const loading = ref(false)
const dialogVisible = ref(false)
const generateDialogVisible = ref(false)
const isEdit = ref(false)
const formData = reactive<Partial<BillInfo>>({})
const elderList = ref<ElderInfo[]>([])
const generateMonth = ref('')
const formRef = ref<FormInstance>()
const submitLoading = ref(false)

// 禁用当前月份之前的月份
const disabledMonth = (time: Date) => {
  const now = new Date()
  return time.getFullYear() < now.getFullYear() ||
    (time.getFullYear() === now.getFullYear() && time.getMonth() < now.getMonth())
}

const formRules: FormRules = {
  elderId: [{ required: true, message: '请选择老人', trigger: 'change' }],
  billType: [{ required: true, message: '请选择费用类型', trigger: 'change' }],
  amount: [{ required: true, message: '请输入金额', trigger: 'blur' }],
  billMonth: [{ required: true, message: '请选择账单月份', trigger: 'change' }]
}

const topStats = computed(() => {
  const unpaid = tableData.value.filter(b => b.status === 0)
  const unpaidAmount = unpaid.reduce((sum, b) => sum + (b.amount || 0), 0)
  return [
    { label: '账单总数', val: total.value, sub: '全部账单', icon: 'mdi:receipt-text', color: 'text-blue', bg: 'bg-blue' },
    { label: '已缴费', val: tableData.value.filter(b => b.status === 1).length, sub: '已完成', icon: 'mdi:check-circle', color: 'text-emerald', bg: 'bg-emerald' },
    { label: '未缴费', val: unpaid.length, sub: '待处理', icon: 'mdi:alert-circle', color: 'text-orange', bg: 'bg-orange' },
    { label: '未缴金额', val: `¥${unpaidAmount.toFixed(2)}`, sub: '待收款', icon: 'mdi:currency-cny', color: 'text-red', bg: 'bg-red' }
  ]
})

const loadData = async () => { loading.value = true; try { const res = await getBillPage(queryParams) as any; tableData.value = res.data.records || []; total.value = res.data.total || 0 } finally { loading.value = false } }
const loadElders = async () => { try { const res = await getInElders() as any; elderList.value = res.data || [] } catch (e) { console.error(e) } }
const handleSearch = () => { queryParams.pageNum = 1; loadData() }
const handleAdd = () => { isEdit.value = false; Object.assign(formData, { id: undefined, elderId: undefined, billType: 'bed', amount: 0, billMonth: '', remark: '' }); loadElders(); dialogVisible.value = true }
const handleEdit = (row: BillInfo) => { isEdit.value = true; Object.assign(formData, { ...row }); loadElders(); dialogVisible.value = true }
const handleSubmit = async () => {
  if (!formRef.value) return
  try {
    await formRef.value.validate()
    submitLoading.value = true
    if (isEdit.value) { await updateBill(formData); ElMessage.success('更新成功') }
    else { await addBill(formData); ElMessage.success('新增成功') }
    dialogVisible.value = false; loadData()
  } catch (e: any) { if (e !== 'cancel' && e?.message) ElMessage.error(e.message) }
  finally { submitLoading.value = false }
}
const handlePay = async (row: BillInfo) => { try { await ElMessageBox.confirm('确定登记缴费吗？', '提示', { type: 'warning' }); await payBill(row.id); ElMessage.success('缴费成功'); loadData() } catch (e) { if (e !== 'cancel') console.error(e) } }
const handleDelete = async (row: BillInfo) => { try { await ElMessageBox.confirm('确定删除该账单吗？', '提示', { type: 'warning' }); await deleteBill(row.id); ElMessage.success('删除成功'); loadData() } catch (e) { if (e !== 'cancel') console.error(e) } }
const handleGenerate = () => { generateMonth.value = ''; generateDialogVisible.value = true }
const handleGenerateSubmit = async () => { if (!generateMonth.value) { ElMessage.warning('请选择月份'); return } try { await generateMonthlyBills(generateMonth.value); ElMessage.success('生成成功'); generateDialogVisible.value = false; loadData() } catch (e) { console.error(e) } }

const handleExport = async () => {
  try {
    const res = await exportBillList(queryParams) as any
    const data = res.data || []
    if (data.length === 0) {
      ElMessage.warning('没有可导出的数据')
      return
    }
    // 生成CSV内容
    const headers = ['账单编号', '老人姓名', '费用类型', '金额', '账单月份', '状态', '缴费时间', '备注']
    const rows = data.map((item: BillInfo) => [
      item.billNo,
      item.elderName || '',
      item.billTypeText || '',
      item.amount,
      item.billMonth,
      item.statusText || '',
      item.payTime || '',
      item.remark || ''
    ])
    const csvContent = '\uFEFF' + headers.join(',') + '\n' + rows.map((row: any[]) => row.map(cell => `"${cell}"`).join(',')).join('\n')
    // 下载文件
    const blob = new Blob([csvContent], { type: 'text/csv;charset=utf-8;' })
    const link = document.createElement('a')
    link.href = URL.createObjectURL(blob)
    link.download = `费用账单报表_${new Date().toISOString().slice(0,10)}.csv`
    link.click()
    ElMessage.success('导出成功')
  } catch (e) {
    console.error(e)
    ElMessage.error('导出失败')
  }
}

onMounted(() => { loadData() })
</script>

<style scoped>
.manage-page { width: 100%; }
.top-stats-grid { display: grid; grid-template-columns: repeat(4, 1fr); gap: 16px; margin-bottom: 24px; }
.top-stat-card { background: white; padding: 20px; border-radius: 16px; box-shadow: 0 1px 3px rgba(0,0,0,0.05); display: flex; justify-content: space-between; align-items: center; }
.top-stat-label { font-size: 12px; color: #94a3b8; margin-bottom: 4px; }
.top-stat-value { font-size: 24px; font-weight: 700; color: #1e293b; margin-bottom: 4px; }
.top-stat-sub { font-size: 10px; color: #94a3b8; }
.top-stat-icon { padding: 12px; border-radius: 12px; }
.top-stat-icon.bg-blue { background: rgba(59, 130, 246, 0.1); }
.top-stat-icon.bg-emerald { background: rgba(16, 185, 129, 0.1); }
.top-stat-icon.bg-orange { background: rgba(249, 115, 22, 0.1); }
.top-stat-icon.bg-red { background: rgba(239, 68, 68, 0.1); }
.text-blue { color: #3b82f6; } .text-emerald { color: #10b981; } .text-orange { color: #f97316; } .text-red { color: #ef4444; }
.table-card { background: white; border-radius: 16px; box-shadow: 0 1px 3px rgba(0,0,0,0.05); overflow: hidden; }
.table-toolbar { padding: 20px; border-bottom: 1px solid #f1f5f9; display: flex; justify-content: space-between; align-items: center; flex-wrap: wrap; gap: 16px; }
.table-title { font-weight: 700; font-size: 14px; color: #1e293b; margin: 0; padding-left: 12px; border-left: 4px solid #3b82f6; display: flex; align-items: center; gap: 8px; }
.table-count { font-size: 10px; background: #f1f5f9; color: #64748b; padding: 2px 8px; border-radius: 9999px; font-weight: 400; }
.toolbar-actions { display: flex; gap: 12px; align-items: center; flex-wrap: wrap; }
.search-box { position: relative; width: 180px; }
.search-icon { position: absolute; left: 12px; top: 50%; transform: translateY(-50%); color: #94a3b8; }
.search-input { width: 100%; padding: 8px 16px 8px 36px; background: #f8fafc; border: 1px solid #e2e8f0; border-radius: 8px; font-size: 12px; }
.search-input:focus { outline: none; border-color: #3b82f6; background: white; }
.add-btn { padding: 8px 12px; background: #3b82f6; border: none; border-radius: 8px; color: white; font-size: 12px; font-weight: 500; cursor: pointer; display: flex; align-items: center; gap: 8px; }
.add-btn:hover { opacity: 0.9; }
.table-container { padding: 0 20px; }
.table-footer { padding: 16px 20px; display: flex; justify-content: flex-end; }
.action-btns { display: flex; flex-wrap: nowrap; gap: 4px; }
@media (max-width: 1024px) { .top-stats-grid { grid-template-columns: repeat(2, 1fr); } }
:deep(.el-table .el-table__cell) { overflow: visible; }
</style>
