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
        <h3 class="table-title">物资库存<span class="table-count">共 {{ total }} 种</span></h3>
        <div class="toolbar-actions">
          <div class="search-box">
            <el-icon class="search-icon"><Search /></el-icon>
            <input v-model="queryParams.keyword" type="text" placeholder="搜索物资名称..." class="search-input" @keyup.enter="handleSearch" />
          </div>
          <el-select v-model="queryParams.category" placeholder="分类" clearable style="width: 120px" @change="handleSearch">
            <el-option label="医疗用品" value="医疗用品" />
            <el-option label="护理用品" value="护理用品" />
            <el-option label="清洁用品" value="清洁用品" />
            <el-option label="食品" value="食品" />
            <el-option label="其他" value="其他" />
          </el-select>
          <button class="add-btn" @click="handleAdd"><Icon icon="mdi:plus" :width="14" /><span>新增物资</span></button>
        </div>
      </div>

      <div class="table-container">
        <el-table :data="tableData" style="width: 100%" v-loading="loading">
          <el-table-column prop="itemName" label="物资名称" min-width="150" />
          <el-table-column label="分类" width="100">
            <template #default="{ row }">{{ getCategoryText(row.category) }}</template>
          </el-table-column>
          <el-table-column prop="unit" label="单位" width="80" />
          <el-table-column label="当前库存" width="120">
            <template #default="{ row }">
              <span :class="{ 'text-red': row.quantity <= row.warningQuantity }">{{ row.quantity }}</span>
            </template>
          </el-table-column>
          <el-table-column prop="warningQuantity" label="预警值" width="100" />
          <el-table-column label="状态" width="100">
            <template #default="{ row }">
              <el-tag :type="row.quantity <= row.warningQuantity ? 'danger' : 'success'">
                {{ row.quantity <= row.warningQuantity ? '库存预警' : '正常' }}
              </el-tag>
            </template>
          </el-table-column>
          <el-table-column prop="operatorName" label="最后操作人" width="120" />
          <el-table-column label="操作" width="240">
            <template #default="{ row }">
              <div class="action-btns">
                <el-button type="success" link @click="handleStockIn(row)">入库</el-button>
                <el-button type="warning" link @click="handleStockOut(row)">出库</el-button>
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
    <el-dialog v-model="dialogVisible" :title="isEdit ? '编辑物资' : '新增物资'" width="500px">
      <el-form ref="formRef" :model="formData" :rules="formRules" label-width="100px">
        <el-form-item label="物资名称" prop="itemName">
          <el-input v-model="formData.itemName" placeholder="请输入物资名称" />
        </el-form-item>
        <el-form-item label="分类" prop="category">
          <el-select v-model="formData.category" placeholder="请选择分类" style="width: 100%">
            <el-option label="医疗用品" value="医疗用品" />
            <el-option label="护理用品" value="护理用品" />
            <el-option label="清洁用品" value="清洁用品" />
            <el-option label="食品" value="食品" />
            <el-option label="其他" value="其他" />
          </el-select>
        </el-form-item>
        <el-form-item label="单位" prop="unit">
          <el-input v-model="formData.unit" placeholder="如：个、箱、袋" />
        </el-form-item>
        <el-form-item label="初始库存" prop="quantity" v-if="!isEdit">
          <el-input-number v-model="formData.quantity" :min="0" style="width: 100%" />
        </el-form-item>
        <el-form-item label="预警值" prop="warningQuantity">
          <el-input-number v-model="formData.warningQuantity" :min="0" style="width: 100%" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" :loading="submitLoading" @click="handleSubmit">确定</el-button>
      </template>
    </el-dialog>

    <!-- 入库/出库弹窗 -->
    <el-dialog v-model="stockDialogVisible" :title="stockAction === 'in' ? '物资入库' : '物资出库'" width="400px">
      <el-form label-width="80px">
        <el-form-item label="物资名称">
          <el-input :value="currentItem?.itemName" disabled />
        </el-form-item>
        <el-form-item label="当前库存">
          <el-input :value="currentItem?.quantity" disabled />
        </el-form-item>
        <el-form-item :label="stockAction === 'in' ? '入库数量' : '出库数量'">
          <el-input-number v-model="stockQuantity" :min="1" :max="stockAction === 'out' ? currentItem?.quantity : 9999" style="width: 100%" />
        </el-form-item>
        <el-form-item label="备注">
          <el-input v-model="stockNote" type="textarea" :rows="2" placeholder="请输入备注（可选）" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="stockDialogVisible = false">取消</el-button>
        <el-button type="primary" :loading="stockLoading" @click="handleStockSubmit">确定</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted, computed } from 'vue'
import { Search, Plus, Box } from '@element-plus/icons-vue'
import { ElMessage, ElMessageBox, type FormInstance, type FormRules } from 'element-plus'
import { getInventoryPage, addInventory, updateInventory, deleteInventory, stockIn, stockOut, type InventoryInfo } from '@/api/inventory'

const queryParams = reactive({ keyword: '', category: '', pageNum: 1, pageSize: 10 })
const tableData = ref<InventoryInfo[]>([])
const total = ref(0)
const loading = ref(false)
const dialogVisible = ref(false)
const stockDialogVisible = ref(false)
const isEdit = ref(false)
const formData = reactive<Partial<InventoryInfo>>({})
const formRef = ref<FormInstance>()
const submitLoading = ref(false)
const stockLoading = ref(false)
const stockAction = ref<'in' | 'out'>('in')
const currentItem = ref<InventoryInfo | null>(null)
const stockQuantity = ref(1)
const stockNote = ref('')

