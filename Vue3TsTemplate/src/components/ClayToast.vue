<template>
  <Teleport to="body">
    <Transition name="clay-toast">
      <div v-if="visible" class="clay-toast-overlay" @click.self="handleClose">
        <!-- 烟花粒子容器 -->
        <div class="firework-container" ref="fireworkContainer">
          <div
            v-for="(particle, index) in particles"
            :key="index"
            class="firework-particle"
            :style="{
              '--x': particle.x + 'px',
              '--y': particle.y + 'px',
              '--color': particle.color,
              '--delay': particle.delay + 's',
              '--size': particle.size + 'px'
            }"
          />
        </div>

        <!-- 粘土拟态弹出层 -->
        <div class="clay-toast-card" :class="[`clay-toast-${type}`]">
          <!-- 图标区域 -->
          <div class="clay-toast-icon">
            <div class="icon-wrapper" :class="[`icon-${type}`]">
              <Icon :icon="getIcon(type)" width="48" />
            </div>
          </div>

          <!-- 标题 -->
          <h3 class="clay-toast-title">{{ title }}</h3>

          <!-- 消息内容 -->
          <p class="clay-toast-message">{{ message }}</p>

          <!-- 按钮区域 -->
          <div class="clay-toast-actions">
            <button class="clay-btn clay-btn-primary" @click="handleConfirm">
              {{ confirmText }}
            </button>
          </div>

          <!-- 装饰元素 -->
          <div class="clay-decoration clay-decoration-1" />
          <div class="clay-decoration clay-decoration-2" />
          <div class="clay-decoration clay-decoration-3" />
        </div>
      </div>
    </Transition>
  </Teleport>
</template>

<script setup lang="ts">
import { ref, watch, onMounted, onUnmounted } from 'vue'
import { Icon } from '@iconify/vue'

// Props定义
interface Props {
  modelValue?: boolean
  type?: 'success' | 'warning' | 'error' | 'info'
  title?: string
  message?: string
  confirmText?: string
  duration?: number
  showFirework?: boolean
}

const props = withDefaults(defineProps<Props>(), {
  modelValue: false,
  type: 'success',
  title: '操作成功',
  message: '',
  confirmText: '确定',
  duration: 0,
  showFirework: true
})

// Emits定义
const emit = defineEmits<{
  'update:modelValue': [value: boolean]
  confirm: []
  close: []
}>()

// 响应式数据
const visible = ref(props.modelValue)
const fireworkContainer = ref<HTMLElement | null>(null)
const particles = ref<Array<{
  x: number
  y: number
  color: string
  delay: number
  size: number
}>>([])

// 图标映射
const iconMap: Record<string, string> = {
  success: 'mdi:check-circle',
  warning: 'mdi:alert-circle',
  error: 'mdi:close-circle',
  info: 'mdi:information'
}

const getIcon = (type: string): string => {
  return iconMap[type] || 'mdi:check-circle'
}

// 烟花颜色
const fireworkColors = [
  '#f97316', '#fb923c', '#fdba74', // 橙色系
  '#fbbf24', '#fcd34d', '#fde68a', // 黄色系
  '#a855f7', '#c084fc', '#d8b4fe', // 紫色系
  '#ec4899', '#f472b6', '#f9a8d4', // 粉色系
  '#22c55e', '#4ade80', '#86efac', // 绿色系
  '#3b82f6', '#60a5fa', '#93c5fd'  // 蓝色系
]

const getRandomColor = (): string => {
  return fireworkColors[Math.floor(Math.random() * fireworkColors.length)] || '#f97316'
}

