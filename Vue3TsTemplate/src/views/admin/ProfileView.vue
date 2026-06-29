<template>
  <div class="profile-page">
    <!-- 页面头部 -->
    <div class="page-header">
      <h1 class="page-title">个人中心</h1>
      <p class="page-subtitle">管理您的个人信息和账户设置</p>
    </div>

    <div class="profile-content">
      <!-- 个人信息卡片 -->
      <div class="profile-card">
        <div class="card-header">
          <Icon icon="mdi:account-circle" :width="24" />
          <span>个人信息</span>
        </div>
        <div class="card-body">
          <el-form ref="profileFormRef" :model="profileForm" :rules="profileRules" label-width="80px">
            <div class="avatar-section">
              <div class="avatar-wrapper">
                <img :src="profileForm.avatar || defaultAvatar" class="avatar-preview" @error="handleAvatarError" />
              </div>
              <ImageUpload v-model="profileForm.avatar" :width="100" :height="100" />
            </div>
            
            <el-form-item label="用户名">
              <el-input v-model="profileForm.username" disabled />
            </el-form-item>
            
            <el-form-item label="昵称" prop="nickname">
              <el-input v-model="profileForm.nickname" placeholder="请输入昵称" />
            </el-form-item>
            
            <el-form-item label="手机号" prop="phone">
              <el-input v-model="profileForm.phone" placeholder="请输入手机号" />
            </el-form-item>
            
            <el-form-item label="角色">
              <el-input :value="getRoleText(profileForm.role)" disabled />
            </el-form-item>
            
            <el-form-item>
              <el-button type="primary" :loading="saveLoading" @click="handleSaveProfile">
                <Icon icon="mdi:content-save" :width="16" class="btn-icon" />
                保存修改
              </el-button>
            </el-form-item>
          </el-form>
        </div>
      </div>

      <!-- 修改密码卡片 -->
      <div class="profile-card">
        <div class="card-header">
          <Icon icon="mdi:lock" :width="24" />
          <span>修改密码</span>
        </div>
        <div class="card-body">
          <el-form ref="passwordFormRef" :model="passwordForm" :rules="passwordRules" label-width="100px">
            <el-form-item label="原密码" prop="oldPassword">
              <el-input v-model="passwordForm.oldPassword" type="password" placeholder="请输入原密码" show-password />
            </el-form-item>
            
            <el-form-item label="新密码" prop="newPassword">
              <el-input v-model="passwordForm.newPassword" type="password" placeholder="请输入新密码（6-20位）" show-password />
            </el-form-item>
            
            <el-form-item label="确认新密码" prop="confirmPassword">
              <el-input v-model="passwordForm.confirmPassword" type="password" placeholder="请再次输入新密码" show-password />
            </el-form-item>
            
            <el-form-item>
              <el-button type="warning" :loading="passwordLoading" @click="handleUpdatePassword">
                <Icon icon="mdi:lock-reset" :width="16" class="btn-icon" />
                修改密码
              </el-button>
            </el-form-item>
          </el-form>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { User, Lock, Edit, Picture } from '@element-plus/icons-vue'
import { ElMessage, type FormInstance, type FormRules } from 'element-plus'
import { useUserStore } from '@/stores/user'
import { getCurrentUser, updateUser, updatePassword } from '@/api/user'
import ImageUpload from '@/components/ImageUpload.vue'

const router = useRouter()
const userStore = useUserStore()

// 默认头像
const defaultAvatar = 'http://localhost:8079/files/logo.jpg'

// 表单引用
const profileFormRef = ref<FormInstance>()
const passwordFormRef = ref<FormInstance>()

// 加载状态
const saveLoading = ref(false)
const passwordLoading = ref(false)

// 个人信息表单
const profileForm = reactive({
  id: 0,
  username: '',
  nickname: '',
  phone: '',
  avatar: '',
  role: ''
})

// 密码表单
const passwordForm = reactive({
  oldPassword: '',
  newPassword: '',
  confirmPassword: ''
})

