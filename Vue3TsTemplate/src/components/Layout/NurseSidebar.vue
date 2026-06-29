<template>
  <aside :class="['sidebar', { 'sidebar-collapsed': isCollapsed }]">
    <!-- 品牌标识 -->
    <div class="sidebar-header">
      <div class="brand">
        <el-icon class="brand-icon"><FirstAidKit /></el-icon>
        <h1 v-if="!isCollapsed" class="brand-title">护理员工作台</h1>
      </div>
    </div>

    <!-- 导航菜单 -->
    <nav class="sidebar-nav">
      <p v-if="!isCollapsed" class="nav-category">工作菜单</p>
      
      <router-link
        v-for="menu in menus"
        :key="menu.path"
        :to="menu.path"
        class="nav-item"
        :class="{ active: isActive(menu.path) }"
      >
        <el-icon class="nav-icon"><component :is="menu.icon" /></el-icon>
        <span v-if="!isCollapsed" class="nav-text">{{ menu.title }}</span>
      </router-link>
    </nav>
  </aside>
</template>

<script setup lang="ts">
import { useRoute } from 'vue-router'
import { FirstAidKit, DataLine, User, Finished, Document } from '@element-plus/icons-vue'

interface Props {
  isCollapsed?: boolean
}

withDefaults(defineProps<Props>(), {
  isCollapsed: false
})

const route = useRoute()

// 护理员菜单配置
const menus = [
  { path: '/nurse/dashboard', title: '工作台', icon: DataLine },
  { path: '/nurse/elder', title: '老人健康', icon: User },
  { path: '/nurse/checkup', title: '日常体检', icon: FirstAidKit },
  { path: '/nurse/medication', title: '用药管理', icon: Finished },
  { path: '/nurse/care', title: '护理记录', icon: Document }
]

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
  font-size: 28px;
  color: #ea580c;
  flex-shrink: 0;
  filter: drop-shadow(0 2px 4px rgba(234, 88, 12, 0.3));
}

.brand-title {
  font-size: 16px;
  font-weight: bold;
  background: linear-gradient(135deg, #f59e0b, #ea580c);
  -webkit-background-clip: text;
  -webkit-text-fill-color: transparent;
  background-clip: text;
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
}

.nav-item:hover {
  background: rgba(245, 158, 11, 0.1);
  color: #ea580c;
}

.nav-item.active {
  background: linear-gradient(90deg, rgba(245, 158, 11, 0.15), rgba(234, 88, 12, 0.08));
  color: #ea580c;
  border-left: 4px solid #f59e0b;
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
</style>
