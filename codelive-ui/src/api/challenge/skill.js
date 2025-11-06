import request from '@/utils/request'

// 查询技能管理列表
export function listSkill(query) {
  return request({
    url: '/challenge/skill/list',
    method: 'get',
    params: query
  })
}

// 查询技能管理详细
export function getSkill(id) {
  return request({
    url: '/challenge/skill/' + id,
    method: 'get'
  })
}

// 新增技能管理
export function addSkill(data) {
  return request({
    url: '/challenge/skill',
    method: 'post',
    data: data
  })
}

// 修改技能管理
export function updateSkill(data) {
  return request({
    url: '/challenge/skill',
    method: 'put',
    data: data
  })
}

// 删除技能管理
export function delSkill(id) {
  return request({
    url: '/challenge/skill/' + id,
    method: 'delete'
  })
}
