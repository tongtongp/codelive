package com.codelive.tasks.mapper;

import java.util.List;
import com.codelive.tasks.domain.Certification;

/**
 * 认证证书Mapper接口
 * 
 * @author ruoyi
 * @date 2025-10-27
 */
public interface CertificationMapper 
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
     * 删除认证证书
     * 
     * @param id 认证证书主键
     * @return 结果
     */
    public int deleteCertificationById(Long id);

    /**
     * 批量删除认证证书
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteCertificationByIds(Long[] ids);
}
