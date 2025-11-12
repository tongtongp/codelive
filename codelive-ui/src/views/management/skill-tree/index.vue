<template>
		<div class="skill-tree-container">
		<!-- 选择学习方向 - 三个一行布局 -->
		<el-card shadow="never" class="mb-6 direction-selection-card">
			<div class="direction-header">
				<h2 class="direction-title">选择学习方向</h2>
			</div>
			
			<!-- 学习方向网格布局 -->
			<div class="direction-grid">
				<!-- 显示所有学习方向 -->
				<div v-for="profession in professions" :key="profession.id"
					 class="direction-card" 
					 :class="{ 'selected': selectedProfession.value === profession.value }"
					 @click="selectDirection(profession.value)">
					<div class="direction-icon" :class="profession.iconClass">
						<i class="icon">{{ profession.icon }}</i>
					</div>
					<h3 class="direction-name">{{ profession.label }}</h3>
					<p class="direction-desc">{{ profession.desc }}</p>
				</div>
				
				<!-- 添加新方向卡片 -->
				<div class="add-direction-card" @click="openAddDirectionDialog">
					<div class="add-icon">
						<i class="plus-icon">+</i>
					</div>
					<h3 class="add-text">添加学习方向</h3>
				</div>
			</div>
			
			<!-- 管理学习方向按钮 -->
			<div class="direction-management-section">
				<el-button type="primary" @click="goToDirectionManagement" class="manage-direction-btn">
					<i class="el-icon-setting"></i>
					管理学习方向
				</el-button>
			</div>
		</el-card>

		<!-- 添加方向弹窗 -->
		<el-dialog v-model="addDirectionDialog" title="添加新的学习方向" width="500px">
			<el-form ref="addDirectionRef" :model="newDirection" :rules="directionRules" label-width="80px">
				<el-form-item label="方向名称" prop="name">
					<el-input v-model="newDirection.name" placeholder="请输入学习方向名称" />
				</el-form-item>
				<el-form-item label="方向描述" prop="description">
					<el-input v-model="newDirection.description" type="textarea" 
							  placeholder="请输入学习方向的详细描述" :rows="3" />
				</el-form-item>
			</el-form>
			<template #footer>
				<div class="dialog-footer">
					<el-button @click="addDirectionDialog = false">取消</el-button>
					<el-button type="primary" @click="confirmAddDirection">确认添加</el-button>
				</div>
			</template>
		</el-dialog>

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
			<el-card shadow="never" class="skill-tree-card skill-tree-section">
			<template #header>
					<div class="flex items-center justify-between">
						<div class="font-semibold text-lg">{{ professionName }}技能树管理</div>
						<div class="flex items-center gap-3">
							<span class="text-sm text-gray-500">技能节点：{{ unlockedCount }} / {{ skillsTotal }}</span>
							<div style="width: 100px">
								<el-progress :percentage="overallProgress" :stroke-width="6"/>
							</div>
							<el-button size="small" @click="resetTree">重置布局</el-button>
							<el-button size="small" type="primary" @click="openChallengeList">管理操作</el-button>
						</div>
					</div>
			</template>

			<div class="skill-tree-background">
				<!-- SVG 连接线 -->
				<svg class="connection-lines" width="100%" height="100%">
					<!-- 动态绘制连接线 - 左移下移调整 -->
					<line v-for="(connection, index) in connections" :key="index"
						  :x1="editableNodes[connection.from].x + 60"
						  :y1="editableNodes[connection.from].y + 60"
						  :x2="editableNodes[connection.to].x + 60"
						  :y2="editableNodes[connection.to].y + 60"
						  stroke="#666"
						  stroke-width="2"
						  class="skill-connection" />
				</svg>
				
				<!-- 技能节点 -->
				<div class="editable-nodes">
					<div v-for="(node, index) in editableNodes" :key="index" 
						 class="skill-icon" 
						 :class="{ 
							 'filled': node.skill,
							 'basic': node.category === 'basic',
							 'framework': node.category === 'framework',
							 'backend': node.category === 'backend',
							 'advanced': node.category === 'advanced',
							 'senior': node.category === 'senior',
							 'cert': node.category === 'cert',
							 'root': node.category === 'root'
						 }" 
						 :style="{ left: node.x + 'px', top: node.y + 'px' }"
						 @click="handleNodeClick(node, index)">
						<span v-if="node.skill">{{ node.skill.name }}</span>
						<span v-else class="empty-content">+</span>
					</div>
				</div>
			</div>

			<!-- 技能详情 -->
			<div class="mt-6" v-if="selectedSkill">
				<el-card shadow="never" class="skill-detail-card">
					<template #header>
						<div class="flex items-center justify-between">
							<div class="flex items-center gap-3">
								<span class="font-semibold text-base">{{ selectedSkill.name }} 技能管理</span>
								<el-tag type="success">已添加</el-tag>
							</div>
							<div class="space-x-2">
								<el-button size="small" type="primary" @click="openCourseDialog(selectedSkill)">编辑技能</el-button>
								<el-button size="small" type="danger" @click="confirmRemoveSkill">移除技能</el-button>
								<el-button size="small" @click="openChallengeList">配置挑战</el-button>
							</div>
						</div>
					</template>
					<div class="text-gray-600 text-sm">{{ selectedSkill.desc || '该技能暂无详细描述' }}</div>
				</el-card>
			</div>
		</el-card>

		<!-- 技能编辑弹窗 -->
		<el-dialog v-model="courseDialogVisible" :title="'编辑技能 - ' + (selectedCourse?.name || '')" width="600px">
			<div v-if="selectedCourse">
				<div class="mb-4 p-4 bg-blue-50 rounded-lg">
					<h4 class="font-semibold text-blue-800 mb-2">技能信息</h4>
					<p class="text-sm text-blue-700">{{ selectedCourse.description || '管理该技能的相关设置和内容配置' }}</p>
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

		<!-- 管理操作弹窗 -->
		<el-dialog v-model="challengeListVisible" title="技能树管理操作" width="600px">
			<div class="space-y-3">
				<div v-for="q in challengePool" :key="q.id" class="p-4 border rounded-lg flex items-center justify-between hover:bg-gray-50">
					<div>
						<div class="font-medium">{{ q.title }}</div>
						<div class="text-xs text-gray-500">{{ q.brief }}</div>
					</div>
					<el-button size="small" type="primary" @click="goChallenge(q)">管理配置</el-button>
				</div>
			</div>
		</el-dialog>

		<!-- 技能选择对话框 -->
		<el-dialog v-model="skillSelectDialog" title="选择技能" width="500px">
			<div class="skill-select-grid">
				<div v-for="skill in availableSkills" :key="skill.id" 
					 class="skill-option" 
					 @click="selectSkill(skill)">
					<div class="skill-name">{{ skill.name }}</div>
					<div class="skill-desc">{{ skill.desc }}</div>
				</div>
			</div>
		</el-dialog>
	</div>
