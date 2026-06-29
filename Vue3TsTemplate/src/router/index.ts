import { createRouter, createWebHistory } from 'vue-router'
import { useUserStore } from '@/stores/user'
import { ElMessage } from 'element-plus'

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes: [
    {
      path: '/login',
      name: 'Login',
      component: () => import('@/views/LoginView.vue'),
      meta: { title: '登录', public: true }
    },
    {
      path: '/elder/login',
      name: 'ElderLogin',
      component: () => import('@/views/ElderLoginView.vue'),
      meta: { title: '老人登录', public: true }
    },
    {
      path: '/elder/query',
      name: 'ElderQuery',
      component: () => import('@/views/ElderQueryView.vue'),
      meta: { title: '信息查询', public: true }
    },
    {
      path: '/',
      redirect: '/login'
    },
    // 管理员路由
    {
      path: '/admin',
      component: () => import('@/components/Layout/AdminLayout.vue'),
      meta: { role: 'admin' },
      children: [
        {
          path: 'dashboard',
          name: 'AdminDashboard',
          component: () => import('@/views/admin/DashboardView.vue'),
          meta: { title: '首页概览' }
        },
        {
          path: 'user',
          name: 'UserManage',
          component: () => import('@/views/admin/UserManageView.vue'),
          meta: { title: '用户管理' }
        },
        {
          path: 'elder',
          name: 'ElderManage',
          component: () => import('@/views/admin/ElderManageView.vue'),
          meta: { title: '老人档案' }
        },
        {
          path: 'room',
          name: 'RoomManage',
          component: () => import('@/views/admin/RoomManageView.vue'),
          meta: { title: '床位房间' }
        },
        {
          path: 'bill',
          name: 'BillManage',
          component: () => import('@/views/admin/BillManageView.vue'),
          meta: { title: '费用账单' }
        },
        {
          path: 'healthRecord',
          name: 'HealthRecord',
          component: () => import('@/views/admin/HealthRecordView.vue'),
          meta: { title: '护理统计' }
        },
        {
          path: 'activity',
          name: 'ActivityManage',
          component: () => import('@/views/admin/ActivityManageView.vue'),
          meta: { title: '活动监管' }
        },
        {
          path: 'repair',
          name: 'RepairManage',
          component: () => import('@/views/admin/RepairManageView.vue'),
          meta: { title: '维修监管' }
        },
        {
          path: 'inventory',
          name: 'InventoryManage',
          component: () => import('@/views/admin/InventoryManageView.vue'),
          meta: { title: '物资库存' }
        },
        {
          path: 'menu',
          name: 'MenuManage',
          component: () => import('@/views/admin/MenuManageView.vue'),
          meta: { title: '餐饮菜单' }
        },
        {
          path: 'operationLog',
          name: 'OperationLog',
          component: () => import('@/views/admin/OperationLogView.vue'),
          meta: { title: '操作日志' }
        },
        {
          path: 'profile',
          name: 'AdminProfile',
          component: () => import('@/views/admin/ProfileView.vue'),
          meta: { title: '个人中心' }
        }
      ]
    },
    // 前台路由
    {
      path: '/reception',
      component: () => import('@/components/Layout/ReceptionLayout.vue'),
      meta: { role: 'reception' },
      children: [
                {
          path: 'dashboard',
          name: 'RNurseDashboard',
          component: () => import('@/views/reception/DashboardView.vue'),
          meta: { title: '工作台' }
        },
        {
          path: 'elder',
          name: 'RElderManage',
          component: () => import('@/views/reception/ElderManageView.vue'),
          meta: { title: '老人档案' }
        },
        {
          path: 'room',
          name: 'RRoomManage',
          component: () => import('@/views/reception/RoomManageView.vue'),
          meta: { title: '床位房间' }
        },
        {
          path: 'bill',
          name: 'RBillManage',
          component: () => import('@/views/reception/BillManageView.vue'),
          meta: { title: '费用账单' }
        },
        {
          path: 'profile',
          name: 'RNurseProfile',
          component: () => import('@/views/reception/ProfileView.vue'),
          meta: { title: '个人中心' }
        }
      ]
    },
    // 护理员路由
    {
      path: '/nurse',
      component: () => import('@/components/Layout/NurseLayout.vue'),
      meta: { role: 'nurse' },
      redirect: '/nurse/dashboard',
      children: [
        {
          path: 'dashboard',
          name: 'NurseDashboard',
          component: () => import('@/views/nurse/DashboardView.vue'),
          meta: { title: '工作台' }
        },
        {
          path: 'elder',
          name: 'NurseElder',
          component: () => import('@/views/nurse/ElderView.vue'),
          meta: { title: '老人健康' }
        },
        {
          path: 'checkup',
          name: 'NurseCheckup',
          component: () => import('@/views/nurse/CheckupView.vue'),
          meta: { title: '日常体检' }
        },
        {
          path: 'medication',
          name: 'NurseMedication',
          component: () => import('@/views/nurse/MedicationView.vue'),
          meta: { title: '用药管理' }
        },
        {
          path: 'care',
          name: 'NurseCare',
          component: () => import('@/views/nurse/CareView.vue'),
          meta: { title: '护理记录' }
        },
        {
          path: 'profile',
          name: 'NurseProfile',
          component: () => import('@/views/nurse/ProfileView.vue'),
          meta: { title: '个人中心' }
        }
      ]
    },
    // 后勤员路由
    {
      path: '/logistics',
      component: () => import('@/components/Layout/LogisticsLayout.vue'),
      meta: { role: 'logistics' },
      children: [
        {
          path: 'dashboard',
          name: 'LogisticsDashboard',
          component: () => import('@/views/logistics/DashboardView.vue'),
          meta: { title: '工作台' }
        },
        {
          path: 'activity',
          name: 'LogisticsActivity',
          component: () => import('@/views/logistics/ActivityView.vue'),
          meta: { title: '活动公告' }
        },
        {
          path: 'repair',
          name: 'LogisticsRepair',
          component: () => import('@/views/logistics/RepairView.vue'),
          meta: { title: '维修管理' }
        },
        {
          path: 'inventory',
          name: 'LogisticsInventory',
          component: () => import('@/views/logistics/InventoryView.vue'),
          meta: { title: '物资库存' }
        },
        {
          path: 'menu',
          name: 'LogisticsMenu',
          component: () => import('@/views/logistics/MenuView.vue'),
          meta: { title: '餐饮菜单' }
        },
        {
          path: 'profile',
          name: 'LogisticsProfile',
          component: () => import('@/views/logistics/ProfileView.vue'),
          meta: { title: '个人中心' }
        }
      ]
    },
    // 404页面
    {
      path: '/:pathMatch(.*)*',
      redirect: '/login'
    }
  ]
})

// 根据角色获取首页路径
const getHomePathByRole = (role: string): string => {
  switch (role) {
    case 'admin':
      return '/admin/dashboard'
    case 'nurse':
      return '/nurse/dashboard'
    case 'logistics':
      return '/logistics/dashboard'
    case 'reception':
      return '/reception/dashboard'
    default:
      return '/admin/dashboard'
  }
}

// 路由守卫
router.beforeEach((to, from, next) => {
  document.title = (to.meta.title as string) || '夕阳红公寓管理系统'

  const userStore = useUserStore()
  const token = userStore.token
  const userRole = userStore.userInfo?.role

  if (to.meta.public) {
    next()
    return
  }

  if (!token || !userRole) {
    userStore.clearUser()
    ElMessage.warning('请先登录')
    next({ path: '/login', replace: true })
    return
  }

  const requiredRole = to.matched.find(record => record.meta.role)?.meta.role as string | undefined

  if (requiredRole && requiredRole !== userRole) {
    ElMessage.error('无权访问该页面')
    next({ path: getHomePathByRole(userRole), replace: true })
    return
  }

  next()
})

export default router
