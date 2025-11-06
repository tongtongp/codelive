<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryRef" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="所属课程 ID" prop="courseId">
        <el-input
          v-model="queryParams.courseId"
          placeholder="请输入所属课程 ID"
          clearable
          @keyup.enter="handleQuery"
        />
      </el-form-item>
      <el-form-item label="章节标题" prop="title">
        <el-input
          v-model="queryParams.title"
          placeholder="请输入章节标题"
          clearable
          @keyup.enter="handleQuery"
        />
      </el-form-item>
      <el-form-item label="章节顺序" prop="orderIndex">
        <el-input
          v-model="queryParams.orderIndex"
          placeholder="请输入章节顺序"
          clearable
          @keyup.enter="handleQuery"
        />
      </el-form-item>
      <el-form-item label="本章主文档链接" prop="mainDocUrl">
        <el-input
          v-model="queryParams.mainDocUrl"
          placeholder="请输入本章主文档链接"
          clearable
          @keyup.enter="handleQuery"
        />
      </el-form-item>
      <el-form-item label="创建时间" prop="createdAt">
        <el-date-picker clearable
          v-model="queryParams.createdAt"
          type="date"
          value-format="YYYY-MM-DD"
          placeholder="请选择创建时间">
        </el-date-picker>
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
          v-hasPermi="['challenge:chapter:add']"
        >新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="Edit"
          :disabled="single"
          @click="handleUpdate"
          v-hasPermi="['challenge:chapter:edit']"
        >修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="Delete"
          :disabled="multiple"
          @click="handleDelete"
          v-hasPermi="['challenge:chapter:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="Download"
          @click="handleExport"
          v-hasPermi="['challenge:chapter:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="chapterList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="章节唯一标识" align="center" prop="id" />
      <el-table-column label="所属课程 ID" align="center" prop="courseId" />
      <el-table-column label="章节标题" align="center" prop="title" />
      <el-table-column label="章节顺序" align="center" prop="orderIndex" />
      <el-table-column label="本章主文档链接" align="center" prop="mainDocUrl" />
      <el-table-column label="章节简介或学习目标" align="center" prop="summary" />
      <el-table-column label="创建时间" align="center" prop="createdAt" width="180">
        <template #default="scope">
          <span>{{ parseTime(scope.row.createdAt, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template #default="scope">
          <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)" v-hasPermi="['challenge:chapter:edit']">修改</el-button>
          <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)" v-hasPermi="['challenge:chapter:remove']">删除</el-button>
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

    <!-- 添加或修改章节管理对话框 -->
    <el-dialog :title="title" v-model="open" width="500px" append-to-body>
      <el-form ref="chapterRef" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="所属课程 ID" prop="courseId">
          <el-input v-model="form.courseId" placeholder="请输入所属课程 ID" />
        </el-form-item>
        <el-form-item label="章节标题" prop="title">
          <el-input v-model="form.title" placeholder="请输入章节标题" />
        </el-form-item>
        <el-form-item label="章节顺序" prop="orderIndex">
          <el-input v-model="form.orderIndex" placeholder="请输入章节顺序" />
        </el-form-item>
        <el-form-item label="本章主文档链接" prop="mainDocUrl">
          <el-input v-model="form.mainDocUrl" placeholder="请输入本章主文档链接" />
        </el-form-item>
        <el-form-item label="章节简介或学习目标" prop="summary">
          <el-input v-model="form.summary" type="textarea" placeholder="请输入内容" />
        </el-form-item>
        <el-form-item label="创建时间" prop="createdAt">
          <el-date-picker clearable
            v-model="form.createdAt"
            type="date"
            value-format="YYYY-MM-DD"
            placeholder="请选择创建时间">
          </el-date-picker>
        </el-form-item>
        <el-divider content-position="center">课程推荐资源信息</el-divider>
        <el-row :gutter="10" class="mb8">
          <el-col :span="1.5">
            <el-button type="primary" icon="Plus" @click="handleAddCourseRecom">添加</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="danger" icon="Delete" @click="handleDeleteCourseRecom">删除</el-button>
          </el-col>
        </el-row>
        <el-table :data="courseRecomList" :row-class-name="rowCourseRecomIndex" @selection-change="handleCourseRecomSelectionChange" ref="courseRecom">
          <el-table-column type="selection" width="50" align="center" />
          <el-table-column label="序号" align="center" prop="index" width="50"/>
          <el-table-column label="推荐资源标题" prop="title" width="150">
            <template #default="scope">
              <el-input v-model="scope.row.title" placeholder="请输入推荐资源标题" />
            </template>
          </el-table-column>
          <el-table-column label="推荐资源链接" prop="url" width="150">
            <template #default="scope">
              <el-input v-model="scope.row.url" placeholder="请输入推荐资源链接" />
            </template>
          </el-table-column>
          <el-table-column label="推荐资源类型" prop="type" width="150">
            <template #default="scope">
              <el-select v-model="scope.row.type" placeholder="请选择推荐资源类型">
                <el-option
                  v-for="dict in resource_type"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </template>
          </el-table-column>
        </el-table>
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

<script setup name="Chapter">
import { listChapter, getChapter, delChapter, addChapter, updateChapter } from "@/api/challenge/chapter"

const { proxy } = getCurrentInstance()
const { resource_type } = proxy.useDict('resource_type')

const chapterList = ref([])
const courseRecomList = ref([])
const open = ref(false)
const loading = ref(true)
const showSearch = ref(true)
const ids = ref([])
const checkedCourseRecom = ref([])
const single = ref(true)
const multiple = ref(true)
const total = ref(0)
const title = ref("")

const data = reactive({
  form: {},
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    courseId: null,
    title: null,
    orderIndex: null,
    mainDocUrl: null,
    summary: null,
    createdAt: null
  },
  rules: {
    courseId: [
      { required: true, message: "所属课程 ID不能为空", trigger: "blur" }
    ],
    title: [
      { required: true, message: "章节标题不能为空", trigger: "blur" }
    ],
    mainDocUrl: [
      { required: true, message: "本章主文档链接不能为空", trigger: "blur" }
    ],
  }
})

