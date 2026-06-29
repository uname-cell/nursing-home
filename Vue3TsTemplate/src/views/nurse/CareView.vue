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
        <h3 class="table-title">护理记录<span class="table-count">共 {{ total }} 条</span></h3>
        <div class="toolbar-actions">
          <el-select v-model="queryParams.elderId" placeholder="选择老人" clearable filterable style="width: 150px" @change="handleSearch">
            <el-option v-for="e in elderList" :key="e.id" :label="e.name" :value="e.id" />
          </el-select>
          <el-date-picker v-model="dateRange" type="daterange" range-separator="至" start-placeholder="开始日期" end-placeholder="结束日期" value-format="YYYY-MM-DD" style="width: 240px" @change="handleDateChange" />
          <button class="add-btn" @click="handleAdd"><Icon icon="mdi:plus" :width="14" /><span>新增护理</span></button>
        </div>
      </div>

      <div class="table-container">
        <el-table :data="tableData" style="width: 100%" v-loading="loading">
          <el-table-column prop="elderName" label="老人姓名" width="100" />
          <el-table-column prop="recordDate" label="护理日期" width="120" />
          <el-table-column prop="careTypeText" label="护理类型" width="100" />
          <el-table-column prop="careContent" label="护理内容" min-width="250" show-overflow-tooltip />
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
    <el-dialog v-model="dialogVisible" :title="isEdit ? '编辑护理记录' : '新增护理记录'" width="500px">
      <el-form ref="formRef" :model="formData" :rules="formRules" label-width="80px">
        <el-form-item label="老人" prop="elderId">
          <el-select v-model="formData.elderId" placeholder="请选择" style="width: 100%" :disabled="isEdit">
            <el-option v-for="e in elderList" :key="e.id" :label="e.name" :value="e.id" />
          </el-select>
        </el-form-item>
        <el-form-item label="日期" prop="recordDate">
          <el-date-picker v-model="formData.recordDate" type="date" value-format="YYYY-MM-DD" style="width: 100%" :disabled-date="disabledDate" />
        </el-form-item>
        <el-form-item label="护理类型" prop="careType">
          <el-select v-model="formData.careType" placeholder="请选择" style="width: 100%">
            <el-option label="日常护理" value="daily" />
            <el-option label="特殊护理" value="special" />
            <el-option label="康复护理" value="rehab" />
          </el-select>
        </el-form-item>
        <el-form-item label="护理内容" prop="careContent">
          <el-input v-model="formData.careContent" type="textarea" :rows="3" placeholder="请输入护理内容" />
        </el-form-item>
        <el-form-item label="备注">
          <el-input v-model="formData.note" type="textarea" :rows="2" />
        </el-form-item>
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
import { Search, Plus, Document } from '@element-plus/icons-vue'
import { ElMessage, ElMessageBox, type FormInstance, type FormRules } from 'element-plus'
import { getHealthRecordPage, addCare, updateHealthRecord, deleteHealthRecord, type HealthRecordInfo } from '@/api/healthRecord'
import { getInElders, type ElderInfo } from '@/api/elder'

const queryParams = reactive({ elderId: undefined as number | undefined, recordType: 'care', startDate: '', endDate: '', pageNum: 1, pageSize: 10 })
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

// 禁用今天之前的日期
const disabledDate = (time: Date) => time.getTime() < Date.now() - 24 * 60 * 60 * 1000

const formRules: FormRules = {
  elderId: [{ required: true, message: '请选择老人', trigger: 'change' }],
  recordDate: [{ required: true, message: '请选择日期', trigger: 'change' }],
  careType: [{ required: true, message: '请选择护理类型', trigger: 'change' }],
  careContent: [{ required: true, message: '请输入护理内容', trigger: 'blur' }]
}

const topStats = computed(() => [
  { label: '护理总数', val: total.value, sub: '全部记录', icon: 'mdi:heart-pulse', color: 'text-blue', bg: 'bg-blue' },
  { label: '今日护理', val: tableData.value.filter(r => r.recordDate === new Date().toISOString().split('T')[0]).length, sub: '今日新增', icon: 'mdi:calendar-check', color: 'text-emerald', bg: 'bg-emerald' },
  { label: '日常护理', val: tableData.value.filter(r => r.careType === 'daily').length, sub: '日常记录', icon: 'mdi:account-heart', color: 'text-orange', bg: 'bg-orange' },
  { label: '特殊护理', val: tableData.value.filter(r => r.careType === 'special').length, sub: '特殊记录', icon: 'mdi:medical-bag', color: 'text-purple', bg: 'bg-purple' }
])

const loadData = async () => { loading.value = true; try { const res = await getHealthRecordPage(queryParams) as any; tableData.value = res.data.records || []; total.value = res.data.total || 0 } finally { loading.value = false } }
const loadElders = async () => { try { const res = await getInElders() as any; elderList.value = res.data || [] } catch (e) { console.error(e) } }
const handleSearch = () => { queryParams.pageNum = 1; loadData() }
const handleDateChange = (val: [string, string] | null) => { queryParams.startDate = val?.[0] || ''; queryParams.endDate = val?.[1] || ''; handleSearch() }
const handleAdd = () => { isEdit.value = false; Object.assign(formData, { id: undefined, elderId: undefined, recordDate: new Date().toISOString().split('T')[0], careType: 'daily', careContent: '', note: '' }); dialogVisible.value = true }
const handleEdit = (row: HealthRecordInfo) => { isEdit.value = true; Object.assign(formData, { ...row }); dialogVisible.value = true }
const handleSubmit = async () => {
  if (!formRef.value) return
  try {
    await formRef.value.validate()
    submitLoading.value = true
    if (isEdit.value) { await updateHealthRecord(formData); ElMessage.success('更新成功') }
    else { await addCare(formData); ElMessage.success('新增成功') }
    dialogVisible.value = false; loadData()
  } catch (e: any) { if (e !== 'cancel' && e?.message) ElMessage.error(e.message) }
  finally { submitLoading.value = false }
}
const handleDelete = async (row: HealthRecordInfo) => { try { await ElMessageBox.confirm('确定删除该记录吗？', '提示', { type: 'warning' }); await deleteHealthRecord(row.id); ElMessage.success('删除成功'); loadData() } catch (e) { if (e !== 'cancel') console.error(e) } }

onMounted(() => { loadData(); loadElders() })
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
.top-stat-icon.bg-purple { background: rgba(168, 85, 247, 0.1); }
.text-blue { color: #3b82f6; } .text-emerald { color: #10b981; } .text-orange { color: #f97316; } .text-purple { color: #a855f7; }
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
