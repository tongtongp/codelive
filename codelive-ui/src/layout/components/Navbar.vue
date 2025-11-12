<template>
  <div class="navbar">
    <!-- 左侧：CodeLive Logo + 固定主导航 -->
    <div class="left-nav">
      <div class="logo-title" @click="router.push('/index')">CodeLive</div>
      <nav class="link-list">
        <a href="#" @click.prevent="goNav('首页')" :class="{ active: isActive('首页') }">首页</a>
        <a href="#" @click.prevent="goNav('技能树')" :class="{ active: isActive('技能树') }">技能树</a>
        <a href="#" @click.prevent="goNav('任务中心')" :class="{ active: isActive('任务中心') }">任务中心</a>
        <a href="#" @click.prevent="goNav('社交广场')" :class="{ active: isActive('社交广场') }">社交广场</a>
        <a href="#" @click.prevent="goNav('技能树管理')" :class="{ active: isActive('技能树管理') }">技能树管理</a>
        <a href="#" @click.prevent="goNav('任务管理')" :class="{ active: isActive('任务管理') }">任务管理</a>
      </nav>
    </div>

    <div class="right-menu">
      <template v-if="appStore.device !== 'mobile'">
        <!-- 消息通知 -->
        <el-badge :value="unreadCount" :hidden="unreadCount === 0" class="right-menu-item">
          <el-button circle @click="showNotifications">
            <el-icon><Bell /></el-icon>
          </el-button>
        </el-badge>

        <screenfull id="screenfull" class="right-menu-item hover-effect" />

        <el-tooltip content="主题模式" effect="dark" placement="bottom">
          <div class="right-menu-item hover-effect theme-switch-wrapper" @click="toggleTheme">
            <svg-icon v-if="settingsStore.isDark" icon-class="sunny" />
            <svg-icon v-if="!settingsStore.isDark" icon-class="moon" />
          </div>
        </el-tooltip>

        <el-tooltip content="布局大小" effect="dark" placement="bottom">
          <size-select id="size-select" class="right-menu-item hover-effect" />
        </el-tooltip>
      </template>

      <el-dropdown @command="handleCommand" class="avatar-container right-menu-item hover-effect" trigger="hover">
        <div class="avatar-wrapper">
          <img :src="userStore.avatar" class="user-avatar" />
          <span class="user-nickname"> {{ userStore.nickName }} </span>
        </div>
        <template #dropdown>
          <!-- 使用自定义下拉内容，将侧边栏菜单项渲染到头像下拉里 -->
          <div class="profile-dropdown">
            <div class="menu-section">
              <div class="menu-title">导航</div>
              <div class="menu-items">
                <!-- 使用与侧边栏相同的 el-menu + SidebarItem，这样点击将自动路由跳转并保留高亮/折叠行为 -->
                <el-scrollbar wrap-class="scrollbar-wrapper">
                  <el-menu
                      :default-active="activeMenu"
                      :collapse="false"
                      :background-color="getMenuBackground"
                      :text-color="getMenuTextColor"
                      :unique-opened="true"
                      :active-text-color="theme"
                      :collapse-transition="false"
                      mode="vertical"
                      router
                      :class="sideTheme"
                  >
                    <sidebar-item
                        v-for="(route, index) in sidebarRouters"
                        :key="route.path + index"
                        :item="route"
                        :base-path="route.path"
                    />
                  </el-menu>
                </el-scrollbar>
              </div>
            </div>
            <el-divider />
            <div class="profile-actions">
              <router-link to="/user/profile"><el-button type="text">个人中心</el-button></router-link>
              <el-button type="text" @click="handleCommand('logout')">退出登录</el-button>
            </div>
          </div>
        </template>
      </el-dropdown>
      <div class="right-menu-item hover-effect setting" @click="setLayout" v-if="settingsStore.showSettings">
        <svg-icon icon-class="more-up" />
      </div>
    </div>

    <!-- 消息通知弹窗 -->
    <el-dialog v-model="showMessages" title="消息通知" width="640px" top="6vh">
      <div class="messages" v-loading="loading">
        <div v-if="loading" class="loading-messages">
          正在加载消息...
        </div>
        <div v-else-if="filteredMessages.length === 0" class="no-messages">
          暂无消息
        </div>
        <div v-else>
          <div v-for="m in filteredMessages" :key="m.id" class="message-row" :class="{ unread: !m.read }" @click="markAsRead(m)">
            <div class="m-left">
              <div class="m-title">
                {{ m.title }} 
                <el-tag v-if="!m.read" size="small" type="danger">未读</el-tag>
                <el-tag v-if="m.type === 'system'" size="small" type="info">系统</el-tag>
                <el-tag v-if="m.type === 'challenge'" size="small" type="success">挑战</el-tag>
                <el-tag v-if="m.type === 'course'" size="small" type="warning">课程</el-tag>
              </div>
              <div class="m-content">{{ m.content }}</div>
            </div>
            <div class="m-right">{{ m.time }}</div>
          </div>
        </div>
      </div>
      <template #footer>
        <div class="dialog-footer">
          <el-button @click="fetchNotifications" :loading="loading">刷新</el-button>
          <el-button @click="markAllAsRead" :disabled="loading || messages.filter(m => !m.read).length === 0">全部标记已读</el-button>
          <el-button type="primary" @click="showMessages = false">关闭</el-button>
        </div>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ElMessageBox, ElMessage } from 'element-plus'
