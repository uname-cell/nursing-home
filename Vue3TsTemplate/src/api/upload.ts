import request from '@/utils/request'

// 文件上传接口返回
export interface UploadResponse {
  code: number
  msg?: string
  data?: {
    originalName: string
    fileName: string
    fileSize: number
    uploadTime: string
    contentType: string
    url: string
  }
}

/**
 * 上传文件
 * @param file 文件对象
 * @returns 上传结果
 */
export const uploadFile = (file: File) => {
  const formData = new FormData()
  formData.append('file', file)
  
  return request.post('/file/upload', formData, {
    headers: {
      'Content-Type': 'multipart/form-data'
    }
  })
}

