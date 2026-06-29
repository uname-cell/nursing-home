import request from '@/utils/request'

// 房间信息接口
export interface RoomInfo {
  id: number
  roomNo: string
  bedNo: string
  floor: number
  roomType: string
  roomTypeText?: string
  status: number
  statusText?: string
  facilities: string
  price: number
  createTime: string
}

// 查询参数
export interface RoomQueryParams {
  roomNo?: string
  floor?: number
  roomType?: string
  status?: number
  pageNum: number
  pageSize: number
}

// 分页查询房间
export const getRoomPage = (params: RoomQueryParams) => {
  return request.get('/room/page', { params })
}

// 获取所有空床位
export const getEmptyBeds = () => {
  return request.get('/room/empty-beds')
}

// 根据ID获取房间
export const getRoomById = (id: number) => {
  return request.get(`/room/${id}`)
}

// 新增房间
export const addRoom = (data: Partial<RoomInfo>) => {
  return request.post('/room/add', data)
}

// 更新房间
export const updateRoom = (data: Partial<RoomInfo>) => {
  return request.put('/room/update', data)
}

// 删除房间
export const deleteRoom = (id: number) => {
  return request.delete(`/room/${id}`)
}

// 更新房间状态
export const updateRoomStatus = (id: number, status: number) => {
  return request.put(`/room/status/${id}`, null, { params: { status } })
}
