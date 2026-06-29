import request from '@/utils/request'

// 账单信息接口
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
  remark?: string
  createTime: string
}

// 查询参数
export interface BillQueryParams {
  elderId?: number
  elderName?: string
  billType?: string
  billMonth?: string
  status?: number
  pageNum: number
  pageSize: number
}

// 分页查询账单
export const getBillPage = (params: BillQueryParams) => {
  return request.get('/bill/page', { params })
}

// 获取未缴账单列表
export const getUnpaidBills = () => {
  return request.get('/bill/unpaid')
}

// 根据ID获取账单
export const getBillById = (id: number) => {
  return request.get(`/bill/${id}`)
}

// 新增账单
export const addBill = (data: Partial<BillInfo>) => {
  return request.post('/bill/add', data)
}

// 更新账单
export const updateBill = (data: Partial<BillInfo>) => {
  return request.put('/bill/update', data)
}

// 缴费
export const payBill = (id: number) => {
  return request.put(`/bill/pay/${id}`)
}

// 批量生成月度账单
export function generateMonthlyBills(billMonth: string) {
  return request.post('/bill/generate', null, { params: { billMonth } })
}

// 导出账单列表
export function exportBillList(params: any) {
  return request.get('/bill/export', { params })
}

// 删除账单
export const deleteBill = (id: number) => {
  return request.delete(`/bill/${id}`)
}
