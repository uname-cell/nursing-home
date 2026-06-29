<template>
  <div class="manage-page">
    <!-- 1. 顶部统计卡片 -->
    <div class="top-stats-grid">
      <div v-for="(item, idx) in topStats" :key="idx" class="top-stat-card">
        <div class="top-stat-info">
          <div class="top-stat-label">{{ item.label }}</div>
          <div class="top-stat-value">{{ item.val }}</div>
          <div class="top-stat-sub">{{ item.sub }}</div>
        </div>
        <div class="top-stat-icon" :class="item.bg">
          <Icon :icon="item.icon" :width="22" :class="item.color" />
        </div>
      </div>
    </div>

    <div class="main-content-grid">
      <!-- 2. 左侧主内容区 (表格) - 占据 3/4 宽度 -->
      <div class="table-card">
        <!-- 工具栏 -->
        <div class="table-toolbar">
          <h3 class="table-title">
            xxx列表
            <span class="table-count">xxx</span>
          </h3>
          
          <div class="toolbar-actions">
            <div class="search-box">
              <el-icon class="search-icon"><Search /></el-icon>
              <input 
                type="text" 
                placeholder="搜索xxx..." 
                class="search-input"
              />
            </div>
            <button class="filter-btn">
              <Icon icon="mdi:filter-variant" :width="16" />
            </button>
            <button class="add-btn">
              <Icon icon="mdi:plus" :width="14" />
              <span>新增xxx</span>
            </button>
          </div>
        </div>

        <!-- 表格内容 -->
        <div class="table-container">
          <table class="data-table">
            <thead>
              <tr>
                <th class="th-first">xxx信息</th>
                <th>xxx/xxx</th>
                <th>状态</th>
                <th>xxx时间</th>
                <th class="th-last">操作</th>
              </tr>
            </thead>
            <tbody>
              <tr v-for="item in tableData" :key="item.id" class="table-row">
                <td class="td-first">
                  <div class="user-info">
                    <div class="user-avatar" :class="item.id % 2 === 0 ? 'avatar-blue' : 'avatar-orange'">
                      {{ item.name.charAt(0) }}
                    </div>
                    <div class="user-detail">
                      <div class="user-name">{{ item.name }}</div>
                      <div class="user-email">{{ item.email }}</div>
                    </div>
                  </div>
                </td>
                <td>
                  <div class="role-info">
                    <Icon icon="mdi:shield-account" :width="12" class="role-icon" />
                    <span class="role-name">{{ item.role }}</span>
                  </div>
                  <div class="dept-name">{{ item.dept }}</div>
                </td>
                <td>
                  <span class="status-tag" :class="statusStyles[item.status]">
                    {{ statusLabels[item.status] }}
                  </span>
                </td>
                <td class="time-cell">
                  {{ item.lastLogin }}
                </td>
                <td class="td-last">
                  <div class="action-btns">
                    <button class="action-btn edit-btn">
                      <Icon icon="mdi:pencil" :width="14" />
                    </button>
                    <button class="action-btn delete-btn">
                      <Icon icon="mdi:delete" :width="14" />
                    </button>
                    <button class="action-btn more-btn">
                      <Icon icon="mdi:dots-horizontal" :width="14" />
                    </button>
                  </div>
                </td>
              </tr>
            </tbody>
          </table>
        </div>

        <!-- 底部翻页 -->
        <div class="table-footer">
          <div class="page-info">显示 1-7 共 xxx 条</div>
          <div class="pagination">
            <button class="page-btn">
              <Icon icon="mdi:chevron-left" :width="14" />
            </button>
            <button class="page-btn active">1</button>
            <button class="page-btn">2</button>
            <button class="page-btn">3</button>
            <button class="page-btn">...</button>
            <button class="page-btn">
              <Icon icon="mdi:chevron-right" :width="14" />
            </button>
          </div>
        </div>
      </div>

      <!-- 3. 右侧侧边栏 - 占据 1/4 宽度 -->
      <div class="sidebar">
        <!-- xxx分布 -->
        <div class="sidebar-card">
          <div class="sidebar-card-header">
            <h3 class="sidebar-card-title">xxx分布</h3>
            <Icon icon="mdi:dots-horizontal" :width="16" class="more-icon" />
          </div>
          <DonutChart />
          <div class="distribution-list">
            <div v-for="(item, i) in distributionData" :key="i" class="distribution-item">
              <span class="distribution-label">
                <span class="distribution-dot" :class="item.dotColor"></span>
                {{ item.label }}
              </span>
              <span class="distribution-value">{{ item.value }}</span>
            </div>
          </div>
        </div>

        <!-- xxx趋势 -->
        <div class="sidebar-card">
          <div class="sidebar-card-header">
            <h3 class="sidebar-card-title">xxx趋势</h3>
            <span class="trend-badge">↑ xxx%</span>
          </div>
          <div class="trend-chart">
            <div 
              v-for="(h, i) in trendData" 
              :key="i" 
              class="trend-bar-wrap"
            >
              <div class="trend-bar" :style="{ height: h + '%' }"></div>
            </div>
          </div>
          <div class="trend-axis">
            <span>xxx</span>
            <span>xxx</span>
            <span>xxx</span>
            <span>xxx</span>
          </div>
        </div>

        <!-- 快速导出 -->
        <div class="export-card">
          <div class="export-content">
            <div class="export-info">
              <h3 class="export-title">导出报表</h3>
              <p class="export-desc">xxx xxx xxx xxx xxx</p>
            </div>
            <div class="export-icon-wrap">
              <Icon icon="mdi:download" :width="18" />
            </div>
          </div>
          <button class="export-btn">
            导出Excel
          </button>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { Search, Plus } from '@element-plus/icons-vue'