</template>

<script setup>
import { ref, computed, onMounted, nextTick } from 'vue'
import { ElMessage } from 'element-plus'
import { useRouter } from 'vue-router'
import { listDirection, addDirection } from '@/api/challenge/direction'
import { getCurrentUserExtend, doCheckin, updateLearningDirection } from '@/api/students/extend'

// 路由
const router = useRouter()

// 获取职业方向列表
async function fetchDirections() {
	try {
		loadingDirections.value = true
		
		const response = await listDirection({
			pageNum: 1,
			pageSize: 20
		})
		
		if (response && response.code === 200 && response.rows && response.rows.length > 0) {
			// 将后端数据转换为前端格式
			const newProfessions = response.rows.map(direction => {
				// 根据建表语句，字段名是name而不是directionName
				const directionName = direction.name || '未知方向'
				const config = directionConfig[directionName] || directionConfig.default
				
				// 创建正确的value映射
				const valueMapping = {
					'前端工程师': 'frontend',
					'后端工程师': 'backend', 
					'数据分析师': 'data',
					'全栈工程师': 'fullstack',
					'移动开发': 'mobile',
					'AI工程师': 'ai'
				}
				
				return {
					id: direction.id,
					label: directionName,
					value: valueMapping[directionName] || `direction_${direction.id}`, // 使用映射或生成唯一值
					desc: direction.description || '暂无描述',
					icon: config.icon,
					color: config.color,
					iconClass: getDirectionIconClass(directionName) // 添加样式类
				}
			})
			
			// 强制更新响应式数据
			professions.value = [...newProfessions]
			console.log('获取到的方向数据:', professions.value.map(p => ({ label: p.label, value: p.value })))
			
			// 如果还没有选中方向，自动选择第一个
			if (!selectedProfession.value && professions.value.length > 0) {
				console.log('自动选择第一个方向:', professions.value[0].value, '名称:', professions.value[0].label)
				selectedProfession.value = professions.value[0].value
				console.log('初始化后selectedProfession.value:', selectedProfession.value)
			}
			
			// 使用nextTick确保UI更新
			await nextTick()
			
			return true // 表示成功获取数据
		} else {
			throw new Error('API返回数据格式不正确')
		}
	} catch (error) {
		ElMessage.warning('无法获取职业方向数据，使用默认数据')
		
		// 如果API失败，使用默认数据
		professions.value = [
			{ 
				id: 1,
				label: '前端工程师', 
				value: 'frontend', 
				desc: '专注于用户界面开发，掌握HTML、CSS、JavaScript及现代框架技术',
				icon: '💻', 
				color: '#c1e1c1',
				iconClass: 'frontend-icon'
			},
			{ 
				id: 2,
				label: '后端工程师', 
				value: 'backend', 
				desc: '构建服务端应用，处理数据库、API设计和系统架构',
				icon: '⚙️', 
				color: '#f8eab6',
				iconClass: 'backend-icon'
			},
			{ 
				id: 3,
				label: '数据分析师', 
				value: 'data', 
				desc: '分析数据趋势，制作可视化图表，为业务决策提供数据支持',
				icon: '📊', 
				color: '#b6dee5',
				iconClass: 'data-icon'
			}
		]
		
		// 如果还没有选中方向，自动选择第一个
		if (!selectedProfession.value && professions.value.length > 0) {
			console.log('默认数据：自动选择第一个方向:', professions.value[0].value)
			selectedProfession.value = professions.value[0].value
			console.log('默认数据：初始化后selectedProfession.value:', selectedProfession.value)
		}
		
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
	'全栈工程师': { icon: '🔧', color: '#e6b3ff' },
	'移动开发': { icon: '📱', color: '#ffb3d9' },
	'AI工程师': { icon: '🤖', color: '#b3d9ff' },
	'default': { icon: '🎯', color: '#c7d0ea' }
}

// 获取方向图标样式类
function getDirectionIconClass(directionName) {
	const classMap = {
		'前端工程师': 'frontend-icon',
		'后端工程师': 'backend-icon',
		'数据分析师': 'data-icon',
		'全栈工程师': 'fullstack-icon',
		'移动开发': 'mobile-icon',
		'AI工程师': 'ai-icon'
	}
	return classMap[directionName] || 'default-icon'
}

// 基础状态
const selectedProfession = ref(null) // 初始化为null，没有选中任何方向
const showProfessionDialog = ref(false)
const pendingProfession = ref(null)

// 添加方向相关状态
const addDirectionDialog = ref(false)
const addDirectionRef = ref()
const newDirection = ref({
	name: '',
	description: ''
})

// 添加方向的表单验证规则
const directionRules = {
	name: [
		{ required: true, message: '方向名称不能为空', trigger: 'blur' },
		{ min: 2, max: 50, message: '方向名称长度应在2到50个字符之间', trigger: 'blur' }
	],
	description: [
		{ required: true, message: '方向描述不能为空', trigger: 'blur' },
		{ min: 5, max: 200, message: '方向描述长度应在5到200个字符之间', trigger: 'blur' }
	]
}

// 选择职业方向
function selectProfession(profession) {
	pendingProfession.value = profession.id
}

// 打开方向选择弹窗
function openProfessionDialog() {
	showProfessionDialog.value = true
	// 如果professions为空，才重新获取数据
	if (professions.value.length === 0) {
		fetchDirections()
	}
}

// 跳转到方向管理页面
function goToDirectionManagement() {
	window.location.href = 'http://localhost/challenge/direction'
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

// 技能树节点数据 - 按照附件图片的树状结构
const editableNodes = ref([
	// 顶层技能 (第一行) - 向右下移动调整居中
	{ x: 220, y: 120, skill: { id: 'css', name: 'CSS' }, level: 1, category: 'basic' },
	{ x: 350, y: 120, skill: { id: 'js', name: 'JS' }, level: 1, category: 'basic' },
	{ x: 520, y: 120, skill: null, level: 1, category: 'advanced' }, // 调试式
	{ x: 650, y: 120, skill: { id: 'dom', name: '虚拟DOM' }, level: 1, category: 'advanced' },
	{ x: 820, y: 120, skill: { id: 'arch', name: '框架原理' }, level: 1, category: 'senior' },
	{ x: 950, y: 120, skill: { id: 'perf', name: '性能优化' }, level: 1, category: 'senior' },
	
	// 第二层技能 (有连接线) - 向右下移动调整居中
	{ x: 120, y: 220, skill: null, level: 2, category: 'basic' }, // 空节点
	{ x: 250, y: 220, skill: { id: 'git', name: 'git基础' }, level: 2, category: 'basic' },
	{ x: 420, y: 220, skill: { id: 'vue', name: 'Vue Router' }, level: 2, category: 'framework' },
	{ x: 550, y: 220, skill: { id: 'nodejs', name: 'node.js' }, level: 2, category: 'backend' },
	{ x: 720, y: 220, skill: { id: 'pinia', name: 'Pinia' }, level: 2, category: 'framework' },
	{ x: 890, y: 220, skill: { id: 'ts', name: 'TypeScript' }, level: 2, category: 'senior' },
	
	// 认证层 (第三行) - 向右下移动调整居中
	{ x: 220, y: 320, skill: { id: 'junior', name: '初级认证' }, level: 3, category: 'cert' },
	{ x: 490, y: 320, skill: { id: 'middle', name: '中级认证' }, level: 3, category: 'cert' },
	{ x: 820, y: 320, skill: { id: 'senior', name: '高级认证' }, level: 3, category: 'cert' },
	
	// 根节点 (底部) - 向右下移动调整居中
	{ x: 520, y: 420, skill: { id: 'frontend', name: '前端' }, level: 4, category: 'root' }
])

// 连接线配置 - 定义节点之间的连接关系
const connections = ref([
	// 第一层到第二层的连接
	{ from: 0, to: 7 }, // CSS -> Vue Router
	{ from: 1, to: 7 }, // JS -> Vue Router  
	{ from: 2, to: 9 }, // 调试式 -> node.js
	{ from: 3, to: 9 }, // 虚拟DOM -> node.js
	{ from: 4, to: 11 }, // 框架原理 -> TypeScript
	{ from: 5, to: 11 }, // 性能优化 -> TypeScript
	
	// 第二层到认证层的连接
	{ from: 6, to: 12 }, // 空节点 -> 初级认证
	{ from: 7, to: 12 }, // git基础 -> 初级认证
	{ from: 8, to: 13 }, // Vue Router -> 中级认证
	{ from: 9, to: 13 }, // node.js -> 中级认证
	{ from: 10, to: 14 }, // Pinia -> 高级认证
	{ from: 11, to: 14 }, // TypeScript -> 高级认证
	
	// 认证层到根节点的连接
	{ from: 12, to: 15 }, // 初级认证 -> 前端
	{ from: 13, to: 15 }, // 中级认证 -> 前端
	{ from: 14, to: 15 }  // 高级认证 -> 前端
])

// 技能库 - 可供选择的技能
const availableSkills = ref([
	{ id: 'css', name: 'CSS', desc: '样式表语言' },
	{ id: 'js', name: 'JavaScript', desc: '编程语言' },
	{ id: 'debug', name: '调试式', desc: '代码调试技能' },
	{ id: 'dom', name: '虚拟DOM', desc: '虚拟DOM概念' },
	{ id: 'arch', name: '框架原理', desc: '前端框架原理' },
	{ id: 'perf', name: '性能优化', desc: '性能优化技术' },
	{ id: 'git', name: 'git基础', desc: '版本控制基础' },
	{ id: 'vue', name: 'Vue Router', desc: 'Vue路由管理' },
	{ id: 'nodejs', name: 'node.js', desc: '服务端运行时' },
	{ id: 'pinia', name: 'Pinia', desc: '状态管理' },
	{ id: 'ts', name: 'TypeScript', desc: '类型化JavaScript' },
	{ id: 'junior', name: '初级认证', desc: '前端初级认证' },
	{ id: 'middle', name: '中级认证', desc: '前端中级认证' },
	{ id: 'senior', name: '高级认证', desc: '前端高级认证' },
	{ id: 'frontend', name: '前端', desc: '前端开发根节点' }
])

// 技能选择对话框
const skillSelectDialog = ref(false)
const currentNodeIndex = ref(-1)



// 计算属性
const professionName = computed(() => {
	console.log('计算professionName - selectedProfession.value:', selectedProfession.value)
	const profession = professions.value.find(p => p.value === selectedProfession.value)
	console.log('计算professionName - 找到的profession:', profession)
	const name = profession?.label || '未选择方向'
	console.log('计算professionName - 最终名称:', name)
	return name
})

// 获取要显示在卡片中的方向 - 保持向后兼容
const displayedProfessions = computed(() => {
	return professions.value
})

const skillsTotal = computed(() => editableNodes.value.length)
const unlockedCount = computed(() => editableNodes.value.filter(n => n.skill).length)
const overallProgress = computed(() => Math.round((unlockedCount.value / (skillsTotal.value || 1)) * 100))

// 生命周期：初始化打卡数据
onMounted(async () => {
	// 先获取职业方向数据
	await fetchDirections()
	
	// 再加载用户扩展数据（包含学习方向）
	await loadUserCheckinData()
})

// 加载用户打卡数据和学习方向
async function loadUserCheckinData() {
	try {
		const response = await getCurrentUserExtend()
		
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
					// 让系统自动选择第一个方向，不强制设置
					// selectedProfession 会在 fetchDirections 中自动初始化
				}
			}
		} else {
			// 使用默认值
			checkinCount.value = 0
			lastCheckinDate.value = ''
			todayCheckedIn.value = false
			// selectedProfession 会在 fetchDirections 中自动初始化
		}
	} catch (error) {
		ElMessage.warning('加载用户数据失败，请刷新页面重试')
		// 使用默认值
		checkinCount.value = 0
		lastCheckinDate.value = ''
		todayCheckedIn.value = false
		// selectedProfession 会在 fetchDirections 中自动初始化
	}
}

