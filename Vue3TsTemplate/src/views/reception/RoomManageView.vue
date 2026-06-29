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
        <h3 class="table-title">床位房间<span class="table-count">共 {{ total }} 个床位</span></h3>
        <div class="toolbar-actions">
          <div class="search-box">
            <el-icon class="search-icon"><Search /></el-icon>
            <input v-model="queryParams.roomNo" type="text" placeholder="搜索房间号..." class="search-input" @keyup.enter="handleSearch" />
          </div>
          <el-select v-model="queryParams.status" placeholder="状态" clearable style="width: 100px" @change="handleSearch">
            <el-option label="空床" :value="0" />
            <el-option label="入住" :value="1" />
            <el-option label="维修中" :value="2" />
          </el-select>
          <!-- <button class="add-btn " @click="handleAdd">
            <Icon icon="mdi:plus" :width="14" /><span>新增床位</span>
          </button> -->
        </div>
      </div>

      <div class="table-container">
        <el-table :data="tableData" style="width: 100%" v-loading="loading">
          <el-table-column prop="roomNo" label="房间号" width="100" />
          <el-table-column prop="bedNo" label="床位号" width="100" />
          <el-table-column prop="floor" label="楼层" width="80" />
          <el-table-column prop="roomTypeText" label="房间类型" width="120" />
          <el-table-column label="状态" width="100">
            <template #default="{ row }">
              <el-tag :type="getStatusType(row.status)">{{ row.statusText }}</el-tag>
            </template>
          </el-table-column>
          <el-table-column prop="facilities" label="设施" min-width="200" show-overflow-tooltip />
          <el-table-column label="价格（月）" width="120">
            <template #default="{ row }">¥{{ row.price }}</template>
          </el-table-column>
          <el-table-column label="操作" width="180">
            <template #default="{ row }">
              <div class="action-btns">
                <!-- <el-button type="primary" link @click="handleEdit(row)">编辑</el-button>
                <el-button type="primary" link @click="handleChangeStatus(row)">改状态</el-button>
                <el-button type="danger" link @click="handleDelete(row)">删除</el-button> -->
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
    <el-dialog v-model="dialogVisible" :title="isEdit ? '编辑床位' : '新增床位'" width="500px">
      <el-form ref="formRef" :model="formData" :rules="formRules" label-width="100px">
        <el-form-item label="房间号"><el-input v-model="formData.roomNo" placeholder="如：101" /></el-form-item>
        <el-form-item label="床位号"><el-input v-model="formData.bedNo" placeholder="如：A" /></el-form-item>
        <el-form-item label="楼层"><el-input-number v-model="formData.floor" :min="1" :max="50" style="width: 100%" /></el-form-item>
        <el-form-item label="房间类型">
          <el-select v-model="formData.roomType" placeholder="请选择" style="width: 100%">
            <el-option label="单人间" value="single" />
            <el-option label="双人间" value="double" />
            <el-option label="多人间" value="multi" />
          </el-select>
        </el-form-item>
        <el-form-item label="设施"><el-input v-model="formData.facilities" type="textarea" :rows="2" placeholder="如：独立卫浴、空调、电视" /></el-form-item>
        <el-form-item label="价格（月）"><el-input-number v-model="formData.price" :min="0" :precision="2" style="width: 100%" /></el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" :loading="submitLoading" @click="handleSubmit">确定</el-button>
      </template>
    </el-dialog>

    <!-- 修改状态弹窗（入住状态只能通过老人入住登记触发，不允许手动设置） -->
    <el-dialog v-model="statusDialogVisible" title="修改床位状态" width="400px">
      <el-form label-width="80px">
        <el-form-item label="状态">
          <el-radio-group v-model="newStatus">
            <el-radio :label="0">空床</el-radio>
            <el-radio :label="2">维修中</el-radio>
          </el-radio-group>
        </el-form-item>
        <p class="status-tip">注：入住状态由老人入住登记自动触发</p>
      </el-form>
      <template #footer>
        <el-button @click="statusDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleStatusSubmit">确定</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted, computed } from 'vue'
import { Search, Plus, House, SetUp } from '@element-plus/icons-vue'
import { ElMessage, ElMessageBox, type FormInstance, type FormRules } from 'element-plus'
import { getRoomPage, addRoom, updateRoom, deleteRoom, updateRoomStatus, type RoomInfo } from '@/api/room'

