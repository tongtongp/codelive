<template>
		<div class="skill-tree-container">
		<!-- 当前学习方向（含学习进度与每日打卡） -->
			<el-card shadow="never" class="mb-6 st-header-card">
				<div class="st-header-layout">
					<!-- 左侧：标题与进度 -->
					<div class="st-left-content">
						<div class="st-label">
							<span>当前学习方向：</span>
							<span class="st-label-strong">{{ professionName }}</span>
							<el-button size="small" @click="openProfessionDialog">更改方向</el-button>
						</div>
						<h2 class="st-title">{{ professionName }}</h2>
						<div class="st-progress-label">学习进度</div>
						<div class="st-progress flex items-center gap-3">
							<div class="flex-1">
								<el-progress :percentage="overallProgress" :stroke-width="10" :show-text="false"/>
							</div>
							<div class="percent">{{ overallProgress }}%</div>
						</div>
					</div>
					<!-- 右侧：打卡卡片 -->
					<div class="st-punch-container">
						<el-card shadow="never" class="st-punch-card">
							<div class="punch-head">
								<span>学习打卡（每日一次）</span>
								<span>累计打卡</span>
							</div>
							<div class="punch-sub">坚持打卡，养成学习习惯</div>
							<div class="punch-row">
								<el-button type="primary" size="small" @click="toggleDailyCheckIn" :disabled="todayCheckedIn">立即打卡 🔥</el-button>
								<div class="count">{{ checkinCount }}<span class="unit">天</span></div>
							</div>
							<div class="punch-last">上次打卡：{{ lastCheckinDate || '暂无' }}</div>
						</el-card>
					</div>
				</div>
			</el-card>

		<!-- 更改方向弹窗 -->
		<el-dialog title="选择学习方向" v-model="showProfessionDialog" width="720px" class="profession-dialog">
			<div v-loading="loadingDirections" class="profession-grid">
				<div v-if="loadingDirections" class="loading-text">
					正在加载职业方向...
				</div>
				<div v-else-if="professions.length === 0" class="empty-text">
					暂无可选择的职业方向 (当前数据长度: {{ professions.length }})
				</div>
				<div
					v-else
					v-for="p in professions"
					:key="p.id"
					class="profession-card"
					:class="{ 'selected': pendingProfession === p.id }"
					@click="selectProfession(p)"
				>
					<div class="profession-icon" :style="{ backgroundColor: p.color }">
						<i class="profession-icon-svg" :style="{ color: '#fff' }">{{ p.icon }}</i>
					</div>
					<div class="profession-content">
						<h3 class="profession-title">{{ p.label }}</h3>
						<p class="profession-desc">{{ p.desc }}</p>
					</div>
				</div>
			</div>
			<template #footer>
				<div class="dialog-footer">
					<el-button @click="showProfessionDialog = false">取消</el-button>
					<el-button type="primary" @click="confirmProfessionChange" :disabled="!pendingProfession || loadingDirections">确认</el-button>
				</div>
			</template>
		</el-dialog>

		<!-- 技能树 -->
			<el-card shadow="never" v-if="selectedProfession" class="skill-tree-card">
			<template #header>
					<div class="flex items-center justify-between">
						<div class="font-semibold text-lg">前端工程师技能树</div>
						<div class="flex items-center gap-3">
							<span class="text-sm text-gray-500">已解锁：{{ unlockedCount }} / {{ skillsTotal }}</span>
							<div style="width: 100px">
								<el-progress :percentage="overallProgress" :stroke-width="6"/>
							</div>
							<el-button size="small" @click="resetTree">重置布局</el-button>
							<el-button size="small" type="primary" @click="openChallengeList">开始挑战</el-button>
						</div>
					</div>
			</template>

			<div class="skill-tree" id="skillTree"></div>

			<!-- 技能详情 -->
					<div class="mt-6" v-if="selectedSkill">
				<el-card shadow="never" class="skill-detail-card">
					<template #header>
						<div class="flex items-center justify-between">
							<div class="flex items-center gap-3">
								<span class="font-semibold text-base">{{ selectedSkill.name }}</span>
								<el-tag :type="getSkillStatusType(selectedSkill)">{{ getSkillStatusText(selectedSkill) }}</el-tag>
							</div>
							<div class="space-x-2">
								<el-button size="small" type="primary" @click="openCourseDialog(selectedSkill)">开始学习</el-button>
								<el-button size="small" @click="openChallengeList">开始挑战</el-button>
							</div>
						</div>
					</template>
					<div class="text-gray-600 text-sm">{{ selectedSkill.desc || '该技能暂无详细描述' }}</div>
				</el-card>
			</div>
		</el-card>

		<!-- 课程章节选择弹窗（含进度） -->
		<el-dialog v-model="courseDialogVisible" :title="'开始学习 - ' + (selectedCourse?.name || '')" width="600px">
			<div v-if="selectedCourse">
				<div class="mb-4 p-4 bg-blue-50 rounded-lg">
					<h4 class="font-semibold text-blue-800 mb-2">课程简介</h4>
					<p class="text-sm text-blue-700">{{ selectedCourse.description || '学习该技能的核心课程，包含理论与实践内容' }}</p>
				</div>

				<div class="space-y-3">
					<div v-for="(chapter, index) in courseChapters" :key="index"
							 class="p-3 border rounded-lg flex items-center justify-between hover:bg-gray-50">
						<div class="flex items-center gap-3">
							<el-tag size="small">第{{ index + 1 }}章</el-tag>
							<div>
								<div class="font-medium">{{ chapter.title }}</div>
								<div class="text-xs text-gray-500">{{ chapter.brief }}</div>
							</div>
						</div>
						<div class="flex items-center gap-3">
							<el-tag :type="isChapterDone(index) ? 'success' : 'info'" size="small">
								{{ isChapterDone(index) ? '已完成' : '未学习' }}
							</el-tag>
							<el-button size="small" type="primary" @click="goToChapter(index)">开始</el-button>
						</div>
					</div>
				</div>
			</div>
		</el-dialog>

		<!-- 开始挑战弹窗：列出题目 -->
		<el-dialog v-model="challengeListVisible" title="开始挑战" width="600px">
			<div class="space-y-3">
				<div v-for="q in challengePool" :key="q.id" class="p-4 border rounded-lg flex items-center justify-between hover:bg-gray-50">
					<div>
						<div class="font-medium">{{ q.title }}</div>
						<div class="text-xs text-gray-500">{{ q.brief }}</div>
					</div>
					<el-button size="small" type="primary" @click="goChallenge(q)">进入挑战</el-button>
				</div>
			</div>
		</el-dialog>
	</div>
