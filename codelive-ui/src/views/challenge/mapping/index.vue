<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryRef" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="职业方向ID" prop="directionId">
        <el-input
          v-model="queryParams.directionId"
          placeholder="请输入职业方向ID"
          clearable
          @keyup.enter="handleQuery"
        />
      </el-form-item>
      <el-form-item label="技能ID" prop="skillId">
        <el-input
          v-model="queryParams.skillId"
          placeholder="请输入技能ID"
          clearable
          @keyup.enter="handleQuery"
        />
      </el-form-item>
      <el-form-item label="技能所属学习阶段" prop="stage">
        <el-select v-model="queryParams.stage" placeholder="请选择技能所属学习阶段" clearable>
          <el-option
            v-for="dict in stage"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="Search" @click="handleQuery">搜索</el-button>
        <el-button icon="Refresh" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          icon="Plus"
          @click="handleAdd"
          v-hasPermi="['challenge:skill:add']"
        >新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="Edit"
          :disabled="single"
          @click="handleUpdate"
          v-hasPermi="['challenge:skill:edit']"
        >修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="Delete"
          :disabled="multiple"
          @click="handleDelete"
          v-hasPermi="['challenge:skill:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="Download"
          @click="handleExport"
          v-hasPermi="['challenge:skill:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="skillList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="方向-技能关系记录ID" align="center" prop="id" />
      <el-table-column label="职业方向ID" align="center" prop="directionId" />
      <el-table-column label="技能ID" align="center" prop="skillId" />
      <el-table-column label="技能解锁条件" align="center" prop="unlockCondition" />
      <el-table-column label="技能所属学习阶段" align="center" prop="stage">
        <template #default="scope">
          <dict-tag :options="stage" :value="scope.row.stage"/>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template #default="scope">
          <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)" v-hasPermi="['challenge:skill:edit']">修改</el-button>
          <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)" v-hasPermi="['challenge:skill:remove']">删除</el-button>
        </template>
      </el-table-column>
    </el-table>
    
    <pagination
      v-show="total>0"
      :total="total"
      v-model:page="queryParams.pageNum"
      v-model:limit="queryParams.pageSize"
      @pagination="getList"
    />

    <!-- 添加或修改关联表对话框 -->
    <el-dialog :title="title" v-model="open" width="500px" append-to-body>
      <el-form ref="skillRef" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="职业方向ID" prop="directionId">
          <el-input v-model="form.directionId" placeholder="请输入职业方向ID" />
        </el-form-item>
        <el-form-item label="技能ID" prop="skillId">
          <el-input v-model="form.skillId" placeholder="请输入技能ID" />
        </el-form-item>
        <el-form-item label="技能解锁条件" prop="unlockCondition">
          <el-input v-model="form.unlockCondition" type="textarea" placeholder="请输入内容" />
        </el-form-item>
        <el-form-item label="技能所属学习阶段" prop="stage">
          <el-select v-model="form.stage" placeholder="请选择技能所属学习阶段">
            <el-option
              v-for="dict in stage"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value"
            ></el-option>
          </el-select>
        </el-form-item>
      </el-form>
      <template #footer>
        <div class="dialog-footer">
          <el-button type="primary" @click="submitForm">确 定</el-button>
          <el-button @click="cancel">取 消</el-button>
        </div>
      </template>
    </el-dialog>
  </div>
</template>

<script setup name="Skill">
import { ref, reactive, toRefs, getCurrentInstance } from 'vue'
import { listSkills, getSkills, delSkills, addSkills, updateSkills } from "@/api/challenge/skills"

const { proxy } = getCurrentInstance()
const { stage } = proxy.useDict('stage')

const skillList = ref([])
const open = ref(false)
const loading = ref(true)
const showSearch = ref(true)
const ids = ref([])
const single = ref(true)
const multiple = ref(true)
const total = ref(0)
const title = ref("")

const data = reactive({
  form: {},
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    directionId: null,
    skillId: null,
    stage: null
  },
  rules: {
    directionId: [
      { required: true, message: "职业方向ID不能为空", trigger: "blur" }
    ],
    skillId: [
      { required: true, message: "技能ID不能为空", trigger: "blur" }
    ],
    stage: [
      { required: true, message: "技能所属学习阶段不能为空", trigger: "change" }
    ]
  }
})

const { queryParams, form, rules } = toRefs(data)

/** 查询关联表列表 */
function getList() {
  loading.value = true
  listSkills(queryParams.value).then(response => {
    skillList.value = response.rows
    total.value = response.total
    loading.value = false
  })
}

// 取消按钮
function cancel() {
  open.value = false
  reset()
}

// 表单重置
function reset() {
  form.value = {
    id: null,
    directionId: null,
    skillId: null,
    unlockCondition: null,
    stage: null
  }
  proxy.resetForm("skillRef")
}

/** 搜索按钮操作 */
function handleQuery() {
  queryParams.value.pageNum = 1
  getList()
}

/** 重置按钮操作 */
function resetQuery() {
  proxy.resetForm("queryRef")
  handleQuery()
}

// 多选框选中数据
function handleSelectionChange(selection) {
  ids.value = selection.map(item => item.id)
  single.value = selection.length != 1
  multiple.value = !selection.length
}

/** 新增按钮操作 */
function handleAdd() {
  reset()
  open.value = true
  title.value = "添加关联表"
}

/** 修改按钮操作 */
function handleUpdate(row) {
  reset()
  const _id = row.id || ids.value
  getSkills(_id).then(response => {
    form.value = response.data
    open.value = true
    title.value = "修改关联表"
  })
}

/** 提交按钮 */
function submitForm() {
  proxy.$refs["skillRef"].validate(valid => {
    if (valid) {
      if (form.value.id != null) {
        updateSkills(form.value).then(response => {
          proxy.$modal.msgSuccess("修改成功")
          open.value = false
          getList()
        })
      } else {
        addSkills(form.value).then(response => {
          proxy.$modal.msgSuccess("新增成功")
          open.value = false
          getList()
        })
      }
    }
  })
}

/** 删除按钮操作 */
function handleDelete(row) {
  const _ids = row.id || ids.value
  proxy.$modal.confirm('是否确认删除关联表编号为"' + _ids + '"的数据项？').then(function() {
    return delSkills(_ids)
  }).then(() => {
    getList()
    proxy.$modal.msgSuccess("删除成功")
  }).catch(() => {})
}

/** 导出按钮操作 */
function handleExport() {
  proxy.download('challenge/skill/export', {
    ...queryParams.value
  }, `skill_${new Date().getTime()}.xlsx`)
}

getList()
</script>
