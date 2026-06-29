<template>
  <div class="dashboard-page">
    <div class="page-header">
      <div class="welcome-banner">
        <div class="welcome-content">
          <h1 class="page-title">💚 护理工作台</h1>
          <p class="page-subtitle">欢迎回来，{{ userInfo.nickname || '护理员' }}！用心护理，关爱每一位老人~</p>
        </div>
        <div class="welcome-slogan">
          <span class="slogan-text">用心护理 · 关爱老人</span>
        </div>
      </div>
    </div>

    <!-- 今日任务统计 -->
    <div class="stat-cards">
      <div class="stat-card">
        <div class="stat-icon" style="background: linear-gradient(135deg, #8b5cf6, #7c3aed);">
          <el-icon :size="28"><FirstAidKit /></el-icon>
        </div>
        <div class="stat-content">
          <div class="stat-value">{{ dashboardData.todayCheckupCount || 0 }}</div>
          <div class="stat-label">今日体检</div>
        </div>
      </div>

      <div class="stat-card">
        <div class="stat-icon" style="background: linear-gradient(135deg, #ec4899, #db2777);">
          <el-icon :size="28"><Finished /></el-icon>
        </div>
        <div class="stat-content">
          <div class="stat-value">{{ dashboardData.todayMedicationCount || 0 }}</div>
          <div class="stat-label">今日用药</div>
        </div>
      </div>

      <div class="stat-card">
        <div class="stat-icon" style="background: linear-gradient(135deg, #f59e0b, #ea580c);">
          <el-icon :size="28"><UserFilled /></el-icon>
        </div>
        <div class="stat-content">
          <div class="stat-value">{{ dashboardData.elderInCount || 0 }}</div>
          <div class="stat-label">在住老人</div>
        </div>
      </div>

      <div class="stat-card">
        <div class="stat-icon" style="background: linear-gradient(135deg, #f59e0b, #d97706);">
          <el-icon :size="28"><Tools /></el-icon>
        </div>
        <div class="stat-content">
          <div class="stat-value">{{ dashboardData.pendingRepairCount || 0 }}</div>
          <div class="stat-label">维修中房间</div>
        </div>
      </div>
    </div>

    <!-- 内容区域 -->
    <div class="content-row">
      <!-- 近期活动 -->
      <div class="content-card">
        <div class="card-header">
          <div class="card-title">
            <el-icon :size="20"><Calendar /></el-icon>
            <span>近期活动公告</span>
          </div>
        </div>
        <div class="card-body">
          <div v-if="dashboardData.recentActivities && dashboardData.recentActivities.length > 0" class="activity-list">
            <div v-for="activity in dashboardData.recentActivities" :key="activity.id" class="activity-item" role="button" tabindex="0" @click="openActivityDetail(activity)">
              <div class="activity-title">{{ activity.title }}</div>
              <div class="activity-time">{{ activity.startTime }} ~ {{ activity.endTime }}</div>
            </div>
          </div>
          <el-empty v-else description="暂无近期活动" :image-size="80" />
        </div>
      </div>

      <!-- 维修状态 -->
      <div class="content-card">
        <div class="card-header">
          <div class="card-title">
            <el-icon :size="20"><Tools /></el-icon>
            <span>房间维修状态</span>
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
          <el-empty v-else description="暂无维修中房间" :image-size="80" />
        </div>
      </div>
    </div>
  </div>

  <el-drawer v-model="activityDetailVisible" title="活动详情" size="420px">
    <div v-if="currentActivity" class="activity-detail">
      <div class="detail-header">
        <h3>{{ currentActivity.title }}</h3>
        <p class="detail-time">{{ currentActivity.startTime }} ~ {{ currentActivity.endTime }}</p>
      </div>
      <div v-if="currentActivity.image" class="detail-cover">
        <img :src="currentActivity.image" alt="活动封面" />
      </div>
      <div class="detail-meta">
        <span>发布人：{{ currentActivity.publisherName || '系统' }}</span>
        <el-tag size="small" type="success">{{ currentActivity.statusText }}</el-tag>
      </div>
      <div class="detail-content">
        <p>{{ currentActivity.content || '暂无活动描述' }}</p>
      </div>
    </div>
    <el-empty v-else description="请选择活动查看详情" />
  </el-drawer>
