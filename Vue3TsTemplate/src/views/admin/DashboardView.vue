<template>
  <div class="dashboard-page">
    <!-- 顶部欢迎区域 -->
    <div class="welcome-section">
      <div class="welcome-content">
        <h1 class="welcome-title">欢迎回来，{{ userInfo.nickname || '管理员' }} 👋</h1>
        <p class="welcome-subtitle">今天是 {{ currentDate }},祝您工作愉快！</p>
      </div>
      <div class="welcome-icon">
        <el-icon :size="80"><HomeFilled /></el-icon>
      </div>
    </div>

    <!-- 小型统计卡片行 -->
    <div class="mini-stat-row">
      <div class="mini-stat-card">
        <div class="mini-stat-icon"><el-icon :size="24"><User /></el-icon></div>
        <div class="mini-stat-value">{{ dashboardData.elderCount || 0 }}</div>
        <div class="mini-stat-label">位老人</div>
      </div>
      <div class="mini-stat-card">
        <div class="mini-stat-icon orange"><el-icon :size="24"><UserFilled /></el-icon></div>
        <div class="mini-stat-value">{{ dashboardData.elderInCount || 0 }}</div>
        <div class="mini-stat-label">位在住</div>
      </div>
      <div class="mini-stat-card">
        <div class="mini-stat-icon blue"><el-icon :size="24"><House /></el-icon></div>
        <div class="mini-stat-value">{{ dashboardData.emptyBedCount || 0 }}</div>
        <div class="mini-stat-label">个空床</div>
      </div>
      <div class="mini-stat-card">
        <div class="mini-stat-icon green"><el-icon :size="24"><Finished /></el-icon></div>
        <div class="mini-stat-value">{{ dashboardData.todayCheckupCount || 0 }}</div>
        <div class="mini-stat-label">次体检</div>
      </div>
      <div class="mini-stat-card">
        <div class="mini-stat-icon purple"><el-icon :size="24"><FirstAidKit /></el-icon></div>
        <div class="mini-stat-value">{{ dashboardData.todayMedicationCount || 0 }}</div>
        <div class="mini-stat-label">次用药</div>
      </div>
      <div class="mini-stat-card">
        <div class="mini-stat-icon teal"><el-icon :size="24"><TrendCharts /></el-icon></div>
        <div class="mini-stat-value">{{ occupancyRate }}%</div>
        <div class="mini-stat-label">入住率</div>
      </div>
    </div>

    <!-- 大型彩色统计卡片行 -->
    <div class="color-stat-row">
      <div class="color-stat-card green-card">
        <div class="color-card-icon"><el-icon :size="32"><User /></el-icon></div>
        <div class="color-card-value">{{ dashboardData.elderCount || 0 }}</div>
        <div class="color-card-label">老人总数</div>
        <div class="color-card-sub">在住老人</div>
      </div>
      <div class="color-stat-card teal-card">
        <div class="color-card-icon"><el-icon :size="32"><House /></el-icon></div>
        <div class="color-card-value">{{ dashboardData.emptyBedCount || 0 }}</div>
        <div class="color-card-label">空床位数</div>
        <div class="color-card-sub">可接收入住</div>
      </div>
      <div class="color-stat-card orange-card">
        <div class="color-card-icon"><el-icon :size="32"><Tools /></el-icon></div>
        <div class="color-card-value">{{ dashboardData.pendingRepairCount || 0 }}</div>
        <div class="color-card-label">待处理维修</div>
        <div class="color-card-sub">需要处理</div>
      </div>
      <div class="color-stat-card red-card">
        <div class="color-card-icon"><el-icon :size="32"><Tickets /></el-icon></div>
        <div class="color-card-value">{{ dashboardData.unpaidBillCount || 0 }}</div>
        <div class="color-card-label">未缴账单</div>
        <div class="color-card-sub">待缴费</div>
      </div>
      <div class="color-stat-card purple-card">
        <div class="color-card-icon"><el-icon :size="32"><Box /></el-icon></div>
        <div class="color-card-value">{{ dashboardData.warningInventoryCount || 0 }}</div>
        <div class="color-card-label">库存预警</div>
        <div class="color-card-sub">需要补货</div>
      </div>
    </div>

    <!-- 底部三栏区域 -->
    <div class="bottom-row">
      <!-- 床位分布 -->
      <div class="bottom-card">
        <div class="bottom-card-header"><span class="bottom-card-title">床位分布</span></div>
        <div class="bottom-card-body">
          <div class="distribution-chart">
            <div class="distribution-center">
              <div class="distribution-total">{{ totalBeds }}</div>
              <div class="distribution-label">床位总数</div>
            </div>
            <div class="distribution-legend">
              <div class="legend-item"><span class="legend-dot green"></span><span class="legend-text">空床位</span><span class="legend-value">{{ bedDistribution.empty }}%</span></div>
              <div class="legend-item"><span class="legend-dot blue"></span><span class="legend-text">已入住</span><span class="legend-value">{{ bedDistribution.occupied }}%</span></div>
              <div class="legend-item"><span class="legend-dot orange"></span><span class="legend-text">维修中</span><span class="legend-value">{{ bedDistribution.repair }}%</span></div>
            </div>
          </div>
        </div>
      </div>

      <!-- 今日菜单 -->
      <div class="bottom-card">
        <div class="bottom-card-header"><span class="bottom-card-title">今日菜单</span></div>
        <div class="bottom-card-body">
          <div v-if="dashboardData.todayMenus && dashboardData.todayMenus.length > 0" class="menu-list">
            <div v-for="menu in dashboardData.todayMenus" :key="menu.id" class="menu-item">
              <div class="menu-type">{{ getMealTypeText(menu.mealType) }}</div>
              <div class="menu-dishes">{{ menu.dishes }}</div>
            </div>
          </div>
          <el-empty v-else description="暂无今日菜单" :image-size="60" />
        </div>
      </div>

      <!-- 近期动态 -->
      <div class="bottom-card">
        <div class="bottom-card-header"><span class="bottom-card-title">近期活动</span></div>
        <div class="bottom-card-body">
          <div v-if="dashboardData.recentActivities && dashboardData.recentActivities.length > 0" class="recent-list">
            <div v-for="activity in dashboardData.recentActivities.slice(0, 5)" :key="activity.id" class="recent-item">
              <div class="recent-dot"></div>
              <div class="recent-content">
                <div class="recent-title">{{ activity.title }}</div>
                <div class="recent-time">{{ activity.startTime }}</div>
              </div>
            </div>
          </div>
          <el-empty v-else description="暂无近期活动" :image-size="60" />
        </div>
      </div>
    </div>

    <!-- 中间区域 -->
    <div class="content-row">
      <!-- 今日菜单 -->
      <div class="content-card">
        <div class="card-header">
          <div class="card-title">
            <el-icon :size="20"><Bowl /></el-icon>
            <span>今日菜单</span>
          </div>
        </div>
        <div class="card-body">
          <div v-if="dashboardData.todayMenus && dashboardData.todayMenus.length > 0" class="menu-list">
            <div v-for="menu in dashboardData.todayMenus" :key="menu.id" class="menu-item">
              <div class="menu-type">{{ getMealTypeText(menu.mealType) }}</div>
              <div class="menu-dishes">{{ menu.dishes }}</div>
            </div>
          </div>
          <el-empty v-else description="暂无今日菜单" :image-size="80" />
        </div>
      </div>

      <!-- 近期活动 -->
      <div class="content-card">
        <div class="card-header">
          <div class="card-title">
            <el-icon :size="20"><Calendar /></el-icon>
            <span>近期活动</span>
          </div>
        </div>
        <div class="card-body">
          <div v-if="dashboardData.recentActivities && dashboardData.recentActivities.length > 0" class="activity-list">
            <div v-for="activity in dashboardData.recentActivities" :key="activity.id" class="activity-item">
              <div class="activity-title">{{ activity.title }}</div>
              <div class="activity-time">{{ activity.startTime }} ~ {{ activity.endTime }}</div>
            </div>
          </div>
          <el-empty v-else description="暂无近期活动" :image-size="80" />
        </div>
      </div>
    </div>

    <!-- 底部区域 -->
    <div class="content-card full-width">
      <div class="card-header">
        <div class="card-title">
          <el-icon :size="20"><Tools /></el-icon>
          <span>待处理维修</span>
        </div>
      </div>
      <div class="card-body">
        <el-table 
          v-if="dashboardData.pendingRepairs && dashboardData.pendingRepairs.length > 0" 
          :data="dashboardData.pendingRepairs" 
          style="width: 100%"
        >
          <el-table-column prop="roomNo" label="房间号" min-width="100" />
          <el-table-column prop="bedNo" label="床位号" min-width="80" />
          <el-table-column prop="facility" label="设施" min-width="120" />
          <el-table-column prop="problem" label="问题描述" min-width="200" show-overflow-tooltip />
          <el-table-column prop="statusText" label="状态" width="100">
            <template #default="{ row }">
              <el-tag :type="getStatusType(row.status)" size="small">{{ row.statusText }}</el-tag>
            </template>
          </el-table-column>
          <el-table-column prop="createTime" label="报修时间" width="180" />
        </el-table>
        <el-empty v-else description="暂无待处理维修" :image-size="80" />
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, computed, onMounted } from 'vue'
import { User, UserFilled, House, Tools, Tickets, FirstAidKit, Box, Bowl, Calendar, HomeFilled, Finished, TrendCharts } from '@element-plus/icons-vue'
import { useUserStore } from '@/stores/user'
import { getAdminDashboard, type DashboardData } from '@/api/dashboard'