// 生成烟花粒子
const generateFireworks = () => {
  if (!props.showFirework) return

  const newParticles: typeof particles.value = []
  const centerX = window.innerWidth / 2
  const centerY = window.innerHeight / 2

  // 生成多组烟花
  for (let burst = 0; burst < 3; burst++) {
    const burstDelay = burst * 0.3
    const burstX = centerX + (Math.random() - 0.5) * 200
    const burstY = centerY + (Math.random() - 0.5) * 150

    // 每组烟花的粒子
    for (let i = 0; i < 24; i++) {
      const angle = (i / 24) * Math.PI * 2
      const distance = 80 + Math.random() * 120
      const x = burstX + Math.cos(angle) * distance
      const y = burstY + Math.sin(angle) * distance

      newParticles.push({
        x: x - burstX,
        y: y - burstY,
        color: getRandomColor(),
        delay: burstDelay + Math.random() * 0.2,
        size: 4 + Math.random() * 8
      })
    }

    // 添加中心闪烁粒子
    for (let i = 0; i < 8; i++) {
      newParticles.push({
        x: (Math.random() - 0.5) * 40,
        y: (Math.random() - 0.5) * 40,
        color: '#ffffff',
        delay: burstDelay,
        size: 6 + Math.random() * 6
      })
    }
  }

  particles.value = newParticles

  // 动画结束后清除粒子
  setTimeout(() => {
    particles.value = []
  }, 2000)
}

// 关闭弹窗
const handleClose = () => {
  visible.value = false
  emit('update:modelValue', false)
  emit('close')
}

// 确认按钮
const handleConfirm = () => {
  visible.value = false
  emit('update:modelValue', false)
  emit('confirm')
}

// 自动关闭定时器
let autoCloseTimer: ReturnType<typeof setTimeout> | null = null

// 监听props变化
watch(() => props.modelValue, (val) => {
  visible.value = val
  if (val) {
    generateFireworks()
    
    // 自动关闭
    if (props.duration > 0) {
      autoCloseTimer = setTimeout(() => {
        handleClose()
      }, props.duration)
    }
  }
})

// 清理定时器
onUnmounted(() => {
  if (autoCloseTimer) {
    clearTimeout(autoCloseTimer)
  }
})
</script>

<style scoped>
/* 遮罩层 */
.clay-toast-overlay {
  position: fixed;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background: rgba(0, 0, 0, 0.4);
  backdrop-filter: blur(4px);
  display: flex;
  align-items: center;
  justify-content: center;
  z-index: 9999;
}

/* 烟花容器 */
.firework-container {
  position: fixed;
  top: 50%;
  left: 50%;
  transform: translate(-50%, -50%);
  pointer-events: none;
  z-index: 10000;
}

/* 烟花粒子 */
.firework-particle {
  position: absolute;
  width: var(--size);
  height: var(--size);
  background: var(--color);
  border-radius: 50%;
  box-shadow: 
    0 0 6px var(--color),
    0 0 12px var(--color),
    0 0 20px var(--color);
  animation: firework-explode 1.2s ease-out var(--delay) forwards;
  opacity: 0;
}

@keyframes firework-explode {
  0% {
    transform: translate(0, 0) scale(0);
    opacity: 0;
  }
  10% {
    opacity: 1;
    transform: translate(0, 0) scale(1);
  }
  100% {
    transform: translate(var(--x), var(--y)) scale(0);
    opacity: 0;
  }
}

