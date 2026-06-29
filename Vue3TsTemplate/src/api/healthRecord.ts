import request from '@/utils/request'

// 体检统计信息接口
export interface CheckupStatsInfo {
  totalCount: number
  todayCount: number
  weekCount: number
  abnormalCount: number
}

// 健康记录信息接口
export interface HealthRecordInfo {
  id: number
  elderId: number
  elderName?: string
  recordType: string
  recordTypeText?: string
  recordDate: string
  // 体检字段
  bloodPressure?: string
  heartRate?: number
  bloodSugar?: number
  temperature?: number
  weight?: number
  // 用药字段
  medicineName?: string
  dosage?: string
  frequency?: string
  // 护理字段
  careContent?: string
  careType?: string
  careTypeText?: string
  note?: string
  operatorId: number
  operatorName?: string
  createTime: string
}

// 查询参数
export interface HealthRecordQueryParams {
  elderId?: number
  recordType?: string
  careType?: string
  startDate?: string
  endDate?: string
  pageNum: number
  pageSize: number
}

// 获取体检统计数据
export const getCheckupStats = () => {
  return request.get('/health-record/checkup/stats')
}

// 分页查询健康记录
export const getHealthRecordPage = (params: HealthRecordQueryParams) => {
  return request.get('/health-record/page', { params })
}

// 获取老人体检记录
export const getCheckupList = (elderId: number) => {
  return request.get(`/health-record/checkup/${elderId}`)
}

// 获取老人用药记录
export const getMedicationList = (elderId: number) => {
  return request.get(`/health-record/medication/${elderId}`)
}

// 获取老人护理记录
export const getCareList = (elderId: number) => {
  return request.get(`/health-record/care/${elderId}`)
}

// 根据ID获取记录
export const getHealthRecordById = (id: number) => {
  return request.get(`/health-record/${id}`)
}

// 新增体检记录
export const addCheckup = (data: Partial<HealthRecordInfo>) => {
  return request.post('/health-record/checkup', data)
}

// 新增用药记录
export const addMedication = (data: Partial<HealthRecordInfo>) => {
  return request.post('/health-record/medication', data)
}

// 新增护理记录
export const addCare = (data: Partial<HealthRecordInfo>) => {
  return request.post('/health-record/care', data)
}

// 更新记录
export const updateHealthRecord = (data: Partial<HealthRecordInfo>) => {
  return request.put('/health-record/update', data)
}

// 删除记录
export const deleteHealthRecord = (id: number) => {
  return request.delete(`/health-record/${id}`)
}