import Screenfull from '@/components/Screenfull'
import SizeSelect from '@/components/SizeSelect'
import { Bell } from '@element-plus/icons-vue'
import { listNotice } from '@/api/system/notice'
import useAppStore from '@/store/modules/app'
import useUserStore from '@/store/modules/user'
import useSettingsStore from '@/store/modules/settings'
import usePermissionStore from '@/store/modules/permission'
import SidebarItem from './Sidebar/SidebarItem.vue'
import variables from '@/assets/styles/variables.module.scss'
import { useRoute, useRouter } from 'vue-router'
import { ref, computed, onMounted } from 'vue'

const appStore = useAppStore()
const userStore = useUserStore()
const settingsStore = useSettingsStore()
const permissionStore = usePermissionStore()
const sidebarRouters = computed(() => permissionStore.sidebarRouters)
const route = useRoute()
const router = useRouter()
const sideTheme = computed(() => settingsStore.sideTheme)
const theme = computed(() => settingsStore.theme)

// 未读消息数量和消息数据
const unreadCount = ref(0)
const showMessages = ref(false)
const messages = ref([])
const loading = ref(false)

const activeMessageFilter = ref('all')
const filteredMessages = computed(() => {
  if (activeMessageFilter.value === 'all') return messages.value
  return messages.value.filter(m => m.type === activeMessageFilter.value)
})

// 获取菜单背景色
const getMenuBackground = computed(() => {
  if (settingsStore.isDark) {
    return 'var(--sidebar-bg)'
  }
  return sideTheme.value === 'theme-dark' ? variables.menuBg : variables.menuLightBg
})

// 获取菜单文字颜色
const getMenuTextColor = computed(() => {
  if (settingsStore.isDark) {
    return 'var(--sidebar-text)'
  }
  return sideTheme.value === 'theme-dark' ? variables.menuText : variables.menuLightText
})

const activeMenu = computed(() => {
  const { meta, path } = route
  if (meta.activeMenu) {
    return meta.activeMenu
  }
  return path
})

// 通过菜单标题在权限菜单中查找对应路由
function findRouteByTitle(title, routes = sidebarRouters.value) {
  for (const r of routes) {
    if (r.meta && r.meta.title === title && r.path) {
      return r
    }
    if (r.children && r.children.length) {
      const found = findRouteByTitle(title, r.children)
      if (found) return found
    }
  }
  return null
}

// 顶部导航跳转 - 使用直接路径映射
function goNav(title) {
  const routeMap = {
    '首页': '/index',
    '技能树': '/skill-tree',
    '任务中心': '/tasks',
    '社交广场': '/social',
    '技能树管理': '/skill-tree-management',
    '任务管理': '/task-management'
  }

  const path = routeMap[title]
  if (path) {
    router.push(path)
  } else {
    // 尝试从菜单查找
    const r = findRouteByTitle(title)
    if (r && r.path) {
      router.push(r.path)
    } else {
      router.push('/index')
    }
  }
}

