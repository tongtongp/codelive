package com.codelive.tasks.service;

import java.util.List;
import com.codelive.tasks.domain.Certification;

/**
 * 认证证书Service接口
 * 
 * @author ruoyi
 * @date 2025-10-27
 */
public interface ICertificationService 
{
    /**
     * 查询认证证书
     * 
     * @param id 认证证书主键
     * @return 认证证书
     */
    public Certification selectCertificationById(Long id);

    /**
     * 查询认证证书列表
     * 
     * @param certification 认证证书
     * @return 认证证书集合
     */
    public List<Certification> selectCertificationList(Certification certification);

    /**
     * 新增认证证书
     * 
     * @param certification 认证证书
     * @return 结果
     */
    public int insertCertification(Certification certification);

    /**
     * 修改认证证书
     * 
     * @param certification 认证证书
     * @return 结果
     */
    public int updateCertification(Certification certification);

    /**
     * 批量删除认证证书
     * 
     * @param ids 需要删除的认证证书主键集合
     * @return 结果
     */
    public int deleteCertificationByIds(Long[] ids);

    /**
     * 删除认证证书信息
     * 
     * @param id 认证证书主键
     * @return 结果
     */
    public int deleteCertificationById(Long id);
}
