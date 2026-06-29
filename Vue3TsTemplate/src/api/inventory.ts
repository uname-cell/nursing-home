import request from '@/utils/request'

// 库存信息接口
export interface InventoryInfo {
  id: number
  itemName: string
  category: string
  unit: string
  quantity: number
  warningQuantity: number
  recordType: string
  changeQuantity?: number
  operatorId?: number
  operatorName?: string
  note?: string
  isWarning?: boolean
  createTime: string
}

// 查询参数
export interface InventoryQueryParams {
  keyword?: string
  category?: string
  recordType?: string
  pageNum: number
  pageSize: number
}

// 分页查询库存
export const getInventoryPage = (params: InventoryQueryParams) => {
  return request.get('/inventory/page', { params })
}

// 获取库存列表
export const getStockList = () => {
  return request.get('/inventory/stock-list')
}

// 获取预警库存列表
export const getWarningList = () => {
  return request.get('/inventory/warning')
}

// 根据ID获取库存
export const getInventoryById = (id: number) => {
  return request.get(`/inventory/${id}`)
}

// 新增库存物资
export const addInventory = (data: Partial<InventoryInfo>) => {
  return request.post('/inventory/add', data)
}

// 更新库存物资
export const updateInventory = (data: Partial<InventoryInfo>) => {
  return request.put('/inventory/update', data)
}

// 入库操作
export const stockIn = (id: number, quantity: number, note?: string) => {
  return request.post(`/inventory/stock-in/${id}`, null, { params: { quantity, note } })
}

// 出库操作
export const stockOut = (id: number, quantity: number, note?: string) => {
  return request.post(`/inventory/stock-out/${id}`, null, { params: { quantity, note } })
}

// 删除物资
export const deleteInventory = (id: number) => {
  return request.delete(`/inventory/${id}`)
}
