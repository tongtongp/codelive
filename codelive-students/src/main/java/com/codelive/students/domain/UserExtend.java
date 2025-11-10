package com.codelive.students.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.codelive.common.annotation.Excel;
import com.codelive.common.core.domain.BaseEntity;

/**
 * 用户扩展信息对象 sys_user_extend
 * 
 * @author codelive
 * @date 2025-11-07
 */
public class UserExtend extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 用户ID */
    private Long userId;

    /** 学习方向 */
    @Excel(name = "学习方向")
    private String learningDirection;

    /** 积分余额 */
    @Excel(name = "积分余额")
    private Long points;

    /** 打卡次数 */
    @Excel(name = "打卡次数")
    private Long checkinCount;

    /** 最后打卡日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "最后打卡日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date lastCheckinDate;

    /** 个人简介 */
    @Excel(name = "个人简介")
    private String bio;

    /** 认证信息 */
    @Excel(name = "认证信息")
    private String certifications;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "创建时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date createdTime;

    /** 更新时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "更新时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date updatedTime;

    public void setUserId(Long userId) 
    {
        this.userId = userId;
    }

    public Long getUserId() 
    {
        return userId;
    }

    public void setLearningDirection(String learningDirection) 
    {
        this.learningDirection = learningDirection;
    }

    public String getLearningDirection() 
    {
        return learningDirection;
    }

    public void setPoints(Long points) 
    {
        this.points = points;
    }

    public Long getPoints() 
    {
        return points;
    }

    public void setCheckinCount(Long checkinCount) 
    {
        this.checkinCount = checkinCount;
    }

    public Long getCheckinCount() 
    {
        return checkinCount;
    }

    public void setLastCheckinDate(Date lastCheckinDate) 
    {
        this.lastCheckinDate = lastCheckinDate;
    }

    public Date getLastCheckinDate() 
    {
        return lastCheckinDate;
    }

    public void setBio(String bio) 
    {
        this.bio = bio;
    }

    public String getBio() 
    {
        return bio;
    }

    public void setCertifications(String certifications) 
    {
        this.certifications = certifications;
    }

    public String getCertifications() 
    {
        return certifications;
    }

    public void setCreatedTime(Date createdTime) 
    {
        this.createdTime = createdTime;
    }

    public Date getCreatedTime() 
    {
        return createdTime;
    }

    public void setUpdatedTime(Date updatedTime) 
    {
        this.updatedTime = updatedTime;
    }

    public Date getUpdatedTime() 
    {
        return updatedTime;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("userId", getUserId())
            .append("learningDirection", getLearningDirection())
            .append("points", getPoints())
            .append("checkinCount", getCheckinCount())
            .append("lastCheckinDate", getLastCheckinDate())
            .append("bio", getBio())
            .append("certifications", getCertifications())
            .append("createdTime", getCreatedTime())
            .append("updatedTime", getUpdatedTime())
            .toString();
    }
}
