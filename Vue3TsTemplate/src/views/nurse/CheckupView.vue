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
        <h3 class="table-title">体检记录<span class="table-count">共 {{ total }} 条</span></h3>
        <div class="toolbar-actions">
          <el-select v-model="queryParams.elderId" placeholder="选择老人" clearable filterable style="width: 150px" @change="handleSearch">
            <el-option v-for="e in elderList" :key="e.id" :label="e.name" :value="e.id" />
          </el-select>
          <el-date-picker v-model="dateRange" type="daterange" range-separator="至" start-placeholder="开始日期" end-placeholder="结束日期" value-format="YYYY-MM-DD" style="width: 240px" @change="handleDateChange" />
          <button class="add-btn" @click="handleAdd"><Icon icon="mdi:plus" :width="14" /><span>新增体检</span></button>
        </div>
      </div>

      <div class="table-container">
        <el-table :data="tableData" style="width: 100%" v-loading="loading">
          <el-table-column prop="elderName" label="老人姓名" width="100" />
          <el-table-column prop="recordDate" label="体检日期" width="120" />
          <el-table-column prop="bloodPressure" label="血压" width="100" />
          <el-table-column prop="heartRate" label="心率" width="80" />
          <el-table-column prop="bloodSugar" label="血糖" width="80" />
          <el-table-column prop="temperature" label="体温" width="80" />
          <el-table-column prop="weight" label="体重" width="80" />
          <el-table-column prop="note" label="备注" min-width="150" show-overflow-tooltip />
          <el-table-column prop="operatorName" label="操作人" min-width="120" show-overflow-tooltip />
          <el-table-column label="操作" width="120">
            <template #default="{ row }">
              <div class="action-btns">
                <el-button type="primary" link @click="handleEdit(row)">编辑</el-button>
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
    <el-dialog v-model="dialogVisible" :title="isEdit ? '编辑体检记录' : '新增体检记录'" width="600px">
      <el-form ref="formRef" :model="formData" :rules="formRules" label-width="80px">
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="老人" prop="elderId">
              <el-select v-model="formData.elderId" placeholder="请选择" style="width: 100%" :disabled="isEdit">
                <el-option v-for="e in elderList" :key="e.id" :label="e.name" :value="e.id" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="日期" prop="recordDate">
              <el-date-picker v-model="formData.recordDate" type="date" value-format="YYYY-MM-DD" style="width: 100%" :disabled-date="disabledDate" />
            </el-form-item>
          </el-col>
          <el-col :span="12"><el-form-item label="血压"><el-input v-model="formData.bloodPressure" placeholder="如：140/90" /></el-form-item></el-col>
          <el-col :span="12"><el-form-item label="心率"><el-input-number v-model="formData.heartRate" :min="40" :max="180" style="width: 100%" /></el-form-item></el-col>
          <el-col :span="12"><el-form-item label="血糖"><el-input-number v-model="formData.bloodSugar" :min="2.0" :max="30.0" :precision="1" style="width: 100%" /></el-form-item></el-col>
          <el-col :span="12"><el-form-item label="体温"><el-input-number v-model="formData.temperature" :min="30.0" :max="45.0" :precision="1" style="width: 100%" /></el-form-item></el-col>
          <el-col :span="12"><el-form-item label="体重"><el-input-number v-model="formData.weight" :min="20" :max="300" :precision="1" style="width: 100%" /></el-form-item></el-col>
          <el-col :span="24"><el-form-item label="备注"><el-input v-model="formData.note" type="textarea" :rows="2" /></el-form-item></el-col>
        </el-row>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" :loading="submitLoading" @click="handleSubmit">确定</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted, computed } from 'vue'
import { Search, Plus, FirstAidKit } from '@element-plus/icons-vue'
import { ElMessage, ElMessageBox, type FormInstance, type FormRules } from 'element-plus'
import { getHealthRecordPage, addCheckup, updateHealthRecord, deleteHealthRecord, getCheckupStats, type HealthRecordInfo, type CheckupStatsInfo } from '@/api/healthRecord'
import { getInElders, type ElderInfo } from '@/api/elder'

const queryParams = reactive({ elderId: undefined as number | undefined, recordType: 'checkup', startDate: '', endDate: '', pageNum: 1, pageSize: 10 })
const tableData = ref<HealthRecordInfo[]>([])
const total = ref(0)
const loading = ref(false)
const dialogVisible = ref(false)
const isEdit = ref(false)
const formData = reactive<Partial<HealthRecordInfo>>({})
const elderList = ref<ElderInfo[]>([])
const dateRange = ref<[string, string] | null>(null)
const formRef = ref<FormInstance>()
const submitLoading = ref(false)
const statsData = ref<CheckupStatsInfo>({ totalCount: 0, todayCount: 0, weekCount: 0, abnormalCount: 0 })