</template>

<script setup>
import { ref, computed, onMounted, nextTick } from 'vue'
import { ElMessage } from 'element-plus'
import { listDirection } from '@/api/challenge/direction'
import { getCurrentUserExtend, doCheckin, updateLearningDirection } from '@/api/students/extend'

// 获取职业方向列表
async function fetchDirections() {
	try {
		loadingDirections.value = true
		console.log('开始获取职业方向数据...')
		
		const response = await listDirection({
			pageNum: 1,
			pageSize: 20
		})
		
		console.log('职业方向API响应：', response)
		
		if (response && response.code === 200 && response.rows && response.rows.length > 0) {
			// 将后端数据转换为前端格式
			const newProfessions = response.rows.map(direction => {
				// 根据建表语句，字段名是name而不是directionName
				const directionName = direction.name || '未知方向'
				const config = directionConfig[directionName] || directionConfig.default
				
				return {
					id: direction.id,
					label: directionName,
					value: directionName.toLowerCase().replace(/[^a-z]/g, ''), // 清理value值
					desc: direction.description || '暂无描述',
					icon: config.icon,
					color: config.color
				}
			})
			
			// 强制更新响应式数据
			professions.value = [...newProfessions]
			
			// 使用nextTick确保UI更新
			await nextTick()
			console.log('转换后的职业方向数据：', professions.value)
			
			return true // 表示成功获取数据
		} else {
			console.warn('API返回数据格式不正确或为空：', response)
			throw new Error('API返回数据格式不正确')
		}
	} catch (error) {
		console.error('获取职业方向失败：', error)
		ElMessage.warning('无法获取职业方向数据，使用默认数据')
		
		// 如果API失败，使用默认数据
		professions.value = [
			{ 
				id: 1,
				label: '前端工程师', 
				value: 'frontend', 
				desc: '专注于用户界面开发，掌握HTML、CSS、JavaScript及现代框架技术',
				icon: '💻', 
				color: '#c1e1c1' 
			},
			{ 
				id: 2,
				label: '后端工程师', 
				value: 'backend', 
				desc: '构建服务端应用，处理数据库、API设计和系统架构',
				icon: '⚙️', 
				color: '#f8eab6' 
			},
			{ 
				id: 3,
				label: '数据分析师', 
				value: 'data', 
				desc: '分析数据趋势，制作可视化图表，为业务决策提供数据支持',
				icon: '📊', 
				color: '#b6dee5' 
			}
		]
		
		console.log('使用默认职业方向数据：', professions.value)
		return false // 表示使用了默认数据
	} finally {
		loadingDirections.value = false
	}
}

