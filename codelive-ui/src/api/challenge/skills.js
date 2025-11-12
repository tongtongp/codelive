import request from '@/utils/request'

// 查询技能定义列表
export function listSkills(query) {
  return request({
    url: '/challenge/skills/list',
    method: 'get',
    params: query
  })
}

// 查询技能定义详细
export function getSkills(id) {
  return request({
    url: '/challenge/skills/' + id,
    method: 'get'
  })
}

// 新增技能定义
export function addSkills(data) {
  return request({
    url: '/challenge/skills',
    method: 'post',
    data: data
  })
}

// 修改技能定义
export function updateSkills(data) {
  return request({
    url: '/challenge/skills',
    method: 'put',
    data: data
  })
}

// 删除技能定义
export function delSkills(id) {
  return request({
    url: '/challenge/skills/' + id,
    method: 'delete'
  })
}
