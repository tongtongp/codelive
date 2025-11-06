<template>
  <div class="home-page">
    <!-- <el-header class="header">
      <div class="header-inner">
        <div class="brand">
          <h1>CodeLive</h1>
          <nav class="nav">
            <router-link to="/">首页</router-link>
            <router-link to="/skill-tree">技能树</router-link>
            <router-link to="/tasks">任务中心</router-link>
            <router-link to="/social">社交广场</router-link>
          </nav>
        </div>
        <div class="header-actions">
          <el-badge :value="unreadCount">
            <el-button circle @click="showMessages = true">🔔</el-button>
          </el-badge>
          <div class="profile" @click="toggleProfile">
            <img class="avatar" src="https://via.placeholder.com/32x32" alt="avatar" />
            <span class="username">张三</span>
            <span class="arrow">▾</span>
          </div>
        </div>
      </div>
    </el-header> -->

    <el-main class="main">
      <section class="hero gradient-bg">
        <div class="hero-inner">
          <h2>欢迎来到 CodeLive</h2>
          <p class="lead">通过游戏化学习，提升你的计算机技能与研发能力</p>
          <div class="hero-actions">
            <el-button type="primary" size="large" @click="goToSkillTree">开始学习</el-button>
            <el-button size="large" class="ghost" @click="goToTasks">查看任务</el-button>
          </div>
        </div>
      </section>

      <section class="stats">
        <div class="stat-grid">
          <div class="stat-card">
            <div>
              <h3>已解锁技能</h3>
              <p class="stat-number">12</p>
            </div>
            <div class="stat-icon">🏆</div>
          </div>
          <div class="stat-card">
            <div>
              <h3>完成课程</h3>
              <p class="stat-number">8</p>
            </div>
            <div class="stat-icon">📄</div>
          </div>
          <div class="stat-card">
            <div>
              <h3>积分余额</h3>
              <p class="stat-number">2,450</p>
            </div>
            <div class="stat-icon">⭐</div>
          </div>
        </div>
      </section>

      <section class="progress-card">
        <div class="progress-inner">
          <div>
            <div class="small">正在学习 · {{ learningProgress.direction }}</div>
            <h3>{{ learningProgress.title }}</h3>
            <div class="meta">进度 {{ learningProgress.chapters }} · 预计完成 {{ learningProgress.estimate }}</div>
          </div>
          <div class="progress-right">
            <div class="percent">{{ learningProgress.percent }}%</div>
          </div>
        </div>
        <div class="progress-bar"><div class="progress-fill" :style="{ width: learningProgress.percent + '%' }"></div></div>
        <div class="progress-actions"><el-button type="primary" @click="goToSkillTree">继续学习</el-button></div>
      </section>

      <section class="tasks">
        <h3>当前可领任务</h3>
        <div class="tasks-list">
          <div v-for="(task, idx) in tasks" :key="idx" class="task-item">
            <div class="task-left">
              <div class="icon">{{ task.icon }}</div>
              <div>
                <h4>{{ task.title }}</h4>
                <p class="small">{{ task.tag }} · 截止：{{ task.deadline }}</p>
                <div class="tags"><el-tag size="small" type="success">{{ task.cert }}</el-tag></div>
              </div>
            </div>
            <div class="task-right">
              <div class="points">{{ task.points }} 积分</div>
              <el-button size="small" type="primary">查看任务</el-button>
            </div>
          </div>
        </div>
        <div class="more"><el-button type="primary" @click="goToTasks">查看更多任务</el-button></div>
      </section>
    </el-main>

    <el-dialog v-model="showMessages" title="消息通知" width="640px" top="6vh">
      <div class="messages">
        <div v-if="filteredMessages.length === 0" class="no-messages">暂无消息</div>
        <div v-else>
          <div v-for="m in filteredMessages" :key="m.id" class="message-row" :class="{ unread: !m.read }" @click="markAsRead(m)">
            <div class="m-left">
              <div class="m-title">{{ m.title }} <el-tag v-if="!m.read" size="small" type="danger">未读</el-tag></div>
              <div class="m-content">{{ m.content }}</div>
            </div>
            <div class="m-right">{{ m.time }}</div>
          </div>
        </div>
      </div>
      <template #footer>
        <div class="dialog-footer">
          <el-button @click="markAllAsRead">全部标记已读</el-button>
          <el-button type="primary" @click="showMessages = false">关闭</el-button>
        </div>
      </template>
    </el-dialog>

    <el-footer class="footer">&copy; 2024 CodeLive. 保留所有权利。</el-footer>
  </div>
</template>

<script setup>
import { ref, computed } from 'vue'
import { ElMessage } from 'element-plus'

const showMessages = ref(false)

const learningProgress = ref({
  title: 'Vue3 组件化开发实践',
  direction: '前端工程师 · 进阶路线',
  chapters: '5 / 8 章节',
  estimate: '约 40 分钟',
  percent: 65
})

const messages = ref([
  { id:1, type:'system', title:'系统维护通知', content:'系统将于今晚22:00-24:00进行维护升级。', time:'2024-01-15 14:30', read:false },
  { id:2, type:'challenge', title:'挑战通过通知', content:'恭喜！您的挑战已通过审核', time:'2024-01-14 16:45', read:true }
])

const unreadCount = computed(() => messages.value.filter(m => !m.read).length)

const activeMessageFilter = ref('all')

function markAsRead(m){ m.read = true; ElMessage.success('已标记为已读') }
function markAllAsRead(){ messages.value.forEach(m => m.read = true); ElMessage.success('已全部标记为已读') }

