import request from '@/utils/request'

// 查询挑战题库列表
export function listAssignment(query) {
  return request({
    url: '/challenge/assignment/list',
    method: 'get',
    params: query
  })
}

// 查询挑战题库详细
export function getAssignment(id) {
  return request({
    url: '/challenge/assignment/' + id,
    method: 'get'
  })
}

// 新增挑战题库
export function addAssignment(data) {
  return request({
    url: '/challenge/assignment',
    method: 'post',
    data: data
  })
}

// 修改挑战题库
export function updateAssignment(data) {
  return request({
    url: '/challenge/assignment',
    method: 'put',
    data: data
  })
}

// 删除挑战题库
export function delAssignment(id) {
  return request({
    url: '/challenge/assignment/' + id,
    method: 'delete'
  })
}