// 学习方向数据
const professions = ref([])
const loadingDirections = ref(false)

// 图标和颜色映射
const directionConfig = {
	'前端工程师': { icon: '💻', color: '#c1e1c1' },
	'后端工程师': { icon: '⚙️', color: '#f8eab6' },
	'数据分析师': { icon: '📊', color: '#b6dee5' },
	'default': { icon: '🎯', color: '#c7doea' }
}

// 基础状态
const selectedProfession = ref('frontend')
const showProfessionDialog = ref(false)
const pendingProfession = ref(null)

// 选择职业方向
function selectProfession(profession) {
	console.log('选择的职业方向：', profession)
	pendingProfession.value = profession.id
}

// 打开方向选择弹窗
function openProfessionDialog() {
	showProfessionDialog.value = true
	console.log('打开弹窗，当前professions数量：', professions.value.length)
	// 如果professions为空，才重新获取数据
	if (professions.value.length === 0) {
		fetchDirections()
	}
}

const selectedSkill = ref(null)
const todayCheckedIn = ref(false)
const checkinCount = ref(0)
const lastCheckinDate = ref('')

const courseDialogVisible = ref(false)
const selectedCourse = ref(null)
const courseChapters = ref([])
const chapterDone = ref({})

const challengeListVisible = ref(false)
const challengePool = [
	{ id: 'add', title: '基础语法：实现 add(a,b)', brief: '返回两数之和，处理边界' },
	{ id: 'isPrime', title: '算法：判断质数', brief: '实现 isPrime(n) 并优化性能' },
	{ id: 'unique', title: '实践：数组去重', brief: '实现 unique(arr) 保持输入不变' }
]

// 解锁统计：用于右上角 9/15 和 60%
const unlockedIds = new Set(['html','css','js','git','junior-cert','vue','vue-router','pinia','nodejs'])