const filteredMessages = computed(() => {
  if(activeMessageFilter.value === 'all') return messages.value
  return messages.value.filter(m => m.type === activeMessageFilter.value)
})

const tasks = ref([
  { icon:'✏️', title:'实现响应式导航栏', tag:'HTML+CSS', deadline:'2024-01-15', cert:'前端初级认证', points:500 },
  { icon:'📄', title:'编写JavaScript函数库', tag:'JavaScript', deadline:'2024-01-20', cert:'前端中级认证', points:800 },
  { icon:'🧠', title:'Vue3 组件库开发', tag:'Vue3+TypeScript', deadline:'2024-01-25', cert:'前端高级认证', points:1200 }
])

function goToSkillTree(){ location.href = '/skill-tree' }
function goToTasks(){ location.href = '/tasks' }
function goProfile(){ location.href = '/profile' }
function goSettings(){ location.href = '/settings' }
function logout(){ ElMessage.info('已退出') }
function toggleProfile(){ /* placeholder */ }
</script>

<style scoped lang="scss">
.header { background: #fff; padding: 12px 24px; box-shadow: 0 2px 8px rgba(0,0,0,0.04); }
.header-inner { display:flex; justify-content:space-between; align-items:center; max-width:1100px; margin:0 auto; }
.brand { display:flex; align-items:center; gap:20px }
.brand h1 { color:#2563eb; margin:0; }
.nav a { margin-right:12px; color:#374151; text-decoration:none }
.header-actions { display:flex; align-items:center; gap:12px }
.profile { display:flex; align-items:center; gap:8px; cursor:pointer }
.avatar { width:32px; height:32px; border-radius:50% }
.main { background:#f7fafc; padding-bottom:40px }
.hero { padding:72px 16px; color:#fff }
.gradient-bg { background: linear-gradient(135deg,#667eea 0%,#764ba2 100%); }
.hero-inner { max-width:1280px; margin:0 auto; text-align:center }
.hero-inner h2 { font-size:48px; margin:0 0 16px; line-height: 1.3 }
.lead { margin:0 0 32px; opacity:0.95; font-size: 20px; line-height: 1.6 }
.hero-actions { display:flex; gap:12px; justify-content:center }
.ghost { background:#fff; color:#2563eb }
.stats { max-width:1280px; margin:24px auto; padding:0 }
.stat-grid { display:grid; grid-template-columns:repeat(3,1fr); gap:20px }
.stat-card { background:#fff; border-radius:8px; padding:24px; display:flex; justify-content:space-between; align-items:center; box-shadow:0 6px 20px rgba(0,0,0,0.04) }
.stat-card h3 { font-size: 16px; line-height: 1.5; margin: 0 0 8px 0; }
.stat-number { font-size:28px; color:#1d4ed8; margin:4px 0 0; font-weight: 600 }
.progress-card { max-width:1280px; margin:18px auto; background:#fff; padding:24px; border-radius:8px; box-shadow:0 6px 20px rgba(0,0,0,0.04); width: calc(100% - 40px); }
.progress-inner { display:flex; justify-content:space-between; align-items:center }
.progress-inner h3 { font-size: 20px; margin: 8px 0; line-height: 1.5; }
.progress-inner .small { font-size: 14px; line-height: 1.6; }
.progress-inner .meta { font-size: 13px; line-height: 1.6; }
.progress-inner .percent { font-size: 16px; font-weight: 600; color: #2563eb; }
.progress-bar { height:10px; background:#f3f4f6; border-radius:6px; margin-top:12px; overflow:hidden }
.progress-fill { height:100%; background:linear-gradient(90deg,#3b82f6,#60a5fa) }
.progress-actions { display:flex; justify-content:flex-end; margin-top:16px; }
.tasks { max-width:1280px; margin:18px auto; padding:0 }
.tasks h3 { font-size: 22px; margin-bottom: 16px; line-height: 1.5; }
.tasks-list { display:flex; flex-direction:column; gap:16px }
.task-item { background:#fff; padding:20px; border-radius:8px; display:flex; justify-content:space-between; align-items:center; box-shadow:0 6px 20px rgba(0,0,0,0.04) }
.task-left { display:flex; gap:12px; align-items:center }
.task-left h4 { font-size: 16px; margin: 0 0 6px 0; line-height: 1.5; }
.task-left .small { font-size: 13px; line-height: 1.6; }
.task-left .icon { width:40px; height:40px; display:flex; align-items:center; justify-content:center; background:#f3f4f6; border-radius:8px; font-size: 20px }
.task-right .points { font-size: 16px; font-weight: 600; color: #ea580c; margin-bottom: 8px; }
.more { text-align: center; margin-top: 24px; }
.footer { background:#111827; color:#9ca3af; padding:24px; text-align:center; font-size: 14px }
.message-row { display:flex; justify-content:space-between; padding:16px 8px; border-bottom:1px solid #f3f4f6 }
.message-row .m-title { font-size: 15px; font-weight: 600; margin-bottom: 8px; line-height: 1.5; }
.message-row .m-content { font-size: 14px; color: #6b7280; line-height: 1.6; margin-bottom: 6px; }
.message-row .m-right { font-size: 13px; color: #9ca3af; line-height: 1.4; }
.message-row.unread { background:#f8fafc }
.dialog-footer { display:flex; justify-content:space-between }

@media (max-width:800px){
  .stat-grid { grid-template-columns:1fr }
  .hero-inner h2 { font-size:24px }
}
</style>