// 禁用今天之前的日期
const disabledDate = (time: Date) => time.getTime() < Date.now() - 24 * 60 * 60 * 1000

const formRules: FormRules = {
  elderId: [{ required: true, message: '请选择老人', trigger: 'change' }],
  recordDate: [{ required: true, message: '请选择日期', trigger: 'change' }]
}

const topStats = computed(() => [
  { label: '体检总数', val: statsData.value.totalCount, sub: '全部记录', icon: 'mdi:stethoscope', color: 'text-blue', bg: 'bg-blue' },
  { label: '今日体检', val: statsData.value.todayCount, sub: '今日新增', icon: 'mdi:calendar-check', color: 'text-emerald', bg: 'bg-emerald' },
  { label: '本周体检', val: statsData.value.weekCount, sub: '本周新增', icon: 'mdi:calendar-week', color: 'text-orange', bg: 'bg-orange' },
  { label: '异常记录', val: statsData.value.abnormalCount, sub: '需关注', icon: 'mdi:alert-circle', color: 'text-red', bg: 'bg-red' }
])

const loadStats = async () => { try { const res = await getCheckupStats() as any; statsData.value = res.data || { totalCount: 0, todayCount: 0, weekCount: 0, abnormalCount: 0 } } catch (e) { console.error(e) } }
const loadData = async () => { loading.value = true; try { const res = await getHealthRecordPage(queryParams) as any; tableData.value = res.data.records || []; total.value = res.data.total || 0 } finally { loading.value = false } }
const loadElders = async () => { try { const res = await getInElders() as any; elderList.value = res.data || [] } catch (e) { console.error(e) } }
const handleSearch = () => { queryParams.pageNum = 1; loadData() }
const handleDateChange = (val: [string, string] | null) => { queryParams.startDate = val?.[0] || ''; queryParams.endDate = val?.[1] || ''; handleSearch() }
const handleAdd = () => { isEdit.value = false; Object.assign(formData, { id: undefined, elderId: undefined, recordDate: new Date().toISOString().split('T')[0], bloodPressure: '', heartRate: undefined, bloodSugar: undefined, temperature: undefined, weight: undefined, note: '' }); dialogVisible.value = true }
const handleEdit = (row: HealthRecordInfo) => { isEdit.value = true; Object.assign(formData, { ...row }); dialogVisible.value = true }
const handleSubmit = async () => {
  if (!formRef.value) return
  try {
    await formRef.value.validate()
    submitLoading.value = true
    if (isEdit.value) { await updateHealthRecord(formData); ElMessage.success('更新成功') }
    else { await addCheckup(formData); ElMessage.success('新增成功') }
    dialogVisible.value = false; loadData(); loadStats()
  } catch (e: any) { if (e !== 'cancel' && e?.message) ElMessage.error(e.message) }
  finally { submitLoading.value = false }
}
const handleDelete = async (row: HealthRecordInfo) => { try { await ElMessageBox.confirm('确定删除该记录吗？', '提示', { type: 'warning' }); await deleteHealthRecord(row.id); ElMessage.success('删除成功'); loadData(); loadStats() } catch (e) { if (e !== 'cancel') console.error(e) } }

onMounted(() => { loadData(); loadElders(); loadStats() })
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
.table-title { font-weight: 700; font-size: 14px; color: #1e293b; margin: 0; padding-left: 12px; border-left: 4px solid #14b8a6; display: flex; align-items: center; gap: 8px; }
.table-count { font-size: 10px; background: #f1f5f9; color: #64748b; padding: 2px 8px; border-radius: 9999px; font-weight: 400; }
.toolbar-actions { display: flex; gap: 12px; align-items: center; }
.add-btn { padding: 8px 12px; background: #14b8a6; border: none; border-radius: 8px; color: white; font-size: 12px; font-weight: 500; cursor: pointer; display: flex; align-items: center; gap: 8px; }
.add-btn:hover { background: #0d9488; }
.table-container { padding: 0 20px; }
.table-footer { padding: 16px 20px; display: flex; justify-content: flex-end; }
.action-btns { display: flex; flex-wrap: nowrap; gap: 4px; }
@media (max-width: 1024px) { .top-stats-grid { grid-template-columns: repeat(2, 1fr); } }
</style>
