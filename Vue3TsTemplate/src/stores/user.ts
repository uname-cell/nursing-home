import { ref } from 'vue'
import { defineStore } from 'pinia'

// 用户信息接口
export interface UserInfo {
  id?: number
  username?: string
  nickname?: string
  avatar?: string
  role?: string
  [key: string]: any
}

export const useUserStore = defineStore('user', () => {
  // 用户token
  const token = ref<string>('')
  
  // 用户信息
  const userInfo = ref<UserInfo>({})

  // 设置token
  const setToken = (newToken: string) => {
    token.value = newToken
  }

  // 设置用户信息
  const setUserInfo = (info: UserInfo) => {
    userInfo.value = info
  }

  // 更新用户信息（用于编辑个人信息后更新）
  const updateUserInfo = (info: Partial<UserInfo>) => {
    userInfo.value = { ...userInfo.value, ...info }
  }

  // 清除用户信息（退出登录）
  const clearUser = () => {
    token.value = ''
    userInfo.value = {}
  }

  return {
    token,
    userInfo,
    setToken,
    setUserInfo,
    updateUserInfo,
    clearUser
  }
}, {
  // 开启持久化
  persist: true
})