const userStore = useUserStore()

// 用户信息
const userInfo = computed(() => userStore.userInfo)

// 仪表盘数据
const dashboardData = reactive<DashboardData>({
  elderCount: 0,
  elderInCount: 0,
  emptyBedCount: 0,
  repairBedCount: 0,
  pendingRepairCount: 0,
  unpaidBillCount: 0,
  unpaidAmount: 0,
  warningInventoryCount: 0,
  todayCheckupCount: 0,
  todayMedicationCount: 0,
  recentActivities: [],
  pendingRepairs: [],
  todayMenus: []
})

// 加载中状态
const loading = ref(false)

// 当前日期
const currentDate = computed(() => {
  const now = new Date()
  const year = now.getFullYear()
  const month = now.getMonth() + 1
  const day = now.getDate()
  const weekDays = ['日', '一', '二', '三', '四', '五', '六']
  const weekDay = weekDays[now.getDay()]
  return `${year}年${month}月${day}日 星期${weekDay}`
})

// 入住率
const occupancyRate = computed(() => {
  const emptyBedCount = dashboardData.emptyBedCount || 0
  const elderInCount = dashboardData.elderInCount || 0
  const repairBedCount = dashboardData.repairBedCount || 0
  const total = emptyBedCount + elderInCount + repairBedCount
  if (total === 0) return 0
  return Math.round((elderInCount / total) * 100)
})

