<template>
  <header class="header">
    <div class="header-left">
      <button class="toggle-btn" @click="emit('toggle-sidebar')">
        <el-icon :size="24"><Fold /></el-icon>
      </button>
      <span class="header-title">后勤员工作台</span>
    </div>

    <div class="header-right">
      <el-dropdown trigger="hover" @command="handleCommand">
        <div class="user-info">
          <img :src="userInfo.avatar || defaultAvatar" :alt="userInfo.nickname" class="user-avatar" @error="handleAvatarError" />
          <span class="user-name">{{ userInfo.nickname || '后勤员' }}</span>
          <el-icon class="dropdown-icon"><ArrowDown /></el-icon>
        </div>
        <template #dropdown>
          <el-dropdown-menu>
            <el-dropdown-item command="profile">
              <el-icon :size="16" class="menu-icon"><User /></el-icon>
              <span>个人中心</span>
            </el-dropdown-item>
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
import { Fold, ArrowDown, User, SwitchButton } from '@element-plus/icons-vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { useUserStore } from '@/stores/user'

const emit = defineEmits<{ 'toggle-sidebar': [] }>()
const router = useRouter()
const userStore = useUserStore()

const defaultAvatar = 'http://localhost:8079/files/logo.jpg'
const userInfo = computed(() => userStore.userInfo)

const handleAvatarError = (e: Event) => {
  const target = e.target as HTMLImageElement
  target.src = defaultAvatar
}

const handleCommand = (command: string) => {
  switch (command) {
    case 'profile':
      router.push('/logistics/profile')
      break
    case 'logout':
      handleLogout()
      break
  }
}

const handleLogout = () => {
  ElMessageBox.confirm('确定要退出登录吗？', '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(() => {
    userStore.clearUser()
    localStorage.removeItem('user')
    ElMessage.success('退出登录成功')
    router.push('/login')
  }).catch(() => {})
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

.header-title {
  font-size: 16px;
  font-weight: 600;
  color: #374151;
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
  color: #f59e0b;
  background: #fffbeb;
}

.header-right {
  display: flex;
  align-items: center;
  gap: 16px;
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

/* 消息按钮样式 */
.message-badge {
  display: flex;
  align-items: center;
}

.message-btn {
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

.message-btn:hover {
  color: #f59e0b;
  background: rgba(245, 158, 11, 0.1);
}

@media (max-width: 768px) {
  .user-name, .header-title {
    display: none;
  }
}
</style>
