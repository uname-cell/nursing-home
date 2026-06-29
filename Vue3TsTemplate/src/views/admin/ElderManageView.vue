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
        <h3 class="table-title">
          老人档案
          <span class="table-count">共 {{ total }} 人</span>
        </h3>
        <div class="toolbar-actions">
          <div class="search-box">
            <el-icon :size="16" class="search-icon"><Search /></el-icon>
            <input v-model="queryParams.keyword" type="text" placeholder="搜索姓名/身份证..." class="search-input" @keyup.enter="handleSearch" />
          </div>
          <el-select v-model="queryParams.status" placeholder="状态" clearable style="width: 100px" @change="handleSearch">
            <el-option label="在住" :value="1" />
            <el-option label="已退住" :value="0" />
          </el-select>
          <button class="add-btn" @click="handleAdd">
            <el-icon :size="14"><Plus /></el-icon>
            <span>入住登记</span>
          </button>
        </div>
      </div>

      <div class="table-container">
        <el-table :data="tableData" style="width: 100%" v-loading="loading">
          <el-table-column >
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
          <el-table-column prop="familyName" label="家属" width="100" />
          <el-table-column prop="checkInDate" label="入住日期" width="120" />
          <el-table-column label="状态" width="100">
            <template #default="{ row }">
              <el-tag :type="row.status === 1 ? 'success' : 'info'">{{ row.statusText }}</el-tag>
            </template>
          </el-table-column>
          <el-table-column label="操作" width="240">
            <template #default="{ row }">
              <div class="action-btns">
                <el-button type="primary" link @click="handleEdit(row)">编辑</el-button>
                <el-button type="primary" link @click="handleHealth(row)">健康</el-button>
                <el-button v-if="row.status === 1" type="warning" link @click="handleCheckOut(row)">退住</el-button>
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
    <el-dialog v-model="dialogVisible" :title="isEdit ? '编辑老人' : '入住登记'" width="700px">
      <el-form ref="formRef" :model="formData" :rules="formRules" label-width="100px">
        <el-row :gutter="20">
          <el-col :span="24">
            <el-form-item label="头像">
              <ImageUpload v-model="formData.avatar" tips="建议上传正面清晰照片，大小≤2MB" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="姓名"><el-input v-model="formData.name" placeholder="请输入姓名" /></el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="性别">
              <el-radio-group v-model="formData.gender">
                <el-radio :label="1">男</el-radio>
                <el-radio :label="0">女</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="年龄"><el-input-number v-model="formData.age" :min="1" :max="150" style="width: 100%" /></el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="身份证号"><el-input v-model="formData.idCard" placeholder="请输入身份证号" /></el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="联系电话"><el-input v-model="formData.phone" placeholder="请输入联系电话" /></el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="房间床位">
              <el-select v-model="formData.roomId" placeholder="请选择床位" style="width: 100%">
                <el-option v-for="bed in emptyBeds" :key="bed.id" :label="`${bed.roomNo}-${bed.bedNo}`" :value="bed.id" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="入住日期"><el-date-picker v-model="formData.checkInDate" type="date" value-format="YYYY-MM-DD" style="width: 100%" :disabled-date="disabledDate" /></el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="家属姓名"><el-input v-model="formData.familyName" placeholder="请输入家属姓名" /></el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="家属电话"><el-input v-model="formData.familyPhone" placeholder="请输入家属电话" /></el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="与老人关系"><el-input v-model="formData.familyRelation" placeholder="如：儿子、女儿" /></el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="紧急联系人"><el-input v-model="formData.emergencyName" placeholder="请输入紧急联系人" /></el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="紧急电话"><el-input v-model="formData.emergencyPhone" placeholder="请输入紧急电话" /></el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" :loading="submitLoading" @click="handleSubmit">确定</el-button>
      </template>
    </el-dialog>

    <!-- 健康信息弹窗 -->
    <el-dialog v-model="healthDialogVisible" title="健康信息" width="600px">
      <el-form :model="healthForm" label-width="100px">
        <el-form-item label="病史"><el-input v-model="healthForm.medicalHistory" type="textarea" :rows="2" /></el-form-item>
        <el-form-item label="过敏史"><el-input v-model="healthForm.allergy" type="textarea" :rows="2" /></el-form-item>
        <el-form-item label="饮食禁忌"><el-input v-model="healthForm.dietaryTaboo" type="textarea" :rows="2" /></el-form-item>
        <el-form-item label="健康备注"><el-input v-model="healthForm.healthNote" type="textarea" :rows="2" /></el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="healthDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleHealthSubmit">保存</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted, computed } from 'vue'