// 技能树数据（位置为相对坐标，单位 px）
const skillTreeData = [
	// 第一层 - 基础技能
	{ id: 'html', name: 'html', x: 200, y: 0, class: 'junior', desc: '超文本标记语言，网页结构的基础' },
	{ id: 'js', name: 'js', x: 400, y: 100, class: 'junior', desc: 'JavaScript 编程语言，实现交互' },
	{ id: 'vue', name: 'vue', x: 550, y: 0, class: 'vue-green', desc: 'Vue.js 前端框架' },
	{ id: 'pinia', name: 'Pinia', x: 750, y: 100, class: 'vue-green', desc: '状态管理库，替代 Vuex' },

	// 第二层 - 进阶技能
	{ id: 'css', name: 'css', x: 200, y: 100, class: 'junior', desc: '层叠样式表，控制视觉效果' },
	{ id: 'vue-router', name: 'Vue Router', x: 550, y: 100, class: 'vue-green', desc: '官方路由管理器' },
	{ id: 'nodejs', name: 'node.js', x: 650, y: 200, class: 'intermediate', desc: 'JavaScript 服务端运行时' },
	{ id: 'framework-principle', name: '框架原理', x: 950, y: 100, class: 'senior', desc: '前端框架底层原理' },
	{ id: 'performance', name: '性能优化', x: 1050, y: 100, class: 'senior', desc: '性能优化技术' },

	// 第三层 - 认证技能
	{ id: 'git', name: 'git基础', x: 300, y: 200, class: 'junior', desc: '版本控制基础' },
	{ id: 'intermediate-cert', name: '模块化、打包工具', x: 650, y: 350, class: 'senior', desc: '现代打包与构建' },
	{ id: 'typescript', name: 'TypeScript', x: 1000, y: 200, class: 'senior', desc: '类型化的 JavaScript' },

	// 第四层 - 认证
	{ id: 'junior-cert', name: '浏览器开发者工具', x: 300, y: 350, class: 'junior', desc: '调试与排错' },
	{ id: 'senior-cert', name: '自动化测试', x: 1000, y: 350, class: 'senior', desc: '端到端与单元测试' },

	// 根节点
	{ id: 'frontend', name: '前端', x: 600, y: 500, class: 'root', desc: '前端开发技能树根节点' }
]

// 连接线
const connections = [
	// 初级路径
	{ from: 'html', to: 'css', type: 'vertical' },
	{ from: 'css', to: 'git', type: 'diagonal', angle: 45 },
	{ from: 'js', to: 'git', type: 'diagonal', angle: -45 },
	{ from: 'git', to: 'junior-cert', type: 'vertical' },
	{ from: 'junior-cert', to: 'frontend', type: 'diagonal', angle: 45 },

	// 中级路径
	{ from: 'vue', to: 'vue-router', type: 'vertical' },
	{ from: 'pinia', to: 'nodejs', type: 'diagonal', angle: -45 },
	{ from: 'vue-router', to: 'nodejs', type: 'diagonal', angle: 45 },
	{ from: 'nodejs', to: 'intermediate-cert', type: 'vertical' },
	{ from: 'intermediate-cert', to: 'frontend', type: 'diagonal', angle: -45 },

	// 高级路径
	{ from: 'framework-principle', to: 'typescript', type: 'diagonal', angle: 45 },
	{ from: 'performance', to: 'typescript', type: 'diagonal', angle: -45 },
	{ from: 'typescript', to: 'senior-cert', type: 'vertical' },
	{ from: 'senior-cert', to: 'frontend', type: 'diagonal', angle: -45 }
]

// 计算属性
const professionName = computed(() => {
	const profession = professions.value.find(p => p.value === selectedProfession.value)
	return profession?.label || '未选择方向'
})

const skillsTotal = computed(() => skillTreeData.length)
const unlockedCount = computed(() => skillTreeData.filter(n => unlockedIds.has(n.id)).length)
const overallProgress = computed(() => Math.round((unlockedCount.value / (skillsTotal.value || 1)) * 100))

// 生命周期：初始化打卡并绘制技能树
onMounted(async () => {
	// 先获取职业方向数据
	await fetchDirections()
	
	// 再加载用户扩展数据（包含学习方向）
	await loadUserCheckinData()

	// 最后创建技能树
	createSkillTree()
})

