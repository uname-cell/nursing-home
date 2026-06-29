<template>
  <div class="manage-page">
    <!-- 顶部统计卡片 -->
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

    <!-- 表格卡片 -->
    <div class="table-card">
      <div class="table-toolbar">
        <h3 class="table-title">在住老人<span class="table-count">共 {{ total }} 人</span></h3>
        <div class="toolbar-actions">
          <div class="search-box">
            <el-icon class="search-icon"><Search /></el-icon>
            <input v-model="queryParams.keyword" type="text" placeholder="搜索老人姓名..." class="search-input" @keyup.enter="handleSearch" />
          </div>
        </div>
      </div>

      <div class="table-container">
        <el-table :data="tableData" style="width: 100%" v-loading="loading">
          <el-table-column label="老人信息" min-width="180">
            <template #default="{ row }">
              <div class="user-info">
                <el-avatar :size="40" :src="row.avatar">{{ row.name?.charAt(0) }}</el-avatar>
                <div class="user-detail">
                  <div class="user-name">{{ row.name }}</div>
                  <div class="user-sub">{{ row.genderText }} · {{ row.age }}岁</div>
                </div>
              </div>
            </template>
          </el-table-column>
          <el-table-column label="房间/床位" width="120">
            <template #default="{ row }">{{ row.roomNo }}-{{ row.bedNo }}</template>
          </el-table-column>
          <el-table-column prop="phone" label="联系电话" width="130" />
          <el-table-column label="健康状况" min-width="200">
            <template #default="{ row }">
              <el-tag v-if="row.medicalHistory" type="warning" size="small" style="margin-right: 4px">有病史</el-tag>
              <el-tag v-if="row.allergy" type="danger" size="small" style="margin-right: 4px">有过敏</el-tag>
              <span v-if="!row.medicalHistory && !row.allergy" class="text-gray">暂无记录</span>
            </template>
          </el-table-column>
          <el-table-column label="操作" width="180">
            <template #default="{ row }">
              <div class="action-btns">
                <el-button type="primary" link @click="handleViewDetail(row)">查看详情</el-button>
                <el-button type="success" link @click="handleEditHealth(row)">编辑健康</el-button>
              </div>
            </template>
          </el-table-column>
        </el-table>
      </div>

      <div class="table-footer">
        <el-pagination v-model:current-page="queryParams.pageNum" v-model:page-size="queryParams.pageSize" :total="total" :page-sizes="[10, 20, 50]" layout="total, sizes, prev, pager, next" @size-change="loadData" @current-change="loadData" />
      </div>
    </div>

    <!-- 老人详情弹窗 -->
    <el-dialog v-model="detailDialogVisible" title="老人详情" width="800px">
      <el-tabs v-model="activeTab">
        <el-tab-pane label="基本信息" name="info">
          <el-descriptions :column="2" border>
            <el-descriptions-item label="姓名">{{ currentElder?.name }}</el-descriptions-item>
            <el-descriptions-item label="性别">{{ currentElder?.genderText }}</el-descriptions-item>
            <el-descriptions-item label="年龄">{{ currentElder?.age }}岁</el-descriptions-item>
            <el-descriptions-item label="身份证">{{ currentElder?.idCard }}</el-descriptions-item>
            <el-descriptions-item label="联系电话">{{ currentElder?.phone }}</el-descriptions-item>
            <el-descriptions-item label="房间床位">{{ currentElder?.roomNo }}-{{ currentElder?.bedNo }}</el-descriptions-item>
            <el-descriptions-item label="入住日期">{{ currentElder?.checkInDate }}</el-descriptions-item>
            <el-descriptions-item label="家属姓名">{{ currentElder?.familyName }}</el-descriptions-item>
            <el-descriptions-item label="家属电话">{{ currentElder?.familyPhone }}</el-descriptions-item>
            <el-descriptions-item label="关系">{{ currentElder?.familyRelation }}</el-descriptions-item>
            <el-descriptions-item label="病史" :span="2">{{ currentElder?.medicalHistory || '无' }}</el-descriptions-item>
            <el-descriptions-item label="过敏史" :span="2">{{ currentElder?.allergy || '无' }}</el-descriptions-item>
          </el-descriptions>
        </el-tab-pane>
        <el-tab-pane label="体检记录" name="checkup">
          <el-table :data="checkupList" style="width: 100%" max-height="300">
            <el-table-column prop="recordDate" label="日期" width="120" />
            <el-table-column prop="bloodPressure" label="血压" width="100" />
            <el-table-column prop="heartRate" label="心率" width="80" />
            <el-table-column prop="bloodSugar" label="血糖" width="80" />
            <el-table-column prop="temperature" label="体温" width="80" />
            <el-table-column prop="weight" label="体重" width="80" />
            <el-table-column prop="note" label="备注" min-width="150" show-overflow-tooltip />
          </el-table>
        </el-tab-pane>
        <el-tab-pane label="用药记录" name="medication">
          <el-table :data="medicationList" style="width: 100%" max-height="300">
            <el-table-column prop="recordDate" label="日期" width="120" />
            <el-table-column prop="medicineName" label="药品名称" min-width="150" />
            <el-table-column prop="dosage" label="用量" width="100" />
            <el-table-column prop="frequency" label="频次" width="100" />
            <el-table-column prop="note" label="备注" min-width="150" show-overflow-tooltip />
          </el-table>
        </el-tab-pane>
        <el-tab-pane label="护理记录" name="care">
          <el-table :data="careList" style="width: 100%" max-height="300">
            <el-table-column prop="recordDate" label="日期" width="120" />
            <el-table-column prop="careTypeText" label="类型" width="100" />
            <el-table-column prop="careContent" label="护理内容" min-width="200" show-overflow-tooltip />
            <el-table-column prop="note" label="备注" min-width="150" show-overflow-tooltip />
          </el-table>
        </el-tab-pane>
      </el-tabs>
    </el-dialog>

    <!-- 编辑健康信息弹窗 -->
    <el-dialog v-model="healthDialogVisible" title="编辑健康信息" width="600px">
      <el-form ref="formRef" :model="healthForm" :rules="formRules" label-width="100px">
        <el-form-item label="老人">
          <el-input :value="healthForm.elderName" disabled />
        </el-form-item>
        <el-form-item label="病史" prop="medicalHistory">
          <el-input v-model="healthForm.medicalHistory" type="textarea" :rows="3" placeholder="请输入病史信息" />
        </el-form-item>
        <el-form-item label="过敏史" prop="allergy">
          <el-input v-model="healthForm.allergy" type="textarea" :rows="3" placeholder="请输入过敏史信息" />
        </el-form-item>
        <el-form-item label="饮食禁忌" prop="dietaryTaboo">
          <el-input v-model="healthForm.dietaryTaboo" type="textarea" :rows="2" placeholder="请输入饮食禁忌" />
        </el-form-item>
        <el-form-item label="健康备注" prop="healthNote">
          <el-input v-model="healthForm.healthNote" type="textarea" :rows="2" placeholder="请输入健康备注" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="healthDialogVisible = false">取消</el-button>
        <el-button type="primary" :loading="submitLoading" @click="handleHealthSubmit">保存</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted, computed } from 'vue'
