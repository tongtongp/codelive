<template>
  <div class="app-container">
    <el-card class="box-card">
      <template #header>
        <div class="card-header">
          <span>任务管理</span>
        </div>
      </template>

      <!-- 搜索区域 -->
      <el-row :gutter="10" class="mb8">
        <el-col :span="6">
          <el-input
            v-model="queryParams.taskName"
            placeholder="请输入任务名称"
            clearable
            @keyup.enter="handleQuery"
          >
            <template #prefix>
              <el-icon><Search /></el-icon>
            </template>
          </el-input>
        </el-col>
        <el-col :span="4">
          <el-select v-model="queryParams.status" placeholder="任务状态" clearable>
            <el-option label="启用" value="1" />
            <el-option label="禁用" value="0" />
          </el-select>
        </el-col>
        <el-col :span="6">
          <el-button type="primary" icon="Search" @click="handleQuery">搜索</el-button>
          <el-button icon="Refresh" @click="resetQuery">重置</el-button>
          <el-button type="primary" icon="Plus" @click="handleAdd">新增</el-button>
          <el-button 
            type="danger" 
            icon="Delete" 
            :disabled="multiple"
            @click="handleDelete"
          >
            删除
          </el-button>
        </el-col>
      </el-row>

      <!-- 数据表格 -->
      <el-table
        ref="taskTable"
        v-loading="loading"
        :data="taskList"
        @selection-change="handleSelectionChange"
        border
        stripe
      >
        <el-table-column type="selection" width="55" align="center" />
        <el-table-column label="任务ID" prop="taskId" width="80" />
        <el-table-column label="任务名称" prop="taskName" show-overflow-tooltip />
        <el-table-column label="任务类型" prop="taskType" width="120">
          <template #default="scope">
            <el-tag :type="getTaskTypeTag(scope.row.taskType)">
              {{ getTaskTypeText(scope.row.taskType) }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="任务描述" prop="description" show-overflow-tooltip />
        <el-table-column label="奖励积分" prop="points" width="100" />
        <el-table-column label="状态" prop="status" width="80" align="center">
          <template #default="scope">
            <el-switch
              v-model="scope.row.status"
              :active-value="1"
              :inactive-value="0"
              @change="handleStatusChange(scope.row)"
            />
          </template>
        </el-table-column>
        <el-table-column label="创建时间" prop="createTime" width="180" />
        <el-table-column label="操作" width="180" align="center">
          <template #default="scope">
            <el-button type="primary" size="small" @click="handleUpdate(scope.row)">
              编辑
            </el-button>
            <el-button type="danger" size="small" @click="handleDelete(scope.row)">
              删除
            </el-button>
          </template>
        </el-table-column>
      </el-table>

      <!-- 分页 -->
      <pagination
        v-show="total > 0"
        :total="total"
        v-model:page="queryParams.pageNum"
        v-model:limit="queryParams.pageSize"
        @pagination="getList"
      />
    </el-card>

    <!-- 添加或修改任务对话框 -->
    <el-dialog :title="dialogTitle" v-model="open" width="600px" append-to-body>
      <el-form ref="taskFormRef" :model="form" :rules="rules" label-width="100px">
        <el-row>
          <el-col :span="24">
            <el-form-item label="任务名称" prop="taskName">
              <el-input v-model="form.taskName" placeholder="请输入任务名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="任务类型" prop="taskType">
              <el-select v-model="form.taskType" placeholder="请选择任务类型">
                <el-option label="学习任务" value="study" />
                <el-option label="练习任务" value="practice" />
                <el-option label="项目任务" value="project" />
                <el-option label="考试任务" value="exam" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="奖励积分" prop="points">
              <el-input-number v-model="form.points" :min="0" :max="1000" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="任务描述" prop="description">
              <el-input
                v-model="form.description"
                type="textarea"
                :rows="4"
                placeholder="请输入任务描述"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="所需技能" prop="requiredSkills">
              <el-input v-model="form.requiredSkills" placeholder="请输入所需技能" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="预计时长" prop="estimatedTime">
              <el-input v-model="form.estimatedTime" placeholder="请输入预计时长" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="任务要求" prop="requirements">
              <el-input
                v-model="form.requirements"
                type="textarea"
                :rows="3"
                placeholder="请输入任务要求"
              />
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <template #footer>
        <div class="dialog-footer">
          <el-button @click="cancel">取 消</el-button>
          <el-button type="primary" @click="submitForm">确 定</el-button>
        </div>
      </template>
    </el-dialog>
  </div>
</template>

<script setup name="TaskManagement">
import { ref, reactive, onMounted, nextTick, getCurrentInstance } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import Pagination from '@/components/Pagination/index.vue'

const { proxy } = getCurrentInstance()

// 数据定义
const taskList = ref([])
const loading = ref(true)
const open = ref(false)
const dialogTitle = ref('')
const total = ref(0)
const ids = ref([])
const single = ref(true)
const multiple = ref(true)

// 查询参数
const queryParams = reactive({
  pageNum: 1,
  pageSize: 10,
  taskName: '',
  status: ''
})

// 表单数据
const form = reactive({
  taskId: null,
  taskName: '',
  taskType: '',
  description: '',
  points: 0,
  status: 1,
  requiredSkills: '',
  estimatedTime: '',
  requirements: ''
})

// 表单验证规则
const rules = reactive({
  taskName: [
    { required: true, message: '任务名称不能为空', trigger: 'blur' }
  ],
  taskType: [
    { required: true, message: '任务类型不能为空', trigger: 'change' }
  ],
  description: [
    { required: true, message: '任务描述不能为空', trigger: 'blur' }
  ],
  points: [
    { required: true, message: '奖励积分不能为空', trigger: 'blur' }
  ]
})

// 表单引用
const taskFormRef = ref()

// 获取任务列表
function getList() {
  loading.value = true
  // 模拟数据
  setTimeout(() => {
    taskList.value = [
      {
        taskId: 1,
        taskName: 'Vue.js 基础学习',
        taskType: 'study',
        description: '学习 Vue.js 基础语法和概念',
        points: 100,
        status: 1,
        requiredSkills: 'JavaScript, HTML, CSS',
        estimatedTime: '2小时',
        requirements: '完成基础教程学习',
        createTime: '2024-01-01 10:00:00'
      },
      {
        taskId: 2,
        taskName: 'React 项目实战',
        taskType: 'project',
        description: '使用 React 构建一个完整的项目',
        points: 200,
        status: 1,
        requiredSkills: 'React, JavaScript, CSS',
        estimatedTime: '1周',
        requirements: '完成项目开发并部署',
        createTime: '2024-01-02 14:30:00'
      },
      {
        taskId: 3,
        taskName: 'JavaScript 练习题',
        taskType: 'practice',
        description: '完成 JavaScript 编程练习',
        points: 50,
        status: 0,
        requiredSkills: 'JavaScript',
        estimatedTime: '1小时',
        requirements: '正确率达到80%以上',
        createTime: '2024-01-03 09:15:00'
      }
    ]
    total.value = taskList.value.length
    loading.value = false
  }, 500)
}

// 搜索
function handleQuery() {
  queryParams.pageNum = 1
  getList()
}

// 重置搜索
function resetQuery() {
  queryParams.taskName = ''
  queryParams.status = ''
  handleQuery()
}

// 新增任务
function handleAdd() {
  reset()
  open.value = true
  dialogTitle.value = '添加任务'
}

// 修改任务
function handleUpdate(row) {
  reset()
  const taskId = row.taskId || ids.value
  // 这里应该根据ID获取任务详情
  Object.assign(form, row)
  open.value = true
  dialogTitle.value = '修改任务'
}

// 删除任务
function handleDelete(row) {
  const taskIds = row.taskId || ids.value
  ElMessageBox.confirm('是否确认删除任务编号为"' + taskIds + '"的数据项？', "警告", {
    confirmButtonText: "确定",
    cancelButtonText: "取消",
    type: "warning"
  }).then(function () {
    // 这里应该调用删除接口
    ElMessage.success("删除成功")
    getList()
  }).catch(() => {})
}

// 状态变更
function handleStatusChange(row) {
  let text = row.status === 1 ? "启用" : "停用"
  ElMessageBox.confirm('确认要"' + text + '""' + row.taskName + '"任务吗？', "警告", {
    confirmButtonText: "确定",
    cancelButtonText: "取消",
    type: "warning"
  }).then(function () {
    ElMessage.success(text + "成功")
  }).catch(function () {
    row.status = row.status === 0 ? 1 : 0
  })
}

// 多选框选中数据
function handleSelectionChange(selection) {
  ids.value = selection.map(item => item.taskId)
  single.value = selection.length !== 1
  multiple.value = !selection.length
}

// 提交表单
function submitForm() {
  taskFormRef.value.validate((valid) => {
    if (valid) {
      if (form.taskId != null) {
        // 修改任务
        ElMessage.success("修改成功")
      } else {
        // 新增任务
        ElMessage.success("新增成功")
      }
      open.value = false
      getList()
    }
  })
}

// 取消按钮
function cancel() {
  open.value = false
  reset()
}

// 表单重置
function reset() {
  Object.assign(form, {
    taskId: null,
    taskName: '',
    taskType: '',
    description: '',
    points: 0,
    status: 1,
    requiredSkills: '',
    estimatedTime: '',
    requirements: ''
  })
  nextTick(() => {
    taskFormRef.value?.resetFields()
  })
}

// 获取任务类型标签样式
function getTaskTypeTag(type) {
  const tagMap = {
    'study': 'primary',
    'practice': 'success',
    'project': 'warning',
    'exam': 'danger'
  }
  return tagMap[type] || 'info'
}

// 获取任务类型文本
function getTaskTypeText(type) {
  const textMap = {
    'study': '学习任务',
    'practice': '练习任务',
    'project': '项目任务',
    'exam': '考试任务'
  }
  return textMap[type] || '未知类型'
}

// 生命周期
onMounted(() => {
  getList()
})
</script>

<style scoped>
.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.mb8 {
  margin-bottom: 8px;
}

.app-container {
  padding: 20px;
}
</style>