// 床位总数
const totalBeds = computed(() => {
  return (dashboardData.emptyBedCount || 0) + (dashboardData.elderInCount || 0) + (dashboardData.repairBedCount || 0)
})

// 床位分布
const bedDistribution = computed(() => {
  const emptyBedCount = dashboardData.emptyBedCount || 0
  const elderInCount = dashboardData.elderInCount || 0
  const repairBedCount = dashboardData.repairBedCount || 0
  const total = totalBeds.value || 1
  return {
    empty: Math.round((emptyBedCount / total) * 100),
    occupied: Math.round((elderInCount / total) * 100),
    repair: Math.round((repairBedCount / total) * 100)
  }
})

// 获取餐次文本
const getMealTypeText = (mealType: string): string => {
  const map: Record<string, string> = {
    breakfast: '早餐',
    lunch: '午餐',
    dinner: '晚餐'
  }
  return map[mealType] || mealType
}

// 获取状态类型
const getStatusType = (status: number): string => {
  switch (status) {
    case 0:
      return 'warning'
    case 1:
      return 'primary'
    case 2:
      return 'success'
    default:
      return 'info'
  }
}

// 加载仪表盘数据
const loadDashboardData = async () => {
  loading.value = true
  try {
    const res = await getAdminDashboard()
    if (res.code === 1 && res.data) {
      Object.assign(dashboardData, res.data)
    }
  } catch (error) {
    console.error('加载仪表盘数据失败：', error)
  } finally {
    loading.value = false
  }
}

onMounted(() => {
  loadDashboardData()
})
</script>