const formRules: FormRules = {
  itemName: [{ required: true, message: '请输入物资名称', trigger: 'blur' }],
  category: [{ required: true, message: '请选择分类', trigger: 'change' }],
  unit: [{ required: true, message: '请输入单位', trigger: 'blur' }],
  warningQuantity: [{ required: true, message: '请输入预警值', trigger: 'blur' }]
}

const topStats = computed(() => {
  const warningCount = tableData.value.filter(i => i.quantity <= i.warningQuantity).length
  return [
    { label: '物资种类', val: total.value, sub: '全部物资', icon: 'mdi:package-variant', color: 'text-blue', bg: 'bg-blue' },
    { label: '库存正常', val: total.value - warningCount, sub: '库存充足', icon: 'mdi:check-circle', color: 'text-emerald', bg: 'bg-emerald' },
    { label: '库存预警', val: warningCount, sub: '需要补充', icon: 'mdi:alert-circle', color: 'text-red', bg: 'bg-red' }
  ]
})

const getCategoryText = (category: string) => {
  // 分类值已经是中文，直接返回
  return category || '-'
}

const loadData = async () => {
  loading.value = true
  try {
    const res = await getInventoryPage(queryParams) as any
    tableData.value = res.data.records || []
    total.value = res.data.total || 0
  } finally { loading.value = false }
}

const handleSearch = () => { queryParams.pageNum = 1; loadData() }
const handleAdd = () => { isEdit.value = false; Object.assign(formData, { id: undefined, itemName: '', category: '', unit: '', quantity: 0, warningQuantity: 10 }); dialogVisible.value = true }
const handleEdit = (row: InventoryInfo) => { isEdit.value = true; Object.assign(formData, { ...row }); dialogVisible.value = true }

const handleSubmit = async () => {
  if (!formRef.value) return
  try {
    await formRef.value.validate()
    submitLoading.value = true
    if (isEdit.value) { await updateInventory(formData); ElMessage.success('更新成功') }
    else { await addInventory(formData); ElMessage.success('新增成功') }
    dialogVisible.value = false; loadData()
  } catch (e: any) { if (e !== 'cancel' && e?.message) ElMessage.error(e.message) }
  finally { submitLoading.value = false }
}

const handleStockIn = (row: InventoryInfo) => {
  currentItem.value = row
  stockAction.value = 'in'
  stockQuantity.value = 1
  stockNote.value = ''
  stockDialogVisible.value = true
}

const handleStockOut = (row: InventoryInfo) => {
  currentItem.value = row
  stockAction.value = 'out'
  stockQuantity.value = 1
  stockNote.value = ''
  stockDialogVisible.value = true
}

const handleStockSubmit = async () => {
  if (!currentItem.value || stockQuantity.value <= 0) return
  stockLoading.value = true
  try {
    if (stockAction.value === 'in') {
      await stockIn(currentItem.value.id, stockQuantity.value, stockNote.value)
      ElMessage.success('入库成功')
    } else {
      await stockOut(currentItem.value.id, stockQuantity.value, stockNote.value)
      ElMessage.success('出库成功')
    }
    stockDialogVisible.value = false
    loadData()
  } catch (e) { console.error(e) }
  finally { stockLoading.value = false }
}

const handleDelete = async (row: InventoryInfo) => {
  try {
    await ElMessageBox.confirm('确定删除该物资吗？', '提示', { type: 'warning' })
    await deleteInventory(row.id)
    ElMessage.success('删除成功'); loadData()
  } catch (e) { if (e !== 'cancel') console.error(e) }
}

onMounted(() => { loadData() })
</script>

<style scoped>
.manage-page { width: 100%; }
.top-stats-grid { display: grid; grid-template-columns: repeat(3, 1fr); gap: 16px; margin-bottom: 24px; }
.top-stat-card { background: white; padding: 20px; border-radius: 16px; box-shadow: 0 1px 3px rgba(0,0,0,0.05); display: flex; justify-content: space-between; align-items: center; }
.top-stat-label { font-size: 12px; color: #94a3b8; margin-bottom: 4px; }
.top-stat-value { font-size: 24px; font-weight: 700; color: #1e293b; margin-bottom: 4px; }
.top-stat-sub { font-size: 10px; color: #94a3b8; }
.top-stat-icon { padding: 12px; border-radius: 12px; }
.top-stat-icon.bg-blue { background: rgba(59, 130, 246, 0.1); }
.top-stat-icon.bg-emerald { background: rgba(16, 185, 129, 0.1); }
.top-stat-icon.bg-red { background: rgba(239, 68, 68, 0.1); }
.text-blue { color: #3b82f6; } .text-emerald { color: #10b981; } .text-red { color: #ef4444; }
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
.table-container { padding: 0 20px; }
.table-footer { padding: 16px 20px; display: flex; justify-content: flex-end; }
.action-btns { display: flex; flex-wrap: nowrap; gap: 4px; }
@media (max-width: 1024px) { .top-stats-grid { grid-template-columns: repeat(2, 1fr); } }
</style>
