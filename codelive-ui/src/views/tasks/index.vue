<template>
  <div class="app-container tasks-page">
    <!-- 用户认证信息 -->
    <el-card class="cert-card">
      <div class="cert-header">
        <h3 class="text-lg font-bold">我的认证</h3>
      </div>
      <div class="cert-list">
        <div v-for="(cert, key) in certifications" :key="key" class="cert-item">
          <el-icon :size="32" :class="getDirectionColor(key)">
            <component :is="getDirectionIcon(key)" />
          </el-icon>
          <div class="cert-info">
            <div class="cert-name">{{ getDirectionName(key) }}</div>
            <div class="cert-level">{{ getLevelName(cert.level) }}</div>
          </div>
        </div>
      </div>
    </el-card>

    <!-- 积分概览 -->
    <div class="stats-grid">
      <div class="stat-card">
        <div class="stat-icon bg-blue-100">
          <el-icon :size="24" class="text-blue-600"><CreditCard /></el-icon>
        </div>
        <div class="stat-info">
          <div class="stat-value">2450</div>
          <div class="stat-label">积分余额</div>
        </div>
      </div>
      <div class="stat-card">
        <div class="stat-icon bg-green-100">
          <el-icon :size="24" class="text-green-600"><Check /></el-icon>
        </div>
        <div class="stat-info">
          <div class="stat-value">5</div>
          <div class="stat-label">已完成</div>
        </div>
      </div>
      <div class="stat-card">
        <div class="stat-icon bg-orange-100">
          <el-icon :size="24" class="text-orange-600"><Clock /></el-icon>
        </div>
        <div class="stat-info">
          <div class="stat-value">2</div>
          <div class="stat-label">进行中</div>
        </div>
      </div>
      <div class="stat-card">
        <div class="stat-icon bg-purple-100">
          <el-icon :size="24" class="text-purple-600"><TrendCharts /></el-icon>
        </div>
        <div class="stat-info">
          <div class="stat-value">1200</div>
          <div class="stat-label">本月积分</div>
        </div>
      </div>
    </div>

    <!-- 任务大厅 -->
    <el-card class="tasks-hall mt-4">
      <div class="hall-header">
        <h3 class="text-lg font-bold">任务大厅</h3>
        <div class="hall-filters">
          <el-radio-group v-model="taskFilter" size="small">
            <el-radio-button label="all">全部</el-radio-button>
            <el-radio-button label="available">可领取</el-radio-button>
            <el-radio-button label="recommended">推荐</el-radio-button>
          </el-radio-group>
          <el-input 
            v-model="searchText" 
            placeholder="搜索任务" 
            size="small" 
            style="width: 200px; margin-left: 10px"
            clearable
          >
            <template #prefix>
              <el-icon><Search /></el-icon>
            </template>
          </el-input>
        </div>
      </div>

      <div class="task-grid">
        <div v-for="task in filteredTasks" :key="task.id" class="task-card">
          <div class="task-header">
            <h4 class="task-title">{{ task.title }}</h4>
            <el-tag :type="getLevelType(task.level)" size="small">{{ task.level }}</el-tag>
          </div>
          <p class="task-desc">{{ task.description }}</p>
          <div class="task-meta">
            <span><el-icon><User /></el-icon> {{ task.participants }}人参与</span>
            <span><el-icon><Clock /></el-icon> {{ task.duration }}</span>
            <span class="points-badge">+{{ task.points }}</span>
          </div>
          <div class="task-footer">
            <el-button type="primary" size="small" @click="claimTask(task)">
              领取任务
            </el-button>
          </div>
        </div>
      </div>
    </el-card>

    <!-- 我的任务 -->
    <el-card class="my-tasks mt-4">
      <el-tabs v-model="activeTab">
        <el-tab-pane label="进行中" name="progress">
          <div class="task-list">
            <div v-for="task in myTasks.progress" :key="task.id" class="my-task-item">
              <div class="flex-1">
                <h4 class="font-medium">{{ task.title }}</h4>
                <div class="text-sm text-gray-500 mt-1">截止时间: {{ task.deadline }}</div>
                <el-progress :percentage="task.progress" class="mt-2" />
              </div>
              <el-button type="primary" size="small">继续完成</el-button>
            </div>
          </div>
        </el-tab-pane>
        <el-tab-pane label="已完成" name="completed">
          <div class="task-list">
            <div v-for="task in myTasks.completed" :key="task.id" class="my-task-item">
              <div class="flex-1">
                <h4 class="font-medium">{{ task.title }}</h4>
                <div class="text-sm text-gray-500 mt-1">完成时间: {{ task.completedAt }}</div>
              </div>
              <span class="text-green-600 font-medium">+{{ task.points }} 积分</span>
            </div>
          </div>
        </el-tab-pane>
      </el-tabs>
    </el-card>
  </div>
</template>

<script setup>
import { ref, computed } from 'vue'
import { ElMessage } from 'element-plus'
import { Monitor, Cpu, DataAnalysis, CreditCard, Check, Clock, TrendCharts, Search, User } from '@element-plus/icons-vue'

