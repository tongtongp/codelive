import request from '@/utils/request'

// 查询任务参与记录列表
export function listParticipate(query) {
  return request({
    url: '/tasks/participate/list',
    method: 'get',
    params: query
  })
}

// 查询任务参与记录详细
export function getParticipate(id) {
  return request({
    url: '/tasks/participate/' + id,
    method: 'get'
  })
}

// 新增任务参与记录
export function addParticipate(data) {
  return request({
    url: '/tasks/participate',
    method: 'post',
    data: data
  })
}

// 修改任务参与记录
export function updateParticipate(data) {
  return request({
    url: '/tasks/participate',
    method: 'put',
    data: data
  })
}

// 删除任务参与记录
export function delParticipate(id) {
  return request({
    url: '/tasks/participate/' + id,
    method: 'delete'
  })
}