/* 粘土拟态卡片 */
.clay-toast-card {
  position: relative;
  width: 380px;
  max-width: 90vw;
  background: linear-gradient(145deg, #ffffff, #f8f8f8);
  border: 3px solid rgba(255, 255, 255, 0.6);
  border-radius: 32px;
  padding: 48px 40px 40px;
  text-align: center;
  box-shadow: 
    12px 12px 24px rgba(249, 115, 22, 0.12),
    -8px -8px 20px rgba(255, 255, 255, 0.95),
    inset 0 2px 6px rgba(255, 255, 255, 0.9);
  animation: clay-bounce-in 0.5s cubic-bezier(0.34, 1.56, 0.64, 1);
  overflow: hidden;
  z-index: 10001;
}

@keyframes clay-bounce-in {
  0% {
    opacity: 0;
    transform: scale(0.5) translateY(40px);
  }
  50% {
    transform: scale(1.05) translateY(-10px);
  }
  70% {
    transform: scale(0.98) translateY(5px);
  }
  100% {
    opacity: 1;
    transform: scale(1) translateY(0);
  }
}

/* 图标容器 */
.clay-toast-icon {
  margin-bottom: 24px;
}

.icon-wrapper {
  display: inline-flex;
  align-items: center;
  justify-content: center;
  width: 88px;
  height: 88px;
  border-radius: 28px;
  color: #ffffff;
  box-shadow: 
    8px 8px 16px rgba(0, 0, 0, 0.1),
    -4px -4px 12px rgba(255, 255, 255, 0.8),
    inset 0 2px 4px rgba(255, 255, 255, 0.4);
  animation: icon-pulse 2s ease-in-out infinite;
}

.icon-success {
  background: linear-gradient(135deg, #22c55e 0%, #16a34a 100%);
  box-shadow: 
    8px 8px 16px rgba(34, 197, 94, 0.25),
    -4px -4px 12px rgba(255, 255, 255, 0.8),
    inset 0 2px 4px rgba(255, 255, 255, 0.4);
}

.icon-warning {
  background: linear-gradient(135deg, #f59e0b 0%, #d97706 100%);
  box-shadow: 
    8px 8px 16px rgba(245, 158, 11, 0.25),
    -4px -4px 12px rgba(255, 255, 255, 0.8),
    inset 0 2px 4px rgba(255, 255, 255, 0.4);
}

.icon-error {
  background: linear-gradient(135deg, #ef4444 0%, #dc2626 100%);
  box-shadow: 
    8px 8px 16px rgba(239, 68, 68, 0.25),
    -4px -4px 12px rgba(255, 255, 255, 0.8),
    inset 0 2px 4px rgba(255, 255, 255, 0.4);
}

.icon-info {
  background: linear-gradient(135deg, #3b82f6 0%, #2563eb 100%);
  box-shadow: 
    8px 8px 16px rgba(59, 130, 246, 0.25),
    -4px -4px 12px rgba(255, 255, 255, 0.8),
    inset 0 2px 4px rgba(255, 255, 255, 0.4);
}

@keyframes icon-pulse {
  0%, 100% {
    transform: scale(1);
  }
  50% {
    transform: scale(1.05);
  }
}

/* 标题 */
.clay-toast-title {
  font-size: 24px;
  font-weight: 700;
  color: #1f2937;
  margin: 0 0 12px 0;
  background: linear-gradient(135deg, #f97316, #ea580c);
  -webkit-background-clip: text;
  -webkit-text-fill-color: transparent;
  background-clip: text;
}

/* 消息 */
.clay-toast-message {
  font-size: 15px;
  color: #6b7280;
  margin: 0 0 28px 0;
  line-height: 1.6;
}

/* 按钮区域 */
.clay-toast-actions {
  display: flex;
  justify-content: center;
  gap: 16px;
}

/* 粘土按钮 */
.clay-btn {
  display: inline-flex;
  align-items: center;
  justify-content: center;
  min-width: 140px;
  padding: 14px 32px;
  font-size: 16px;
  font-weight: 600;
  border: none;
  border-radius: 20px;
  cursor: pointer;
  transition: all 0.3s cubic-bezier(0.4, 0, 0.2, 1);
}

.clay-btn-primary {
  background: linear-gradient(135deg, #f97316 0%, #ea580c 100%);
  color: #ffffff;
  box-shadow: 
    6px 6px 12px rgba(249, 115, 22, 0.25),
    -3px -3px 8px rgba(255, 255, 255, 0.6),
    inset 0 1px 3px rgba(255, 255, 255, 0.4);
}

.clay-btn-primary:hover {
  transform: translateY(-2px) scale(1.02);
  box-shadow: 
    8px 8px 16px rgba(249, 115, 22, 0.3),
    -4px -4px 10px rgba(255, 255, 255, 0.7),
    inset 0 1px 3px rgba(255, 255, 255, 0.4);
}

.clay-btn-primary:active {
  transform: translateY(1px) scale(0.98);
  box-shadow: 
    4px 4px 8px rgba(249, 115, 22, 0.2),
    -2px -2px 6px rgba(255, 255, 255, 0.5),
    inset 0 2px 4px rgba(0, 0, 0, 0.1);
}

/* 装饰元素 */
.clay-decoration {
  position: absolute;
  border-radius: 50%;
  opacity: 0.6;
  pointer-events: none;
}

.clay-decoration-1 {
  width: 60px;
  height: 60px;
  background: linear-gradient(135deg, rgba(249, 115, 22, 0.15), rgba(251, 146, 60, 0.1));
  top: -20px;
  right: -15px;
  animation: float-1 4s ease-in-out infinite;
}

.clay-decoration-2 {
  width: 40px;
  height: 40px;
  background: linear-gradient(135deg, rgba(34, 197, 94, 0.12), rgba(74, 222, 128, 0.08));
  bottom: 20px;
  left: -10px;
  animation: float-2 5s ease-in-out infinite;
}

.clay-decoration-3 {
  width: 28px;
  height: 28px;
  background: linear-gradient(135deg, rgba(168, 85, 247, 0.12), rgba(192, 132, 252, 0.08));
  top: 40%;
  right: -8px;
  animation: float-3 3.5s ease-in-out infinite;
}

@keyframes float-1 {
  0%, 100% { transform: translate(0, 0) rotate(0deg); }
  50% { transform: translate(-8px, 12px) rotate(10deg); }
}

@keyframes float-2 {
  0%, 100% { transform: translate(0, 0) rotate(0deg); }
  50% { transform: translate(10px, -8px) rotate(-15deg); }
}

@keyframes float-3 {
  0%, 100% { transform: translate(0, 0) scale(1); }
  50% { transform: translate(-6px, 6px) scale(1.1); }
}

/* 过渡动画 */
.clay-toast-enter-active {
  animation: overlay-fade-in 0.3s ease-out;
}

.clay-toast-leave-active {
  animation: overlay-fade-out 0.25s ease-in;
}

.clay-toast-leave-active .clay-toast-card {
  animation: clay-bounce-out 0.25s ease-in forwards;
}

@keyframes overlay-fade-in {
  from { opacity: 0; }
  to { opacity: 1; }
}

@keyframes overlay-fade-out {
  from { opacity: 1; }
  to { opacity: 0; }
}

@keyframes clay-bounce-out {
  0% {
    opacity: 1;
    transform: scale(1);
  }
  100% {
    opacity: 0;
    transform: scale(0.8) translateY(20px);
  }
}

/* 根据类型调整标题颜色 */
.clay-toast-success .clay-toast-title {
  background: linear-gradient(135deg, #22c55e, #16a34a);
  -webkit-background-clip: text;
  -webkit-text-fill-color: transparent;
  background-clip: text;
}

.clay-toast-warning .clay-toast-title {
  background: linear-gradient(135deg, #f59e0b, #d97706);
  -webkit-background-clip: text;
  -webkit-text-fill-color: transparent;
  background-clip: text;
}

.clay-toast-error .clay-toast-title {
  background: linear-gradient(135deg, #ef4444, #dc2626);
  -webkit-background-clip: text;
  -webkit-text-fill-color: transparent;
  background-clip: text;
}

.clay-toast-info .clay-toast-title {
  background: linear-gradient(135deg, #3b82f6, #2563eb);
  -webkit-background-clip: text;
  -webkit-text-fill-color: transparent;
  background-clip: text;
}

/* 响应式适配 */
@media (max-width: 480px) {
  .clay-toast-card {
    width: 320px;
    padding: 40px 28px 32px;
    border-radius: 28px;
  }

  .icon-wrapper {
    width: 72px;
    height: 72px;
    border-radius: 24px;
  }

  .icon-wrapper :deep(svg) {
    width: 40px !important;
    height: 40px !important;
  }

  .clay-toast-title {
    font-size: 20px;
  }

  .clay-toast-message {
    font-size: 14px;
  }

  .clay-btn {
    min-width: 120px;
    padding: 12px 24px;
    font-size: 15px;
  }
}
</style>