const taskFilter = ref('all')
const searchText = ref('')
const activeTab = ref('progress')

// TODO: 替换为实际 API 调用
const certifications = ref({
  frontend: { level: 3, name: '初级前端工程师' },
  backend: { level: 2, name: '入门后端工程师' },
  data: { level: 1, name: '数据分析入门' }
})

const tasks = ref([
  { id: 1, title: '完成Vue3组件开发', description: '使用Vue3 Composition API开发3个组件', direction: 'frontend', level: '初级', points: 100, participants: 125, duration: '3天', deadline: '2025-11-05' },
  { id: 2, title: 'Spring Boot项目实战', description: '搭建一个完整的Spring Boot应用', direction: 'backend', level: '中级', points: 200, participants: 89, duration: '7天', deadline: '2025-11-10' },
  { id: 3, title: '数据可视化报表', description: '使用ECharts制作数据可视化报表', direction: 'data', level: '初级', points: 150, participants: 67, duration: '5天', deadline: '2025-11-08' },
])

const myTasks = ref({
  progress: [
    { id: 101, title: 'React Hooks实战练习', deadline: '2025-11-03', progress: 60 },
    { id: 102, title: 'MySQL数据库优化', deadline: '2025-11-06', progress: 30 }
  ],
  completed: [
    { id: 201, title: 'CSS布局大师', completedAt: '2025-10-25', points: 80 },
    { id: 202, title: 'JavaScript算法题', completedAt: '2025-10-20', points: 120 }
  ]
})

const filteredTasks = computed(() => {
  let result = tasks.value
  if (searchText.value) {
    result = result.filter(t => t.title.includes(searchText.value) || t.description.includes(searchText.value))
  }
  return result
})

function getDirectionName(key) {
  const map = { frontend: '前端开发', backend: '后端开发', data: '数据分析' }
  return map[key] || key
}

function getDirectionIcon(key) {
  const map = { frontend: Monitor, backend: Cpu, data: DataAnalysis }
  return map[key] || Monitor
}

function getDirectionColor(key) {
  const map = { frontend: 'text-blue-600', backend: 'text-green-600', data: 'text-purple-600' }
  return map[key] || 'text-gray-600'
}

function getLevelName(level) {
  return `LV.${level}`
}

function getLevelType(level) {
  const map = { '初级': '', '中级': 'warning', '高级': 'danger' }
  return map[level] || ''
}

function claimTask(task) {
  ElMessage.success('任务领取成功！')
  // TODO: 调用 API
}
</script>

<style scoped>
.tasks-page {
  padding: 20px;
}

.cert-card {
  margin-bottom: 20px;
}

.cert-list {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 20px;
  margin-top: 16px;
}

.cert-item {
  display: flex;
  align-items: center;
  padding: 16px;
  background: #f5f7fa;
  border-radius: 8px;
}

.cert-info {
  margin-left: 12px;
}

.cert-name {
  font-weight: 600;
  font-size: 14px;
}

.cert-level {
  font-size: 12px;
  color: #909399;
  margin-top: 4px;
}

.stats-grid {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 16px;
  margin-bottom: 20px;
}

.stat-card {
  background: white;
  padding: 20px;
  border-radius: 8px;
  display: flex;
  align-items: center;
  box-shadow: 0 2px 8px rgba(0,0,0,0.05);
}

.stat-icon {
  width: 48px;
  height: 48px;
  border-radius: 8px;
  display: flex;
  align-items: center;
  justify-content: center;
  margin-right: 12px;
}

.stat-value {
  font-size: 24px;
  font-weight: bold;
  color: #303133;
}

.stat-label {
  font-size: 12px;
  color: #909399;
  margin-top: 4px;
}

.hall-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}

.hall-filters {
  display: flex;
  align-items: center;
}

.task-grid {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 16px;
}

.task-card {
  border: 1px solid #e4e7ed;
  border-radius: 8px;
  padding: 16px;
  transition: all 0.3s;
}

.task-card:hover {
  box-shadow: 0 4px 12px rgba(0,0,0,0.1);
  transform: translateY(-2px);
}

.task-header {
  display: flex;
  justify-content: space-between;
  align-items: start;
  margin-bottom: 12px;
}

.task-title {
  font-size: 16px;
  font-weight: 600;
  margin: 0;
}

.task-desc {
  color: #606266;
  font-size: 14px;
  margin: 8px 0;
  line-height: 1.5;
}

.task-meta {
  display: flex;
  gap: 12px;
  font-size: 12px;
  color: #909399;
  margin: 12px 0;
}

.task-meta span {
  display: flex;
  align-items: center;
  gap: 4px;
}

.points-badge {
  color: #f56c6c;
  font-weight: 600;
  margin-left: auto;
}

.task-footer {
  margin-top: 12px;
  display: flex;
  justify-content: flex-end;
}

.task-list {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.my-task-item {
  display: flex;
  align-items: center;
  padding: 16px;
  background: #f5f7fa;
  border-radius: 8px;
  gap: 16px;
}
</style>
