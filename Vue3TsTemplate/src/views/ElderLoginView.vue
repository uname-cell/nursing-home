<template>
  <div class="login-container">
    <div class="login-card glass-card">
      <div class="login-logo">
        <div class="logo-icon">
          <el-icon :size="40"><UserFilled /></el-icon>
        </div>
        <h1 class="logo-text">老人服务查询</h1>
        <p class="logo-subtitle">输入身份证和手机号登录</p>
      </div>

      <el-form ref="loginFormRef" :model="loginForm" :rules="loginRules" @submit.prevent="handleLogin">
        <el-form-item prop="idCard">
          <el-input v-model="loginForm.idCard" placeholder="请输入身份证号" size="large" maxlength="18">
            <template #prefix><el-icon :size="18"><Postcard /></el-icon></template>
          </el-input>
        </el-form-item>

        <el-form-item prop="phone">
          <el-input v-model="loginForm.phone" placeholder="请输入手机号" size="large" maxlength="11">
            <template #prefix><el-icon :size="18"><Phone /></el-icon></template>
          </el-input>
        </el-form-item>

        <el-form-item prop="code">
          <div class="code-input-wrapper">
            <el-input v-model="loginForm.code" placeholder="请输入验证码" size="large" maxlength="6">
              <template #prefix><el-icon :size="18"><Key /></el-icon></template>
            </el-input>
            <el-button
              size="large"
              :disabled="countdown > 0"
              :loading="sendingCode"
              class="code-btn"
              @click="sendCode"
            >
              {{ countdown > 0 ? `${countdown}s` : '获取验证码' }}
            </el-button>
          </div>
        </el-form-item>

        <el-button type="primary" size="large" class="submit-btn" :loading="loading" @click="handleLogin">
          {{ loading ? '登录中...' : '登 录' }}
        </el-button>
      </el-form>

      <div class="back-link">
        <el-button type="primary" link @click="goToStaffLogin">
          <el-icon><ArrowLeft /></el-icon>
          返回员工登录
        </el-button>
      </div>
    </div>

    <footer class="login-footer">
      <p>© 夕阳红公寓管理系统. All rights reserved.</p>
    </footer>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive } from 'vue'
import { useRouter } from 'vue-router'
import { UserFilled, Postcard, Phone, Key, ArrowLeft } from '@element-plus/icons-vue'
import { ElMessage, type FormInstance, type FormRules } from 'element-plus'
import { elderLogin, sendSmsCode } from '@/api/elder'

const router = useRouter()

const loginFormRef = ref<FormInstance>()
const loading = ref(false)
const sendingCode = ref(false)
const countdown = ref(0)

const loginForm = reactive({
  idCard: '',
  phone: '',
  code: ''
})

const loginRules: FormRules = {
  idCard: [
    { required: true, message: '请输入身份证号', trigger: 'blur' },
    { min: 15, max: 18, message: '请输入正确的身份证号', trigger: 'blur' }
  ],
  phone: [
    { required: true, message: '请输入手机号', trigger: 'blur' },
    { pattern: /^1\d{10}$/, message: '请输入正确的手机号', trigger: 'blur' }
  ],
  code: [
    { required: true, message: '请输入验证码', trigger: 'blur' },
    { len: 6, message: '验证码为6位数字', trigger: 'blur' }
  ]
}

const sendCode = async () => {
  if (!loginForm.idCard) {
    ElMessage.warning('请先输入身份证号')
    return
  }
  if (!loginForm.phone) {
    ElMessage.warning('请先输入手机号')
    return
  }
  if (loginForm.idCard.length < 15) {
    ElMessage.warning('请输入正确的身份证号')
    return
  }
  if (!/^1\d{10}$/.test(loginForm.phone)) {
    ElMessage.warning('请输入正确的手机号')
    return
  }

  try {
    sendingCode.value = true
    const res = await sendSmsCode({ idCard: loginForm.idCard, phone: loginForm.phone })
    if (res.code === 1) {
      ElMessage.success('验证码已发送')
      countdown.value = 60
      const timer = setInterval(() => {
        countdown.value--
        if (countdown.value <= 0) {
          clearInterval(timer)
        }
      }, 1000)
    } else {
      ElMessage.error(res.msg || '发送失败')
    }
  } catch (error) {
    ElMessage.error('发送失败，请重试')
  } finally {
    sendingCode.value = false
  }
}

const handleLogin = async () => {
  if (!loginFormRef.value) return

  try {
    await loginFormRef.value.validate()
    loading.value = true

    const res = await elderLogin({
      idCard: loginForm.idCard,
      phone: loginForm.phone,
      code: loginForm.code
    })

    if (res.code === 1 && res.data) {
      ElMessage.success('登录成功')
      localStorage.setItem('elderInfo', JSON.stringify(res.data))
      router.push('/elder/query')
    } else {
      ElMessage.error(res.msg || '登录失败')
    }
  } catch (error: any) {
    ElMessage.error(error.message || '登录失败，请重试')
  } finally {
    loading.value = false
  }
}

const goToStaffLogin = () => {
  router.push('/login')
}
</script>

<style scoped>
.login-container {
  min-height: 100vh;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  padding: 20px;
}

.login-card {
  width: 100%;
  max-width: 420px;
  padding: 40px;
  border-radius: 16px;
  background: rgba(255, 255, 255, 0.95);
  box-shadow: 0 8px 32px rgba(0, 0, 0, 0.1);
}

.login-logo {
  text-align: center;
  margin-bottom: 32px;
}

.logo-icon {
  width: 80px;
  height: 80px;
  margin: 0 auto 16px;
  display: flex;
  align-items: center;
  justify-content: center;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  border-radius: 50%;
  color: white;
}

.logo-text {
  font-size: 24px;
  font-weight: 600;
  color: #333;
  margin: 0 0 8px;
}

.logo-subtitle {
  font-size: 14px;
  color: #666;
  margin: 0;
}

.code-input-wrapper {
  display: flex;
  gap: 10px;
}

.code-input-wrapper :deep(.el-input) {
  flex: 1;
}

.code-btn {
  white-space: nowrap;
  min-width: 100px;
}

.submit-btn {
  width: 100%;
  margin-top: 10px;
  height: 44px;
  font-size: 16px;
}

.back-link {
  text-align: center;
  margin-top: 20px;
}

.login-footer {
  margin-top: 40px;
  color: rgba(255, 255, 255, 0.8);
  font-size: 14px;
}

:deep(.el-input__wrapper) {
  border-radius: 8px;
}
</style>
