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
        <h3 class="table-title">活动公告<span class="table-count">共 {{ total }} 条</span></h3>
        <div class="toolbar-actions">
          <div class="search-box">
            <el-icon class="search-icon"><Search /></el-icon>
            <input v-model="queryParams.keyword" type="text" placeholder="搜索活动标题..." class="search-input" @keyup.enter="handleSearch" />
          </div>
          <el-select v-model="queryParams.status" placeholder="状态" clearable style="width: 100px" @change="handleSearch">
            <el-option label="发布中" :value="1" />
            <el-option label="已下架" :value="0" />
          </el-select>
                  </div>
      </div>

      <div class="table-container">
        <el-table :data="tableData" style="width: 100%" v-loading="loading">
          <el-table-column label="活动图片" width="80" align="center">
            <template #default="{ row }">
              <el-image v-if="row.image" :src="row.image" :preview-src-list="[row.image]" :initial-index="0" fit="cover" style="width: 60px; height: 40px; border-radius: 4px; cursor: pointer;" preview-teleported hide-on-click-modal :z-index="3000" />
            </template>
          </el-table-column>
          <el-table-column prop="title" label="活动标题" min-width="100" show-overflow-tooltip />
          <el-table-column label="活动时间" min-width="260" show-overflow-tooltip>
            <template #default="{ row }">{{ row.startTime }} ~ {{ row.endTime }}</template>
          </el-table-column>
          <el-table-column label="发布人" width="140">
            <template #default="{ row }">{{ row.publisherName }}</template>
          </el-table-column>
          <el-table-column label="状态" width="80" align="center">
            <template #default="{ row }">
              <el-tag :type="row.status === 1 ? 'success' : 'info'">{{ row.statusText }}</el-tag>
            </template>
          </el-table-column>
          <el-table-column prop="createTime" label="发布时间" width="170" />
          <el-table-column label="" width="180">
            <template #default="{ row }">
              <div class="action-btns">
                <el-button type="primary" link @click="handleDetail(row)">详情</el-button>
                <!-- <el-button v-if="row.status === 1" type="warning" link @click="handleOffline(row)">下架</el-button> -->
                <!-- <el-button v-if="row.status === 0" type="danger" link @click="handleDelete(row)">删除</el-button> -->
              </div>
            </template>
          </el-table-column>
        </el-table>
      </div>

      <div class="table-footer">
        <el-pagination v-model:current-page="queryParams.pageNum" v-model:page-size="queryParams.pageSize" :total="total" :page-sizes="[10, 20, 50]" layout="total, sizes, prev, pager, next" @size-change="loadData" @current-change="loadData" />
      </div>
    </div>

    <!-- 详情弹窗 -->
    <el-dialog v-model="detailDialogVisible" title="活动详情" width="600px">
      <div class="detail-content">
        <div class="detail-row"><span class="detail-label">活动标题：</span><span>{{ currentActivity?.title }}</span></div>
        <div class="detail-row"><span class="detail-label">活动时间：</span><span>{{ currentActivity?.startTime }} ~ {{ currentActivity?.endTime }}</span></div>
        <div class="detail-row"><span class="detail-label">发布人：</span><span>{{ currentActivity?.publisherName }}</span></div>
        <div class="detail-row"><span class="detail-label">状态：</span><el-tag :type="currentActivity?.status === 1 ? 'success' : 'info'">{{ currentActivity?.statusText }}</el-tag></div>
        <div class="detail-row" v-if="currentActivity?.image"><span class="detail-label">活动图片：</span><el-image :src="currentActivity?.image" :preview-src-list="[currentActivity?.image]" fit="cover" style="width: 200px; height: 120px; border-radius: 8px" preview-teleported hide-on-click-modal /></div>
        <div class="detail-row"><span class="detail-label">活动内容：</span></div>
        <div class="detail-text">{{ currentActivity?.content }}</div>
      </div>
      <template #footer>
        <el-button @click="detailDialogVisible = false">关闭</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted, computed } from 'vue'
import { Search, Plus, Calendar } from '@element-plus/icons-vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { getActivityPage, offlineActivity, type ActivityInfo } from '@/api/activity'

const queryParams = reactive({ keyword: '', status: undefined as number | undefined, pageNum: 1, pageSize: 10 })
const tableData = ref<ActivityInfo[]>([])
const total = ref(0)
const loading = ref(false)
const detailDialogVisible = ref(false)
const currentActivity = ref<ActivityInfo | null>(null)

const topStats = computed(() => [
  { label: '活动总数', val: total.value, sub: '全部活动', icon: 'mdi:calendar-star', color: 'text-blue', bg: 'bg-blue' },
  { label: '进行中', val: tableData.value.filter(a => a.status === 1).length, sub: '发布中', icon: 'mdi:calendar-check', color: 'text-emerald', bg: 'bg-emerald' },
  { label: '已下架', val: tableData.value.filter(a => a.status === 0).length, sub: '已结束', icon: 'mdi:calendar-remove', color: 'text-orange', bg: 'bg-orange' },
  { label: '本月活动', val: 0, sub: '本月新增', icon: 'mdi:calendar-plus', color: 'text-purple', bg: 'bg-purple' }
])

const loadData = async () => { loading.value = true; try { const res = await getActivityPage(queryParams) as any; tableData.value = res.data.records || []; total.value = res.data.total || 0 } finally { loading.value = false } }
const handleSearch = () => { queryParams.pageNum = 1; loadData() }
const handleDetail = (row: ActivityInfo) => { currentActivity.value = row; detailDialogVisible.value = true }
const handleOffline = async (row: ActivityInfo) => { try { await ElMessageBox.confirm('确定下架该活动吗？', '提示', { type: 'warning' }); await offlineActivity(row.id); ElMessage.success('下架成功'); loadData() } catch (e) { if (e !== 'cancel') console.error(e) } }
const handleDelete = async (row: ActivityInfo) => { try { await ElMessageBox.confirm('确定删除该活动吗？', '提示', { type: 'warning' }); await offlineActivity(row.id); ElMessage.success('删除成功'); loadData() } catch (e) { if (e !== 'cancel') console.error(e) } }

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
.action-btns { display: flex; flex-wrap: nowrap; gap: 4px; }
.table-footer { padding: 16px 20px; display: flex; justify-content: flex-end; }
@media (max-width: 1024px) { .top-stats-grid { grid-template-columns: repeat(2, 1fr); } }
.detail-content { padding: 10px 0; }
.detail-row { display: flex; align-items: flex-start; margin-bottom: 16px; font-size: 14px; color: #1e293b; }
.detail-label { color: #64748b; min-width: 80px; flex-shrink: 0; }
.detail-text { background: #f8fafc; padding: 12px; border-radius: 8px; line-height: 1.6; white-space: pre-wrap; }
</style>
