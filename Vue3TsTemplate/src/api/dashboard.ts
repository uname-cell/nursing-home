import request from '@/utils/request'
import type { ActivityInfo } from './activity'
import type { RepairInfo } from './repair'
import type { MenuInfo } from './menu'

// 首页统计数据接口
export interface DashboardData {
  elderCount?: number
  elderInCount?: number
  emptyBedCount?: number
  repairBedCount?: number
  pendingRepairCount?: number
  unpaidBillCount?: number
  unpaidAmount?: number
  warningInventoryCount?: number
  todayCheckupCount?: number
  todayMedicationCount?: number
  recentActivities?: ActivityInfo[]
  pendingRepairs?: RepairInfo[]
  todayMenus?: MenuInfo[]
}

// 获取管理员首页数据
export const getAdminDashboard = () => {
  return request.get('/dashboard/admin')
}

// 获取护理员首页数据
export const getNurseDashboard = () => {
  return request.get('/dashboard/nurse')
}

// 获取后勤员首页数据
export const getLogisticsDashboard = () => {
  return request.get('/dashboard/logistics')
}
// 获取后勤员首页数据
export const getReceptionDashboard = () => {
  return request.get('/dashboard/reception')
}