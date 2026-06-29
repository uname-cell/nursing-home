import request from '@/utils/request'
import type { UserInfo } from '@/stores/user'

// 登录接口参数
export interface LoginDTO {
  username: string
  password: string
}

// 登录接口返回VO
export interface LoginVO {
  token: string
  id: number
  username: string
  nickname: string
  avatar: string
  phone: string
  role: string
  roleText: string
}

// 用户登录
export const login = (data: LoginDTO) => {
  return request.post('/user/login', data)
}

// 注册接口参数
export interface RegisterDTO {
  username: string
  nickname: string
  password: string
  phone?: string
  role: string
}

// 用户注册
export const register = (data: RegisterDTO) => {
  return request.post('/user/register', data)
}

// 获取当前用户信息
export const getCurrentUser = () => {
  return request.get('/user/current')
}

// 修改密码参数
export interface PasswordDTO {
  oldPassword: string
  newPassword: string
}

// 修改密码
export const updatePassword = (data: PasswordDTO) => {
  return request.post('/user/password', data)
}

// 更新用户信息
export const updateUser = (data: Partial<UserInfo> & { id: number }) => {
  return request.put('/user/update', data)
}

