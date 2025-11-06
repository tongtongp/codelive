import request from '@/utils/request'

// 查询技能进度表列表
export function listSkill(query) {
  return request({
    url: '/students/skill/list',
    method: 'get',
    params: query
  })
}

// 查询技能进度表详细
export function getSkill(id) {
  return request({
    url: '/students/skill/' + id,
    method: 'get'
  })
}

// 新增技能进度表
export function addSkill(data) {
  return request({
    url: '/students/skill',
    method: 'post',
    data: data
  })
}

// 修改技能进度表
export function updateSkill(data) {
  return request({
    url: '/students/skill',
    method: 'put',
    data: data
  })
}

// 删除技能进度表
export function delSkill(id) {
  return request({
    url: '/students/skill/' + id,
    method: 'delete'
  })
}
