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
        <h3 class="table-title">健康记录<span class="table-count">共 {{ total }} 条</span></h3>
        <div class="toolbar-actions">
          <el-select v-model="queryParams.recordType" placeholder="类型" clearable style="width: 100px" @change="handleSearch">
            <el-option label="体检" value="checkup" />
            <el-option label="用药" value="medication" />
            <el-option label="护理" value="care" />
          </el-select>
          <el-select v-model="queryParams.elderId" placeholder="选择老人" clearable filterable style="width: 150px" @change="handleSearch">
            <el-option v-for="e in elderList" :key="e.id" :label="e.name" :value="e.id" />
          </el-select>
          <!-- <el-dropdown @command="handleAddRecord">
            <button class="add-btn"><Icon icon="mdi:plus" :width="14" /><span>新增记录</span><Icon icon="mdi:chevron-down" :width="14" /></button>
            <template #dropdown>
              <el-dropdown-menu>
                <el-dropdown-item command="checkup">体检记录</el-dropdown-item>
                <el-dropdown-item command="medication">用药记录</el-dropdown-item>
                <el-dropdown-item command="care">护理记录</el-dropdown-item>
              </el-dropdown-menu>
            </template>
          </el-dropdown> -->
        </div>
      </div>

      <div class="table-container">
        <el-table :data="tableData" style="width: 100%" v-loading="loading">
          <el-table-column prop="elderName" label="老人姓名" width="100" />
          <el-table-column prop="recordTypeText" label="类型" width="80" />
          <el-table-column prop="recordDate" label="日期" width="120" />
          <el-table-column label="详情" min-width="300">
            <template #default="{ row }">
              <template v-if="row.recordType === 'checkup'">
                <span v-if="row.bloodPressure">血压: {{ row.bloodPressure }} </span>
                <span v-if="row.heartRate">心率: {{ row.heartRate }} </span>
                <span v-if="row.bloodSugar">血糖: {{ row.bloodSugar }} </span>
                <span v-if="row.temperature">体温: {{ row.temperature }}℃ </span>
                <span v-if="row.weight">体重: {{ row.weight }}kg</span>
              </template>
              <template v-else-if="row.recordType === 'medication'">
                {{ row.medicineName }} - {{ row.dosage }} ({{ row.frequency }})
              </template>
              <template v-else>
                {{ row.careContent }}
              </template>
            </template>
          </el-table-column>
          <el-table-column prop="operatorName" label="操作人" min-width="120" show-overflow-tooltip />
          <el-table-column prop="note" label="备注" width="150" show-overflow-tooltip />
          <!-- <el-table-column label="操作" width="120">
            <template #default="{ row }">
              <div class="action-btns">
                <el-button type="primary" link @click="handleEdit(row)">编辑</el-button>
                <el-button type="danger" link @click="handleDelete(row)">删除</el-button>
              </div>
            </template>
          </el-table-column> -->
        </el-table>
      </div>

      <div class="table-footer">
        <el-pagination v-model:current-page="queryParams.pageNum" v-model:page-size="queryParams.pageSize" :total="total" :page-sizes="[10, 20, 50]" layout="total, sizes, prev, pager, next" @size-change="loadData" @current-change="loadData" />
      </div>
    </div>

    <!-- 体检记录弹窗 -->
    <el-dialog v-model="checkupDialogVisible" :title="isEdit ? '编辑体检记录' : '新增体检记录'" width="600px">
      <el-form :model="formData" label-width="80px">
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="老人">
              <el-select v-model="formData.elderId" placeholder="请选择" style="width: 100%">
                <el-option v-for="e in elderList" :key="e.id" :label="e.name" :value="e.id" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="日期"><el-date-picker v-model="formData.recordDate" type="date" value-format="YYYY-MM-DD" style="width: 100%" :disabled-date="disabledDate" /></el-form-item>
          </el-col>
          <el-col :span="12"><el-form-item label="血压"><el-input v-model="formData.bloodPressure" placeholder="如：140/90" /></el-form-item></el-col>
          <el-col :span="12"><el-form-item label="心率"><el-input-number v-model="formData.heartRate" :min="30" :max="200" style="width: 100%" /></el-form-item></el-col>
          <el-col :span="12"><el-form-item label="血糖"><el-input-number v-model="formData.bloodSugar" :min="0" :max="30" :precision="1" style="width: 100%" /></el-form-item></el-col>
          <el-col :span="12"><el-form-item label="体温"><el-input-number v-model="formData.temperature" :min="35" :max="42" :precision="1" style="width: 100%" /></el-form-item></el-col>
          <el-col :span="12"><el-form-item label="体重"><el-input-number v-model="formData.weight" :min="20" :max="150" :precision="1" style="width: 100%" /></el-form-item></el-col>
          <el-col :span="24"><el-form-item label="备注"><el-input v-model="formData.note" type="textarea" :rows="2" /></el-form-item></el-col>
        </el-row>
      </el-form>
      <template #footer>
        <el-button @click="checkupDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleCheckupSubmit">确定</el-button>
      </template>
    </el-dialog>

    <!-- 用药记录弹窗 -->
    <el-dialog v-model="medicationDialogVisible" :title="isEdit ? '编辑用药记录' : '新增用药记录'" width="500px">
      <el-form :model="formData" label-width="80px">
        <el-form-item label="老人">
          <el-select v-model="formData.elderId" placeholder="请选择" style="width: 100%">
            <el-option v-for="e in elderList" :key="e.id" :label="e.name" :value="e.id" />
          </el-select>
        </el-form-item>
        <el-form-item label="日期"><el-date-picker v-model="formData.recordDate" type="date" value-format="YYYY-MM-DD" style="width: 100%" :disabled-date="disabledDate" /></el-form-item>
        <el-form-item label="药品名称"><el-input v-model="formData.medicineName" placeholder="请输入药品名称" /></el-form-item>
        <el-form-item label="用量"><el-input v-model="formData.dosage" placeholder="如：5mg" /></el-form-item>
        <el-form-item label="频次"><el-input v-model="formData.frequency" placeholder="如：每日一次" /></el-form-item>
        <el-form-item label="备注"><el-input v-model="formData.note" type="textarea" :rows="2" /></el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="medicationDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleMedicationSubmit">确定</el-button>
      </template>
    </el-dialog>

    <!-- 护理记录弹窗 -->
    <el-dialog v-model="careDialogVisible" :title="isEdit ? '编辑护理记录' : '新增护理记录'" width="500px">
      <el-form :model="formData" label-width="80px">
        <el-form-item label="老人">
          <el-select v-model="formData.elderId" placeholder="请选择" style="width: 100%">
            <el-option v-for="e in elderList" :key="e.id" :label="e.name" :value="e.id" />
          </el-select>
        </el-form-item>
        <el-form-item label="日期"><el-date-picker v-model="formData.recordDate" type="date" value-format="YYYY-MM-DD" style="width: 100%" :disabled-date="disabledDate" /></el-form-item>
        <el-form-item label="护理类型">
          <el-select v-model="formData.careType" placeholder="请选择" style="width: 100%">
            <el-option label="日常护理" value="daily" />
            <el-option label="特殊护理" value="special" />
            <el-option label="护理计划" value="plan" />
          </el-select>
        </el-form-item>
        <el-form-item label="护理内容"><el-input v-model="formData.careContent" type="textarea" :rows="3" placeholder="请输入护理内容" /></el-form-item>
        <el-form-item label="备注"><el-input v-model="formData.note" type="textarea" :rows="2" /></el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="careDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleCareSubmit">确定</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted, computed } from 'vue'