// 加载用户打卡数据和学习方向
async function loadUserCheckinData() {
	try {
		console.log('正在加载用户扩展信息...')
		const response = await getCurrentUserExtend()
		console.log('用户扩展信息响应：', response)
		
		if (response && response.code === 200 && response.data) {
			const userExtend = response.data
			checkinCount.value = userExtend.checkinCount || 0
			
			// 处理最后打卡日期
			if (userExtend.lastCheckinDate) {
				// 格式化日期显示
				const lastDate = new Date(userExtend.lastCheckinDate)
				lastCheckinDate.value = lastDate.toISOString().slice(0, 10)
				// 检查今天是否已经打卡
				const today = new Date().toISOString().slice(0, 10)
				todayCheckedIn.value = lastCheckinDate.value === today
			} else {
				lastCheckinDate.value = ''
				todayCheckedIn.value = false
			}
			
			// 读取用户的学习方向
			if (userExtend.learningDirection) {
				console.log('用户当前学习方向：', userExtend.learningDirection)
				// 根据学习方向名称查找对应的value
				const direction = professions.value.find(p => p.label === userExtend.learningDirection)
				if (direction) {
					selectedProfession.value = direction.value
				} else {
					// 如果找不到匹配的方向，根据名称推断value
					const directionMap = {
						'前端工程师': 'frontend',
						'后端工程师': 'backend',
						'数据分析师': 'data'
					}
					selectedProfession.value = directionMap[userExtend.learningDirection] || 'frontend'
				}
			} else {
				console.log('用户未设置学习方向，使用默认值')
				selectedProfession.value = 'frontend'
			}
			
			console.log('用户数据加载完成：', {
				checkinCount: checkinCount.value,
				lastCheckinDate: lastCheckinDate.value,
				todayCheckedIn: todayCheckedIn.value,
				learningDirection: userExtend.learningDirection,
				selectedProfession: selectedProfession.value
			})
		} else {
			console.warn('获取用户扩展信息失败，使用默认数据')
			// 使用默认值
			checkinCount.value = 0
			lastCheckinDate.value = ''
			todayCheckedIn.value = false
			selectedProfession.value = 'frontend'
		}
	} catch (error) {
		console.error('加载用户扩展信息失败：', error)
		ElMessage.warning('加载用户数据失败，请刷新页面重试')
		// 使用默认值
		checkinCount.value = 0
		lastCheckinDate.value = ''
		todayCheckedIn.value = false
		selectedProfession.value = 'frontend'
	}
}

// 方法
async function toggleDailyCheckIn() {
	if (todayCheckedIn.value) {
		return ElMessage.info('今日已打卡！')
	}
	
	try {
		console.log('正在执行打卡...')
		const response = await doCheckin()
		console.log('打卡响应：', response)
		
		if (response && response.code === 200) {
			// 打卡成功，重新加载用户数据以获取最新状态
			await loadUserCheckinData()
			
			ElMessage.success(`打卡成功！已累计 ${checkinCount.value} 天`)
		} else {
			// 打卡失败
			const message = response?.msg || '打卡失败'
			ElMessage.warning(message)
		}
	} catch (error) {
		console.error('打卡失败：', error)
		ElMessage.error('打卡失败，请稍后重试')
	}
}

async function confirmProfessionChange() {
	if (!pendingProfession.value) return (showProfessionDialog.value = false)
	
	try {
		// 查找选中的职业方向
		const selectedDirection = professions.value.find(p => p.id === pendingProfession.value || p.value === pendingProfession.value)
		if (!selectedDirection) {
			ElMessage.error('选择的学习方向无效！')
			return
		}
		
		console.log('正在更新学习方向：', selectedDirection.label)
		
		// 调用API更新学习方向到数据库
		const response = await updateLearningDirection(selectedDirection.label)
		console.log('更新学习方向响应：', response)
		
		if (response && response.code === 200) {
			// 更新成功后，更新前端状态
			selectedProfession.value = selectedDirection.value
			showProfessionDialog.value = false
			ElMessage.success('学习方向已更新为：' + selectedDirection.label)
			
			// 重新获取用户扩展信息以确保数据同步
			await loadUserCheckinData()
		} else {
			const message = response?.msg || '更新学习方向失败'
			ElMessage.error(message)
		}
	} catch (error) {
		console.error('更新学习方向失败：', error)
		ElMessage.error('更新学习方向失败，请稍后重试')
	}
}

