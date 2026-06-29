<template>
  <div class="image-upload">
    <el-upload
      class="avatar-uploader"
      :action="uploadUrl"
      :show-file-list="false"
      :before-upload="beforeUpload"
      :on-success="handleSuccess"
      :on-error="handleError"
      :headers="uploadHeaders"
    >
      <img v-if="imageUrl" :src="imageUrl" class="avatar" />
      <el-icon v-else class="avatar-uploader-icon"><Plus /></el-icon>
    </el-upload>
    <div v-if="tips" class="upload-tips">{{ tips }}</div>
  </div>
</template>

<script setup lang="ts">
import { ref, watch } from 'vue'
import { ElMessage } from 'element-plus'
import { Plus } from '@element-plus/icons-vue'
import { useUserStore } from '@/stores/user'
import type { UploadProps } from 'element-plus'

// Props
interface Props {
  modelValue?: string  // 图片URL（v-model）
  tips?: string        // 提示文字
  maxSize?: number     // 最大文件大小（MB）
}

const props = withDefaults(defineProps<Props>(), {
  modelValue: '',
  tips: '建议上传 JPG/PNG 格式图片，大小不超过 2MB',
  maxSize: 2
})

// Emits
const emit = defineEmits<{
  'update:modelValue': [value: string]
  'success': [url: string]
}>()

// 图片URL
const imageUrl = ref<string>(props.modelValue)

// 监听外部变化
watch(() => props.modelValue, (newVal) => {
  imageUrl.value = newVal
})

// 上传地址
const uploadUrl = '/api/file/upload'

// 上传请求头（携带token）
const userStore = useUserStore()
const uploadHeaders = {
  Authorization: `Bearer ${userStore.token}`
}

// 上传前校验
const beforeUpload: UploadProps['beforeUpload'] = (rawFile) => {
  // 校验文件类型
  const isImage = rawFile.type.startsWith('image/')
  if (!isImage) {
    ElMessage.error('只能上传图片文件！')
    return false
  }
  
  // 校验文件大小
  const isLtMaxSize = rawFile.size / 1024 / 1024 < props.maxSize
  if (!isLtMaxSize) {
    ElMessage.error(`图片大小不能超过 ${props.maxSize}MB！`)
    return false
  }
  
  return true
}

// 上传成功
const handleSuccess = (response: any) => {
  if (response.code === 1) {
    const url = response.data.url
    imageUrl.value = url
    emit('update:modelValue', url)
    emit('success', url)
    ElMessage.success('上传成功')
  } else {
    ElMessage.error(response.msg || '上传失败')
  }
}

// 上传失败
const handleError = (error: Error) => {
  console.error('上传失败：', error)
  ElMessage.error('上传失败，请重试')
}
</script>

<style scoped>
.image-upload {
  display: inline-block;
}

.avatar-uploader {
  border: 1px dashed var(--el-border-color);
  border-radius: 6px;
  cursor: pointer;
  position: relative;
  overflow: hidden;
  transition: var(--el-transition-duration-fast);
}

.avatar-uploader:hover {
  border-color: var(--el-color-primary);
}

.avatar-uploader-icon {
  font-size: 28px;
  color: #8c939d;
  width: 148px;
  height: 148px;
  text-align: center;
  line-height: 148px;
}

.avatar {
  width: 148px;
  height: 148px;
  display: block;
  object-fit: cover;
}

.upload-tips {
  margin-top: 8px;
  font-size: 12px;
  color: var(--el-text-color-secondary);
  line-height: 1.5;
}
</style>

