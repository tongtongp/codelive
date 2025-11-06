import request from '@/utils/request'

// 查询积分记录列表
export function listReward(query) {
  return request({
    url: '/tasks/reward/list',
    method: 'get',
    params: query
  })
}

// 查询积分记录详细
export function getReward(id) {
  return request({
    url: '/tasks/reward/' + id,
    method: 'get'
  })
}

// 新增积分记录
export function addReward(data) {
  return request({
    url: '/tasks/reward',
    method: 'post',
    data: data
  })
}

// 修改积分记录
export function updateReward(data) {
  return request({
    url: '/tasks/reward',
    method: 'put',
    data: data
  })
}

// 删除积分记录
export function delReward(id) {
  return request({
    url: '/tasks/reward/' + id,
    method: 'delete'
  })
}
