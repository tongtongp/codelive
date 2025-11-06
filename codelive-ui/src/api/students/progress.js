import request from '@/utils/request'

// 查询用户记录列表
export function listProgress(query) {
  return request({
    url: '/students/progress/list',
    method: 'get',
    params: query
  })
}

// 查询用户记录详细
export function getProgress(id) {
  return request({
    url: '/students/progress/' + id,
    method: 'get'
  })
}

// 新增用户记录
export function addProgress(data) {
  return request({
    url: '/students/progress',
    method: 'post',
    data: data
  })
}

// 修改用户记录
export function updateProgress(data) {
  return request({
    url: '/students/progress',
    method: 'put',
    data: data
  })
}

// 删除用户记录
export function delProgress(id) {
  return request({
    url: '/students/progress/' + id,
    method: 'delete'
  })
}
