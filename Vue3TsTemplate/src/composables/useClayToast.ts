import { createApp, h, ref } from 'vue'
import ClayToast from '@/components/ClayToast.vue'

// 弹窗配置类型
interface ClayToastOptions {
  type?: 'success' | 'warning' | 'error' | 'info'
  title?: string
  message?: string
  confirmText?: string
  duration?: number
  showFirework?: boolean
  onConfirm?: () => void
  onClose?: () => void
}

// 预设配置
const presets: Record<string, Partial<ClayToastOptions>> = {
  // 登录成功
  loginSuccess: {
    type: 'success',
    title: '登录成功',
    message: '欢迎回来！正在为您跳转...',
    showFirework: true,
    duration: 2000
  },
  // 注册成功
  registerSuccess: {
    type: 'success',
    title: '注册成功',
    message: '账号创建成功，欢迎加入我们！',
    showFirework: true,
    duration: 2000
  },
  // 退出登录
  logoutSuccess: {
    type: 'info',
    title: '退出成功',
    message: '您已安全退出，期待下次再见！',
    showFirework: false,
    duration: 1500
  },
  // 保存成功
  saveSuccess: {
    type: 'success',
    title: '保存成功',
    message: '数据已成功保存',
    showFirework: true,
    duration: 1500
  },
  // 删除成功
  deleteSuccess: {
    type: 'success',
    title: '删除成功',
    message: '数据已成功删除',
    showFirework: false,
    duration: 1500
  },
  // 提交成功
  submitSuccess: {
    type: 'success',
    title: '提交成功',
    message: '您的请求已成功提交',
    showFirework: true,
    duration: 1500
  },
  // 操作成功
  operationSuccess: {
    type: 'success',
    title: '操作成功',
    message: '操作已完成',
    showFirework: true,
    duration: 1500
  },
  // 更新成功
  updateSuccess: {
    type: 'success',
    title: '更新成功',
    message: '数据已成功更新',
    showFirework: true,
    duration: 1500
  },
  // 修改密码成功
  passwordSuccess: {
    type: 'success',
    title: '密码修改成功',
    message: '请使用新密码重新登录',
    showFirework: true,
    duration: 2000
  },
  // 上传成功
  uploadSuccess: {
    type: 'success',
    title: '上传成功',
    message: '文件已成功上传',
    showFirework: true,
    duration: 1500
  }
}

/**
 * 粘土拟态弹窗 Composable
 * 用于在写操作完成后显示精美的反馈弹窗
 */
export function useClayToast() {
  let mountNode: HTMLDivElement | null = null
  let app: ReturnType<typeof createApp> | null = null

  // 显示弹窗
  const show = (options: ClayToastOptions = {}) => {
    return new Promise<void>((resolve) => {
      // 清理之前的实例
      if (mountNode) {
        close()
      }

      // 创建挂载节点
      mountNode = document.createElement('div')
      document.body.appendChild(mountNode)

      // 创建应用实例
      const visible = ref(true)

      app = createApp({
        setup() {
          const handleConfirm = () => {
            visible.value = false
            options.onConfirm?.()
            setTimeout(() => {
              close()
              resolve()
            }, 300)
          }

          const handleClose = () => {
            visible.value = false
            options.onClose?.()
            setTimeout(() => {
              close()
              resolve()
            }, 300)
          }

          return () => h(ClayToast, {
            modelValue: visible.value,
            'onUpdate:modelValue': (val: boolean) => {
              visible.value = val
              if (!val) {
                setTimeout(() => {
                  close()
                  resolve()
                }, 300)
              }
            },
            type: options.type || 'success',
            title: options.title || '操作成功',
            message: options.message || '',
            confirmText: options.confirmText || '确定',
            duration: options.duration || 0,
            showFirework: options.showFirework ?? true,
            onConfirm: handleConfirm,
            onClose: handleClose
          })
        }
      })

      app.mount(mountNode)
    })
  }

  // 关闭弹窗
  const close = () => {
    if (app) {
      app.unmount()
      app = null
    }
    if (mountNode) {
      document.body.removeChild(mountNode)
      mountNode = null
    }
  }

  // 快捷方法 - 成功
  const success = (title: string, message?: string, options?: Partial<ClayToastOptions>) => {
    return show({
      type: 'success',
      title,
      message,
      showFirework: true,
      ...options
    })
  }

  // 快捷方法 - 警告
  const warning = (title: string, message?: string, options?: Partial<ClayToastOptions>) => {
    return show({
      type: 'warning',
      title,
      message,
      showFirework: false,
      ...options
    })
  }

  // 快捷方法 - 错误
  const error = (title: string, message?: string, options?: Partial<ClayToastOptions>) => {
    return show({
      type: 'error',
      title,
      message,
      showFirework: false,
      ...options
    })
  }

  // 快捷方法 - 信息
  const info = (title: string, message?: string, options?: Partial<ClayToastOptions>) => {
    return show({
      type: 'info',
      title,
      message,
      showFirework: false,
      ...options
    })
  }

  // 使用预设
  const preset = (name: keyof typeof presets, overrides?: Partial<ClayToastOptions>) => {
    const presetOptions = presets[name]
    if (!presetOptions) {
      console.warn(`ClayToast preset "${name}" not found`)
      return show(overrides || {})
    }
    return show({ ...presetOptions, ...overrides })
  }

  // 登录成功
  const loginSuccess = (message?: string) => {
    return preset('loginSuccess', message ? { message } : undefined)
  }

  // 注册成功
  const registerSuccess = (message?: string) => {
    return preset('registerSuccess', message ? { message } : undefined)
  }

  // 退出登录
  const logoutSuccess = (message?: string) => {
    return preset('logoutSuccess', message ? { message } : undefined)
  }

  // 保存成功
  const saveSuccess = (message?: string) => {
    return preset('saveSuccess', message ? { message } : undefined)
  }

  // 删除成功
  const deleteSuccess = (message?: string) => {
    return preset('deleteSuccess', message ? { message } : undefined)
  }

  // 提交成功
  const submitSuccess = (message?: string) => {
    return preset('submitSuccess', message ? { message } : undefined)
  }

  // 更新成功
  const updateSuccess = (message?: string) => {
    return preset('updateSuccess', message ? { message } : undefined)
  }

  // 修改密码成功
  const passwordSuccess = (message?: string) => {
    return preset('passwordSuccess', message ? { message } : undefined)
  }

  // 上传成功
  const uploadSuccess = (message?: string) => {
    return preset('uploadSuccess', message ? { message } : undefined)
  }

  return {
    show,
    close,
    success,
    warning,
    error,
    info,
    preset,
    // 预设快捷方法
    loginSuccess,
    registerSuccess,
    logoutSuccess,
    saveSuccess,
    deleteSuccess,
    submitSuccess,
    updateSuccess,
    passwordSuccess,
    uploadSuccess
  }
}

// 导出类型
export type { ClayToastOptions }
