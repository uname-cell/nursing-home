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
        <h3 class="table-title">餐饮菜单<span class="table-count">共 {{ total }} 条</span></h3>
        <div class="toolbar-actions">
          <el-select v-model="queryParams.weekDay" placeholder="星期" clearable style="width: 100px" @change="handleSearch">
            <el-option v-for="d in 7" :key="d" :label="`周${weekDayLabels[d-1]}`" :value="d" />
          </el-select>
          <el-select v-model="queryParams.mealType" placeholder="餐次" clearable style="width: 100px" @change="handleSearch">
            <el-option label="早餐" value="breakfast" />
            <el-option label="午餐" value="lunch" />
            <el-option label="晚餐" value="dinner" />
          </el-select>
          <button class="add-btn" @click="handleAdd"><Icon icon="mdi:plus" :width="14" /><span>新增菜单</span></button>
        </div>
      </div>

      <div class="table-container">
        <el-table :data="tableData" style="width: 100%" v-loading="loading">
          <el-table-column label="星期" width="100">
            <template #default="{ row }">周{{ weekDayLabels[row.weekDay - 1] }}</template>
          </el-table-column>
          <el-table-column label="餐次" width="100">
            <template #default="{ row }">{{ getMealTypeText(row.mealType) }}</template>
          </el-table-column>
          <el-table-column label="图片" width="100">
            <template #default="{ row }">
              <el-image v-if="row.image" :src="row.image" :preview-src-list="[row.image]" fit="cover" style="width: 60px; height: 40px; border-radius: 4px" />
              <span v-else class="text-gray">暂无</span>
            </template>
          </el-table-column>
          <el-table-column prop="dishes" label="菜品" min-width="250" show-overflow-tooltip />
          <el-table-column prop="note" label="备注" min-width="150" show-overflow-tooltip />
          <el-table-column prop="operatorName" label="操作人" min-width="120" show-overflow-tooltip />
          <el-table-column label="操作" width="140">
            <template #default="{ row }">
              <el-button type="primary" link @click="handleEdit(row)">编辑</el-button>
              <el-button type="danger" link @click="handleDelete(row)">删除</el-button>
            </template>
          </el-table-column>
        </el-table>
      </div>

      <div class="table-footer">
        <el-pagination v-model:current-page="queryParams.pageNum" v-model:page-size="queryParams.pageSize" :total="total" :page-sizes="[10, 20, 50]" layout="total, sizes, prev, pager, next" @size-change="loadData" @current-change="loadData" />
      </div>
    </div>

    <!-- 新增/编辑弹窗 -->
    <el-dialog v-model="dialogVisible" :title="isEdit ? '编辑菜单' : '新增菜单'" width="550px">
      <el-form ref="formRef" :model="formData" :rules="formRules" label-width="80px">
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="星期" prop="weekDay">
              <el-select v-model="formData.weekDay" placeholder="请选择" style="width: 100%">
                <el-option v-for="d in 7" :key="d" :label="`周${weekDayLabels[d-1]}`" :value="d" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="餐次" prop="mealType">
              <el-select v-model="formData.mealType" placeholder="请选择" style="width: 100%">
                <el-option label="早餐" value="breakfast" />
                <el-option label="午餐" value="lunch" />
                <el-option label="晚餐" value="dinner" />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-form-item label="菜品" prop="dishes">
          <el-input v-model="formData.dishes" type="textarea" :rows="3" placeholder="请输入菜品，如：白粥、馒头、咸菜、鸡蛋" />
        </el-form-item>
        <el-form-item label="图片">
          <ImageUpload v-model="formData.image" :width="200" :height="120" />
        </el-form-item>
        <el-form-item label="备注">
          <el-input v-model="formData.note" placeholder="如：糖尿病老人用糙米饭" />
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
import { Search, Plus, Bowl } from '@element-plus/icons-vue'
import { ElMessage, ElMessageBox, type FormInstance, type FormRules } from 'element-plus'
import { getMenuPage, addMenu, updateMenu, deleteMenu, type MenuInfo } from '@/api/menu'
import ImageUpload from '@/components/ImageUpload.vue'