function getSkillStatus(skill) {
	if (!skill) return 'locked'
	if (skill.certified) return 'certified'
	if (skill.passed) return 'passed'
	return 'learning'
}
function getSkillStatusType(skill) {
	const s = getSkillStatus(skill)
	if (s === 'locked') return 'info'
	if (s === 'learning') return 'primary'
	if (s === 'certified') return 'warning'
	if (s === 'passed') return 'success'
	return 'info'
}
function getSkillStatusText(skill) {
	const s = getSkillStatus(skill)
	if (s === 'locked') return '未解锁'
	if (s === 'learning') return '学习中'
	if (s === 'certified') return '已认证'
	if (s === 'passed') return '已通过'
	return ''
}

function openCourseDialog(skill) {
	selectedCourse.value = { name: skill.name, description: skill.desc }
	courseChapters.value = generateCourseChapters(selectedCourse.value)
	loadCourseProgress()
	courseDialogVisible.value = true
}

function generateCourseChapters(course) {
	return [
		{ title: `${course.name} 基础`, brief: '入门与环境准备', src: '' },
		{ title: `${course.name} 进阶`, brief: '核心知识与最佳实践', src: '' },
		{ title: `${course.name} 实战`, brief: '综合实战演练', src: '' }
	]
}

function loadCourseProgress() {
	const key = `course_progress_${selectedCourse.value?.name || ''}`
	try {
		const raw = localStorage.getItem(key)
		chapterDone.value = raw ? JSON.parse(raw) : {}
	} catch {
		chapterDone.value = {}
	}
}
function isChapterDone(index) {
	return !!(chapterDone.value && chapterDone.value[index])
}
function goToChapter(index) {
	// 示例：仅做完成标记
	chapterDone.value[index] = true
	const key = `course_progress_${selectedCourse.value?.name || ''}`
	localStorage.setItem(key, JSON.stringify(chapterDone.value))
	ElMessage.success(`已学习：第 ${index + 1} 章`)
}

function openChallengeList() {
	if (!selectedSkill.value) return (challengeListVisible.value = true)
	challengeListVisible.value = true
}
function goChallenge(q) {
	ElMessage.success(`即将进入挑战：${q.title}`)
}

function resetTree() {
	createSkillTree()
}

// 创建技能树（参考原型 DOM 实现）
function createSkillTree() {
	const container = document.getElementById('skillTree')
	if (!container) return
	// 清空
	container.innerHTML = ''

		// 计算整体居中偏移
		const xs = skillTreeData.map(n => n.x)
		const ys = skillTreeData.map(n => n.y)
		const minX = Math.min(...xs)
		const maxX = Math.max(...xs)
		const minY = Math.min(...ys)
		const groupWidth = (maxX - minX) + 80 // + node width
		const offsetX = Math.max(0, (container.clientWidth - groupWidth) / 2 - minX)
		const offsetY = 20 - minY

		// 连接线
		connections.forEach((conn) => {
		const fromNode = skillTreeData.find((n) => n.id === conn.from)
		const toNode = skillTreeData.find((n) => n.id === conn.to)
		if (!fromNode || !toNode) return

			const x1 = fromNode.x + offsetX + 40 // 节点中心 x
			const y1 = fromNode.y + offsetY + 40 // 节点中心 y
			const x2 = toNode.x + offsetX + 40
			const y2 = toNode.y + offsetY + 40
		const dx = x2 - x1
		const dy = y2 - y1
		const length = Math.sqrt(dx * dx + dy * dy)
		const angle = (Math.atan2(dy, dx) * 180) / Math.PI

		const line = document.createElement('div')
		line.className = 'connection-line'
		line.style.left = `${x1}px`
		line.style.top = `${y1}px`
		line.style.width = `${length}px`
		line.style.transform = `rotate(${angle}deg)`
		container.appendChild(line)
	})

		// 节点
		skillTreeData.forEach((node) => {
		const nodeEl = document.createElement('div')
		nodeEl.className = `skill-node ${node.class}`
			nodeEl.style.left = (node.x + offsetX) + 'px'
			nodeEl.style.top = (node.y + offsetY) + 'px'
		nodeEl.textContent = node.name
		nodeEl.dataset.nodeId = node.id
		nodeEl.addEventListener('click', () => {
			nodeEl.classList.add('animate')
			setTimeout(() => nodeEl.classList.remove('animate'), 300)
			selectedSkill.value = node
		})
		nodeEl.addEventListener('mouseenter', function () {
			this.style.zIndex = '20'
		})
		nodeEl.addEventListener('mouseleave', function () {
			this.style.zIndex = '5'
		})
		container.appendChild(nodeEl)
	})
}
</script>