// 判断导航是否激活
function isActive(title) {
  const routeMap = {
    '首页': '/index',
    '技能树': '/skill-tree',
    '任务中心': '/tasks',
    '社交广场': '/social',
    '技能树管理': '/skill-tree-management',
    '任务管理': '/task-management'
  }

  const targetPath = routeMap[title]
  if (!targetPath) return false

  // 特殊处理首页
  if (title === '首页') {
    return route.path === '/index' || route.path === '/'
  }

  // 使用 activeMenu 来判断激活状态
  const currentActiveMenu = activeMenu.value
  return currentActiveMenu === targetPath
}

function handleCommand(command) {
  switch (command) {
    case "setLayout":
      setLayout()
      break
    case "logout":
      logout()
      break
    default:
      break
  }
}

function logout() {
  ElMessageBox.confirm('确定注销并退出系统吗？', '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(() => {
    userStore.logOut().then(() => {
      location.href = '/index'
    })
  }).catch(() => { })
}

const emits = defineEmits(['setLayout'])
function setLayout() {
  emits('setLayout')
}

function toggleTheme() {
  settingsStore.toggleTheme()
}

// 获取通知列表
async function fetchNotifications() {
  try {
    loading.value = true
    const response = await listNotice({ 
      pageNum: 1, 
      pageSize: 20,
      status: '0' // 0-正常 1-关闭
    })
    
    if (response.code === 200) {
      // 将notice数据转换为消息格式
      messages.value = response.rows.map(notice => ({
        id: notice.noticeId,
        type: getNoticeType(notice.noticeType),
        title: notice.noticeTitle,
        content: notice.noticeContent,
        time: notice.createTime,
        read: false // 暂时使用本地状态管理已读状态
      }))
      
      // 从localStorage获取已读状态
      loadReadStatusFromStorage()
      updateUnreadCount()
    }
  } catch (error) {
    console.error('获取通知失败：', error)
    ElMessage.error('获取通知失败')
  } finally {
    loading.value = false
  }
}

// 从localStorage加载已读状态
function loadReadStatusFromStorage() {
  try {
    const readStatus = JSON.parse(localStorage.getItem('notice_read_status') || '{}')
    messages.value.forEach(message => {
      if (readStatus[message.id]) {
        message.read = true
      }
    })
  } catch (error) {
    console.error('加载已读状态失败：', error)
  }
}

// 保存已读状态到localStorage
function saveReadStatusToStorage() {
  try {
    const readStatus = {}
    messages.value.forEach(message => {
      if (message.read) {
        readStatus[message.id] = true
      }
    })
    localStorage.setItem('notice_read_status', JSON.stringify(readStatus))
  } catch (error) {
    console.error('保存已读状态失败：', error)
  }
}

// 根据通知类型转换为显示类型
function getNoticeType(noticeType) {
  const typeMap = {
    '1': 'system',    // 通知
    '2': 'challenge', // 公告  
    '3': 'course'     // 提醒
  }
  return typeMap[noticeType] || 'system'
}

// 消息通知相关方法
function showNotifications() {
  showMessages.value = true
  // 打开弹窗时刷新数据
  if (messages.value.length === 0) {
    fetchNotifications()
  }
}

function markAsRead(m) {
  if (m.read) return // 已读的不需要重复标记
  
  m.read = true
  updateUnreadCount()
  saveReadStatusToStorage()
  ElMessage.success('已标记为已读')
}

function markAllAsRead() {
  const unreadMessages = messages.value.filter(m => !m.read)
  if (unreadMessages.length === 0) {
    ElMessage.info('没有未读消息')
    return
  }
  
  messages.value.forEach(m => m.read = true)
  updateUnreadCount()
  saveReadStatusToStorage()
  ElMessage.success('已全部标记为已读')
}

function updateUnreadCount() {
  unreadCount.value = messages.value.filter(m => !m.read).length
}

// 初始化数据
onMounted(() => {
  fetchNotifications()
})
</script>