// 方法
async function toggleDailyCheckIn() {
	if (todayCheckedIn.value) {
		return ElMessage.info('今日已打卡！')
	}
	
	try {
		const response = await doCheckin()
		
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
		
		// 调用API更新学习方向到数据库
		const response = await updateLearningDirection(selectedDirection.label)
		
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

// 处理节点点击事件
function handleNodeClick(node, index) {
	if (node.skill) {
		// 已有技能，选中该技能
		selectedSkill.value = node.skill
	} else {
		// 空节点，打开技能选择对话框
		currentNodeIndex.value = index
		skillSelectDialog.value = true
	}
}

// 选择技能
function selectSkill(skill) {
	if (currentNodeIndex.value >= 0) {
		editableNodes.value[currentNodeIndex.value].skill = { ...skill }
		skillSelectDialog.value = false
		currentNodeIndex.value = -1
		ElMessage.success(`已添加技能：${skill.name}`)
	}
}

// 确认移除技能
function confirmRemoveSkill() {
	if (!selectedSkill.value) return
	
	// 查找当前选中技能的节点索引
	const nodeIndex = editableNodes.value.findIndex(node => 
		node.skill && node.skill.id === selectedSkill.value.id
	)
	
	if (nodeIndex >= 0) {
		editableNodes.value[nodeIndex].skill = null
		selectedSkill.value = null
		ElMessage.success('已移除技能')
	}
}

// 选择学习方向
function selectDirection(direction) {
	console.log('点击选择方向:', direction)
	console.log('当前selectedProfession.value:', selectedProfession.value)
	console.log('所有可用方向:', professions.value.map(p => ({ label: p.label, value: p.value })))
	
	selectedProfession.value = direction
	console.log('更新后selectedProfession.value:', selectedProfession.value)
	
	const profession = professions.value.find(p => p.value === direction)
	console.log('找到的方向对象:', profession)
	const directionName = profession?.label || '未知方向'
	ElMessage.success(`已选择${directionName}方向`)
}

// 关闭页面
function closePage() {
	// 可以实现返回上一页或跳转到首页等功能
	router.push('/')
}

// 打开添加方向对话框
function openAddDirectionDialog() {
	// 重置表单数据
	newDirection.value = {
		name: '',
		description: ''
	}
	
	// 重置表单验证状态
	nextTick(() => {
		if (addDirectionRef.value) {
			addDirectionRef.value.resetFields()
		}
	})
	
	addDirectionDialog.value = true
}

// 确认添加新方向
async function confirmAddDirection() {
	// 验证表单
	try {
		await addDirectionRef.value.validate()
	} catch (error) {
		return // 验证失败，直接返回
	}
	
	try {
		// 调用API添加新的学习方向
		const response = await addDirection({
			name: newDirection.value.name.trim(),
			description: newDirection.value.description.trim()
		})
		
		if (response && response.code === 200) {
			ElMessage.success(`成功添加学习方向：${newDirection.value.name}`)
			addDirectionDialog.value = false
			
			// 重新获取方向列表以更新前端显示
			await fetchDirections()
		} else {
			const message = response?.msg || '添加学习方向失败'
			ElMessage.error(message)
		}
	} catch (error) {
		console.error('添加学习方向失败:', error)
		ElMessage.error('添加学习方向失败，请稍后重试')
	}
}

function resetTree() {
	// 重置所有节点
	editableNodes.value.forEach(node => {
		node.skill = null
	})
	selectedSkill.value = null
	ElMessage.success('已重置技能树')
}
</script>

<style>
/* 选择学习方向卡片样式 - 三个一行布局 */
.direction-selection-card {
	box-shadow: 0 6px 20px rgba(0,0,0,0.04) !important;
	border-radius: 8px !important;
	border: none !important;
}

.direction-header {
	display: flex;
	justify-content: space-between;
	align-items: center;
	margin-bottom: 20px;
}

.direction-title {
	font-size: 22px;
	font-weight: 600;
	margin: 0;
	color: #333;
}

.direction-options-row {
	display: grid;
	grid-template-columns: 1fr 1fr 1fr;
	gap: 20px;
}

/* 学习方向网格布局 */
.direction-grid {
	display: grid;
	grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
	gap: 20px;
	max-width: 100%;
}

.direction-card {
	padding: 20px;
	border: 2px solid #e8e8e8;
	border-radius: 12px;
	cursor: pointer;
	transition: all 0.3s ease;
	text-align: center;
	background: #ffffff;
	min-height: 180px;
	display: flex;
	flex-direction: column;
	justify-content: center;
}

.direction-card:hover {
	box-shadow: 0 4px 12px rgba(64, 158, 255, 0.15);
	transform: translateY(-2px);
}

.direction-card.selected {
	border-color: #409eff !important;
	background: rgba(64, 158, 255, 0.05);
	box-shadow: 0 4px 12px rgba(64, 158, 255, 0.2);
}

.direction-icon {
	width: 50px;
	height: 50px;
	margin: 0 auto 12px;
	border-radius: 50%;
	display: flex;
	align-items: center;
	justify-content: center;
}

.frontend-icon {
	background: linear-gradient(135deg, #c1e1c1 0%, #a8d8a8 100%);
}

.backend-icon {
	background: linear-gradient(135deg, #f8eab6 0%, #f4e096 100%);
}

.data-icon {
	background: linear-gradient(135deg, #b6dee5 0%, #9acbdc 100%);
}

.fullstack-icon {
	background: linear-gradient(135deg, #e6b3ff 0%, #d9a3f5 100%);
}

.mobile-icon {
	background: linear-gradient(135deg, #ffb3d9 0%, #ff9fcf 100%);
}

.ai-icon {
	background: linear-gradient(135deg, #b3d9ff 0%, #9fcfff 100%);
}

.default-icon {
	background: linear-gradient(135deg, #c7d0ea 0%, #b8c5d9 100%);
}

.direction-icon .icon {
	font-size: 20px;
}

.direction-name {
	font-size: 18px;
	font-weight: 600;
	margin: 0 0 8px 0;
	color: #333;
}

.direction-desc {
	font-size: 14px;
	color: #666;
	line-height: 1.5;
	margin: 0;
}

/* 添加方向卡片样式 */
.add-direction-card {
	padding: 20px;
	border: 2px dashed #d9d9d9;
	border-radius: 12px;
	cursor: pointer;
	transition: all 0.3s ease;
	text-align: center;
	background: #fafafa;
	min-height: 180px;
	display: flex;
	flex-direction: column;
	justify-content: center;
	align-items: center;
}

.add-direction-card:hover {
	border-color: #409eff;
	background: rgba(64, 158, 255, 0.05);
	transform: translateY(-2px);
}

.add-icon {
	width: 50px;
	height: 50px;
	margin: 0 auto 12px;
	border-radius: 50%;
	display: flex;
	align-items: center;
	justify-content: center;
	background: linear-gradient(135deg, #f0f0f0 0%, #e8e8e8 100%);
	border: 2px dashed #ccc;
}

.plus-icon {
	font-size: 24px;
	color: #999;
	font-weight: bold;
}

.add-text {
	font-size: 16px;
	font-weight: 500;
	margin: 0;
	color: #999;
}

.add-direction-card:hover .add-icon {
	background: linear-gradient(135deg, #409eff 0%, #3a8ee6 100%);
	border-color: #409eff;
}

.add-direction-card:hover .plus-icon,
.add-direction-card:hover .add-text {
	color: #409eff;
}

/* 管理学习方向按钮区域 */
.direction-management-section {
	margin-top: 24px;
	text-align: center;
}

.manage-direction-btn {
	padding: 12px 24px;
	font-size: 16px;
	border-radius: 8px;
	min-width: 140px;
}

/* 技能树区域间距 */
.skill-tree-section {
	margin-top: 32px !important;
}

/* 响应式设计 */
@media (max-width: 768px) {
	.direction-options-row {
		grid-template-columns: 1fr;
		gap: 16px;
	}
	
	.direction-grid {
		grid-template-columns: 1fr;
		gap: 16px;
	}
	
	.direction-management-section {
		margin-top: 20px;
	}
	
	.manage-direction-btn {
		padding: 10px 20px;
		font-size: 15px;
		min-width: 120px;
	}
}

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

/* 技能树背景容器 */
.skill-tree-background {
	position: relative;
	width: 100%;
	height: 650px;
	margin: 20px auto;
	background: linear-gradient(135deg, #f5f7fa 0%, #c3cfe2 100%);
	border-radius: 15px;
	overflow: visible;
	padding: 20px;
}

/* SVG 连接线容器 */
.connection-lines {
	position: absolute;
	top: 0;
	left: 0;
	z-index: 1;
	pointer-events: none;
}

/* 连接线样式 */
.skill-connection {
	transition: all 0.3s ease;
}

.skill-connection:hover {
	stroke: #409eff;
	stroke-width: 3;
}



/* 可编辑节点区域 */
.editable-nodes {
	position: relative;
	width: 100%;
	height: 100%;
}

/* 技能节点图标 */
.skill-icon {
	position: absolute;
	width: 80px;
	height: 80px;
	border-radius: 50%;
	display: flex;
	align-items: center;
	justify-content: center;
	cursor: pointer;
	transition: all 0.3s ease;
	font-size: 14px;
	font-weight: 600;
	text-align: center;
	user-select: none;
	z-index: 10;
	border: 3px solid;
	box-shadow: 0 4px 12px rgba(0,0,0,0.15);
}

/* 基础技能 - 黄色 */
.skill-icon.basic.filled {
	background: linear-gradient(135deg, #FFE135 0%, #F4D03F 100%);
	color: #2C3E50;
	border-color: #F1C40F;
}

/* 框架技能 - 绿色 */
.skill-icon.framework.filled {
	background: linear-gradient(135deg, #58D68D 0%, #27AE60 100%);
	color: #ffffff;
	border-color: #239B56;
}

/* 后端技能 - 蓝色 */
.skill-icon.backend.filled {
	background: linear-gradient(135deg, #5DADE2 0%, #3498DB 100%);
	color: #ffffff;
	border-color: #2E86C1;
}

/* 高级技能 - 灰色 */
.skill-icon.advanced.filled,
.skill-icon.senior.filled {
	background: linear-gradient(135deg, #BDC3C7 0%, #95A5A6 100%);
	color: #2C3E50;
	border-color: #85929E;
}

/* 认证技能 - 紫色 */
.skill-icon.cert.filled {
	background: linear-gradient(135deg, #BB8FCE 0%, #8E44AD 100%);
	color: #ffffff;
	border-color: #7D3C98;
}

/* 根节点 - 深色 */
.skill-icon.root.filled {
	background: linear-gradient(135deg, #5D6D7E 0%, #34495E 100%);
	color: #ffffff;
	border-color: #2C3E50;
	width: 100px;
	height: 100px;
	font-size: 16px;
}

/* 悬停效果 */
.skill-icon.filled:hover {
	transform: scale(1.1);
	box-shadow: 0 8px 25px rgba(0,0,0,0.25);
}

/* 空节点 */
.skill-icon:not(.filled) {
	background: rgba(255, 255, 255, 0.9);
	border: 2px dashed #BDC3C7;
	color: #7F8C8D;
}

.skill-icon:not(.filled):hover {
	transform: scale(1.05);
	background: rgba(52, 152, 219, 0.1);
	border-color: #3498DB;
	color: #3498DB;
}

.empty-content {
	font-size: 20px;
	font-weight: bold;
}

/* 技能选择对话框样式 */
.skill-select-grid {
	display: grid;
	grid-template-columns: repeat(3, 1fr);
	gap: 12px;
	max-height: 400px;
	overflow-y: auto;
}

.skill-option {
	padding: 16px;
	border: 1px solid #e8e8e8;
	border-radius: 8px;
	cursor: pointer;
	transition: all 0.2s ease;
	text-align: center;
}

.skill-option:hover {
	border-color: #32CD32;
	background: rgba(50, 205, 50, 0.1);
	transform: translateY(-2px);
	box-shadow: 0 4px 12px rgba(50, 205, 50, 0.2);
}

.skill-name {
	font-weight: 600;
	margin-bottom: 6px;
	color: #333;
	font-size: 16px;
}

.skill-desc {
	font-size: 14px;
	color: #666;
	line-height: 1.4;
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

