<template>
  <div class="layout">
    <!-- 侧边栏 -->
    <NurseSidebar :is-collapsed="isSidebarCollapsed" />

    <!-- 右侧内容区域 -->
    <div class="layout-content">
      <!-- 顶部导航栏 -->
      <NurseHeader @toggle-sidebar="toggleSidebar" />

      <!-- 主内容区域 -->
      <main class="main-content">
        <router-view />
      </main>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref } from 'vue'
import NurseSidebar from './NurseSidebar.vue'
import NurseHeader from './NurseHeader.vue'

// 侧边栏折叠状态
const isSidebarCollapsed = ref(false)

// 切换侧边栏
const toggleSidebar = () => {
  isSidebarCollapsed.value = !isSidebarCollapsed.value
}
</script>

<style scoped>
.layout {
  display: flex;
  height: 100vh;
  overflow: hidden;
  background: #f9fafb;
}

.layout-content {
  flex: 1;
  display: flex;
  flex-direction: column;
  overflow: hidden;
}

.main-content {
  flex: 1;
  overflow-y: auto;
  background: #f3f4f6;
  padding: 24px;
}

.fade-enter-active,
.fade-leave-active {
  transition: opacity 0.2s ease;
}

.fade-enter-from,
.fade-leave-to {
  opacity: 0;
}

.main-content::-webkit-scrollbar {
  width: 8px;
}

.main-content::-webkit-scrollbar-track {
  background: #f3f4f6;
}

.main-content::-webkit-scrollbar-thumb {
  background: #d1d5db;
  border-radius: 4px;
}

@media (max-width: 768px) {
  .main-content {
    padding: 16px;
  }
}
</style>