import { Search, Plus, User, UserFilled, House, Tickets } from '@element-plus/icons-vue'
import { ElMessage, ElMessageBox, type FormInstance, type FormRules } from 'element-plus'
import { getElderPage, checkInElder, updateElder, updateElderHealth, checkOutElder, deleteElder, type ElderInfo } from '@/api/elder'
import { getEmptyBeds, type RoomInfo } from '@/api/room'
import ImageUpload from '@/components/ImageUpload.vue'

const queryParams = reactive({ keyword: '', status: undefined as number | undefined, pageNum: 1, pageSize: 10 })
const tableData = ref<ElderInfo[]>([])
const total = ref(0)
const loading = ref(false)
const dialogVisible = ref(false)
const healthDialogVisible = ref(false)
const isEdit = ref(false)
const formData = reactive<Partial<ElderInfo>>({})
const healthForm = reactive<Partial<ElderInfo>>({})
const emptyBeds = ref<RoomInfo[]>([])
const formRef = ref<FormInstance>()
const submitLoading = ref(false)

// 禁用今天之前的日期
const disabledDate = (time: Date) => time.getTime() < Date.now() - 24 * 60 * 60 * 1000

const formRules: FormRules = {
  name: [{ required: true, message: '请输入姓名', trigger: 'blur' }],
  gender: [{ required: true, message: '请选择性别', trigger: 'change' }],
  age: [{ required: true, message: '请输入年龄', trigger: 'blur' }],
  idCard: [{ required: true, message: '请输入身份证号', trigger: 'blur' }, { pattern: /^[1-9]\d{5}(19|20)\d{2}(0[1-9]|1[0-2])(0[1-9]|[12]\d|3[01])\d{3}[\dXx]$/, message: '身份证号必须是18位', trigger: 'blur' }],
  phone: [{ required: true, message: '请输入联系电话', trigger: 'blur' }, { pattern: /^\d{11}$/, message: '手机号必须是11位', trigger: 'blur' }],
  roomId: [{ required: true, message: '请选择床位', trigger: 'change' }],
  checkInDate: [{ required: true, message: '请选择入住日期', trigger: 'change' }],
  familyName: [{ required: true, message: '请输入家属姓名', trigger: 'blur' }],
  familyPhone: [{ required: true, message: '请输入家属电话', trigger: 'blur' }, { pattern: /^\d{11}$/, message: '手机号必须是11位', trigger: 'blur' }]
}

const topStats = computed(() => [
  { label: '老人总数', val: total.value, sub: '全部老人', icon: 'mdi:account-group', color: 'text-blue', bg: 'bg-blue' },
  { label: '在住老人', val: tableData.value.filter(e => e.status === 1).length, sub: '当前在住', icon: 'mdi:home-account', color: 'text-emerald', bg: 'bg-emerald' },
  { label: '已退住', val: tableData.value.filter(e => e.status === 0).length, sub: '历史记录', icon: 'mdi:account-off', color: 'text-orange', bg: 'bg-orange' },
  { label: '本月入住', val: 0, sub: '新增入住', icon: 'mdi:account-plus', color: 'text-purple', bg: 'bg-purple' }
])

const loadData = async () => {
  loading.value = true
  try {
    const res = await getElderPage(queryParams) as any
    tableData.value = res.data.records || []
    total.value = res.data.total || 0
  } finally { loading.value = false }
}

const loadEmptyBeds = async () => {
  try {
    const res = await getEmptyBeds() as any
    emptyBeds.value = res.data || []
  } catch (e) { console.error(e) }
}

