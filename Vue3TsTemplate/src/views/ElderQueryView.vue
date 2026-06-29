<template>
  <div class="query-container">
    <div class="query-card">
      <div class="header">
        <div class="title">
          <el-icon :size="28"><UserFilled /></el-icon>
          <span>信息服务</span>
        </div>
        <el-button type="primary" link @click="handleLogout">
          <el-icon><SwitchButton /></el-icon>
          退出登录
        </el-button>
      </div>

      <el-tabs v-model="activeTab" class="elder-tabs" @tab-change="handleTabChange">
        <el-tab-pane label="个人信息" name="profile">
          <div v-if="elderInfo" class="info-content">
            <div class="avatar-section">
              <el-avatar :size="100" :src="elderInfo.avatar">
                {{ elderInfo.name?.charAt(0) }}
              </el-avatar>
              <div class="name">{{ elderInfo.name }}</div>
              <el-tag :type="elderInfo.status === 1 ? 'success' : 'info'">
                {{ elderInfo.statusText }}
              </el-tag>
            </div>

            <el-descriptions :column="2" border class="info-descriptions">
              <el-descriptions-item label="性别">{{ elderInfo.genderText }}</el-descriptions-item>
              <el-descriptions-item label="年龄">{{ elderInfo.age }}岁</el-descriptions-item>
              <el-descriptions-item label="身份证号">{{ elderInfo.idCard }}</el-descriptions-item>
              <el-descriptions-item label="手机号">{{ elderInfo.phone }}</el-descriptions-item>
              <el-descriptions-item label="房间号" :span="2">
                {{ elderInfo.roomNo || '未分配' }} {{ elderInfo.bedNo ? `-${elderInfo.bedNo}床` : '' }}
              </el-descriptions-item>
              <el-descriptions-item label="入住日期">{{ elderInfo.checkInDate }}</el-descriptions-item>
              <el-descriptions-item label="退住日期">
                {{ elderInfo.checkOutDate || '长期入住' }}
              </el-descriptions-item>
            </el-descriptions>

            <div class="section-title">家属信息</div>
            <el-descriptions :column="2" border>
              <el-descriptions-item label="家属姓名">{{ elderInfo.familyName || '-' }}</el-descriptions-item>
              <el-descriptions-item label="与老人关系">{{ elderInfo.familyRelation || '-' }}</el-descriptions-item>
              <el-descriptions-item label="家属电话" :span="2">{{ elderInfo.familyPhone || '-' }}</el-descriptions-item>
            </el-descriptions>

            <div class="section-title">健康信息</div>
            <el-descriptions :column="1" border>
              <el-descriptions-item label="既往病史">{{ elderInfo.medicalHistory || '无' }}</el-descriptions-item>
              <el-descriptions-item label="过敏信息">{{ elderInfo.allergy || '无' }}</el-descriptions-item>
              <el-descriptions-item label="饮食禁忌">{{ elderInfo.dietaryTaboo || '无' }}</el-descriptions-item>
              <el-descriptions-item label="健康备注">{{ elderInfo.healthNote || '无' }}</el-descriptions-item>
            </el-descriptions>

            <div class="section-title">紧急联系人</div>
            <el-descriptions :column="2" border>
              <el-descriptions-item label="联系人姓名">{{ elderInfo.emergencyName || '-' }}</el-descriptions-item>
              <el-descriptions-item label="联系人电话">{{ elderInfo.emergencyPhone || '-' }}</el-descriptions-item>
            </el-descriptions>
          </div>
        </el-tab-pane>

        <el-tab-pane label="餐饮菜单" name="menu">
          <el-table :data="menuList" style="width: 100%" v-loading="menuLoading">
            <el-table-column prop="weekDayText" label="星期" width="80" />
            <el-table-column prop="mealTypeText" label="餐次" width="80" />
            <el-table-column prop="dishes" label="菜品内容" min-width="250" show-overflow-tooltip />
            <el-table-column prop="note" label="备注" width="150" show-overflow-tooltip />
            <el-table-column prop="createTime" label="创建时间" width="170" />
          </el-table>
          <el-empty v-if="menuList.length === 0 && !menuLoading" description="暂无菜单" />
        </el-tab-pane>

        <el-tab-pane label="费用账单" name="bill">
          <el-table :data="billList" style="width: 100%" v-loading="billLoading">
            <el-table-column prop="billMonth" label="账单月份" width="120" />
            <el-table-column prop="billTypeText" label="账单类型" width="100" />
            <el-table-column prop="amount" label="金额" width="200">
              <template #default="{ row }">¥{{ row.amount }}</template>
            </el-table-column>
            <el-table-column prop="statusText" label="状态" width="100">
              <template #default="{ row }">
                <el-tag :type="row.status === 1 ? 'success' : 'warning'">{{ row.statusText }}</el-tag>
              </template>
            </el-table-column>
            <el-table-column prop="payTime" label="支付时间" width="180" />
            <el-table-column label="操作" width="120">
              <template #default="{ row }">
                <el-button v-if="row.status === 0" type="primary" link @click="handlePay(row)">
                  立即缴费
                </el-button>
                <span v-else>-</span>
              </template>
            </el-table-column>
          </el-table>
          <el-empty v-if="billList.length === 0 && !billLoading" description="暂无账单记录" />
        </el-tab-pane>

        <el-tab-pane label="房间信息" name="room">
          <div v-if="elderInfo" class="room-info">
            <el-descriptions :column="1" border>
              <el-descriptions-item label="房间号">{{ elderInfo.roomNo || '未分配' }}</el-descriptions-item>
              <el-descriptions-item label="床位号">{{ elderInfo.bedNo || '-' }}</el-descriptions-item>
              <el-descriptions-item label="入住日期">{{ elderInfo.checkInDate }}</el-descriptions-item>
              <el-descriptions-item label="退住日期">{{ elderInfo.checkOutDate || '长期入住' }}</el-descriptions-item>
            </el-descriptions>
          </div>
          <el-empty v-if="!elderInfo?.roomNo" description="暂无房间信息" />
        </el-tab-pane>

        <el-tab-pane label="维修申请" name="repair">
          <div class="repair-section">
            <el-button type="primary" @click="showRepairDialog = true" class="repair-btn">
              <el-icon><Plus /></el-icon>
              申请维修
            </el-button>

            <el-table :data="repairList" style="width: 100%; margin-top: 20px" v-loading="repairLoading">
              <el-table-column prop="roomNo" label="房间" width="80" />
              <el-table-column prop="facility" label="设施" width="100" />
              <el-table-column prop="problem" label="问题描述" width="200"/>
              <el-table-column prop="statusText" label="状态" width="100">
                <template #default="{ row }">
                  <el-tag :type="getRepairStatusType(row.status)">{{ row.statusText }}</el-tag>
                </template>
              </el-table-column>
              <el-table-column prop="handlerName" label="处理人" width="120" />
              <el-table-column prop="createTime" label="申请时间" width="220" />
            </el-table>
            <el-empty v-if="repairList.length === 0 && !repairLoading" description="暂无维修记录" />
          </div>

          <el-dialog v-model="showRepairDialog" title="申请维修" width="500px">
            <el-form ref="repairFormRef" :model="repairForm" :rules="repairRules" label-width="80px">
              <el-form-item label="房间" prop="roomId">
                <el-select v-model="repairForm.roomId" placeholder="请选择房间">
                  <el-option v-for="room in roomList" :key="room.id" :label="room.roomNo" :value="room.id" />
                </el-select>
              </el-form-item>
              <el-form-item label="设施" prop="facility">
                <el-input v-model="repairForm.facility" placeholder="请输入设施名称" />
              </el-form-item>
              <el-form-item label="问题" prop="problem">
                <el-input v-model="repairForm.problem" type="textarea" rows="3" placeholder="请描述问题" />
              </el-form-item>
            </el-form>
            <template #footer>
              <el-button @click="showRepairDialog = false">取消</el-button>
              <el-button type="primary" :loading="repairSubmitting" @click="handleRepairSubmit">提交</el-button>
            </template>
          </el-dialog>
        </el-tab-pane>

        <el-tab-pane label="活动公告" name="activity">
          <div class="activity-list">
            <el-card v-for="item in activityList" :key="item.id" class="activity-card">
              <div class="activity-title">{{ item.title }}</div>
              <div class="activity-time">
                {{ item.startTime }} ~ {{ item.endTime }}
              </div>
              <div class="activity-content">{{ item.content }}</div>
            </el-card>
            <el-empty v-if="activityList.length === 0 && !activityLoading" description="暂无活动公告" />
          </div>
        </el-tab-pane>

        <el-tab-pane label="护理记录" name="care">
          <el-table :data="careList" style="width: 100%" v-loading="careLoading">
            <el-table-column prop="recordDate" label="护理日期" width="120" />
            <el-table-column prop="careTypeText" label="护理类型" width="100" />
            <el-table-column prop="careContent" label="护理内容" min-width="200" show-overflow-tooltip />
            <el-table-column prop="operatorName" label="护理人员" width="100" />
            <el-table-column prop="createTime" label="记录时间" width="170" />
          </el-table>
          <el-empty v-if="careList.length === 0 && !careLoading" description="暂无护理记录" />
        </el-tab-pane>
      </el-tabs>

      <div v-if="!elderInfo" class="no-data">
        <el-empty description="请先登录">
          <el-button type="primary" @click="goToLogin">去登录</el-button>
        </el-empty>
      </div>
    </div>

    <footer class="footer">
      <p>© 夕阳红公寓管理系统. All rights reserved.</p>
    </footer>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted, computed, watch } from 'vue'