<style>
/* 页面容器样式 - 与首页保持一致 */
.skill-tree-container {
	max-width: 1280px;
	margin: 0 auto;
	padding: 24px 20px;
	background: #f7fafc;
}

/* 头部布局样式 */
.st-header-layout {
	display: flex;
	align-items: flex-start;
	justify-content: space-between;
	gap: 24px;
}

.st-left-content {
	flex: 1;
	min-width: 0;
}

.st-punch-container {
	width: 288px;
	flex-shrink: 0;
}

@media (max-width: 768px) {
	.st-header-layout {
		flex-direction: column;
		gap: 16px;
	}
	
	.st-punch-container {
		width: 100%;
	}
}

/* 技能树样式 - 来自原型 */
.skill-tree {
	position: relative;
	width: 100%;
	height: 600px;
	margin: 0 auto;
}

.skill-node {
	position: absolute;
	width: 80px;
	height: 80px;
	border-radius: 50%;
	display: flex;
	align-items: center;
	justify-content: center;
	cursor: pointer;
	transition: all 0.3s ease;
	font-weight: 600;
	font-size: 12px;
	text-align: center;
	box-shadow: 0 4px 12px rgba(0, 0, 0, 0.15);
	border: 2px solid transparent;
	user-select: none;
	z-index: 5;
}

.skill-node:hover {
	transform: scale(1.1);
	box-shadow: 0 6px 20px rgba(0, 0, 0, 0.2);
	z-index: 10;
}

.skill-node:active {
	transform: scale(0.95);
}

/* 节点颜色 */
.junior {
	background: #ffff00;
	color: #000000;
	border-color: #e6e600;
}

.vue-green {
	background: #00ff00;
	color: #000000;
	border-color: #00cc00;
}

.intermediate {
	background: #87ceeb;
	color: #000000;
	border-color: #5f9ea0;
}

.senior {
	background: #d3d3d3;
	color: #000000;
	border-color: #a9a9a9;
}

.root {
	background: #000000;
	color: #ffffff;
	border-color: #333333;
	font-size: 14px;
	font-weight: bold;
}

/* 连接线 */
.connection-line {
	position: absolute;
	background: #666666;
	z-index: 0;
	height: 2px;
	transform-origin: 0 50%;
}

/* 动画效果 */
.skill-node.animate {
	animation: pulse 0.6s ease-in-out;
}

@keyframes pulse {
	0% {
		transform: scale(1);
	}
	50% {
		transform: scale(1.2);
	}
	100% {
		transform: scale(1);
	}
}

