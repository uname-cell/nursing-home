import request from '@/utils/request'

// 活动信息接口
export interface ActivityInfo {
  id: number
  title: string
  content: string
  image: string
  startTime: string
  endTime: string
  publisherId: number
  publisherName?: string
  status: number
  statusText?: string
  createTime: string
}

// 查询参数
export interface ActivityQueryParams {
  keyword?: string
  status?: number
  pageNum: number
  pageSize: number
}

// 分页查询活动
export const getActivityPage = (params: ActivityQueryParams) => {
  return request.get('/activity/page', { params })
}

// 获取近期活动
export const getRecentActivities = () => {
  return request.get('/activity/recent')
}

// 根据ID获取活动
export const getActivityById = (id: number) => {
  return request.get(`/activity/${id}`)
}

// 新增活动
export const addActivity = (data: Partial<ActivityInfo>) => {
  return request.post('/activity/add', data)
}

// 更新活动
export const updateActivity = (data: Partial<ActivityInfo>) => {
  return request.put('/activity/update', data)
}

// 删除活动
export const deleteActivity = (id: number) => {
  return request.delete(`/activity/${id}`)
}

// 下架活动
export const offlineActivity = (id: number) => {
  return request.put(`/activity/offline/${id}`)
}