// ==================== 图表组件 ====================

// 圆环图组件
const DonutChart = {
  template: `
    <div class="donut-chart">
      <svg class="donut-svg" viewBox="0 0 128 128">
        <circle cx="64" cy="64" r="56" stroke="#f1f5f9" stroke-width="12" fill="none" />
        <circle cx="64" cy="64" r="56" stroke="#3b82f6" stroke-width="12" fill="none" stroke-dasharray="351" stroke-dashoffset="100" />
        <circle cx="64" cy="64" r="56" stroke="#f97316" stroke-width="12" fill="none" stroke-dasharray="351" stroke-dashoffset="280" class="rotate-120" />
      </svg>
      <div class="donut-center">
        <div class="donut-percent">xxx<span class="donut-sign">%</span></div>
        <div class="donut-label">xxx</div>
      </div>
    </div>
  `
}

// ==================== 数据定义 ====================

// 顶部统计卡片数据
const topStats = [
  { label: 'xxx', val: 'xxx', sub: 'xxx xxx%', icon: 'mdi:account-group', color: 'text-blue', bg: 'bg-blue' },
  { label: 'xxx', val: 'xxx', sub: 'xxx xxx%', icon: 'mdi:account-plus', color: 'text-emerald', bg: 'bg-emerald' },
  { label: 'xxx', val: 'xxx', sub: 'xxx', icon: 'mdi:account-check', color: 'text-orange', bg: 'bg-orange' },
  { label: 'xxx', val: 'xxx', sub: 'xxx', icon: 'mdi:account-alert', color: 'text-red', bg: 'bg-red' }
]

// 表格数据
const tableData = [
  { id: 1, name: 'xxx', role: 'xxx', dept: 'xxx', email: 'xxx@xxx.com', status: 'active', lastLogin: 'xxx' },
  { id: 2, name: 'xxx', role: 'xxx', dept: 'xxx', email: 'xxx@xxx.com', status: 'active', lastLogin: 'xxx' },
  { id: 3, name: 'xxx', role: 'xxx', dept: 'xxx', email: 'xxx@xxx.com', status: 'offline', lastLogin: 'xxx' },
  { id: 4, name: 'xxx', role: 'xxx', dept: 'xxx', email: 'xxx@xxx.com', status: 'active', lastLogin: 'xxx' },
  { id: 5, name: 'xxx', role: 'xxx', dept: 'xxx', email: 'xxx@xxx.com', status: 'blocked', lastLogin: 'xxx' },
  { id: 6, name: 'xxx', role: 'xxx', dept: 'xxx', email: 'xxx@xxx.com', status: 'active', lastLogin: 'xxx' },
  { id: 7, name: 'xxx', role: 'xxx', dept: 'xxx', email: 'xxx@xxx.com', status: 'offline', lastLogin: 'xxx' }
]

// 状态样式映射
const statusStyles: Record<string, string> = {
  active: 'status-active',
  offline: 'status-offline',
  blocked: 'status-blocked'
}

// 状态标签映射
const statusLabels: Record<string, string> = {
  active: 'xxx',
  offline: 'xxx',
  blocked: 'xxx'
}

