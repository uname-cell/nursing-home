import request from '@/utils/request'

// 操作日志信息
export interface OperationLogInfo {
  id: number
  module: string
  operation: string
  method: string
  requestUrl: string
  requestParams: string
  operatorName: string
  operatorIp: string
  duration: number
  status: number
  statusText: string
  errorMsg: string
  createTime: string
}

// 查询参数
export interface OperationLogQueryParams {
  module?: string
  operatorName?: string
  status?: number
  startDate?: string
  endDate?: string
  pageNum: number
  pageSize: number
}

// 分页查询操作日志
export function getOperationLogPage(params: OperationLogQueryParams) {
  return request.get('/operationLog/page', { params })
}

// 删除操作日志
export function deleteOperationLog(id: number) {
  return request.delete(`/operationLog/${id}`)
}

// 清空操作日志
export function clearOperationLog() {
  return request.delete('/operationLog/clear')
}
