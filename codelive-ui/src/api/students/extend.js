import request from '@/utils/request'

// 查询用户扩展信息列表
export function listExtend(query) {
  return request({
    url: '/students/extend/list',
    method: 'get',
    params: query
  })
}

// 查询用户扩展信息详细
export function getExtend(userId) {
  return request({
    url: '/students/extend/' + userId,
    method: 'get'
  })
}

// 新增用户扩展信息
export function addExtend(data) {
  return request({
    url: '/students/extend',
    method: 'post',
    data: data
  })
}

// 修改用户扩展信息
export function updateExtend(data) {
  return request({
    url: '/students/extend',
    method: 'put',
    data: data
  })
}

// 删除用户扩展信息
export function delExtend(userId) {
  return request({
    url: '/students/extend/' + userId,
    method: 'delete'
  })
}

// 获取当前用户扩展信息（用于打卡功能）
export function getCurrentUserExtend() {
  return request({
    url: '/students/extend/current',
    method: 'get'
  })
}

// 用户打卡
export function doCheckin() {
  return request({
    url: '/students/extend/checkin',
    method: 'post'
  })
}

// 更新学习方向
export function updateLearningDirection(learningDirection) {
  return request({
    url: '/students/extend/updateDirection',
    method: 'post',
    data: {
      learningDirection: learningDirection
    }
  })
}