<style lang='scss' scoped>
.navbar {
  height: 80px;
  overflow: hidden;
  position: relative;
  background: var(--navbar-bg);
  box-shadow: 0 1px 4px rgba(0, 21, 41, 0.08);
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 0 24px;

  .topmenu-container {
    position: absolute;
    left: 50px;
  }

  .left-nav {
    display: flex;
    align-items: center;
    gap: 20px;
    height: 100%;
  }

  .logo-title {
    font-size: 36px;
    font-weight: 700;
    color: #3a7afe;
    cursor: pointer;
    white-space: nowrap;
  }

  .link-list {
    display: flex;
    gap: 24px;
    a {
      color: #5a5e66;
      text-decoration: none;
      font-size: 20px;
      font-weight: 500;
      transition: color 0.3s;
    }
    a:hover {
      color: #3a7afe;
    }
    a.active {
      color: #3a7afe;
      font-weight: 600;
    }
  }

  .errLog-container {
    display: inline-block;
    vertical-align: top;
  }

  .right-menu {
    display: flex;
    align-items: center;
    height: 100%;
    gap: 8px;

    &:focus {
      outline: none;
    }

    .right-menu-item {
      display: flex;
      align-items: center;
      justify-content: center;
      padding: 0 8px;
      font-size: 18px;
      color: #5a5e66;

      &.hover-effect {
        cursor: pointer;
        transition: background 0.3s;

        &:hover {
          background: rgba(0, 0, 0, 0.025);
        }
      }

      &.theme-switch-wrapper {
        display: flex;
        align-items: center;

        svg {
          transition: transform 0.3s;

          &:hover {
            transform: scale(1.15);
          }
        }
      }
    }

    .avatar-container {
      display: flex;
      align-items: center;
      margin-right: 0px;
      padding-right: 0px;

      .avatar-wrapper {
        display: flex;
        align-items: center;
        gap: 8px;
        position: relative;

        .user-avatar {
          cursor: pointer;
          width: 32px;
          height: 32px;
          border-radius: 50%;
        }

        .user-nickname{
          font-size: 18px;
          font-weight: bold;
          white-space: nowrap;
        }

        i {
          cursor: pointer;
          position: absolute;
          right: -20px;
          top: 25px;
          font-size: 12px;
        }
      }
    }

    /* avatar dropdown menu styles for sidebar items */
    .profile-dropdown {
      min-width: 240px;
      max-width: 360px;
      padding: 8px 12px;
    }
    .profile-dropdown .menu-title { font-weight: bold; margin-bottom: 6px; }
    .profile-dropdown .menu-items { max-height: 320px; overflow:auto; }
    .profile-dropdown .menu-item { padding: 6px 0; }
    .profile-dropdown .menu-link, .profile-dropdown .sub-link { color: #333; display:block; padding:4px 6px; }
    .profile-dropdown .group-title { font-weight: 600; padding:4px 6px; }
    .profile-dropdown .sub-items { padding-left: 8px; }
    .profile-dropdown .profile-actions { display:flex; gap:8px; justify-content:flex-end; padding-top:8px }
  }

  /* 消息弹窗样式 */
  .messages {
    max-height: 400px;
    overflow-y: auto;
  }

  .no-messages, .loading-messages {
    text-align: center;
    color: #9ca3af;
    padding: 40px 20px;
    font-size: 14px;
  }

  .loading-messages {
    color: #409eff;
  }

  .message-row {
    display: flex;
    justify-content: space-between;
    padding: 16px 8px;
    border-bottom: 1px solid #f3f4f6;
    cursor: pointer;
    transition: background-color 0.2s;
  }

  .message-row:hover {
    background: #f8fafc;
  }

  .message-row.unread {
    background: #f0f9ff;
  }

  .message-row.unread:hover {
    background: #e0f2fe;
  }

  .m-left {
    flex: 1;
  }

  .m-title {
    font-size: 15px;
    font-weight: 600;
    margin-bottom: 8px;
    line-height: 1.5;
    display: flex;
    align-items: center;
    gap: 8px;
  }

  .m-content {
    font-size: 14px;
    color: #6b7280;
    line-height: 1.6;
    margin-bottom: 6px;
  }

  .m-right {
    font-size: 13px;
    color: #9ca3af;
    line-height: 1.4;
    white-space: nowrap;
    margin-left: 16px;
  }

  .dialog-footer {
    display: flex;
    justify-content: space-between;
  }
}
</style>
