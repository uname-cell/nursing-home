import request from '@/utils/request'

// 维修信息接口
export interface RepairInfo {
  id: number
  roomId: number
  roomNo?: string
  bedNo?: string
  facility: string
  problem: string
  image?: string
  reporterId: number
  reporterName?: string
  handlerId?: number
  handlerName?: string
  status: number
  statusText?: string
  handleNote?: string
  handleTime?: string
  finishTime?: string
  createTime: string
}

// 查询参数
export interface RepairQueryParams {
  keyword?: string
  roomId?: number
  status?: number
  pageNum: number
  pageSize: number
}

// 分页查询维修记录
export const getRepairPage = (params: RepairQueryParams) => {
  return request.get('/repair/page', { params })
}

// 获取待处理维修列表
export const getPendingRepairs = () => {
  return request.get('/repair/pending')
}

// 根据ID获取维修记录
export const getRepairById = (id: number) => {
  return request.get(`/repair/${id}`)
}

// 报修登记
export const addRepair = (data: Partial<RepairInfo>) => {
  return request.post('/repair/add', data)
}

// 更新维修记录
export const updateRepair = (data: Partial<RepairInfo>) => {
  return request.put('/repair/update', data)
}

// 接单处理
export const handleRepair = (id: number, handleNote?: string) => {
  return request.put(`/repair/handle/${id}`, null, { params: { handleNote } })
}

// 完成维修
export const finishRepair = (id: number, handleNote?: string) => {
  return request.put(`/repair/finish/${id}`, null, { params: { handleNote } })
}

// 删除维修记录
export const deleteRepair = (id: number) => {
  return request.delete(`/repair/${id}`)
}

// 获取维修统计汇总
export const getRepairStatistics = () => {
  return request.get('/repair/statistics')
}