// 分布数据
const distributionData = [
  { label: 'xxx', value: 'xxx%', dotColor: 'dot-blue' },
  { label: 'xxx', value: 'xxx%', dotColor: 'dot-orange' },
  { label: 'xxx', value: 'xxx%', dotColor: 'dot-gray' }
]

// 趋势数据
const trendData = [30, 45, 25, 60, 75, 50, 80]
</script>

<style scoped>
/* ==================== 基础布局 ==================== */
.manage-page { width: 100%; }
  font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, sans-serif;
  color: #475569;
}

/* ==================== 1. 顶部统计卡片 ==================== */
.top-stats-grid {
  display: grid;
  grid-template-columns: repeat(1, 1fr);
  gap: 16px;
  margin-bottom: 24px;
}

@media (min-width: 768px) {
  .top-stats-grid {
    grid-template-columns: repeat(2, 1fr);
  }
}

@media (min-width: 1024px) {
  .top-stats-grid {
    grid-template-columns: repeat(4, 1fr);
  }
}

.top-stat-card {
  background: white;
  padding: 20px;
  border-radius: 16px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.05);
  display: flex;
  justify-content: space-between;
  align-items: center;
  transition: all 0.3s ease;
}

.top-stat-card:hover {
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
}

.top-stat-label {
  font-size: 12px;
  color: #94a3b8;
  margin-bottom: 4px;
}

.top-stat-value {
  font-size: 24px;
  font-weight: 700;
  color: #1e293b;
  margin-bottom: 4px;
}

.top-stat-sub {
  font-size: 10px;
  color: #94a3b8;
}

.top-stat-icon {
  padding: 12px;
  border-radius: 12px;
}

.top-stat-icon.bg-blue { background: rgba(59, 130, 246, 0.1); }
.top-stat-icon.bg-emerald { background: rgba(16, 185, 129, 0.1); }
.top-stat-icon.bg-orange { background: rgba(249, 115, 22, 0.1); }
.top-stat-icon.bg-red { background: rgba(239, 68, 68, 0.1); }

