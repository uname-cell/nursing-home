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
        <h3 class="table-title">操作日志<span class="table-count">共 {{ total }} 条</span></h3>
        <div class="toolbar-actions">
          <div class="search-box">
            <el-icon class="search-icon"><Search /></el-icon>
            <input v-model="queryParams.operatorName" type="text" placeholder="搜索操作人..." class="search-input" @keyup.enter="handleSearch" />
          </div>
          <el-select v-model="queryParams.module" placeholder="模块" clearable style="width: 120px" @change="handleSearch">
            <el-option label="系统登录" value="系统登录" />
            <el-option label="用户管理" value="用户管理" />
            <el-option label="健康管理" value="健康管理" />
            <el-option label="餐饮管理" value="餐饮管理" />
            <el-option label="库存管理" value="库存管理" />
            <el-option label="维修管理" value="维修管理" />
            <el-option label="活动管理" value="活动管理" />
            <el-option label="个人中心" value="个人中心" />
          </el-select>
          <el-select v-model="queryParams.status" placeholder="状态" clearable style="width: 100px" @change="handleSearch">
            <el-option label="成功" :value="1" />
            <el-option label="失败" :value="0" />
          </el-select>
          <el-date-picker v-model="dateRange" type="daterange" range-separator="至" start-placeholder="开始日期" end-placeholder="结束日期" value-format="YYYY-MM-DD" style="width: 240px" @change="handleDateChange" />
          <button class="add-btn" style="background: #ef4444" @click="handleClear"><Icon icon="mdi:delete-sweep" :width="14" /><span>清空日志</span></button>
        </div>
      </div>

      <div class="table-container">
        <el-table :data="tableData" style="width: 100%" v-loading="loading">
          <el-table-column prop="module" label="模块" min-width="100" />
          <el-table-column prop="operation" label="操作" min-width="120" show-overflow-tooltip />
          <el-table-column prop="operatorName" label="操作人" min-width="100" />
          <el-table-column label="角色" min-width="80">
            <template #default="{ row }">
              <el-tag :type="getRoleType(row.operatorRole)" size="small">{{ row.operatorRoleText || getRoleText(row.operatorRole) }}</el-tag>
            </template>
          </el-table-column>
          <el-table-column prop="operatorIp" label="IP地址" min-width="130" />
          <el-table-column label="状态" min-width="70">
            <template #default="{ row }">
              <el-tag :type="row.status === 1 ? 'success' : 'danger'" size="small">{{ row.statusText }}</el-tag>
            </template>
          </el-table-column>
          <el-table-column prop="createTime" label="操作时间" min-width="170" />
          <el-table-column label="操作" width="120">
            <template #default="{ row }">
              <el-button type="primary" link @click="handleDetail(row)">详情</el-button>
              <el-button type="danger" link @click="handleDelete(row)">删除</el-button>
            </template>
          </el-table-column>
        </el-table>
      </div>

      <div class="table-footer">
        <el-pagination v-model:current-page="queryParams.pageNum" v-model:page-size="queryParams.pageSize" :total="total" :page-sizes="[10, 20, 50]" layout="total, sizes, prev, pager, next" @size-change="loadData" @current-change="loadData" />
      </div>
    </div>

    <!-- 详情弹窗 -->
    <el-dialog v-model="detailDialogVisible" title="日志详情" width="600px">
      <el-descriptions :column="1" border>
        <el-descriptions-item label="操作模块">{{ currentLog.module }}</el-descriptions-item>
        <el-descriptions-item label="操作描述">{{ currentLog.operation }}</el-descriptions-item>
        <el-descriptions-item label="请求方法">{{ currentLog.method }}</el-descriptions-item>
        <el-descriptions-item label="请求URL">{{ currentLog.requestUrl }}</el-descriptions-item>
        <el-descriptions-item label="请求参数">
          <div class="json-content">{{ formatJson(currentLog.requestParams) }}</div>
        </el-descriptions-item>
        <el-descriptions-item label="操作人">{{ currentLog.operatorName }}</el-descriptions-item>
        <el-descriptions-item label="IP地址">{{ currentLog.operatorIp }}</el-descriptions-item>
        <el-descriptions-item label="执行耗时">{{ currentLog.duration }}ms</el-descriptions-item>
        <el-descriptions-item label="操作状态">
          <el-tag :type="currentLog.status === 1 ? 'success' : 'danger'">{{ currentLog.statusText }}</el-tag>
        </el-descriptions-item>
        <el-descriptions-item v-if="currentLog.status === 0" label="错误信息">
          <div class="error-content">{{ currentLog.errorMsg }}</div>
        </el-descriptions-item>
        <el-descriptions-item label="操作时间">{{ currentLog.createTime }}</el-descriptions-item>
      </el-descriptions>
      <template #footer>
        <el-button @click="detailDialogVisible = false">关闭</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted, computed } from 'vue'
import { Search, Document } from '@element-plus/icons-vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { getOperationLogPage, deleteOperationLog, clearOperationLog, type OperationLogInfo } from '@/api/operationLog'

