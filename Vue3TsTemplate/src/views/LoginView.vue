<template>
  <div class="login-container">
    <!-- 登录卡片 -->
    <div class="login-card glass-card">
      <!-- Logo区域 -->
      <div class="login-logo">
        <div class="logo-icon">
          <el-icon :size="40"><HomeFilled /></el-icon>
        </div>
        <h1 class="logo-text">夕阳红公寓管理系统</h1>
        <p class="logo-subtitle">温馨家园，安享晚年</p>
      </div>

      <!-- 表单切换 -->
      <div class="form-tabs">
        <div :class="['tab', { active: !isRegister }]" @click="isRegister = false">登录</div>
        <div :class="['tab', { active: isRegister }]" @click="isRegister = true">注册</div>
      </div>

      <!-- 登录表单 -->
      <el-form
        v-if="!isRegister"
        ref="loginFormRef"
        :model="loginForm"
        :rules="loginRules"
        @submit.prevent="handleLogin"
      >
        <el-form-item prop="username">
          <el-input
            v-model="loginForm.username"
            placeholder="请输入用户名"
            size="large"
          >
            <template #prefix><el-icon :size="18"><User /></el-icon></template>
          </el-input>
        </el-form-item>

        <el-form-item prop="password">
          <el-input
            v-model="loginForm.password"
            :type="showPassword ? 'text' : 'password'"
            placeholder="请输入密码"
            size="large"
          >
            <template #prefix><el-icon :size="18"><Lock /></el-icon></template>
            <template #suffix>
              <el-icon
                :size="18"
                class="password-toggle"
                @click="showPassword = !showPassword"
              >
                <View v-if="showPassword" />
                <Hide v-else />
              </el-icon>
            </template>
          </el-input>
        </el-form-item>

        <el-button type="primary" size="large" class="submit-btn" :loading="loading" @click="handleLogin">
          {{ loading ? '登录中...' : '登 录' }}
        </el-button>
      </el-form>

      <!-- 注册表单 -->
      <el-form
        v-else
        ref="registerFormRef"
        :model="registerForm"
        :rules="registerRules"
        @submit.prevent="handleRegister"
      >
        <el-form-item prop="username">
          <el-input v-model="registerForm.username" placeholder="请输入用户名（3-20位）" size="large">
            <template #prefix><el-icon :size="18"><User /></el-icon></template>
          </el-input>
        </el-form-item>

        <el-form-item prop="nickname">
          <el-input v-model="registerForm.nickname" placeholder="请输入昵称" size="large">
            <template #prefix><el-icon :size="18"><Postcard /></el-icon></template>
          </el-input>
        </el-form-item>

        <el-form-item prop="role">
          <el-select v-model="registerForm.role" placeholder="请选择角色" size="large" style="width: 100%">
            <el-option label="护理员" value="nurse" />
            <el-option label="后勤员" value="logistics" />
            <!-- <el-option label="前台" value="reception" /> -->
          </el-select>
        </el-form-item>

        <el-form-item prop="password">
          <el-input
            v-model="registerForm.password"
            :type="showPassword ? 'text' : 'password'"
            placeholder="请输入密码（6-20位）"
            size="large"
          >
            <template #prefix><el-icon :size="18"><Lock /></el-icon></template>
            <template #suffix>
              <el-icon
                :size="18"
                class="password-toggle"
                @click="showPassword = !showPassword"
              >
                <View v-if="showPassword" />
                <Hide v-else />
              </el-icon>
            </template>
          </el-input>
        </el-form-item>

        <el-form-item prop="confirmPassword">
          <el-input
            v-model="registerForm.confirmPassword"
            type="password"
            placeholder="请再次输入密码"
            size="large"
          >
            <template #prefix><el-icon :size="18"><Unlock /></el-icon></template>
          </el-input>
        </el-form-item>

        <el-button type="primary" size="large" class="submit-btn" :loading="loading" @click="handleRegister">
          {{ loading ? '注册中...' : '注 册' }}
        </el-button>
      </el-form>

      <div class="elder-login-link">
        <el-button type="primary" link @click="goToElderLogin">
          <el-icon><UserFilled /></el-icon>
          老人登录入口
        </el-button>
      </div>
    </div>

    <!-- 页脚 -->
    <footer class="login-footer">
      <p>© 夕阳红公寓管理系统. All rights reserved.</p>
    </footer>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive } from 'vue'
