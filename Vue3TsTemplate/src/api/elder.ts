import request from '@/utils/request'

// 老人信息接口
export interface ElderInfo {
  id: number
  name: string
  gender: number
  genderText?: string
  age: number
  idCard: string
  phone: string
  avatar: string
  roomId: number
  roomNo?: string
  bedNo?: string
  checkInDate: string
  checkOutDate?: string
  status: number
  statusText?: string
  familyName: string
  familyPhone: string
  familyRelation: string
  emergencyName: string
  emergencyPhone: string
  medicalHistory?: string
  allergy?: string
  dietaryTaboo?: string
  healthNote?: string
  createTime: string
}

// 登录参数
export interface ElderLoginParams {
  idCard: string
  phone: string
  code: string
}

// 验证码参数
export interface SmsCodeParams {
  idCard: string
  phone: string
}

// 查询参数
export interface ElderQueryParams {
  keyword?: string
  roomId?: number
  status?: number
  pageNum: number
  pageSize: number
}

// 分页查询老人
export const getElderPage = (params: ElderQueryParams) => {
  return request.get('/elder/page', { params })
}

// 获取所有在住老人
export const getInElders = () => {
  return request.get('/elder/in-list')
}

// 发送短信验证码
export const sendSmsCode = (data: SmsCodeParams) => {
  return request.post('/elder/send-code', data)
}

// 老人登录
export const elderLogin = (data: ElderLoginParams) => {
  return request.post('/elder/login', data)
}

// 获取老人详情
export const getElderDetail = (id: number) => {
  return request.get(`/elder/${id}`)
}

// 根据ID获取老人
export const getElderById = (id: number) => {
  return request.get(`/elder/${id}`)
}

// 入住登记
export const checkInElder = (data: Partial<ElderInfo>) => {
  return request.post('/elder/check-in', data)
}

// 更新老人信息
export const updateElder = (data: Partial<ElderInfo>) => {
  return request.put('/elder/update', data)
}

// 更新老人健康信息
export const updateElderHealth = (data: Partial<ElderInfo>) => {
  return request.put('/elder/health', data)
}

// 退住办理
export const checkOutElder = (id: number) => {
  return request.put(`/elder/check-out/${id}`)
}

// 餐饮菜单接口
export interface MenuInfo {
  id: number
  weekDay: number
  weekDayText?: string
  mealType: string
  mealTypeText?: string
  dishes: string
  image?: string
  note?: string
  createTime: string
}

// 获取餐饮菜单
export const getMenuList = () => {
  return request.get('/menu/list')
}

// 账单接口
export interface BillInfo {
  id: number
  billNo: string
  elderId: number
  elderName?: string
  billType: string
  billTypeText?: string
  amount: number
  billMonth: string
  status: number
  statusText?: string
  payTime?: string
  createTime: string
}

// 获取老人账单
export const getElderBills = (elderId: number) => {
  return request.get('/bill/list', { params: { elderId } })
}

// 缴费
export const payBill = (id: number) => {
  return request.put(`/bill/pay/${id}`)
}

// 获取老人护理记录
export const getElderCareList = (elderId: number) => {
  return request.get(`/health-record/care/${elderId}`)
}

// 活动公告接口
export interface ActivityInfo {
  id: number
  title: string
  content: string
  image: string
  startTime: string
  endTime: string
  status: number
  statusText?: string
  createTime: string
}

// 获取活动公告列表
export const getActivityList = () => {
  return request.get('/activity/list')
}

// 维修申请
export interface RepairSubmit {
  roomId: number
  facility: string
  problem: string
  image?: string
  reporterId?: number
}

// 提交维修申请
export const submitRepair = (data: RepairSubmit) => {
  return request.post('/repair/add', data)
}

// 获取维修记录列表
export const getRepairList = (reporterId: number) => {
  return request.get('/repair/list', { params: { reporterId } })
}

// 删除老人
export const deleteElder = (id: number) => {
  return request.delete(`/elder/${id}`)
}