import { useRouter } from 'vue-router'
import { UserFilled, SwitchButton, Plus } from '@element-plus/icons-vue'
import { ElMessage, type FormInstance, type FormRules } from 'element-plus'
import type { ElderInfo, MenuInfo, BillInfo, ActivityInfo } from '@/api/elder'
import { getMenuList, getElderBills, getActivityList, submitRepair, getRepairList, payBill, getElderCareList } from '@/api/elder'
import { getRoomPage } from '@/api/room'

const router = useRouter()
const elderInfo = ref<ElderInfo | null>(null)
const activeTab = ref('profile')

const menuList = ref<MenuInfo[]>([])
const billList = ref<BillInfo[]>([])
const activityList = ref<ActivityInfo[]>([])
const repairList = ref<any[]>([])
const careList = ref<any[]>([])
const roomList = ref<any[]>([])

const menuLoading = ref(false)
const billLoading = ref(false)
const activityLoading = ref(false)
const repairLoading = ref(false)
const careLoading = ref(false)

const showRepairDialog = ref(false)
const repairSubmitting = ref(false)
const repairFormRef = ref<FormInstance>()
const repairForm = ref({
  roomId: undefined as number | undefined,
  facility: '',
  problem: ''
})
const repairRules: FormRules = {
  roomId: [{ required: true, message: '请选择房间', trigger: 'change' }],
  facility: [{ required: true, message: '请输入设施', trigger: 'blur' }],
  problem: [{ required: true, message: '请描述问题', trigger: 'blur' }]
}