const weekDayLabels = ['一', '二', '三', '四', '五', '六', '日']
const queryParams = reactive({ weekDay: undefined as number | undefined, mealType: '', pageNum: 1, pageSize: 10 })
const tableData = ref<MenuInfo[]>([])
const total = ref(0)
const loading = ref(false)
const dialogVisible = ref(false)
const isEdit = ref(false)
const formData = reactive<Partial<MenuInfo>>({})
const formRef = ref<FormInstance>()
const submitLoading = ref(false)

const formRules: FormRules = {
  weekDay: [{ required: true, message: '请选择星期', trigger: 'change' }],
  mealType: [{ required: true, message: '请选择餐次', trigger: 'change' }],
  dishes: [{ required: true, message: '请输入菜品', trigger: 'blur' }]
}

const topStats = computed(() => [
  { label: '菜单总数', val: total.value, sub: '全部菜单', icon: 'mdi:food', color: 'text-blue', bg: 'bg-blue' },
  { label: '早餐', val: tableData.value.filter(m => m.mealType === 'breakfast').length, sub: '早餐菜单', icon: 'mdi:coffee', color: 'text-orange', bg: 'bg-orange' },
  { label: '午餐', val: tableData.value.filter(m => m.mealType === 'lunch').length, sub: '午餐菜单', icon: 'mdi:food-drumstick', color: 'text-emerald', bg: 'bg-emerald' },
  { label: '晚餐', val: tableData.value.filter(m => m.mealType === 'dinner').length, sub: '晚餐菜单', icon: 'mdi:noodles', color: 'text-purple', bg: 'bg-purple' }
])

const getMealTypeText = (type: string) => {
  const map: Record<string, string> = { breakfast: '早餐', lunch: '午餐', dinner: '晚餐' }
  return map[type] || type
}

const loadData = async () => {
  loading.value = true
  try {
    const res = await getMenuPage(queryParams) as any
    tableData.value = res.data.records || []
    total.value = res.data.total || 0
  } finally { loading.value = false }
}

const handleSearch = () => { queryParams.pageNum = 1; loadData() }
const handleAdd = () => { isEdit.value = false; Object.assign(formData, { id: undefined, weekDay: undefined, mealType: '', dishes: '', image: '', note: '' }); dialogVisible.value = true }
const handleEdit = (row: MenuInfo) => { isEdit.value = true; Object.assign(formData, { ...row }); dialogVisible.value = true }

const handleSubmit = async () => {
  if (!formRef.value) return
  try {
    await formRef.value.validate()
    submitLoading.value = true
    if (isEdit.value) { await updateMenu(formData); ElMessage.success('更新成功') }
    else { await addMenu(formData); ElMessage.success('新增成功') }
    dialogVisible.value = false; loadData()
  } catch (e: any) { if (e !== 'cancel' && e?.message) ElMessage.error(e.message) }
  finally { submitLoading.value = false }
}

const handleDelete = async (row: MenuInfo) => {
  try {
    await ElMessageBox.confirm('确定删除该菜单吗？', '提示', { type: 'warning' })
    await deleteMenu(row.id)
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
.add-btn { padding: 8px 12px; background: #14b8a6; border: none; border-radius: 8px; color: white; font-size: 12px; font-weight: 500; cursor: pointer; display: flex; align-items: center; gap: 8px; }
.add-btn:hover { background: #0d9488; }
.table-container { padding: 0 20px; }
.table-footer { padding: 16px 20px; display: flex; justify-content: flex-end; }
.action-btns { display: flex; flex-wrap: nowrap; gap: 4px; }
.text-gray { color: #94a3b8; font-size: 12px; }
@media (max-width: 1024px) { .top-stats-grid { grid-template-columns: repeat(2, 1fr); } }
</style>
