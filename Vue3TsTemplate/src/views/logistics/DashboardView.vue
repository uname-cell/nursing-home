<template>
  <div class="dashboard-page">
    <div class="page-header">
      <div class="welcome-banner">
        <div class="welcome-content">
          <h1 class="page-title">🛠️ 后勤工作台</h1>
          <p class="page-subtitle">欢迎回来，{{ userInfo.nickname || '后勤员' }}！服务到位，保障有力~</p>
        </div>
        <div class="welcome-slogan">
          <span class="slogan-text">后勤保障 · 服务到家</span>
        </div>
      </div>
    </div>

    <!-- 今日提醒统计 -->
    <div class="stat-cards">
      <div class="stat-card">
        <div class="stat-icon" style="background: linear-gradient(135deg, #f59e0b, #d97706);">
          <el-icon :size="28"><Tools /></el-icon>
        </div>
        <div class="stat-content">
          <div class="stat-value">{{ dashboardData.pendingRepairCount || 0 }}</div>
          <div class="stat-label">待处理维修</div>
        </div>
      </div>

      <div class="stat-card">
        <div class="stat-icon" style="background: linear-gradient(135deg, #ef4444, #dc2626);">
          <el-icon :size="28"><Box /></el-icon>
        </div>
        <div class="stat-content">
          <div class="stat-value">{{ dashboardData.warningInventoryCount || 0 }}</div>
          <div class="stat-label">库存预警</div>
        </div>
      </div>

      <div class="stat-card">
        <div class="stat-icon" style="background: linear-gradient(135deg, #f59e0b, #ea580c);">
          <el-icon :size="28"><House /></el-icon>
        </div>
        <div class="stat-content">
          <div class="stat-value">{{ dashboardData.repairBedCount || 0 }}</div>
          <div class="stat-label">维修中床位</div>
        </div>
      </div>

      <div class="stat-card">
        <div class="stat-icon" style="background: linear-gradient(135deg, #8b5cf6, #7c3aed);">
          <el-icon :size="28"><Calendar /></el-icon>
        </div>
        <div class="stat-content">
          <div class="stat-value">{{ (dashboardData.recentActivities || []).length }}</div>
          <div class="stat-label">进行中活动</div>
        </div>
      </div>
    </div>

    <!-- 内容区域 -->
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

      <!-- 待处理维修 -->
      <div class="content-card">
        <div class="card-header">
          <div class="card-title">
            <el-icon :size="20"><Tools /></el-icon>
            <span>待处理维修</span>
          </div>
        </div>
        <div class="card-body">
          <div v-if="dashboardData.pendingRepairs && dashboardData.pendingRepairs.length > 0" class="repair-list">
            <div v-for="repair in dashboardData.pendingRepairs" :key="repair.id" class="repair-item">
              <div class="repair-room">{{ repair.roomNo }}-{{ repair.bedNo }}</div>
              <div class="repair-info">
                <span class="repair-facility">{{ repair.facility }}</span>
                <el-tag :type="getStatusType(repair.status)" size="small">{{ repair.statusText }}</el-tag>
              </div>
            </div>
          </div>
          <el-empty v-else description="暂无待处理维修" :image-size="80" />
        </div>
      </div>
    </div>

    <!-- 快捷入口 -->
    <div class="quick-actions">
      <div class="action-card" @click="$router.push('/logistics/activity')">
        <el-icon :size="24"><CirclePlus /></el-icon>
        <span>发布活动</span>
      </div>
      <div class="action-card" @click="$router.push('/logistics/repair')">
        <el-icon :size="24"><SetUp /></el-icon>
        <span>报修登记</span>
      </div>
      <div class="action-card" @click="$router.push('/logistics/inventory')">
        <el-icon :size="24"><Box /></el-icon>
        <span>物资入库</span>
      </div>
      <div class="action-card" @click="$router.push('/logistics/menu')">
        <el-icon :size="24"><Bowl /></el-icon>
        <span>编辑菜单</span>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { reactive, computed, onMounted } from 'vue'
import { Tools, Box, House, Calendar, Bowl, CirclePlus, SetUp } from '@element-plus/icons-vue'
import { useUserStore } from '@/stores/user'
import { getLogisticsDashboard, type DashboardData } from '@/api/dashboard'

const userStore = useUserStore()
const userInfo = computed(() => userStore.userInfo)

const dashboardData = reactive<DashboardData>({
  pendingRepairCount: 0,
  warningInventoryCount: 0,
  repairBedCount: 0,
  recentActivities: [],
  pendingRepairs: [],
  todayMenus: []
})