const getRepairStatusType = (status: number) => {
  const map: Record<number, string> = { 0: 'info', 1: 'warning', 2: 'success', 3: 'info' }
  return map[status] || 'info'
}

const loadMenu = async () => {
  try {
    menuLoading.value = true
    const res = await getMenuList()
    if (res.code === 1 && res.data) {
      menuList.value = res.data
    }
  } catch (e) {
    console.error('加载菜单失败', e)
  } finally {
    menuLoading.value = false
  }
}

const loadBills = async () => {
  if (!elderInfo.value?.id) return
  try {
    billLoading.value = true
    const res = await getElderBills(elderInfo.value.id)
    if (res.code === 1 && res.data) {
      billList.value = res.data
    }
  } catch (e) {
    console.error('加载账单失败', e)
  } finally {
    billLoading.value = false
  }
}

const loadActivities = async () => {
  try {
    activityLoading.value = true
    const res = await getActivityList()
    if (res.code === 1 && res.data) {
      activityList.value = res.data
    }
  } catch (e) {
    console.error('加载活动失败', e)
  } finally {
    activityLoading.value = false
  }
}

const loadRepairs = async () => {
  if (!elderInfo.value?.id) return
  try {
    repairLoading.value = true
    const res = await getRepairList(elderInfo.value.id)
    if (res.code === 1 && res.data) {
      repairList.value = res.data
    }
  } catch (e) {
    console.error('加载维修记录失败', e)
  } finally {
    repairLoading.value = false
  }
}

const loadRooms = async () => {
   try {
     const res = await getRoomPage({ pageNum: 1, pageSize: 100 })
     if (res.code === 1 && res.data) {
       roomList.value = res.data.records || []
     }
   } catch (e) {
     console.error('加载房间列表失败', e)
   }
 }

const loadCareRecords = async () => {
  if (!elderInfo.value?.id) return
  try {
    careLoading.value = true
    const res = await getElderCareList(elderInfo.value.id)
    if (res.code === 1 && res.data) {
      careList.value = res.data
    }
  } catch (e) {
    console.error('加载护理记录失败', e)
  } finally {
    careLoading.value = false
  }
}

