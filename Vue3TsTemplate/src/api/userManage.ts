import request from '@/utils/request'

// 用户信息接口
export interface UserInfo {
  id: number
  username: string
  password?: string
  nickname: string
  avatar: string
  phone: string
  role: string
  roleText?: string
  status: number
  statusText?: string
  createTime: string
}

// 查询参数
export interface UserQueryParams {
  keyword?: string
  role?: string
  status?: number
  pageNum: number
  pageSize: number
}

// 分页查询用户
export const getUserPage = (params: UserQueryParams) => {
  return request.get('/user/page', { params })
}

// 根据ID获取用户
export const getUserById = (id: number) => {
  return request.get(`/user/${id}`)
}

// 新增用户
export const addUser = (data: Partial<UserInfo>) => {
  return request.post('/user/add', data)
}

// 更新用户
export const updateUser = (data: Partial<UserInfo>) => {
  return request.put('/user/update', data)
}

// 删除用户
export const deleteUser = (id: number) => {
  return request.delete(`/user/${id}`)
}

// 更新用户状态
export const updateUserStatus = (id: number, status: number) => {
  return request.put(`/user/status/${id}`, null, { params: { status } })
}

// 获取当前用户信息
export const getCurrentUser = () => {
  return request.get('/user/current')
}

// 修改密码
export const updatePassword = (data: { oldPassword: string; newPassword: string }) => {
  return request.post('/user/password', data)
}
