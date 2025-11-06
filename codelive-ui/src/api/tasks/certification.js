import request from '@/utils/request'

// 查询认证证书列表
export function listCertification(query) {
  return request({
    url: '/tasks/certification/list',
    method: 'get',
    params: query
  })
}

// 查询认证证书详细
export function getCertification(id) {
  return request({
    url: '/tasks/certification/' + id,
    method: 'get'
  })
}

// 新增认证证书
export function addCertification(data) {
  return request({
    url: '/tasks/certification',
    method: 'post',
    data: data
  })
}

// 修改认证证书
export function updateCertification(data) {
  return request({
    url: '/tasks/certification',
    method: 'put',
    data: data
  })
}

// 删除认证证书
export function delCertification(id) {
  return request({
    url: '/tasks/certification/' + id,
    method: 'delete'
  })
}
