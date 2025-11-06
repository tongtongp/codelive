import request from '@/utils/request'

// 查询关联表列表
export function listSkill(query) {
  return request({
    url: '/challenge/skill/list',
    method: 'get',
    params: query
  })
}

// 查询关联表详细
export function getSkill(id) {
  return request({
    url: '/challenge/skill/' + id,
    method: 'get'
  })
}

// 新增关联表
export function addSkill(data) {
  return request({
    url: '/challenge/skill',
    method: 'post',
    data: data
  })
}

// 修改关联表
export function updateSkill(data) {
  return request({
    url: '/challenge/skill',
    method: 'put',
    data: data
  })
}

// 删除关联表
export function delSkill(id) {
  return request({
    url: '/challenge/skill/' + id,
    method: 'delete'
  })
}
