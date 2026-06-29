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
                  </div>
      </div>

      <div class="table-container">
        <el-table :data="tableData" style="width: 100%" v-loading="loading">
          <el-table-column label="房间/床位" width="80" align="center">
            <template #default="{ row }">{{ row.roomNo }}-{{ row.bedNo }}</template>
          </el-table-column>
          <el-table-column prop="facility" label="设施" width="80" />
          <el-table-column prop="problem" label="问题描述" min-width="120" show-overflow-tooltip />
          <el-table-column label="报修人" width="140">
            <template #default="{ row }">{{ row.reporterName }}</template>
          </el-table-column>
          <el-table-column label="状态" width="80" align="center">
            <template #default="{ row }">
              <el-tag :type="getStatusType(row.status)">{{ row.statusText }}</el-tag>
            </template>
          </el-table-column>
          <el-table-column label="处理人" width="140">
            <template #default="{ row }">{{ row.handlerName || '待分配' }}</template>
          </el-table-column>
          <el-table-column prop="createTime" label="报修时间" width="170" />
          <!-- <el-table-column label="操作" width="240">
            <template #default="{ row }">
              <div class="action-btns">
                <el-button type="primary" link @click="handleDetail(row)">详情</el-button>
                <el-button v-if="row.status === 1" type="success" link @click="handleComplete(row)">完成</el-button>
                <el-button v-if="row.status === 0" type="warning" link @click="handleAssign(row)">接单</el-button>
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

    <!-- 详情弹窗 -->
    <el-dialog v-model="detailDialogVisible" title="维修详情" width="550px">
      <div class="detail-content">
        <div class="detail-row"><span class="detail-label">房间/床位：</span><span>{{ currentRepair?.roomNo }}-{{ currentRepair?.bedNo }}</span></div>
        <div class="detail-row"><span class="detail-label">设施名称：</span><span>{{ currentRepair?.facility }}</span></div>
        <div class="detail-row"><span class="detail-label">报修人：</span><span>{{ currentRepair?.reporterName }}</span></div>
        <div class="detail-row"><span class="detail-label">报修时间：</span><span>{{ currentRepair?.createTime }}</span></div>
        <div class="detail-row"><span class="detail-label">状态：</span><el-tag :type="getStatusType(currentRepair?.status || 0)">{{ currentRepair?.statusText }}</el-tag></div>
        <div class="detail-row" v-if="currentRepair?.handlerName"><span class="detail-label">处理人：</span><span>{{ currentRepair?.handlerName }}</span></div>
        <div class="detail-row" v-if="currentRepair?.handleNote"><span class="detail-label">处理记录：</span><span>{{ currentRepair?.handleNote }}</span></div>
        <div class="detail-row" v-if="currentRepair?.finishTime"><span class="detail-label">完成时间：</span><span>{{ currentRepair?.finishTime }}</span></div>
        <div class="detail-row" v-if="currentRepair?.image"><span class="detail-label">图片：</span><el-image :src="currentRepair?.image" :preview-src-list="[currentRepair?.image]" fit="cover" style="width: 200px; height: 120px; border-radius: 8px" /></div>
        <div class="detail-row"><span class="detail-label">问题描述：</span></div>
        <div class="detail-text">{{ currentRepair?.problem }}</div>
      </div>
      <template #footer>
        <el-button @click="detailDialogVisible = false">关闭</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted, computed } from 'vue'
import { Search, Plus, Tools } from '@element-plus/icons-vue'
import { getRepairPage, handleRepair, finishRepair, deleteRepair, type RepairInfo } from '@/api/repair'
import { ElMessage, ElMessageBox } from 'element-plus'

const queryParams = reactive({ keyword: '', status: undefined as number | undefined, pageNum: 1, pageSize: 10 })
const tableData = ref<RepairInfo[]>([])
const total = ref(0)
const loading = ref(false)
const detailDialogVisible = ref(false)
const currentRepair = ref<RepairInfo | null>(null)

const topStats = computed(() => [
  { label: '维修总数', val: total.value, sub: '全部记录', icon: 'mdi:tools', color: 'text-blue', bg: 'bg-blue' },
  { label: '待处理', val: tableData.value.filter(r => r.status === 0).length, sub: '等待接单', icon: 'mdi:clock-outline', color: 'text-orange', bg: 'bg-orange' },
  { label: '处理中', val: tableData.value.filter(r => r.status === 1).length, sub: '正在维修', icon: 'mdi:wrench', color: 'text-yellow', bg: 'bg-yellow' },
  { label: '已完成', val: tableData.value.filter(r => r.status === 2).length, sub: '维修完成', icon: 'mdi:check-circle', color: 'text-emerald', bg: 'bg-emerald' }
])

const getStatusType = (status: number) => { const types: Record<number, string> = { 0: 'warning', 1: 'primary', 2: 'success' }; return types[status] || 'info' }

const loadData = async () => { loading.value = true; try { const res = await getRepairPage(queryParams) as any; tableData.value = res.data.records || []; total.value = res.data.total || 0 } finally { loading.value = false } }
const handleSearch = () => { queryParams.pageNum = 1; loadData() }
const handleDetail = (row: RepairInfo) => { currentRepair.value = row; detailDialogVisible.value = true }
const handleAssign = async (row: RepairInfo) => { try { await ElMessageBox.confirm('确定接单处理该维修单吗？', '提示', { type: 'warning' }); await handleRepair(row.id); ElMessage.success('接单成功'); loadData() } catch (e) { if (e !== 'cancel') console.error(e) } }
const handleComplete = async (row: RepairInfo) => { try { await ElMessageBox.confirm('确定完成该维修单吗？', '提示', { type: 'warning' }); await finishRepair(row.id); ElMessage.success('完成成功'); loadData() } catch (e) { if (e !== 'cancel') console.error(e) } }
const handleDelete = async (row: RepairInfo) => { try { await ElMessageBox.confirm('确定删除该维修单吗？', '提示', { type: 'warning' }); await deleteRepair(row.id); ElMessage.success('删除成功'); loadData() } catch (e) { if (e !== 'cancel') console.error(e) } }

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
.top-stat-icon.bg-yellow { background: rgba(234, 179, 8, 0.1); }
.text-blue { color: #3b82f6; } .text-emerald { color: #10b981; } .text-orange { color: #f97316; } .text-yellow { color: #eab308; }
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
.action-btns { display: flex; flex-wrap: nowrap; gap: 4px; }
.table-footer { padding: 16px 20px; display: flex; justify-content: flex-end; }
@media (max-width: 1024px) { .top-stats-grid { grid-template-columns: repeat(2, 1fr); } }
.detail-content { padding: 10px 0; }
.detail-row { display: flex; align-items: flex-start; margin-bottom: 16px; font-size: 14px; color: #1e293b; }
.detail-label { color: #64748b; min-width: 80px; flex-shrink: 0; }
.detail-text { background: #f8fafc; padding: 12px; border-radius: 8px; line-height: 1.6; white-space: pre-wrap; }
</style>
