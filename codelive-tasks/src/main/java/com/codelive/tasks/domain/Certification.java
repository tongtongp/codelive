package com.codelive.tasks.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.codelive.common.annotation.Excel;
import com.codelive.common.core.domain.BaseEntity;

/**
 * 认证证书对象 yw_certification
 * 
 * @author ruoyi
 * @date 2025-10-27
 */
public class Certification extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 认证证书唯一标识 */
    private Long id;

    /** 用户 ID */
    @Excel(name = "用户 ID")
    private Long userId;

    /** 方向 ID */
    @Excel(name = "方向 ID")
    private Long directionId;

    /** 认证等级 */
    @Excel(name = "认证等级")
    private String certLevel;

    /** 颁发日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "颁发日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date issueDate;

    /** 证书唯一编号 */
    @Excel(name = "证书唯一编号")
    private String serialNumber;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public void setUserId(Long userId) 
    {
        this.userId = userId;
    }

    public Long getUserId() 
    {
        return userId;
    }

    public void setDirectionId(Long directionId) 
    {
        this.directionId = directionId;
    }

    public Long getDirectionId() 
    {
        return directionId;
    }

    public void setCertLevel(String certLevel) 
    {
        this.certLevel = certLevel;
    }

    public String getCertLevel() 
    {
        return certLevel;
    }

    public void setIssueDate(Date issueDate) 
    {
        this.issueDate = issueDate;
    }

    public Date getIssueDate() 
    {
        return issueDate;
    }

    public void setSerialNumber(String serialNumber) 
    {
        this.serialNumber = serialNumber;
    }

    public String getSerialNumber() 
    {
        return serialNumber;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("userId", getUserId())
            .append("directionId", getDirectionId())
            .append("certLevel", getCertLevel())
            .append("issueDate", getIssueDate())
            .append("serialNumber", getSerialNumber())
            .toString();
    }
}