import { useRouter } from 'vue-router'
import { HomeFilled, User, Lock, View, Hide, Postcard, Unlock, UserFilled } from '@element-plus/icons-vue'
import { ElMessage, type FormInstance, type FormRules } from 'element-plus'
import { useUserStore } from '@/stores/user'
import { login, register } from '@/api/user'

const router = useRouter()
const userStore = useUserStore()

// 状态
const isRegister = ref(false)
const showPassword = ref(false)
const loading = ref(false)

// 表单引用
const loginFormRef = ref<FormInstance>()
const registerFormRef = ref<FormInstance>()

// 登录表单数据
const loginForm = reactive({
  username: '',
  password: ''
})

// 注册表单数据
const registerForm = reactive({
  username: '',
  nickname: '',
  role: 'nurse',
  password: '',
  confirmPassword: ''
})

// 登录验证规则
const loginRules: FormRules = {
  username: [
    { required: true, message: '请输入用户名', trigger: 'blur' },
    { min: 3, max: 20, message: '用户名长度为3-20位', trigger: 'blur' }
  ],
  password: [
    { required: true, message: '请输入密码', trigger: 'blur' },
    { min: 6, max: 20, message: '密码长度为6-20位', trigger: 'blur' }
  ]
}

// 注册验证规则
const registerRules: FormRules = {
  username: [
    { required: true, message: '请输入用户名', trigger: 'blur' },
    { min: 3, max: 20, message: '用户名长度为3-20位', trigger: 'blur' }
  ],
  nickname: [
    { required: true, message: '请输入昵称', trigger: 'blur' },
    { min: 2, max: 20, message: '昵称长度为2-20位', trigger: 'blur' }
  ],
  role: [
    { required: true, message: '请选择角色', trigger: 'change' }
  ],
  password: [
    { required: true, message: '请输入密码', trigger: 'blur' },
    { min: 6, max: 20, message: '密码长度为6-20位', trigger: 'blur' }
  ],
  confirmPassword: [
    { required: true, message: '请确认密码', trigger: 'blur' },
    {
      validator: (_rule, value, callback) => {
        if (value !== registerForm.password) {
          callback(new Error('两次输入的密码不一致'))
        } else {
          callback()
        }
      },
      trigger: 'blur'
    }
  ]
}

// 根据角色获取首页路径
const getHomePathByRole = (role: string): string => {
  switch (role) {
    case 'admin':
      return '/admin/dashboard'
    case 'nurse':
      return '/nurse/dashboard'
    case 'logistics':
      return '/logistics/dashboard'
    case 'reception':
      return '/reception/dashboard'
    default:
      return '/admin/dashboard'
  }
}

const goToElderLogin = () => {
  router.push('/elder/login')
}

// 登录处理
const handleLogin = async () => {
  if (!loginFormRef.value) return

  try {
    await loginFormRef.value.validate()
    loading.value = true

    const res = await login({
      username: loginForm.username,
      password: loginForm.password
    })

    if (res.code === 1 && res.data) {
      // 保存 token
      userStore.setToken(res.data.token)

      // 保存用户信息（后端返回的是扁平化结构，需要提取用户信息部分）
      const userInfo = {
        id: res.data.id,
        username: res.data.username,
        nickname: res.data.nickname,
        avatar: res.data.avatar,
        role: res.data.role
      }
      userStore.setUserInfo(userInfo)

      // 手动确保token立即持久化到localStorage
      const persistData = { token: res.data.token, userInfo }
      localStorage.setItem('user', JSON.stringify(persistData))

      ElMessage.success('登录成功！')

      // 根据角色跳转到对应首页
      const homePath = getHomePathByRole(res.data.role)
      setTimeout(() => {
        router.push(homePath)
      }, 300)
    }
  } catch (error) {
    console.error('登录失败：', error)
  } finally {
    loading.value = false
  }
}

// 注册处理
const handleRegister = async () => {
  if (!registerFormRef.value) return

  try {
    await registerFormRef.value.validate()
    loading.value = true

    const res = await register({
      username: registerForm.username,
      nickname: registerForm.nickname,
      password: registerForm.password,
      role: registerForm.role
    })

    if (res.code === 1) {
      ElMessage.success('注册成功，请登录！')
      isRegister.value = false
      loginForm.username = registerForm.username
      registerForm.password = ''
      registerForm.confirmPassword = ''
    }
  } catch (error) {
    console.error('注册失败：', error)
  } finally {
    loading.value = false
  }
}
</script>