<style scoped>
.dashboard-page {
  padding: 0;
}

/* 顶部欢迎区域 */
.welcome-section {
  background: linear-gradient(135deg, #f59e0b, #ea580c);
  border-radius: 20px;
  padding: 32px 40px;
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 24px;
  box-shadow: 0 8px 24px rgba(245, 158, 11, 0.3);
}

.welcome-title {
  font-size: 28px;
  font-weight: 700;
  color: white;
  margin: 0 0 8px 0;
}

.welcome-subtitle {
  font-size: 16px;
  color: rgba(255, 255, 255, 0.9);
  margin: 0;
}

.welcome-icon {
  color: rgba(255, 255, 255, 0.3);
}

/* 小型统计卡片行 */
.mini-stat-row {
  display: grid;
  grid-template-columns: repeat(6, 1fr);
  gap: 16px;
  margin-bottom: 24px;
}

.mini-stat-card {
  background: white;
  border-radius: 16px;
  padding: 20px;
  display: flex;
  align-items: center;
  gap: 12px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.08);
  transition: all 0.3s ease;
}

.mini-stat-card:hover {
  transform: translateY(-2px);
  box-shadow: 0 4px 16px rgba(0, 0, 0, 0.12);
}

.mini-stat-icon {
  width: 48px;
  height: 48px;
  border-radius: 12px;
  display: flex;
  align-items: center;
  justify-content: center;
  background: linear-gradient(135deg, #6b7280, #4b5563);
  color: white;
  flex-shrink: 0;
}

.mini-stat-icon.orange { background: linear-gradient(135deg, #f59e0b, #ea580c); }
.mini-stat-icon.blue { background: linear-gradient(135deg, #3b82f6, #2563eb); }
.mini-stat-icon.green { background: linear-gradient(135deg, #10b981, #059669); }
.mini-stat-icon.purple { background: linear-gradient(135deg, #8b5cf6, #7c3aed); }
.mini-stat-icon.teal { background: linear-gradient(135deg, #14b8a6, #0d9488); }

.mini-stat-value {
  font-size: 24px;
  font-weight: 700;
  color: #1f2937;
  white-space: nowrap;
}

.mini-stat-label {
  font-size: 14px;
  color: #6b7280;
  white-space: nowrap;
}

/* 大型彩色统计卡片行 */
.color-stat-row {
  display: grid;
  grid-template-columns: repeat(5, 1fr);
  gap: 16px;
  margin-bottom: 24px;
}

.color-stat-card {
  border-radius: 20px;
  padding: 24px;
  color: white;
  position: relative;
  overflow: hidden;
  min-height: 140px;
  box-shadow: 0 4px 16px rgba(0, 0, 0, 0.15);
  transition: all 0.3s ease;
}

.color-stat-card:hover {
  transform: translateY(-4px);
  box-shadow: 0 8px 24px rgba(0, 0, 0, 0.2);
}

.color-stat-card.green-card { background: linear-gradient(135deg, #10b981, #059669); }
.color-stat-card.teal-card { background: linear-gradient(135deg, #14b8a6, #0d9488); }
.color-stat-card.orange-card { background: linear-gradient(135deg, #f59e0b, #ea580c); }
.color-stat-card.red-card { background: linear-gradient(135deg, #ef4444, #dc2626); }
.color-stat-card.purple-card { background: linear-gradient(135deg, #8b5cf6, #7c3aed); }

.color-card-icon {
  position: absolute;
  top: 16px;
  left: 20px;
  opacity: 0.6;
}

.color-card-value {
  font-size: 42px;
  font-weight: 700;
  margin-top: 8px;
}

.color-card-label {
  font-size: 16px;
  font-weight: 600;
  margin-top: 4px;
}

.color-card-sub {
  font-size: 12px;
  opacity: 0.8;
  margin-top: 2px;
}

/* 底部三栏区域 */
.bottom-row {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 20px;
  margin-bottom: 24px;
}

.bottom-card {
  background: white;
  border-radius: 16px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.08);
  overflow: hidden;
}

.bottom-card-header {
  padding: 16px 20px;
  border-bottom: 1px solid #f3f4f6;
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.bottom-card-title {
  font-size: 16px;
  font-weight: 600;
  color: #1f2937;
}

.bottom-card-extra {
  font-size: 12px;
  color: #9ca3af;
}

.bottom-card-body {
  padding: 20px;
}

/* 床位分布图 */
.distribution-chart {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 24px;
}

.distribution-center {
  width: 120px;
  height: 120px;
  border-radius: 50%;
  background: linear-gradient(135deg, #f59e0b, #ea580c);
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  color: white;
  box-shadow: 0 4px 16px rgba(245, 158, 11, 0.3);
}

.distribution-total {
  font-size: 32px;
  font-weight: 700;
}

.distribution-label {
  font-size: 12px;
  opacity: 0.9;
}

.distribution-legend {
  width: 100%;
}

.legend-item {
  display: flex;
  align-items: center;
  gap: 8px;
  padding: 8px 0;
  border-bottom: 1px solid #f3f4f6;
}

.legend-item:last-child {
  border-bottom: none;
}

.legend-dot {
  width: 12px;
  height: 12px;
  border-radius: 50%;
}

.legend-dot.green { background: #10b981; }
.legend-dot.blue { background: #3b82f6; }
.legend-dot.orange { background: #f59e0b; }

.legend-text {
  flex: 1;
  font-size: 14px;
  color: #374151;
}

.legend-value {
  font-size: 14px;
  font-weight: 600;
  color: #1f2937;
}

/* 近期活动列表 */
.recent-list {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.recent-item {
  display: flex;
  align-items: flex-start;
  gap: 12px;
}

.recent-dot {
  width: 8px;
  height: 8px;
  border-radius: 50%;
  background: #f59e0b;
  margin-top: 6px;
  flex-shrink: 0;
}

.recent-content {
  flex: 1;
}

.recent-title {
  font-size: 14px;
  color: #374151;
  font-weight: 500;
}

.recent-time {
  font-size: 12px;
  color: #9ca3af;
  margin-top: 2px;
}

/* 内容区域 */
.content-row {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 24px;
  margin-bottom: 24px;
}

.content-card {
  background: white;
  border-radius: 12px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
  overflow: hidden;
}

.content-card.full-width {
  grid-column: 1 / -1;
}

.card-header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 16px 20px;
  border-bottom: 1px solid #e5e7eb;
}

.card-title {
  display: flex;
  align-items: center;
  gap: 8px;
  font-size: 16px;
  font-weight: 600;
  color: #374151;
}

.card-body {
  padding: 20px;
}

/* 菜单列表 */
.menu-list {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.menu-item {
  display: flex;
  align-items: center;
  gap: 16px;
  padding: 12px 16px;
  background: #f9fafb;
  border-radius: 8px;
}

.menu-type {
  background: linear-gradient(135deg, #f59e0b, #ea580c);
  color: white;
  padding: 4px 12px;
  border-radius: 4px;
  font-size: 12px;
  font-weight: 500;
  flex-shrink: 0;
}

.menu-dishes {
  color: #374151;
  font-size: 14px;
}

/* 活动列表 */
.activity-list {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.activity-item {
  padding: 12px 16px;
  background: #f9fafb;
  border-radius: 8px;
  border-left: 4px solid #f59e0b;
}

.activity-title {
  font-size: 14px;
  font-weight: 500;
  color: #374151;
  margin-bottom: 4px;
}

.activity-time {
  font-size: 12px;
  color: #6b7280;
}

/* 响应式 */
@media (max-width: 1200px) {
  .mini-stat-row {
    grid-template-columns: repeat(3, 1fr);
  }
  .color-stat-row {
    grid-template-columns: repeat(3, 1fr);
  }
  .bottom-row {
    grid-template-columns: 1fr;
  }
}

@media (max-width: 768px) {
  .content-row {
    grid-template-columns: 1fr;
  }
  .mini-stat-row {
    grid-template-columns: repeat(2, 1fr);
  }
  .color-stat-row {
    grid-template-columns: repeat(2, 1fr);
  }
  .welcome-section {
    padding: 24px;
  }
  .welcome-title {
    font-size: 22px;
  }
  .welcome-icon {
    display: none;
  }
}

@media (max-width: 480px) {
  .mini-stat-row {
    grid-template-columns: 1fr;
  }
  .color-stat-row {
    grid-template-columns: 1fr;
  }
}
</style>