const getMealTypeText = (mealType: string): string => {
  const map: Record<string, string> = { breakfast: '早餐', lunch: '午餐', dinner: '晚餐' }
  return map[mealType] || mealType
}

const getStatusType = (status: number): string => {
  switch (status) {
    case 0: return 'warning'
    case 1: return 'primary'
    case 2: return 'success'
    default: return 'info'
  }
}

const loadDashboardData = async () => {
  try {
    const res = await getLogisticsDashboard()
    if (res.code === 1 && res.data) {
      Object.assign(dashboardData, res.data)
    }
  } catch (error) {
    console.error('加载数据失败：', error)
  }
}

onMounted(() => {
  loadDashboardData()
})
</script>

<style scoped>
.dashboard-page { padding: 0; }
.page-header { margin-bottom: 24px; }

.welcome-banner {
  background: linear-gradient(135deg, rgba(245, 158, 11, 0.1), rgba(234, 88, 12, 0.08));
  border-radius: 16px;
  padding: 24px 32px;
  display: flex;
  justify-content: space-between;
  align-items: center;
  border: 1px solid rgba(245, 158, 11, 0.2);
}

.welcome-content { flex: 1; }
.page-title { font-size: 24px; font-weight: 600; color: #1f2937; margin: 0 0 8px 0; }
.page-subtitle { font-size: 14px; color: #6b7280; margin: 0; }

.welcome-slogan {
  background: linear-gradient(135deg, #f59e0b, #ea580c);
  padding: 12px 24px;
  border-radius: 12px;
  box-shadow: 0 4px 12px rgba(245, 158, 11, 0.3);
}

.slogan-text {
  color: white;
  font-size: 16px;
  font-weight: 600;
  letter-spacing: 2px;
}

.stat-cards { display: grid; grid-template-columns: repeat(auto-fit, minmax(200px, 1fr)); gap: 20px; margin-bottom: 24px; }
.stat-card { background: white; border-radius: 12px; padding: 20px; display: flex; align-items: center; gap: 16px; box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1); transition: all 0.3s ease; }
.stat-card:hover { transform: translateY(-2px); box-shadow: 0 4px 12px rgba(0, 0, 0, 0.15); }
.stat-icon { width: 56px; height: 56px; border-radius: 12px; display: flex; align-items: center; justify-content: center; color: white; flex-shrink: 0; }
.stat-content { flex: 1; }
.stat-value { font-size: 28px; font-weight: 700; color: #1f2937; line-height: 1.2; }
.stat-label { font-size: 14px; color: #6b7280; margin-top: 4px; }

.content-row { display: grid; grid-template-columns: repeat(2, 1fr); gap: 24px; margin-bottom: 24px; }
.content-card { background: white; border-radius: 12px; box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1); overflow: hidden; }
.card-header { display: flex; align-items: center; justify-content: space-between; padding: 16px 20px; border-bottom: 1px solid #e5e7eb; }
.card-title { display: flex; align-items: center; gap: 8px; font-size: 16px; font-weight: 600; color: #374151; }
.card-body { padding: 20px; }

.menu-list { display: flex; flex-direction: column; gap: 12px; }
.menu-item { display: flex; align-items: center; gap: 16px; padding: 12px 16px; background: #f9fafb; border-radius: 8px; }
.menu-type { background: #f59e0b; color: white; padding: 4px 12px; border-radius: 4px; font-size: 12px; font-weight: 500; flex-shrink: 0; }
.menu-dishes { color: #374151; font-size: 14px; }

.repair-list { display: flex; flex-direction: column; gap: 12px; }
.repair-item { display: flex; align-items: center; justify-content: space-between; padding: 12px 16px; background: #f9fafb; border-radius: 8px; }
.repair-room { font-size: 14px; font-weight: 600; color: #374151; }
.repair-info { display: flex; align-items: center; gap: 12px; }
.repair-facility { font-size: 13px; color: #6b7280; }

.quick-actions { display: grid; grid-template-columns: repeat(4, 1fr); gap: 16px; }
.action-card { background: white; border-radius: 12px; padding: 20px; display: flex; flex-direction: column; align-items: center; gap: 8px; box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1); cursor: pointer; transition: all 0.3s ease; color: #ea580c; }
.action-card:hover { transform: translateY(-2px); box-shadow: 0 4px 12px rgba(245, 158, 11, 0.3); background: rgba(245, 158, 11, 0.1); }
.action-card span { font-size: 14px; font-weight: 500; color: #374151; }

@media (max-width: 768px) {
  .content-row { grid-template-columns: 1fr; }
  .quick-actions { grid-template-columns: repeat(2, 1fr); }
}
</style>