import { Search, User } from '@element-plus/icons-vue'
import { ElMessage, type FormInstance, type FormRules } from 'element-plus'
import { getElderPage, updateElderHealth, type ElderInfo } from '@/api/elder'
import { getCheckupList, getMedicationList, getCareList, type HealthRecordInfo } from '@/api/healthRecord'

const queryParams = reactive({ keyword: '', status: 1, pageNum: 1, pageSize: 10 })
const tableData = ref<ElderInfo[]>([])
const total = ref(0)
const loading = ref(false)
const detailDialogVisible = ref(false)
const healthDialogVisible = ref(false)
const currentElder = ref<ElderInfo | null>(null)
const activeTab = ref('info')
const checkupList = ref<HealthRecordInfo[]>([])
const medicationList = ref<HealthRecordInfo[]>([])
const careList = ref<HealthRecordInfo[]>([])
const healthForm = reactive<Partial<ElderInfo & { elderName: string }>>({})
const formRef = ref<FormInstance>()
const submitLoading = ref(false)

const formRules: FormRules = {}

const topStats = computed(() => [
  { label: '在住老人', val: total.value, sub: '当前管理', icon: 'mdi:account-heart', color: 'text-blue', bg: 'bg-blue' },
  { label: '有病史', val: tableData.value.filter(e => e.medicalHistory).length, sub: '需关注', icon: 'mdi:medical-bag', color: 'text-orange', bg: 'bg-orange' },
  { label: '有过敏', val: tableData.value.filter(e => e.allergy).length, sub: '需注意', icon: 'mdi:alert-circle', color: 'text-red', bg: 'bg-red' },
  { label: '今日体检', val: 0, sub: '已完成', icon: 'mdi:stethoscope', color: 'text-emerald', bg: 'bg-emerald' }
])

