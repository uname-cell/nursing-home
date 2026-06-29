import request from '@/utils/request'

// 菜单信息接口
export interface MenuInfo {
  id: number
  weekDay: number
  weekDayText?: string
  mealType: string
  mealTypeText?: string
  dishes: string
  image?: string
  note?: string
  operatorId?: number
  operatorName?: string
  createTime: string
}

// 查询参数
export interface MenuQueryParams {
  weekDay?: number
  mealType?: string
  pageNum: number
  pageSize: number
}

// 分页查询菜单
export const getMenuPage = (params: MenuQueryParams) => {
  return request.get('/menu/page', { params })
}

// 获取本周菜单
export const getWeekMenus = () => {
  return request.get('/menu/week')
}

// 获取今日菜单
export const getTodayMenus = () => {
  return request.get('/menu/today')
}

// 根据ID获取菜单
export const getMenuById = (id: number) => {
  return request.get(`/menu/${id}`)
}

// 新增菜单
export const addMenu = (data: Partial<MenuInfo>) => {
  return request.post('/menu/add', data)
}

// 更新菜单
export const updateMenu = (data: Partial<MenuInfo>) => {
  return request.put('/menu/edit', data)
}

// 删除菜单
export const deleteMenu = (id: number) => {
  return request.delete(`/menu/${id}`)
}