const handleRepairSubmit = async () => {
  if (!repairFormRef.value) return
  if (!repairForm.value.roomId) {
    ElMessage.warning('请选择房间')
    return
  }
  if (!elderInfo.value?.id) {
    ElMessage.warning('请先登录')
    return
  }
  try {
    await repairFormRef.value.validate()
    repairSubmitting.value = true
    const res = await submitRepair({
      roomId: repairForm.value.roomId,
      facility: repairForm.value.facility,
      problem: repairForm.value.problem,
      reporterId: elderInfo.value.id
    })
    if (res.code === 1) {
      ElMessage.success('提交成功')
      showRepairDialog.value = false
      repairForm.value = { roomId: undefined, facility: '', problem: '' }
      loadRepairs()
    } else {
      ElMessage.error(res.msg || '提交失败')
    }
  } catch (e: any) {
    ElMessage.error(e.message || '提交失败')
  } finally {
    repairSubmitting.value = false
  }
}

const handleLogout = () => {
  localStorage.removeItem('elderInfo')
  router.push('/elder/login')
}

const handlePay = async (row: any) => {
  try {
    const res = await payBill(row.id)
    if (res.code === 1) {
      ElMessage.success('缴费成功')
      loadBills()
    } else {
      ElMessage.error(res.msg || '缴费失败')
    }
  } catch (e: any) {
    ElMessage.error(e.message || '缴费失败')
  }
}

const goToLogin = () => {
  router.push('/elder/login')
}

onMounted(() => {
  const stored = localStorage.getItem('elderInfo')
  if (stored) {
    try {
      elderInfo.value = JSON.parse(stored)
    } catch (e) {
      console.error('解析老人信息失败', e)
    }
  }
})

watch(showRepairDialog, (val) => {
  if (val) {
    loadRooms()
  }
})

const handleTabChange = (tab: string) => {
  if (tab === 'menu') loadMenu()
  if (tab === 'bill') loadBills()
  if (tab === 'activity') loadActivities()
  if (tab === 'repair') loadRepairs()
  if (tab === 'care') loadCareRecords()
}
</script>

<style scoped>
.query-container {
  min-height: 100vh;
  background: linear-gradient(-45deg, #ee7752, #e73c7e, #23a6d5, #23d5ab);
  background-size: 400% 400%;
  animation: gradientBG 15s ease infinite;
  padding: 20px;
}

@keyframes gradientBG {
  0% {
    background-position: 0% 50%;
  }
  50% {
    background-position: 100% 50%;
  }
  100% {
    background-position: 0% 50%;
  }
}

.query-card {
  max-width: 900px;
  margin: 0 auto;
  background: rgba(255, 255, 255, 0.95);
  border-radius: 16px;
  padding: 24px;
  box-shadow: 0 8px 32px rgba(0, 0, 0, 0.1);
}

.header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 24px;
  padding-bottom: 16px;
  border-bottom: 1px solid #eee;
}

.title {
  display: flex;
  align-items: center;
  gap: 10px;
  font-size: 20px;
  font-weight: 600;
  color: #333;
}

.elder-tabs {
  margin-top: 10px;
}

.avatar-section {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 12px;
  margin-bottom: 24px;
}

.name {
  font-size: 24px;
  font-weight: 600;
  color: #333;
}

.info-descriptions {
  margin-bottom: 24px;
}

.section-title {
  font-size: 16px;
  font-weight: 600;
  color: #333;
  margin: 20px 0 12px;
  padding-left: 10px;
  border-left: 4px solid #667eea;
}

.no-data {
  padding: 60px 0;
}

.footer {
  text-align: center;
  margin-top: 30px;
  color: rgba(255, 255, 255, 0.8);
  font-size: 14px;
}

.activity-list {
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.activity-card {
  border-left: 4px solid #667eea;
}

.activity-title {
  font-size: 16px;
  font-weight: 600;
  color: #333;
  margin-bottom: 8px;
}

.activity-time {
  font-size: 12px;
  color: #667eea;
  margin-bottom: 10px;
}

.activity-content {
  font-size: 14px;
  color: #666;
  line-height: 1.6;
}

.room-info {
  max-width: 400px;
}

.repair-section {
  padding: 10px 0;
}

.repair-btn {
  margin-bottom: 10px;
}
</style>