const { queryParams, form, rules } = toRefs(data)

/** 查询章节管理列表 */
function getList() {
  loading.value = true
  listChapter(queryParams.value).then(response => {
    chapterList.value = response.rows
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
    courseId: null,
    title: null,
    orderIndex: null,
    mainDocUrl: null,
    summary: null,
    createdAt: null
  }
  courseRecomList.value = []
  proxy.resetForm("chapterRef")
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
  title.value = "添加章节管理"
}

/** 修改按钮操作 */
function handleUpdate(row) {
  reset()
  const _id = row.id || ids.value
  getChapter(_id).then(response => {
    form.value = response.data
    courseRecomList.value = response.data.courseRecomList
    open.value = true
    title.value = "修改章节管理"
  })
}

/** 提交按钮 */
function submitForm() {
  proxy.$refs["chapterRef"].validate(valid => {
    if (valid) {
      form.value.courseRecomList = courseRecomList.value
      if (form.value.id != null) {
        updateChapter(form.value).then(response => {
          proxy.$modal.msgSuccess("修改成功")
          open.value = false
          getList()
        })
      } else {
        addChapter(form.value).then(response => {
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
  proxy.$modal.confirm('是否确认删除章节管理编号为"' + _ids + '"的数据项？').then(function() {
    return delChapter(_ids)
  }).then(() => {
    getList()
    proxy.$modal.msgSuccess("删除成功")
  }).catch(() => {})
}

/** 课程推荐资源序号 */
function rowCourseRecomIndex({ row, rowIndex }) {
  row.index = rowIndex + 1
}

/** 课程推荐资源添加按钮操作 */
function handleAddCourseRecom() {
  let obj = {}
  obj.title = ""
  obj.url = ""
  obj.type = ""
  courseRecomList.value.push(obj)
}

/** 课程推荐资源删除按钮操作 */
function handleDeleteCourseRecom() {
  if (checkedCourseRecom.value.length == 0) {
    proxy.$modal.msgError("请先选择要删除的课程推荐资源数据")
  } else {
    const courseRecoms = courseRecomList.value
    const checkedCourseRecoms = checkedCourseRecom.value
    courseRecomList.value = courseRecoms.filter(function(item) {
      return checkedCourseRecoms.indexOf(item.index) == -1
    })
  }
}

/** 复选框选中数据 */
function handleCourseRecomSelectionChange(selection) {
  checkedCourseRecom.value = selection.map(item => item.index)
}

/** 导出按钮操作 */
function handleExport() {
  proxy.download('challenge/chapter/export', {
    ...queryParams.value
  }, `chapter_${new Date().getTime()}.xlsx`)
}

getList()
</script>