const queryParams = reactive({ 
  module: '', 
  operatorName: '', 
  status: undefined as number | undefined, 
  startDate: '',
  endDate: '',
  pageNum: 1, 
  pageSize: 10 
})
const dateRange = ref<string[]>([])
const tableData = ref<OperationLogInfo[]>([])
const total = ref(0)
const loading = ref(false)
const detailDialogVisible = ref(false)
const currentLog = reactive<Partial<OperationLogInfo>>({})

const todayCount = ref(0)

const topStats = computed(() => {
  const successCount = tableData.value.filter(l => l.status === 1).length
  const failCount = tableData.value.filter(l => l.status === 0).length
  return [
    { label: '日志总数', val: total.value, sub: '全部记录', icon: 'mdi:file-document-multiple', color: 'text-blue', bg: 'bg-blue' },
    { label: '成功操作', val: successCount, sub: '本页统计', icon: 'mdi:check-circle', color: 'text-emerald', bg: 'bg-emerald' },
    { label: '失败操作', val: failCount, sub: '本页统计', icon: 'mdi:close-circle', color: 'text-red', bg: 'bg-red' },
    { label: '今日操作', val: todayCount.value, sub: '今日统计', icon: 'mdi:calendar-today', color: 'text-orange', bg: 'bg-orange' }
  ]
})

const getMethodType = (method: string): string => {
  switch (method) {
    case 'GET': return 'success'
    case 'POST': return 'primary'
    case 'PUT': return 'warning'
    case 'DELETE': return 'danger'
    default: return 'info'
  }
}

const getRoleType = (role: string): string => {
  switch (role) {
    case 'admin': return 'danger'
    case 'nurse': return 'success'
    case 'logistics': return 'warning'
    default: return 'info'
  }
}

const getRoleText = (role: string): string => {
  switch (role) {
    case 'admin': return '管理员'
    case 'nurse': return '护理员'
    case 'logistics': return '后勤员'
    default: return role || '-'
  }
}

const formatJson = (str?: string): string => {
  if (!str) return '-'
  try {
    return JSON.stringify(JSON.parse(str), null, 2)
  } catch {
    return str
  }
}

const loadData = async () => {
  loading.value = true
  try {
    const res = await getOperationLogPage(queryParams) as any
    tableData.value = res.data.records || []
    total.value = res.data.total || 0
    // 加载今日操作数量
    const today = new Date().toISOString().split('T')[0]
    const todayRes = await getOperationLogPage({ pageNum: 1, pageSize: 1, startDate: today, endDate: today }) as any
    todayCount.value = todayRes.data.total || 0
  } finally {
    loading.value = false
  }
}

const handleSearch = () => {
  queryParams.pageNum = 1
  loadData()
}

const handleDateChange = (val: string[] | null) => {
  if (val && val.length === 2) {
    queryParams.startDate = val[0] ?? ''
    queryParams.endDate = val[1] ?? ''
  } else {
    queryParams.startDate = ''
    queryParams.endDate = ''
  }
  handleSearch()
}

const handleDetail = (row: OperationLogInfo) => {
  Object.assign(currentLog, row)
  detailDialogVisible.value = true
}

const handleDelete = async (row: OperationLogInfo) => {
  try {
    await ElMessageBox.confirm('确定删除该日志吗？', '提示', { type: 'warning' })
    await deleteOperationLog(row.id)
    ElMessage.success('删除成功')
    loadData()
  } catch (e) {
    if (e !== 'cancel') console.error(e)
  }
}

const handleClear = async () => {
  try {
    await ElMessageBox.confirm('确定清空所有操作日志吗？此操作不可恢复！', '警告', { type: 'warning' })
    await clearOperationLog()
    ElMessage.success('清空成功')
    loadData()
  } catch (e) {
    if (e !== 'cancel') console.error(e)
  }
}

onMounted(() => {
  loadData()
})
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
.search-box { position: relative; width: 160px; }
.search-icon { position: absolute; left: 12px; top: 50%; transform: translateY(-50%); color: #94a3b8; }
.search-input { width: 100%; padding: 8px 16px 8px 36px; background: #f8fafc; border: 1px solid #e2e8f0; border-radius: 8px; font-size: 12px; }
.search-input:focus { outline: none; border-color: #3b82f6; background: white; }
.add-btn { padding: 8px 12px; background: #3b82f6; border: none; border-radius: 8px; color: white; font-size: 12px; font-weight: 500; cursor: pointer; display: flex; align-items: center; gap: 8px; }
.add-btn:hover { opacity: 0.9; }
.table-container { padding: 0 20px; }
.table-footer { padding: 16px 20px; display: flex; justify-content: flex-end; }
.action-btns { display: flex; flex-wrap: nowrap; gap: 4px; }
.json-content { max-height: 200px; overflow: auto; background: #f8fafc; padding: 12px; border-radius: 8px; font-family: monospace; font-size: 12px; white-space: pre-wrap; word-break: break-all; }
.error-content { color: #ef4444; background: #fef2f2; padding: 12px; border-radius: 8px; font-size: 13px; }
@media (max-width: 1024px) { .top-stats-grid { grid-template-columns: repeat(2, 1fr); } }
</style>