<style scoped>
.login-container {
  min-height: 100vh;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  background-image: url('http://localhost:8079/files/logo.jpg');
  background-size: cover;
  background-position: center;
  background-repeat: no-repeat;
  background-attachment: fixed;
  padding: 20px;
  position: relative;
}

.login-container::before {
  content: '';
  position: absolute;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background: rgba(0, 0, 0, 0.3);
  z-index: 0;
}

.login-container > * {
  position: relative;
  z-index: 1;
}

.login-card {
  width: 100%;
  max-width: 440px;
  background: rgba(255, 255, 255, 0.85);
  backdrop-filter: blur(20px);
  border-radius: 24px;
  padding: 48px 40px;
  box-shadow: 0 25px 50px -12px rgba(0, 0, 0, 0.25);
  border: 1px solid rgba(255, 255, 255, 0.3);
}

.login-logo {
  text-align: center;
  margin-bottom: 32px;
}

.logo-icon {
  width: 80px;
  height: 80px;
  margin: 0 auto 16px;
  background: linear-gradient(135deg, #f59e0b, #ea580c);
  border-radius: 20px;
  display: flex;
  align-items: center;
  justify-content: center;
  color: white;
  box-shadow: 0 10px 30px rgba(245, 158, 11, 0.4);
  animation: sunGlow 3s ease-in-out infinite;
}

@keyframes sunGlow {
  0%, 100% { box-shadow: 0 10px 30px rgba(245, 158, 11, 0.4); }
  50% { box-shadow: 0 10px 40px rgba(234, 88, 12, 0.5); }
}

.logo-text {
  font-size: 24px;
  font-weight: 700;
  background: linear-gradient(135deg, #f59e0b, #ea580c);
  -webkit-background-clip: text;
  -webkit-text-fill-color: transparent;
  background-clip: text;
  margin: 0;
}

.logo-subtitle {
  color: #6b7280;
  font-size: 14px;
  margin: 8px 0 0 0;
}

.form-tabs {
  display: flex;
  margin-bottom: 32px;
  background: rgba(245, 158, 11, 0.1);
  border-radius: 12px;
  padding: 4px;
}

.tab {
  flex: 1;
  text-align: center;
  padding: 12px;
  cursor: pointer;
  border-radius: 10px;
  font-weight: 500;
  color: #6b7280;
  transition: all 0.3s;
}

.tab.active {
  background: #ffffff;
  color: #ea580c;
  border: 1px solid #f59e0b;
  box-shadow: 0 4px 12px rgba(245, 158, 11, 0.3);
}

.submit-btn {
  width: 100%;
  height: 48px;
  font-size: 16px;
  font-weight: 600;
  border-radius: 12px;
  margin-top: 8px;
  background: linear-gradient(135deg, #f59e0b, #ea580c);
  color: #ffffff;
  border: none;
  transition: all 0.3s;
}

.submit-btn:hover {
  background: linear-gradient(135deg, #ea580c, #dc2626);
  color: #ffffff;
  transform: translateY(-2px);
  box-shadow: 0 8px 20px rgba(234, 88, 12, 0.4);
}

.elder-login-link {
  text-align: center;
  margin-top: 20px;
  padding-top: 20px;
  border-top: 1px solid #eee;
}

.password-toggle {
  cursor: pointer;
  color: #9ca3af;
  transition: color 0.2s;
}

.password-toggle:hover {
  color: #f59e0b;
}

.login-footer {
  margin-top: 32px;
  text-align: center;
  color: rgba(255, 255, 255, 0.7);
  font-size: 14px;
}

.login-footer p {
  margin: 0;
}

/* Element Plus 样式覆盖 */
:deep(.el-form-item) {
  margin-bottom: 20px;
}

:deep(.el-input__wrapper) {
  padding: 12px 16px;
  border-radius: 12px;
  background: rgba(255, 255, 255, 0.9);
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.04);
  transition: all 0.3s;
}

:deep(.el-input__wrapper:hover) {
  box-shadow: 0 0 0 2px rgba(245, 158, 11, 0.2);
}

:deep(.el-input__wrapper.is-focus) {
  box-shadow: 0 0 0 2px rgba(245, 158, 11, 0.4);
}

:deep(.el-button--primary) {
  background: linear-gradient(135deg, #f59e0b, #ea580c);
  color: #ffffff;
  border: none;
}

:deep(.el-button--primary:hover) {
  background: linear-gradient(135deg, #ea580c, #dc2626);
  color: #ffffff;
}

@media (max-width: 480px) {
  .login-card {
    padding: 32px 24px;
    margin: 0 12px;
  }
}
</style>