import { Search, FirstAidKit, Finished } from '@element-plus/icons-vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { getHealthRecordPage, addCheckup, addMedication, addCare, updateHealthRecord, deleteHealthRecord, type HealthRecordInfo } from '@/api/healthRecord'
import { getInElders, type ElderInfo } from '@/api/elder'

const queryParams = reactive({ elderId: undefined as number | undefined, recordType: '', startDate: '', endDate: '', pageNum: 1, pageSize: 10 })
const tableData = ref<HealthRecordInfo[]>([])
const total = ref(0)
const loading = ref(false)
const checkupDialogVisible = ref(false)
const medicationDialogVisible = ref(false)
const careDialogVisible = ref(false)
const isEdit = ref(false)
const formData = reactive<Partial<HealthRecordInfo>>({})
const elderList = ref<ElderInfo[]>([])

// 禁用今天之前的日期
const disabledDate = (time: Date) => time.getTime() < Date.now() - 24 * 60 * 60 * 1000

const topStats = computed(() => [
  { label: '记录总数', val: total.value, sub: '全部记录', icon: 'mdi:file-document-multiple', color: 'text-blue', bg: 'bg-blue' },
  { label: '体检记录', val: tableData.value.filter(r => r.recordType === 'checkup').length, sub: '健康体检', icon: 'mdi:stethoscope', color: 'text-emerald', bg: 'bg-emerald' },
  { label: '用药记录', val: tableData.value.filter(r => r.recordType === 'medication').length, sub: '药物服用', icon: 'mdi:pill', color: 'text-orange', bg: 'bg-orange' },
  { label: '护理记录', val: tableData.value.filter(r => r.recordType === 'care').length, sub: '日常护理', icon: 'mdi:heart-pulse', color: 'text-purple', bg: 'bg-purple' }
])

