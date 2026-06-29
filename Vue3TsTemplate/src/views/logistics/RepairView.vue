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
        <h3 class="table-title">维修管理<span class="table-count">共 {{ total }} 条</span></h3>
        <div class="toolbar-actions">
          <div class="search-box">
            <el-icon class="search-icon"><Search /></el-icon>
            <input v-model="queryParams.keyword" type="text" placeholder="搜索房间/设施..." class="search-input" @keyup.enter="handleSearch" />
          </div>
          <el-select v-model="queryParams.status" placeholder="状态" clearable style="width: 100px" @change="handleSearch">
            <el-option label="待处理" :value="0" />
            <el-option label="处理中" :value="1" />
            <el-option label="已完成" :value="2" />
          </el-select>
          <!-- <button class="add-btn" @click="handleAdd"><Icon icon="mdi:plus" :width="14" /><span>报修登记</span></button> -->
        </div>
      </div>

      <div class="table-container">
        <el-table :data="tableData" style="width: 100%" v-loading="loading">
          <el-table-column label="房间/床位" width="100">
            <template #default="{ row }">{{ row.roomNo }}-{{ row.bedNo }}</template>
          </el-table-column>
          <el-table-column prop="facility" label="设施" width="120" />
          <el-table-column prop="problem" label="问题描述" min-width="200" show-overflow-tooltip />
          <el-table-column prop="reporterName" label="报修人" width="100" >
            <template #default="{ row }">{{ row.reporterName||'老人' }}</template>
          </el-table-column>
          
          <el-table-column label="状态" width="100">
            <template #default="{ row }">
              <el-tag :type="getStatusType(row.status)">{{ row.statusText }}</el-tag>
            </template>
          </el-table-column>
          <el-table-column prop="handlerName" label="处理人" width="100" />
          <el-table-column prop="createTime" label="报修时间" width="170" />
          <el-table-column label="操作" width="240">
            <template #default="{ row }">
              <div class="action-btns">
                <el-button type="primary" link @click="handleEdit(row)">编辑</el-button>
                <el-button v-if="row.status === 0" type="success" link @click="handleHandle(row)">接单</el-button>
                <el-button v-if="row.status === 1" type="warning" link @click="handleFinish(row)">完成</el-button>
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
    <el-dialog v-model="dialogVisible" :title="isEdit ? '编辑维修' : '报修登记'" width="550px">
      <el-form ref="formRef" :model="formData" :rules="formRules" label-width="100px">
        <el-form-item label="房间" prop="roomId">
          <el-select v-model="formData.roomId" placeholder="请选择房间" style="width: 100%" filterable>
            <el-option v-for="room in roomList" :key="room.id" :label="`${room.roomNo}-${room.bedNo}`" :value="room.id" />
          </el-select>
        </el-form-item>
        <el-form-item label="设施" prop="facility">
          <el-input v-model="formData.facility" placeholder="如：空调、热水器、电灯" />
        </el-form-item>
        <el-form-item label="问题描述" prop="problem">
          <el-input v-model="formData.problem" type="textarea" :rows="3" placeholder="请描述维修问题" />
        </el-form-item>
        <el-form-item label="图片">
          <ImageUpload v-model="formData.image" :width="200" :height="120" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" :loading="submitLoading" @click="handleSubmit">确定</el-button>
      </template>
    </el-dialog>

    <!-- 处理备注弹窗 -->
    <el-dialog v-model="noteDialogVisible" :title="noteDialogTitle" width="400px">
      <el-form label-width="80px">
        <el-form-item label="处理备注">
          <el-input v-model="handleNote" type="textarea" :rows="3" placeholder="请输入处理备注（可选）" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="noteDialogVisible = false">取消</el-button>
        <el-button type="primary" :loading="noteLoading" @click="handleNoteSubmit">确定</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted, computed } from 'vue'
import { Search, Plus, Tools } from '@element-plus/icons-vue'
import { ElMessage, ElMessageBox, type FormInstance, type FormRules } from 'element-plus'
import { getRepairPage, addRepair, updateRepair, deleteRepair, handleRepair, finishRepair, type RepairInfo } from '@/api/repair'
import { getRoomPage, type RoomInfo } from '@/api/room'
import ImageUpload from '@/components/ImageUpload.vue'

const queryParams = reactive({ keyword: '', status: undefined as number | undefined, pageNum: 1, pageSize: 10 })
const tableData = ref<RepairInfo[]>([])
const total = ref(0)
const loading = ref(false)
const dialogVisible = ref(false)
const noteDialogVisible = ref(false)
const noteDialogTitle = ref('')
const isEdit = ref(false)
const formData = reactive<Partial<RepairInfo>>({})
const formRef = ref<FormInstance>()
const submitLoading = ref(false)
const noteLoading = ref(false)
const handleNote = ref('')
const currentRepair = ref<RepairInfo | null>(null)
const noteAction = ref<'handle' | 'finish'>('handle')
const roomList = ref<RoomInfo[]>([])

const formRules: FormRules = {
  roomId: [{ required: true, message: '请选择房间', trigger: 'change' }],
  facility: [{ required: true, message: '请输入设施', trigger: 'blur' }],
  problem: [{ required: true, message: '请输入问题描述', trigger: 'blur' }]
}

const topStats = computed(() => [
  { label: '维修总数', val: total.value, sub: '全部工单', icon: 'mdi:tools', color: 'text-blue', bg: 'bg-blue' },
  { label: '待处理', val: tableData.value.filter(r => r.status === 0).length, sub: '等待接单', icon: 'mdi:clock-outline', color: 'text-orange', bg: 'bg-orange' },
  { label: '处理中', val: tableData.value.filter(r => r.status === 1).length, sub: '正在维修', icon: 'mdi:progress-wrench', color: 'text-purple', bg: 'bg-purple' },
  { label: '已完成', val: tableData.value.filter(r => r.status === 2).length, sub: '维修完成', icon: 'mdi:check-circle', color: 'text-emerald', bg: 'bg-emerald' }
])

