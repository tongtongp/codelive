import request from '@/utils/request'

// 查询职业方向列表
export function listDirection(query) {
  return request({
    url: '/challenge/direction/list',
    method: 'get',
    params: query
  })
}

// 查询职业方向详细
export function getDirection(id) {
  return request({
    url: '/challenge/direction/' + id,
    method: 'get'
  })
}

// 新增职业方向
export function addDirection(data) {
  return request({
    url: '/challenge/direction',
    method: 'post',
    data: data
  })
}

// 修改职业方向
export function updateDirection(data) {
  return request({
    url: '/challenge/direction',
    method: 'put',
    data: data
  })
}

// 删除职业方向
export function delDirection(id) {
  return request({
    url: '/challenge/direction/' + id,
    method: 'delete'
  })
}