</template>

<script setup lang="ts">
import { reactive, computed, onMounted, ref } from 'vue'
import { FirstAidKit, Finished, UserFilled, Tools, Calendar } from '@element-plus/icons-vue'
import { useUserStore } from '@/stores/user'
import { getNurseDashboard, type DashboardData } from '@/api/dashboard'
import type { ActivityInfo } from '@/api/activity'

const userStore = useUserStore()
const userInfo = computed(() => userStore.userInfo)

const dashboardData = reactive<DashboardData>({
  elderInCount: 0,
  todayCheckupCount: 0,
  todayMedicationCount: 0,
  pendingRepairCount: 0,
  recentActivities: [],
  pendingRepairs: []
})

const activityDetailVisible = ref(false)
const currentActivity = ref<ActivityInfo | null>(null)

const openActivityDetail = (activity: ActivityInfo) => {
  currentActivity.value = activity
  activityDetailVisible.value = true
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
    const res = await getNurseDashboard()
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
.dashboard-page {
  padding: 0;
}

.page-header {
  margin-bottom: 24px;
}

.welcome-banner {
  background: linear-gradient(135deg, rgba(245, 158, 11, 0.1), rgba(234, 88, 12, 0.08));
  border-radius: 16px;
  padding: 24px 32px;
  display: flex;
  justify-content: space-between;
  align-items: center;
  border: 1px solid rgba(245, 158, 11, 0.2);
}

.welcome-content {
  flex: 1;
}

.page-title {
  font-size: 24px;
  font-weight: 600;
  color: #1f2937;
  margin: 0 0 8px 0;
}

.page-subtitle {
  font-size: 14px;
  color: #6b7280;
  margin: 0;
}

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

.stat-cards {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
  gap: 20px;
  margin-bottom: 24px;
}

.stat-card {
  background: white;
  border-radius: 12px;
  padding: 20px;
  display: flex;
  align-items: center;
  gap: 16px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
  transition: all 0.3s ease;
}

.stat-card:hover {
  transform: translateY(-2px);
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.15);
}

.stat-icon {
  width: 56px;
  height: 56px;
  border-radius: 12px;
  display: flex;
  align-items: center;
  justify-content: center;
  color: white;
  flex-shrink: 0;
}

.stat-content {
  flex: 1;
}

.stat-value {
  font-size: 28px;
  font-weight: 700;
  color: #1f2937;
  line-height: 1.2;
}

.stat-label {
  font-size: 14px;
  color: #6b7280;
  margin-top: 4px;
}

.content-row {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 24px;
}

.content-card {
  background: white;
  border-radius: 12px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
  overflow: hidden;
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

.activity-list, .repair-list {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.activity-item {
  padding: 12px 16px;
  background: #f9fafb;
  border-radius: 8px;
  border-left: 4px solid #8b5cf6;
  cursor: pointer;
  transition: all 0.2s ease;
}

.activity-item:focus-visible,
.activity-item:hover {
  background: #fff;
  box-shadow: 0 8px 20px rgba(139, 92, 246, 0.12);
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

.repair-item {
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 12px 16px;
  background: #f9fafb;
  border-radius: 8px;
}

.repair-room {
  font-size: 14px;
  font-weight: 600;
  color: #374151;
}

.repair-info {
  display: flex;
  align-items: center;
  gap: 12px;
}

.repair-facility {
  font-size: 13px;
  color: #6b7280;
}

.activity-detail {
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.detail-header h3 {
  margin: 0;
  font-size: 20px;
  color: #1f2937;
}

.detail-time {
  margin: 4px 0 0;
  font-size: 14px;
  color: #6b7280;
}

.detail-cover img {
  width: 100%;
  border-radius: 8px;
  object-fit: cover;
}

.detail-meta {
  display: flex;
  align-items: center;
  justify-content: space-between;
  font-size: 14px;
  color: #4b5563;
}

.detail-content {
  line-height: 1.6;
  font-size: 14px;
  color: #374151;
  background: #f9fafb;
  padding: 12px;
  border-radius: 8px;
}

@media (max-width: 768px) {
  .content-row {
    grid-template-columns: 1fr;
  }
}
</style>