const loadData = async () => {
  loading.value = true
  try {
    const res = await getElderPage(queryParams) as any
    tableData.value = res.data.records || []
    total.value = res.data.total || 0
  } finally {
    loading.value = false
  }
}

const handleSearch = () => { queryParams.pageNum = 1; loadData() }

const handleViewDetail = async (row: ElderInfo) => {
  currentElder.value = row
  activeTab.value = 'info'
  detailDialogVisible.value = true
  // 加载健康记录
  try {
    const [checkupRes, medicationRes, careRes] = await Promise.all([
      getCheckupList(row.id) as any,
      getMedicationList(row.id) as any,
      getCareList(row.id) as any
    ])
    checkupList.value = checkupRes.data || []
    medicationList.value = medicationRes.data || []
    careList.value = careRes.data || []
  } catch (e) {
    console.error('加载健康记录失败', e)
  }
}

const handleEditHealth = (row: ElderInfo) => {
  Object.assign(healthForm, {
    id: row.id,
    elderName: row.name,
    medicalHistory: row.medicalHistory,
    allergy: row.allergy,
    dietaryTaboo: row.dietaryTaboo,
    healthNote: row.healthNote
  })
  healthDialogVisible.value = true
}

const handleHealthSubmit = async () => {
  try {
    submitLoading.value = true
    await updateElderHealth(healthForm)
    ElMessage.success('保存成功')
    healthDialogVisible.value = false
    loadData()
  } catch (e: any) {
    ElMessage.error(e?.message || '保存失败')
  } finally {
    submitLoading.value = false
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
.text-gray { color: #9ca3af; }
.table-card { background: white; border-radius: 16px; box-shadow: 0 1px 3px rgba(0,0,0,0.05); overflow: hidden; }
.table-toolbar { padding: 20px; border-bottom: 1px solid #f1f5f9; display: flex; justify-content: space-between; align-items: center; flex-wrap: wrap; gap: 16px; }
.table-title { font-weight: 700; font-size: 14px; color: #1e293b; margin: 0; padding-left: 12px; border-left: 4px solid #14b8a6; display: flex; align-items: center; gap: 8px; }
.table-count { font-size: 10px; background: #f1f5f9; color: #64748b; padding: 2px 8px; border-radius: 9999px; font-weight: 400; }
.toolbar-actions { display: flex; gap: 12px; align-items: center; }
.search-box { position: relative; width: 200px; }
.search-icon { position: absolute; left: 12px; top: 50%; transform: translateY(-50%); color: #94a3b8; }
.search-input { width: 100%; padding: 8px 16px 8px 36px; background: #f8fafc; border: 1px solid #e2e8f0; border-radius: 8px; font-size: 12px; }
.search-input:focus { outline: none; border-color: #14b8a6; background: white; }
.table-container { padding: 0 20px; }
.table-footer { padding: 16px 20px; display: flex; justify-content: flex-end; }
.action-btns { display: flex; flex-wrap: nowrap; gap: 4px; }
.user-info { display: flex; align-items: center; gap: 12px; }
.user-detail { display: flex; flex-direction: column; }
.user-name { font-weight: 500; color: #1e293b; }
.user-sub { font-size: 12px; color: #94a3b8; }
@media (max-width: 1024px) { .top-stats-grid { grid-template-columns: repeat(2, 1fr); } }
</style>
