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
      <!-- 工具栏 -->
      <div class="table-toolbar">
        <h3 class="table-title">
          用户列表
          <span class="table-count">共 {{ total }} 人</span>
        </h3>
        
        <div class="toolbar-actions">
          <div class="search-box">
            <el-icon class="search-icon"><Search /></el-icon>
            <input 
              v-model="queryParams.keyword"
              type="text" 
              placeholder="搜索用户名/昵称..." 
              class="search-input"
              @keyup.enter="handleSearch"
            />
          </div>
          <el-select v-model="queryParams.role" placeholder="角色" clearable style="width: 120px" @change="handleSearch">
            <el-option label="管理员" value="admin" />
            <el-option label="护理员" value="nurse" />
            <el-option label="前台" value="reception" />
            <el-option label="后勤员" value="logistics" />
          </el-select>
          <button class="add-btn" @click="handleAdd">
            <el-icon><Plus /></el-icon>
            <span>新增用户</span>
          </button>
        </div>
      </div>

      <!-- 表格内容 -->
      <div class="table-container">
        <el-table :data="tableData" style="width: 100%" v-loading="loading">
          <el-table-column label="用户信息" min-width="200">
            <template #default="{ row }">
              <div class="user-info">
                <el-avatar :size="40" :src="row.avatar">{{ row.nickname?.charAt(0) }}</el-avatar>
                <div class="user-detail">
                  <div class="user-name">{{ row.nickname }}</div>
                  <div class="user-sub">{{ row.username }}</div>
                </div>
              </div>
            </template>
          </el-table-column>
          <el-table-column prop="phone" label="手机号" width="140" show-overflow-tooltip />
          <el-table-column label="角色" width="100">
            <template #default="{ row }">
              <el-tag :type="getRoleType(row.role)">{{ row.roleText }}</el-tag>
            </template>
          </el-table-column>
          <el-table-column label="状态" width="100">
            <template #default="{ row }">
              <el-tag :type="row.status === 1 ? 'success' : 'danger'">{{ row.statusText }}</el-tag>
            </template>
          </el-table-column>
          <el-table-column prop="createTime" label="创建时间" width="180" show-overflow-tooltip />
          <el-table-column label="操作" width="180">
            <template #default="{ row }">
              <div class="action-btns">
                <el-button type="primary" link @click="handleEdit(row)">编辑</el-button>
                <el-button type="primary" link @click="handleToggleStatus(row)">
                  {{ row.status === 1 ? '禁用' : '启用' }}
                </el-button>
                <el-button type="danger" link @click="handleDelete(row)">删除</el-button>
              </div>
            </template>
          </el-table-column>
        </el-table>
      </div>

      <!-- 分页 -->
      <div class="table-footer">
        <el-pagination
          v-model:current-page="queryParams.pageNum"
          v-model:page-size="queryParams.pageSize"
          :total="total"
          :page-sizes="[10, 20, 50]"
          layout="total, sizes, prev, pager, next"
          @size-change="loadData"
          @current-change="loadData"
        />
      </div>
    </div>

    <!-- 新增/编辑弹窗 -->
    <el-dialog v-model="dialogVisible" :title="isEdit ? '编辑用户' : '新增用户'" width="500px">
      <el-form ref="formRef" :model="formData" :rules="formRules" label-width="80px">
        <el-form-item label="用户名">
          <el-input v-model="formData.username" placeholder="请输入用户名" :disabled="isEdit" />
        </el-form-item>
        <el-form-item label="密码" v-if="!isEdit">
          <el-input v-model="formData.password" type="password" placeholder="请输入密码" />
        </el-form-item>
        <el-form-item label="昵称">
          <el-input v-model="formData.nickname" placeholder="请输入昵称" />
        </el-form-item>
        <el-form-item label="手机号">
          <el-input v-model="formData.phone" placeholder="请输入手机号" />
        </el-form-item>
        <el-form-item label="角色">
          <el-select v-model="formData.role" placeholder="请选择角色" style="width: 100%">
            <el-option label="护理员" value="nurse" />
            <el-option label="后勤员" value="logistics" />
          </el-select>
        </el-form-item>
        <el-form-item label="头像">
          <ImageUpload v-model="formData.avatar" :width="100" :height="100" />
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
import { Search, Plus, User, UserFilled } from '@element-plus/icons-vue'
import { ElMessage, ElMessageBox, type FormInstance, type FormRules } from 'element-plus'
import { getUserPage, addUser, updateUser, deleteUser, updateUserStatus, type UserInfo } from '@/api/userManage'
import ImageUpload from '@/components/ImageUpload.vue'

// 查询参数
const queryParams = reactive({
  keyword: '',
  role: '',
  status: undefined as number | undefined,
  pageNum: 1,
  pageSize: 10
})