const getStatusType = (status: number) => {
  const types: Record<number, string> = { 0: 'warning', 1: 'primary', 2: 'success' }
  return types[status] || 'info'
}

const loadData = async () => {
  loading.value = true
  try {
    const res = await getRepairPage(queryParams) as any
    tableData.value = res.data.records || []
    total.value = res.data.total || 0
  } finally { loading.value = false }
}

const loadRooms = async () => {
  try {
    const res = await getRoomPage({ pageNum: 1, pageSize: 1000 }) as any
    roomList.value = res.data.records || []
  } catch (e) { console.error(e) }
}

const handleSearch = () => { queryParams.pageNum = 1; loadData() }
const handleAdd = () => { isEdit.value = false; Object.assign(formData, { id: undefined, roomId: undefined, facility: '', problem: '', image: '' }); loadRooms(); dialogVisible.value = true }
const handleEdit = (row: RepairInfo) => { isEdit.value = true; Object.assign(formData, { ...row }); loadRooms(); dialogVisible.value = true }

const handleSubmit = async () => {
  if (!formRef.value) return
  try {
    await formRef.value.validate()
    submitLoading.value = true
    if (isEdit.value) { await updateRepair(formData); ElMessage.success('更新成功') }
    else { await addRepair(formData); ElMessage.success('报修登记成功') }
    dialogVisible.value = false; loadData()
  } catch (e: any) { if (e !== 'cancel' && e?.message) ElMessage.error(e.message) }
  finally { submitLoading.value = false }
}

const handleHandle = (row: RepairInfo) => {
  currentRepair.value = row
  noteAction.value = 'handle'
  noteDialogTitle.value = '接单处理'
  handleNote.value = ''
  noteDialogVisible.value = true
}

const handleFinish = (row: RepairInfo) => {
  currentRepair.value = row
  noteAction.value = 'finish'
  noteDialogTitle.value = '完成维修'
  handleNote.value = ''
  noteDialogVisible.value = true
}

const handleNoteSubmit = async () => {
  if (!currentRepair.value) return
  noteLoading.value = true
  try {
    if (noteAction.value === 'handle') {
      await handleRepair(currentRepair.value.id, handleNote.value)
      ElMessage.success('接单成功')
    } else {
      await finishRepair(currentRepair.value.id, handleNote.value)
      ElMessage.success('维修完成')
    }
    noteDialogVisible.value = false
    loadData()
  } catch (e) { console.error(e) }
  finally { noteLoading.value = false }
}

const handleDelete = async (row: RepairInfo) => {
  try {
    await ElMessageBox.confirm('确定删除该维修记录吗？', '提示', { type: 'warning' })
    await deleteRepair(row.id)
    ElMessage.success('删除成功'); loadData()
  } catch (e) { if (e !== 'cancel') console.error(e) }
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
.top-stat-icon.bg-purple { background: rgba(168, 85, 247, 0.1); }
.text-blue { color: #3b82f6; } .text-emerald { color: #10b981; } .text-orange { color: #f97316; } .text-purple { color: #a855f7; }
.table-card { background: white; border-radius: 16px; box-shadow: 0 1px 3px rgba(0,0,0,0.05); overflow: hidden; }
.table-toolbar { padding: 20px; border-bottom: 1px solid #f1f5f9; display: flex; justify-content: space-between; align-items: center; flex-wrap: wrap; gap: 16px; }
.table-title { font-weight: 700; font-size: 14px; color: #1e293b; margin: 0; padding-left: 12px; border-left: 4px solid #14b8a6; display: flex; align-items: center; gap: 8px; }
.table-count { font-size: 10px; background: #f1f5f9; color: #64748b; padding: 2px 8px; border-radius: 9999px; font-weight: 400; }
.toolbar-actions { display: flex; gap: 12px; align-items: center; }
.search-box { position: relative; width: 180px; }
.search-icon { position: absolute; left: 12px; top: 50%; transform: translateY(-50%); color: #94a3b8; }
.search-input { width: 100%; padding: 8px 16px 8px 36px; background: #f8fafc; border: 1px solid #e2e8f0; border-radius: 8px; font-size: 12px; }
.search-input:focus { outline: none; border-color: #14b8a6; background: white; }
.add-btn { padding: 8px 12px; background: #14b8a6; border: none; border-radius: 8px; color: white; font-size: 12px; font-weight: 500; cursor: pointer; display: flex; align-items: center; gap: 8px; }
.add-btn:hover { background: #0d9488; }
.table-container { padding: 0 20px; overflow: hidden; }
.table-container :deep(.el-table) { overflow: hidden !important; }
.table-container :deep(.el-table__inner-wrapper) { overflow: hidden !important; }
.table-container :deep(.el-table__body-wrapper) { overflow: hidden !important; }
.table-container :deep(.el-table__header-wrapper) { overflow: hidden !important; }
.table-container :deep(.el-scrollbar) { overflow: hidden !important; }
.table-container :deep(.el-scrollbar__bar) { display: none !important; }
.table-container :deep(.el-scrollbar__bar.is-horizontal) { display: none !important; }
.table-container :deep(.el-scrollbar__wrap) { overflow: hidden !important; }
.table-footer { padding: 16px 20px; display: flex; justify-content: flex-end; }
.action-btns { display: flex; flex-wrap: nowrap; gap: 4px; }
@media (max-width: 1024px) { .top-stats-grid { grid-template-columns: repeat(2, 1fr); } }
</style>
