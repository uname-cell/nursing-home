<template>
  <header class="header">
    <div class="header-left">
      <!-- 侧边栏切换按钮 -->
      <button class="toggle-btn" @click="emit('toggle-sidebar')">
        <el-icon :size="24"><Fold /></el-icon>
      </button>
    </div>

    <div class="header-right">
      

      <!-- 用户下拉菜单 -->
      <el-dropdown trigger="hover" @command="handleCommand">
        <div class="user-info">
          <img
            :src="userInfo.avatar || defaultAvatar"
            :alt="userInfo.nickname"
            class="user-avatar"
          />
          <span class="user-name">{{ userInfo.nickname || '用户' }}</span>
          <el-icon class="dropdown-icon"><ArrowDown /></el-icon>
        </div>
        <template #dropdown>
          <el-dropdown-menu>
            <el-dropdown-item divided command="logout">
              <el-icon :size="16" class="menu-icon text-red"><SwitchButton /></el-icon>
              <span class="text-red">退出登录</span>
            </el-dropdown-item>
          </el-dropdown-menu>
        </template>
      </el-dropdown>
    </div>
  </header>
</template>

<script setup lang="ts">
import { computed } from 'vue'
import { useRouter } from 'vue-router'
import { Fold, ArrowDown, SwitchButton } from '@element-plus/icons-vue'
import { ElMessage } from 'element-plus'
import { useUserStore } from '@/stores/user'

const emit = defineEmits<{
  'toggle-sidebar': []
}>()

const router = useRouter()
const userStore = useUserStore()

// 搜索文本
let searchText = ''

// 默认头像
const defaultAvatar = 'http://localhost:8079/files/logo.jpg'

// 用户信息
const userInfo = computed(() => userStore.userInfo)

// 搜索处理
const handleSearch = () => {
  if (searchText.trim()) {
    ElMessage.info(`搜索：${searchText}`)
    // 这里可以实现搜索逻辑
  }
}

// 下拉菜单命令处理
const handleCommand = (command: string) => {
  switch (command) {
    case 'profile':
      router.push('/profile')
      break
    case 'settings':
      router.push('/settings')
      break
    case 'logout':
      handleLogout()
      break
  }
}

// 退出登录
const handleLogout = () => {
  ElMessage.success('退出登录成功')
  userStore.clearUser()
  router.push('/login')
}
</script>

<style scoped>
.header {
  height: 64px;
  background: white;
  box-shadow: 0 1px 4px rgba(0, 0, 0, 0.05);
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 0 24px;
  position: relative;
  z-index: 10;
}

.header-left {
  display: flex;
  align-items: center;
  gap: 16px;
}

.toggle-btn {
  background: transparent;
  border: none;
  color: #6b7280;
  cursor: pointer;
  padding: 8px;
  border-radius: 8px;
  transition: all 0.2s;
  display: flex;
  align-items: center;
  justify-content: center;
}

.toggle-btn:hover {
  color: #4f46e5;
  background: #f3f4f6;
}

.search-box {
  position: relative;
  display: flex;
  align-items: center;
}

.search-icon {
  position: absolute;
  left: 12px;
  color: #9ca3af;
  width: 18px;
  height: 18px;
}

.search-input {
  padding: 8px 16px 8px 36px;
  border: 1px solid #d1d5db;
  border-radius: 8px;
  font-size: 14px;
  width: 256px;
  outline: none;
  transition: all 0.2s;
}

.search-input:focus {
  border-color: #4f46e5;
  box-shadow: 0 0 0 3px rgba(79, 70, 229, 0.1);
}

.header-right {
  display: flex;
  align-items: center;
  gap: 16px;
}

.notification-badge {
  display: flex;
  align-items: center;
}

.icon-btn {
  background: transparent;
  border: none;
  color: #6b7280;
  cursor: pointer;
  padding: 8px;
  border-radius: 50%;
  transition: all 0.2s;
  display: flex;
  align-items: center;
  justify-content: center;
  position: relative;
}

.icon-btn:hover {
  color: #4f46e5;
  background: #f3f4f6;
}

.user-info {
  display: flex;
  align-items: center;
  gap: 8px;
  cursor: pointer;
  padding: 4px 8px;
  border-radius: 8px;
  transition: all 0.2s;
}

.user-info:hover {
  background: #f3f4f6;
}

.user-avatar {
  width: 32px;
  height: 32px;
  border-radius: 50%;
  object-fit: cover;
  border: 2px solid #e5e7eb;
}

.user-name {
  font-size: 14px;
  font-weight: 500;
  color: #374151;
}

.dropdown-icon {
  width: 16px;
  height: 16px;
  color: #6b7280;
}

.menu-icon {
  margin-right: 8px;
  vertical-align: middle;
}

.text-red {
  color: #ef4444;
}

/* 响应式 */
@media (max-width: 768px) {
  .user-name {
    display: none;
  }

  .search-input {
    width: 180px;
  }
}

@media (max-width: 640px) {
  .search-box {
    display: none;
  }
}
</style>