// 个人信息验证规则
const profileRules: FormRules = {
  nickname: [
    { required: true, message: '请输入昵称', trigger: 'blur' },
    { min: 2, max: 20, message: '昵称长度为2-20位', trigger: 'blur' }
  ],
  phone: [
    { pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号', trigger: 'blur' }
  ]
}

// 密码验证规则
const passwordRules: FormRules = {
  oldPassword: [
    { required: true, message: '请输入原密码', trigger: 'blur' }
  ],
  newPassword: [
    { required: true, message: '请输入新密码', trigger: 'blur' },
    { min: 6, max: 20, message: '密码长度为6-20位', trigger: 'blur' }
  ],
  confirmPassword: [
    { required: true, message: '请确认新密码', trigger: 'blur' },
    {
      validator: (_rule, value, callback) => {
        if (value !== passwordForm.newPassword) {
          callback(new Error('两次输入的密码不一致'))
        } else {
          callback()
        }
      },
      trigger: 'blur'
    }
  ]
}

// 获取角色文本
const getRoleText = (role: string): string => {
  const roleMap: Record<string, string> = {
    admin: '管理员',
    nurse: '护理员',
    reception: '前台',
    logistics: '后勤员'
  }
  return roleMap[role] || role
}

// 头像加载失败处理
const handleAvatarError = (e: Event) => {
  const target = e.target as HTMLImageElement
  target.src = defaultAvatar
}

// 加载用户信息
const loadUserInfo = async () => {
  try {
    const res = await getCurrentUser()
    if (res.code === 1 && res.data) {
      Object.assign(profileForm, res.data)
    }
  } catch (error) {
    console.error('获取用户信息失败：', error)
  }
}

// 保存个人信息
const handleSaveProfile = async () => {
  if (!profileFormRef.value) return
  
  try {
    await profileFormRef.value.validate()
    saveLoading.value = true
    
    const res = await updateUser({
      id: profileForm.id,
      nickname: profileForm.nickname,
      phone: profileForm.phone,
      avatar: profileForm.avatar
    })
    
    if (res.code === 1) {
      ElMessage.success('保存成功')
      // 同步更新Pinia中的用户信息
      userStore.updateUserInfo({
        nickname: profileForm.nickname,
        avatar: profileForm.avatar
      })
    }
  } catch (error) {
    console.error('保存失败：', error)
  } finally {
    saveLoading.value = false
  }
}

// 修改密码
const handleUpdatePassword = async () => {
  if (!passwordFormRef.value) return
  
  try {
    await passwordFormRef.value.validate()
    passwordLoading.value = true
    
    const res = await updatePassword({
      oldPassword: passwordForm.oldPassword,
      newPassword: passwordForm.newPassword
    })
    
    if (res.code === 1) {
      ElMessage.success('密码修改成功，请重新登录')
      // 清除用户信息并跳转到登录页
      userStore.clearUser()
      localStorage.removeItem('user')
      router.push('/login')
    }
  } catch (error) {
    console.error('修改密码失败：', error)
  } finally {
    passwordLoading.value = false
  }
}

onMounted(() => {
  loadUserInfo()
})
</script>

<style scoped>
.profile-page {
  padding: 0;
}

.page-header {
  margin-bottom: 24px;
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

.profile-content {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(400px, 1fr));
  gap: 24px;
}

.profile-card {
  background: white;
  border-radius: 12px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
  overflow: hidden;
}

.card-header {
  display: flex;
  align-items: center;
  gap: 8px;
  padding: 16px 24px;
  background: #f9fafb;
  border-bottom: 1px solid #e5e7eb;
  font-size: 16px;
  font-weight: 600;
  color: #374151;
}

.card-body {
  padding: 24px;
}

.avatar-section {
  display: flex;
  align-items: center;
  gap: 24px;
  margin-bottom: 24px;
}

.avatar-wrapper {
  width: 80px;
  height: 80px;
  border-radius: 50%;
  overflow: hidden;
  border: 3px solid #14b8a6;
  box-shadow: 0 4px 12px rgba(20, 184, 166, 0.2);
}

.avatar-preview {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.btn-icon {
  margin-right: 4px;
}

:deep(.el-form-item) {
  margin-bottom: 20px;
}

:deep(.el-input__wrapper) {
  border-radius: 8px;
}

:deep(.el-button) {
  border-radius: 8px;
}

:deep(.el-button--primary) {
  background: #14b8a6;
  border-color: #14b8a6;
}

:deep(.el-button--primary:hover) {
  background: #0d9488;
  border-color: #0d9488;
}

:deep(.el-button--warning) {
  background: #f59e0b;
  border-color: #f59e0b;
}

:deep(.el-button--warning:hover) {
  background: #d97706;
  border-color: #d97706;
}

@media (max-width: 768px) {
  .profile-content {
    grid-template-columns: 1fr;
  }
  
  .avatar-section {
    flex-direction: column;
    text-align: center;
  }
}
</style>