const handleSearch = () => { queryParams.pageNum = 1; loadData() }
const handleAdd = () => { isEdit.value = false; Object.assign(formData, { id: undefined, name: '', gender: 1, age: 70, idCard: '', phone: '', roomId: undefined, checkInDate: '', familyName: '', familyPhone: '', familyRelation: '', emergencyName: '', emergencyPhone: '', avatar: '' }); loadEmptyBeds(); dialogVisible.value = true }
const handleEdit = async (row: ElderInfo) => {
  isEdit.value = true
  Object.assign(formData, { ...row })
  await loadEmptyBeds()
  if (row.roomId && row.status === 1) {
    const currentBed = emptyBeds.value.find(b => b.id === row.roomId)
    if (!currentBed) {
      emptyBeds.value.unshift({ id: row.roomId, roomNo: row.roomNo, bedNo: row.bedNo } as RoomInfo)
    }
  }
  dialogVisible.value = true
}
const handleSubmit = async () => {
  if (!formRef.value) return
  try {
    await formRef.value.validate()
    submitLoading.value = true
    if (isEdit.value) { await updateElder(formData); ElMessage.success('更新成功') }
    else { await checkInElder(formData); ElMessage.success('入住登记成功') }
    dialogVisible.value = false; loadData()
  } catch (e: any) { if (e !== 'cancel' && e?.message) ElMessage.error(e.message) }
  finally { submitLoading.value = false }
}
const handleHealth = (row: ElderInfo) => { Object.assign(healthForm, { id: row.id, medicalHistory: row.medicalHistory, allergy: row.allergy, dietaryTaboo: row.dietaryTaboo, healthNote: row.healthNote }); healthDialogVisible.value = true }
const handleHealthSubmit = async () => { try { await updateElderHealth(healthForm); ElMessage.success('保存成功'); healthDialogVisible.value = false; loadData() } catch (e) { console.error(e) } }
const handleCheckOut = async (row: ElderInfo) => { try { await ElMessageBox.confirm('确定办理退住吗？', '提示', { type: 'warning' }); await checkOutElder(row.id); ElMessage.success('退住成功'); loadData() } catch (e) { if (e !== 'cancel') console.error(e) } }
const handleDelete = async (row: ElderInfo) => { try { await ElMessageBox.confirm('确定删除该老人档案吗？', '提示', { type: 'warning' }); await deleteElder(row.id); ElMessage.success('删除成功'); loadData() } catch (e) { if (e !== 'cancel') console.error(e) } }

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
.table-title { font-weight: 700; font-size: 14px; color: #1e293b; margin: 0; padding-left: 12px; border-left: 4px solid #3b82f6; display: flex; align-items: center; gap: 8px; }
.table-count { font-size: 10px; background: #f1f5f9; color: #64748b; padding: 2px 8px; border-radius: 9999px; font-weight: 400; }
.toolbar-actions { display: flex; gap: 12px; align-items: center; }
.search-box { position: relative; width: 200px; }
.search-icon { position: absolute; left: 12px; top: 50%; transform: translateY(-50%); color: #94a3b8; }
.search-input { width: 100%; padding: 8px 16px 8px 36px; background: #f8fafc; border: 1px solid #e2e8f0; border-radius: 8px; font-size: 12px; }
.search-input:focus { outline: none; border-color: #3b82f6; background: white; }
.add-btn { padding: 8px 12px; background: #3b82f6; border: none; border-radius: 8px; color: white; font-size: 12px; font-weight: 500; cursor: pointer; display: flex; align-items: center; gap: 8px; }
.add-btn:hover { background: #2563eb; }
.table-container { padding: 0 20px; }
.table-footer { padding: 16px 20px; display: flex; justify-content: flex-end; }
.user-info { display: flex; align-items: center; gap: 12px; }
.user-detail { display: flex; flex-direction: column; }
.user-name { font-weight: 500; color: #1e293b; }
.user-sub { font-size: 12px; color: #94a3b8; }
.action-btns { display: flex; flex-wrap: nowrap; gap: 4px; }
@media (max-width: 1024px) { .top-stats-grid { grid-template-columns: repeat(2, 1fr); } }
</style>