.text-blue { color: #3b82f6; }
.text-emerald { color: #10b981; }
.text-orange { color: #f97316; }
.text-red { color: #ef4444; }

/* ==================== 2. 主内容区布局 ==================== */
.main-content-grid {
  display: grid;
  grid-template-columns: 1fr;
  gap: 24px;
}

@media (min-width: 1024px) {
  .main-content-grid {
    grid-template-columns: 3fr 1fr;
  }
}

/* ==================== 表格卡片 ==================== */
.table-card {
  background: white;
  border-radius: 16px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.05);
  display: flex;
  flex-direction: column;
  overflow: hidden;
}

/* 工具栏 */
.table-toolbar {
  padding: 20px;
  border-bottom: 1px solid #f1f5f9;
  display: flex;
  flex-direction: column;
  gap: 16px;
}

@media (min-width: 640px) {
  .table-toolbar {
    flex-direction: row;
    justify-content: space-between;
    align-items: center;
  }
}

.table-title {
  font-weight: 700;
  font-size: 14px;
  color: #1e293b;
  margin: 0;
  padding-left: 12px;
  border-left: 4px solid #3b82f6;
  display: flex;
  align-items: center;
  gap: 8px;
}

.table-count {
  font-size: 10px;
  background: #f1f5f9;
  color: #64748b;
  padding: 2px 8px;
  border-radius: 9999px;
  font-weight: 400;
}

.toolbar-actions {
  display: flex;
  gap: 12px;
  width: 100%;
}

@media (min-width: 640px) {
  .toolbar-actions {
    width: auto;
  }
}

.search-box {
  position: relative;
  flex: 1;
}

@media (min-width: 640px) {
  .search-box {
    width: 256px;
    flex: none;
  }
}

.search-icon {
  position: absolute;
  left: 12px;
  top: 50%;
  transform: translateY(-50%);
  color: #94a3b8;
}

.search-input {
  width: 100%;
  padding: 8px 16px 8px 36px;
  background: #f8fafc;
  border: 1px solid #e2e8f0;
  border-radius: 8px;
  font-size: 12px;
  transition: all 0.3s ease;
}

.search-input:focus {
  outline: none;
  border-color: #3b82f6;
  background: white;
}

.filter-btn {
  padding: 8px;
  background: #f8fafc;
  border: 1px solid #e2e8f0;
  border-radius: 8px;
  color: #64748b;
  cursor: pointer;
  transition: all 0.2s ease;
}

.filter-btn:hover {
  background: #f1f5f9;
}

.add-btn {
  padding: 8px 12px;
  background: #3b82f6;
  border: none;
  border-radius: 8px;
  color: white;
  font-size: 12px;
  font-weight: 500;
  cursor: pointer;
  display: flex;
  align-items: center;
  gap: 8px;
  box-shadow: 0 2px 4px rgba(59, 130, 246, 0.3);
  transition: all 0.2s ease;
}

.add-btn:hover {
  background: #2563eb;
}

/* 表格 */
.table-container {
  overflow-x: auto;
  flex: 1;
}

.data-table {
  width: 100%;
  text-align: left;
  border-collapse: collapse;
}

.data-table thead tr {
  background: rgba(248, 250, 252, 0.5);
  border-bottom: 1px solid #f1f5f9;
}

.data-table th {
  padding: 16px;
  font-size: 10px;
  font-weight: 500;
  color: #64748b;
  text-transform: uppercase;
  letter-spacing: 0.05em;
}

.data-table th.th-first {
  padding-left: 24px;
}

.data-table th.th-last {
  text-align: right;
  padding-right: 24px;
}

.data-table tbody {
  font-size: 12px;
}

.table-row {
  border-bottom: 1px solid #f8fafc;
  transition: all 0.2s ease;
}

.table-row:hover {
  background: rgba(59, 130, 246, 0.03);
}

.table-row td {
  padding: 16px;
}

.table-row td.td-first {
  padding-left: 24px;
}

.table-row td.td-last {
  padding-right: 24px;
}

/* 用户信息单元格 */
.user-info {
  display: flex;
  align-items: center;
  gap: 12px;
}

.user-avatar {
  width: 32px;
  height: 32px;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  color: white;
  font-weight: 700;
  font-size: 12px;
  flex-shrink: 0;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
}

.user-avatar.avatar-blue {
  background: linear-gradient(135deg, #60a5fa, #3b82f6);
}

.user-avatar.avatar-orange {
  background: linear-gradient(135deg, #fb923c, #f97316);
}

.user-name {
  font-weight: 500;
  color: #475569;
}

.user-email {
  font-size: 10px;
  color: #94a3b8;
}

/* 角色信息 */
.role-info {
  display: flex;
  align-items: center;
  gap: 6px;
  margin-bottom: 2px;
}

.role-icon {
  color: #94a3b8;
}

.role-name {
  color: #475569;
}

.dept-name {
  font-size: 10px;
  color: #94a3b8;
  padding-left: 18px;
}

/* 状态标签 */
.status-tag {
  padding: 4px 8px;
  border-radius: 4px;
  font-size: 10px;
  font-weight: 500;
}

.status-tag.status-active {
  background: rgba(16, 185, 129, 0.1);
  color: #10b981;
}

.status-tag.status-offline {
  background: #f1f5f9;
  color: #64748b;
}

.status-tag.status-blocked {
  background: rgba(239, 68, 68, 0.1);
  color: #ef4444;
}

.time-cell {
  color: #64748b;
}

/* 操作按钮 */
.action-btns {
  display: flex;
  justify-content: flex-end;
  gap: 8px;
  opacity: 0;
  transition: opacity 0.2s ease;
}

.table-row:hover .action-btns {
  opacity: 1;
}

.action-btn {
  padding: 6px;
  border: none;
  border-radius: 4px;
  background: transparent;
  color: #94a3b8;
  cursor: pointer;
  transition: all 0.2s ease;
}

.action-btn.edit-btn:hover {
  background: rgba(59, 130, 246, 0.1);
  color: #3b82f6;
}

.action-btn.delete-btn:hover {
  background: rgba(239, 68, 68, 0.1);
  color: #ef4444;
}

.action-btn.more-btn:hover {
  background: #f1f5f9;
  color: #475569;
}

/* 表格底部 */
.table-footer {
  padding: 16px 20px;
  border-top: 1px solid #f1f5f9;
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.page-info {
  font-size: 10px;
  color: #94a3b8;
}

.pagination {
  display: flex;
  gap: 4px;
}

.page-btn {
  padding: 6px 10px;
  border: none;
  border-radius: 4px;
  background: transparent;
  color: #64748b;
  font-size: 12px;
  cursor: pointer;
  transition: all 0.2s ease;
}

.page-btn:hover {
  background: #f1f5f9;
}

.page-btn.active {
  background: #3b82f6;
  color: white;
  box-shadow: 0 2px 4px rgba(59, 130, 246, 0.3);
}

/* ==================== 3. 右侧侧边栏 ==================== */
.sidebar {
  display: flex;
  flex-direction: column;
  gap: 24px;
}

.sidebar-card {
  background: white;
  padding: 20px;
  border-radius: 16px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.05);
}

.sidebar-card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 24px;
}

.sidebar-card-title {
  font-weight: 700;
  font-size: 14px;
  color: #1e293b;
  margin: 0;
  padding-left: 8px;
  border-left: 4px solid #3b82f6;
}

.more-icon {
  color: #94a3b8;
  cursor: pointer;
}

/* 圆环图 */
.donut-chart {
  position: relative;
  width: 128px;
  height: 128px;
  margin: 0 auto;
  display: flex;
  align-items: center;
  justify-content: center;
}

.donut-svg {
  width: 100%;
  height: 100%;
  transform: rotate(-90deg);
}

.donut-svg .rotate-120 {
  transform: rotate(120deg);
  transform-origin: 64px 64px;
}

.donut-center {
  position: absolute;
  text-align: center;
}

.donut-percent {
  font-size: 20px;
  font-weight: 700;
  color: #1e293b;
}

.donut-sign {
  font-size: 12px;
}

.donut-label {
  font-size: 10px;
  color: #94a3b8;
}

/* 分布列表 */
.distribution-list {
  margin-top: 24px;
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.distribution-item {
  display: flex;
  justify-content: space-between;
  align-items: center;
  font-size: 12px;
}

.distribution-label {
  display: flex;
  align-items: center;
  gap: 8px;
  color: #64748b;
}

.distribution-dot {
  width: 8px;
  height: 8px;
  border-radius: 50%;
}

.distribution-dot.dot-blue { background: #3b82f6; }
.distribution-dot.dot-orange { background: #f97316; }
.distribution-dot.dot-gray { background: #e2e8f0; }

.distribution-value {
  font-weight: 700;
  color: #1e293b;
}

/* 趋势图 */
.trend-badge {
  font-size: 10px;
  color: #10b981;
  background: rgba(16, 185, 129, 0.1);
  padding: 2px 6px;
  border-radius: 4px;
}

.trend-chart {
  height: 128px;
  display: flex;
  align-items: flex-end;
  justify-content: space-between;
  gap: 4px;
}

.trend-bar-wrap {
  flex: 1;
  height: 100%;
  display: flex;
  align-items: flex-end;
}

.trend-bar {
  width: 100%;
  background: rgba(59, 130, 246, 0.2);
  border-radius: 4px 4px 0 0;
  position: relative;
  transition: all 0.3s ease;
}

.trend-bar-wrap:hover .trend-bar {
  background: #3b82f6;
}

.trend-axis {
  display: flex;
  justify-content: space-between;
  margin-top: 8px;
  font-size: 10px;
  color: #cbd5e1;
}

/* 导出卡片 */
.export-card {
  background: linear-gradient(135deg, #6366f1, #3b82f6);
  padding: 20px;
  border-radius: 16px;
  box-shadow: 0 4px 12px rgba(99, 102, 241, 0.3);
  color: white;
}

.export-content {
  display: flex;
  justify-content: space-between;
  align-items: flex-start;
  margin-bottom: 16px;
}

.export-title {
  font-weight: 700;
  font-size: 14px;
  margin: 0 0 4px 0;
}

.export-desc {
  font-size: 10px;
  opacity: 0.8;
  margin: 0;
}

.export-icon-wrap {
  background: rgba(255, 255, 255, 0.2);
  padding: 8px;
  border-radius: 8px;
}

.export-btn {
  width: 100%;
  padding: 10px;
  background: white;
  border: none;
  border-radius: 8px;
  color: #3b82f6;
  font-size: 12px;
  font-weight: 700;
  cursor: pointer;
  transition: all 0.2s ease;
}

.export-btn:hover {
  background: rgba(255, 255, 255, 0.9);
}

/* ==================== 响应式适配 ==================== */
@media (max-width: 640px) {
  .manage-page {
    padding: 0 8px;
  }

  .top-stat-value {
    font-size: 20px;
  }

  .table-toolbar {
    padding: 16px;
  }

  .toolbar-actions {
    flex-wrap: wrap;
  }

  .search-box {
    width: 100%;
    order: 3;
  }

  .data-table th,
  .data-table td {
    padding: 12px 8px;
  }

  .data-table th.th-first,
  .table-row td.td-first {
    padding-left: 12px;
  }

  .data-table th.th-last,
  .table-row td.td-last {
    padding-right: 12px;
  }

  .action-btns {
    opacity: 1;
  }
}
</style>