/* 顶部卡片（学习方向 + 打卡）样式，严格贴合原型 */
.st-header-card .st-label { color: #6b7280; font-size: 16px; display: flex; align-items: center; gap: 8px; margin-bottom: 35px;margin-top: 10px; }
.st-header-card .st-label-strong { color: #111827; font-weight: 600; }
.st-header-card .st-title { font-size: 30px; font-weight: 700; margin: 0 0 16px; color: #111827; }
.st-header-card .st-progress-label { font-size: 16px; color: #6b7280; margin-bottom: 10px; }
.st-header-card .st-progress { margin-top: 10px;  margin-bottom: 10px;}
.st-header-card .st-progress .percent { color: #6b7280; font-size: 14px; width: 40px; text-align: right; font-weight: 600;margin-top: 6px; }

/* 卡片样式 - 参考首页，去掉阴影边框 */
.st-header-card {
	box-shadow: 0 6px 20px rgba(0,0,0,0.04) !important;
	border-radius: 8px !important;
	border: none !important;
	margin-bottom: 24px !important;
}

.skill-tree-card {
	box-shadow: 0 6px 20px rgba(0,0,0,0.04) !important;
	border-radius: 8px !important;
	border: none !important;
	margin-bottom: 24px !important;
}

.skill-detail-card {
	box-shadow: 0 6px 20px rgba(0,0,0,0.04) !important;
	border-radius: 8px !important;
	border: none !important;
}

.st-punch-card { 
	background: linear-gradient(135deg, #a8b8f0 0%, #c4a8d8 100%);
	border: none !important; 
	box-shadow: 0 6px 20px rgba(168, 184, 240, 0.2) !important; 
	border-radius: 12px; 
	padding: 20px; 
}
.st-punch-card .punch-head { display: flex; justify-content: space-between; font-size: 13px; color: rgba(255,255,255,0.9); margin-bottom: 10px; }
.st-punch-card .punch-sub { font-size: 12px; color: rgba(255,255,255,0.8); margin-bottom: 20px; }
.st-punch-card .punch-row { display: flex; justify-content: space-between; align-items: center; margin-top: 0; margin-bottom: 8px; }
.st-punch-card .count { font-size: 32px; color: #ffffff; font-weight: 700; line-height: 1; text-shadow: 0 2px 4px rgba(0,0,0,0.1); }
.st-punch-card .unit { font-size: 14px; margin-left: 4px; color: #ffffff; }
.st-punch-card .punch-last { margin-top: 20px; font-size: 12px; color: rgba(255,255,255,0.8); }

/* 学习方向选择弹窗样式 */
.profession-dialog :deep(.el-dialog__body) {
  padding: 20px 30px;
}

.profession-grid {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 16px;
  padding: 0;
}

.profession-card {
  display: flex;
  flex-direction: column;
  align-items: center;
  padding: 24px 20px;
  border: 1px solid #e8e8e8;
  border-radius: 8px;
  cursor: pointer;
  transition: all 0.2s ease;
  background: #ffffff;
  text-align: center;
  min-height: 220px;
  position: relative;
}

.profession-card:hover {
  border-color: #1890ff;
  box-shadow: 0 2px 8px rgba(24, 144, 255, 0.15);
}

.profession-card.selected {
  border-color: #1890ff;
  box-shadow: 0 2px 8px rgba(24, 144, 255, 0.25);
}

.profession-icon {
  display: flex;
  align-items: center;
  justify-content: center;
  width: 64px;
  height: 64px;
  border-radius: 50%;
  margin-bottom: 16px;
}

.profession-icon-svg {
  font-size: 24px;
  line-height: 1;
}

.profession-content {
  flex: 1;
  display: flex;
  flex-direction: column;
  justify-content: center;
}

.profession-title {
  font-size: 16px;
  font-weight: 500;
  color: #262626;
  margin: 0 0 8px 0;
  line-height: 1.4;
}

.profession-desc {
  font-size: 13px;
  color: #8c8c8c;
  line-height: 1.5;
  margin: 0;
}

.dialog-footer {
  display: flex;
  justify-content: flex-end;
  gap: 12px;
  padding-top: 20px;
}

.loading-text, .empty-text {
  grid-column: 1 / -1;
  text-align: center;
  color: #909399;
  font-size: 16px;
  padding: 60px 20px;
}

@media (max-width: 768px) {
  .profession-grid {
    grid-template-columns: 1fr;
    gap: 16px;
  }
  
  .profession-card {
    min-height: auto;
    padding: 24px 20px;
  }
  
  .profession-icon {
    width: 60px;
    height: 60px;
    margin-bottom: 16px;
  }
  
  .icon-circle {
    width: 45px;
    height: 45px;
  }
  
  .icon-emoji {
    font-size: 24px;
  }
}

</style>