const loadData = async () => { loading.value = true; try { const res = await getHealthRecordPage(queryParams) as any; tableData.value = res.data.records || []; total.value = res.data.total || 0 } finally { loading.value = false } }
const loadElders = async () => { try { const res = await getInElders() as any; elderList.value = res.data || [] } catch (e) { console.error(e) } }
const handleSearch = () => { queryParams.pageNum = 1; loadData() }
const resetForm = () => { Object.assign(formData, { id: undefined, elderId: undefined, recordDate: new Date().toISOString().split('T')[0], bloodPressure: '', heartRate: undefined, bloodSugar: undefined, temperature: undefined, weight: undefined, medicineName: '', dosage: '', frequency: '', careContent: '', careType: 'daily', note: '' }) }
const handleAddRecord = (type: string) => { isEdit.value = false; resetForm(); loadElders(); if (type === 'checkup') checkupDialogVisible.value = true; else if (type === 'medication') medicationDialogVisible.value = true; else careDialogVisible.value = true }
const handleEdit = (row: HealthRecordInfo) => { isEdit.value = true; Object.assign(formData, { ...row }); loadElders(); if (row.recordType === 'checkup') checkupDialogVisible.value = true; else if (row.recordType === 'medication') medicationDialogVisible.value = true; else careDialogVisible.value = true }
const handleCheckupSubmit = async () => { try { if (isEdit.value) { await updateHealthRecord(formData); ElMessage.success('更新成功') } else { await addCheckup(formData); ElMessage.success('新增成功') } checkupDialogVisible.value = false; loadData() } catch (e) { console.error(e) } }
const handleMedicationSubmit = async () => { try { if (isEdit.value) { await updateHealthRecord(formData); ElMessage.success('更新成功') } else { await addMedication(formData); ElMessage.success('新增成功') } medicationDialogVisible.value = false; loadData() } catch (e) { console.error(e) } }
const handleCareSubmit = async () => { try { if (isEdit.value) { await updateHealthRecord(formData); ElMessage.success('更新成功') } else { await addCare(formData); ElMessage.success('新增成功') } careDialogVisible.value = false; loadData() } catch (e) { console.error(e) } }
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
.table-title { font-weight: 700; font-size: 14px; color: #1e293b; margin: 0; padding-left: 12px; border-left: 4px solid #3b82f6; display: flex; align-items: center; gap: 8px; }
.table-count { font-size: 10px; background: #f1f5f9; color: #64748b; padding: 2px 8px; border-radius: 9999px; font-weight: 400; }
.toolbar-actions { display: flex; gap: 12px; align-items: center; }
.add-btn { padding: 8px 12px; background: #3b82f6; border: none; border-radius: 8px; color: white; font-size: 12px; font-weight: 500; cursor: pointer; display: flex; align-items: center; gap: 6px; }
.add-btn:hover { background: #2563eb; }
.table-container { padding: 0 20px; }
.table-footer { padding: 16px 20px; display: flex; justify-content: flex-end; }
.action-btns { display: flex; flex-wrap: nowrap; gap: 4px; }
@media (max-width: 1024px) { .top-stats-grid { grid-template-columns: repeat(2, 1fr); } }
</style>