const queryParams = reactive({ roomNo: '', floor: undefined as number | undefined, status: undefined as number | undefined, pageNum: 1, pageSize: 10 })
const tableData = ref<RoomInfo[]>([])
const total = ref(0)
const loading = ref(false)
const dialogVisible = ref(false)
const statusDialogVisible = ref(false)
const isEdit = ref(false)
const formData = reactive<Partial<RoomInfo>>({})
const currentRoom = ref<RoomInfo | null>(null)
const newStatus = ref(0)
const formRef = ref<FormInstance>()
const submitLoading = ref(false)

const formRules: FormRules = {
  roomNo: [{ required: true, message: '请输入房间号', trigger: 'blur' }],
  bedNo: [{ required: true, message: '请输入床位号', trigger: 'blur' }],
  floor: [{ required: true, message: '请选择楼层', trigger: 'blur' }],
  roomType: [{ required: true, message: '请选择房间类型', trigger: 'change' }],
  price: [{ required: true, message: '请输入价格', trigger: 'blur' }]
}

const topStats = computed(() => [
  { label: '床位总数', val: total.value, sub: '全部床位', icon: 'mdi:bed', color: 'text-blue', bg: 'bg-blue' },
  { label: '空床位', val: tableData.value.filter(r => r.status === 0).length, sub: '可入住', icon: 'mdi:bed-empty', color: 'text-emerald', bg: 'bg-emerald' },
  { label: '已入住', val: tableData.value.filter(r => r.status === 1).length, sub: '占用中', icon: 'mdi:account-check', color: 'text-orange', bg: 'bg-orange' },
  { label: '维修中', val: tableData.value.filter(r => r.status === 2).length, sub: '暂停使用', icon: 'mdi:tools', color: 'text-red', bg: 'bg-red' }
])

const getStatusType = (status: number) => { const types: Record<number, string> = { 0: 'success', 1: 'warning', 2: 'danger' }; return types[status] || 'info' }

const loadData = async () => { loading.value = true; try { const res = await getRoomPage(queryParams) as any; tableData.value = res.data.records || []; total.value = res.data.total || 0 } finally { loading.value = false } }
const handleSearch = () => { queryParams.pageNum = 1; loadData() }
const handleAdd = () => { isEdit.value = false; Object.assign(formData, { id: undefined, roomNo: '', bedNo: '', floor: 1, roomType: 'single', facilities: '', price: 2000 }); dialogVisible.value = true }
const handleEdit = (row: RoomInfo) => { isEdit.value = true; Object.assign(formData, { ...row }); dialogVisible.value = true }
const handleSubmit = async () => {
  if (!formRef.value) return
  try {
    await formRef.value.validate()
    submitLoading.value = true
    if (isEdit.value) { await updateRoom(formData); ElMessage.success('更新成功') }
    else { await addRoom(formData); ElMessage.success('新增成功') }
    dialogVisible.value = false; loadData()
  } catch (e: any) { if (e !== 'cancel' && e?.message) ElMessage.error(e.message) }
  finally { submitLoading.value = false }
}
const handleChangeStatus = (row: RoomInfo) => { currentRoom.value = row; newStatus.value = row.status; statusDialogVisible.value = true }
const handleStatusSubmit = async () => { if (!currentRoom.value) return; try { await updateRoomStatus(currentRoom.value.id, newStatus.value); ElMessage.success('状态更新成功'); statusDialogVisible.value = false; loadData() } catch (e) { console.error(e) } }
const handleDelete = async (row: RoomInfo) => { try { await ElMessageBox.confirm('确定删除该床位吗？', '提示', { type: 'warning' }); await deleteRoom(row.id); ElMessage.success('删除成功'); loadData() } catch (e) { if (e !== 'cancel') console.error(e) } }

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
.toolbar-actions { display: flex; gap: 12px; align-items: center; }
.search-box { position: relative; width: 180px; }
.search-icon { position: absolute; left: 12px; top: 50%; transform: translateY(-50%); color: #94a3b8; }
.search-input { width: 100%; padding: 8px 16px 8px 36px; background: #f8fafc; border: 1px solid #e2e8f0; border-radius: 8px; font-size: 12px; }
.search-input:focus { outline: none; border-color: #3b82f6; background: white; }
.add-btn { padding: 8px 12px; background: #3b82f6; border: none; border-radius: 8px; color: white; font-size: 12px; font-weight: 500; cursor: pointer; display: flex; align-items: center; gap: 8px; }
.add-btn:hover { background: #2563eb; }
.table-container { padding: 0 20px; }
.table-footer { padding: 16px 20px; display: flex; justify-content: flex-end; }
.action-btns { display: flex; flex-wrap: nowrap; gap: 4px; }
.status-tip { font-size: 12px; color: #94a3b8; margin: 8px 0 0 80px; }
@media (max-width: 1024px) { .top-stats-grid { grid-template-columns: repeat(2, 1fr); } }
</style>