// 表格数据
const tableData = ref<UserInfo[]>([])
const total = ref(0)
const loading = ref(false)

// 弹窗相关
const dialogVisible = ref(false)
const isEdit = ref(false)
const formData = reactive<Partial<UserInfo>>({})
const formRef = ref<FormInstance>()
const submitLoading = ref(false)

// 表单验证规则
const formRules: FormRules = {
  username: [{ required: true, message: '请输入用户名', trigger: 'blur' }, { min: 4, max: 20, message: '用户名长度为4-20位', trigger: 'blur' }],
  password: [{ required: true, message: '请输入密码', trigger: 'blur' }, { min: 6, max: 20, message: '密码长度为6-20位', trigger: 'blur' }],
  nickname: [{ required: true, message: '请输入昵称', trigger: 'blur' }],
  role: [{ required: true, message: '请选择角色', trigger: 'change' }]
}

// 统计数据
const topStats = computed(() => [
  { label: '用户总数', val: total.value, sub: '全部用户', icon: 'mdi:account-group', color: 'text-blue', bg: 'bg-blue' },
  { label: '管理员', val: tableData.value.filter(u => u.role === 'admin').length, sub: '系统管理', icon: 'mdi:shield-account', color: 'text-emerald', bg: 'bg-emerald' },
  { label: '护理员', val: tableData.value.filter(u => u.role === 'nurse').length, sub: '护理服务', icon: 'mdi:medical-bag', color: 'text-orange', bg: 'bg-orange' },
  { label: '前台', val: tableData.value.filter(u => u.role === 'reception').length, sub: '前台', icon: 'mdi:shield-account', color: 'text-emerald', bg: 'bg-emerald' },
  { label: '后勤员', val: tableData.value.filter(u => u.role === 'logistics').length, sub: '后勤保障', icon: 'mdi:truck', color: 'text-purple', bg: 'bg-purple' }
])

// 获取角色标签类型
const getRoleType = (role: string) => {
  const types: Record<string, string> = { admin: 'danger', nurse: 'success', logistics: 'warning' }
  return types[role] || 'info'
}

// 加载数据
const loadData = async () => {
  loading.value = true
  try {
    const res = await getUserPage(queryParams) as any
    tableData.value = res.data.records || []
    total.value = res.data.total || 0
  } catch (error) {
    console.error('加载用户列表失败', error)
  } finally {
    loading.value = false
  }
}

// 搜索
const handleSearch = () => {
  queryParams.pageNum = 1
  loadData()
}

// 新增
const handleAdd = () => {
  isEdit.value = false
  Object.assign(formData, { id: undefined, username: '', password: '123456', nickname: '', phone: '', role: 'nurse', avatar: '' })
  dialogVisible.value = true
}

// 编辑
const handleEdit = (row: UserInfo) => {
  isEdit.value = true
  Object.assign(formData, { ...row })
  dialogVisible.value = true
}

// 提交表单
const handleSubmit = async () => {
  if (!formRef.value) return
  try {
    await formRef.value.validate()
    submitLoading.value = true
    console.log('formData:', formData)
     console.log('isEdit.value:', isEdit.value)

    if (isEdit.value) {
      await updateUser(formData)
      ElMessage.success('更新成功')
    } else {
      await addUser(formData)
      ElMessage.success('新增成功')
    }
    dialogVisible.value = false
    loadData()
  } catch (error: any) {
    if (error !== 'cancel' && error?.message) {
      ElMessage.error(error.message || '操作失败')
    }
  } finally {
    submitLoading.value = false
  }
}

// 切换状态
const handleToggleStatus = async (row: UserInfo) => {
  const newStatus = row.status === 1 ? 0 : 1
  try {
    await updateUserStatus(row.id, newStatus)
    ElMessage.success('操作成功')
    loadData()
  } catch (error) {
    console.error('操作失败', error)
  }
}

// 删除
const handleDelete = async (row: UserInfo) => {
  try {
    await ElMessageBox.confirm('确定删除该用户吗？', '提示', { type: 'warning' })
    await deleteUser(row.id)
    ElMessage.success('删除成功')
    loadData()
  } catch (error) {
    if (error !== 'cancel') console.error('删除失败', error)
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
.top-stat-icon.bg-purple { background: rgba(168, 85, 247, 0.1); }
.text-blue { color: #3b82f6; }
.text-emerald { color: #10b981; }
.text-orange { color: #f97316; }
.text-purple { color: #a855f7; }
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
@media (max-width: 640px) { .top-stats-grid { grid-template-columns: 1fr; } .toolbar-actions { flex-wrap: wrap; } }
</style>
