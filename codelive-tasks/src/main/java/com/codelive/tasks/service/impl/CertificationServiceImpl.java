package com.codelive.tasks.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.codelive.tasks.mapper.CertificationMapper;
import com.codelive.tasks.domain.Certification;
import com.codelive.tasks.service.ICertificationService;

/**
 * 认证证书Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-10-27
 */
@Service
public class CertificationServiceImpl implements ICertificationService 
{
    @Autowired
    private CertificationMapper certificationMapper;

    /**
     * 查询认证证书
     * 
     * @param id 认证证书主键
     * @return 认证证书
     */
    @Override
    public Certification selectCertificationById(Long id)
    {
        return certificationMapper.selectCertificationById(id);
    }

    /**
     * 查询认证证书列表
     * 
     * @param certification 认证证书
     * @return 认证证书
     */
    @Override
    public List<Certification> selectCertificationList(Certification certification)
    {
        return certificationMapper.selectCertificationList(certification);
    }

    /**
     * 新增认证证书
     * 
     * @param certification 认证证书
     * @return 结果
     */
    @Override
    public int insertCertification(Certification certification)
    {
        return certificationMapper.insertCertification(certification);
    }

    /**
     * 修改认证证书
     * 
     * @param certification 认证证书
     * @return 结果
     */
    @Override
    public int updateCertification(Certification certification)
    {
        return certificationMapper.updateCertification(certification);
    }

    /**
     * 批量删除认证证书
     * 
     * @param ids 需要删除的认证证书主键
     * @return 结果
     */
    @Override
    public int deleteCertificationByIds(Long[] ids)
    {
        return certificationMapper.deleteCertificationByIds(ids);
    }

    /**
     * 删除认证证书信息
     * 
     * @param id 认证证书主键
     * @return 结果
     */
    @Override
    public int deleteCertificationById(Long id)
    {
        return certificationMapper.deleteCertificationById(id);
    }
}
