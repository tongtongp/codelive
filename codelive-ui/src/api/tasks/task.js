import request from '@/utils/request'

// 查询任务表列表
export function listTask(query) {
  return request({
    url: '/tasks/task/list',
    method: 'get',
    params: query
  })
}

// 查询任务表详细
export function getTask(id) {
  return request({
    url: '/tasks/task/' + id,
    method: 'get'
  })
}

// 新增任务表
export function addTask(data) {
  return request({
    url: '/tasks/task',
    method: 'post',
    data: data
  })
}

// 修改任务表
export function updateTask(data) {
  return request({
    url: '/tasks/task',
    method: 'put',
    data: data
  })
}

// 删除任务表
export function delTask(id) {
  return request({
    url: '/tasks/task/' + id,
    method: 'delete'
  })
}
