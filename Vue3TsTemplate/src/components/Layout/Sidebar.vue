<template>
  <aside
    :class="[
      'sidebar',
      { 'sidebar-collapsed': isCollapsed }
    ]"
  >
    <!-- 品牌标识 -->
    <div class="sidebar-header">
      <div class="brand">
        <el-icon class="brand-icon"><HomeFilled /></el-icon>
        <h1 v-if="!isCollapsed" class="brand-title">夕阳红公寓</h1>
      </div>
    </div>

    <!-- 导航菜单 -->
    <nav class="sidebar-nav">
      <!-- 主菜单 -->
      <p v-if="!isCollapsed" class="nav-category">主菜单</p>
      
      <router-link
        to="/dashboard"
        class="nav-item"
        :class="{ active: isActive('/dashboard') }"
      >
        <el-icon class="nav-icon"><DataLine /></el-icon>
        <span v-if="!isCollapsed" class="nav-text">首页概览</span>
      </router-link>

      <router-link
        to="/user-manage"
        class="nav-item"
        :class="{ active: isActive('/user-manage') }"
      >
        <el-icon class="nav-icon"><UserFilled /></el-icon>
        <span v-if="!isCollapsed" class="nav-text">用户管理</span>
      </router-link>

      <router-link
        to="/elder-manage"
        class="nav-item"
        :class="{ active: isActive('/elder-manage') }"
      >
        <el-icon class="nav-icon"><User /></el-icon>
        <span v-if="!isCollapsed" class="nav-text">老人档案</span>
      </router-link>

      <router-link
        to="/room-manage"
        class="nav-item"
        :class="{ active: isActive('/room-manage') }"
      >
        <el-icon class="nav-icon"><House /></el-icon>
        <span v-if="!isCollapsed" class="nav-text">床位房间</span>
      </router-link>

      <router-link
        to="/bill-manage"
        class="nav-item"
        :class="{ active: isActive('/bill-manage') }"
      >
        <el-icon class="nav-icon"><Tickets /></el-icon>
        <span v-if="!isCollapsed" class="nav-text">费用账单</span>
      </router-link>

      <router-link
        to="/health-record"
        class="nav-item"
        :class="{ active: isActive('/health-record') }"
      >
        <el-icon class="nav-icon"><FirstAidKit /></el-icon>
        <span v-if="!isCollapsed" class="nav-text">健康记录</span>
      </router-link>

      <router-link
        to="/activity-manage"
        class="nav-item"
        :class="{ active: isActive('/activity-manage') }"
      >
        <el-icon class="nav-icon"><Calendar /></el-icon>
        <span v-if="!isCollapsed" class="nav-text">活动公告</span>
      </router-link>

      <router-link
        to="/repair-manage"
        class="nav-item"
        :class="{ active: isActive('/repair-manage') }"
      >
        <el-icon class="nav-icon"><Tools /></el-icon>
        <span v-if="!isCollapsed" class="nav-text">维修管理</span>
      </router-link>

      <router-link
        to="/inventory-manage"
        class="nav-item"
        :class="{ active: isActive('/inventory-manage') }"
      >
        <el-icon class="nav-icon"><Box /></el-icon>
        <span v-if="!isCollapsed" class="nav-text">物资库存</span>
      </router-link>

      <router-link
        to="/menu-manage"
        class="nav-item"
        :class="{ active: isActive('/menu-manage') }"
      >
        <el-icon class="nav-icon"><Bowl /></el-icon>
        <span v-if="!isCollapsed" class="nav-text">餐饮菜单</span>
      </router-link>
    </nav>
  </aside>
</template>

<script setup lang="ts">
import { useRoute } from 'vue-router'
import { HomeFilled, DataLine, UserFilled, User, House, Tickets, FirstAidKit, Calendar, Tools, Box, Bowl } from '@element-plus/icons-vue'

interface Props {
  isCollapsed?: boolean
}

withDefaults(defineProps<Props>(), {
  isCollapsed: false
})

const route = useRoute()

// 判断菜单是否激活
const isActive = (path: string) => {
  return route.path === path || route.path.startsWith(path + '/')
}
</script>

<style scoped>
.sidebar {
  width: 256px;
  background: white;
  box-shadow: 2px 0 8px rgba(0, 0, 0, 0.05);
  transition: all 0.3s ease-in-out;
  display: flex;
  flex-direction: column;
  height: 100vh;
  position: relative;
  z-index: 20;
}

.sidebar-collapsed {
  width: 64px;
}

.sidebar-header {
  height: 64px;
  border-bottom: 1px solid #e5e7eb;
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 0 16px;
}

.brand {
  display: flex;
  align-items: center;
  gap: 8px;
}

.brand-icon {
  font-size: 24px;
  color: #4f46e5;
  flex-shrink: 0;
}

.brand-title {
  font-size: 20px;
  font-weight: bold;
  color: #4f46e5;
  white-space: nowrap;
}

.sidebar-nav {
  flex: 1;
  overflow-y: auto;
  padding: 20px 8px;
}

.nav-category {
  font-size: 12px;
  font-weight: 600;
  color: #6b7280;
  text-transform: uppercase;
  letter-spacing: 0.05em;
  padding: 0 12px;
  margin-bottom: 8px;
}

.nav-item {
  display: flex;
  align-items: center;
  padding: 12px;
  font-size: 14px;
  font-weight: 500;
  color: #4b5563;
  border-radius: 8px;
  margin-bottom: 4px;
  transition: all 0.2s;
  text-decoration: none;
  cursor: pointer;
  position: relative;
}

.nav-item:hover {
  background: #f3f4f6;
}

.nav-item.active {
  background: rgba(79, 70, 229, 0.1);
  color: #4f46e5;
  border-left: 4px solid #4f46e5;
}

.nav-icon {
  width: 20px;
  height: 20px;
  margin-right: 12px;
  flex-shrink: 0;
}

.sidebar-collapsed .nav-icon {
  margin-right: 0;
}

.nav-text {
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
}

.mt-8 {
  margin-top: 32px;
}

/* 滚动条样式 */
.sidebar-nav::-webkit-scrollbar {
  width: 4px;
}

.sidebar-nav::-webkit-scrollbar-track {
  background: transparent;
}

.sidebar-nav::-webkit-scrollbar-thumb {
  background: #d1d5db;
  border-radius: 4px;
}

.sidebar-nav::-webkit-scrollbar-thumb:hover {
  background: #9ca3af;
}
</style>

