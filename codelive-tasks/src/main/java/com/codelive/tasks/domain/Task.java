package com.codelive.tasks.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.codelive.common.annotation.Excel;
import com.codelive.common.core.domain.BaseEntity;

/**
 * 任务表对象 yw_task
 * 
 * @author ruoyi
 * @date 2025-10-27
 */
public class Task extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 任务标题 */
    @Excel(name = "任务标题")
    private String title;

    /** 任务描述 */
    @Excel(name = "任务描述")
    private String description;

    /** 任务所需等级 */
    @Excel(name = "任务所需等级")
    private String requiredLevel;

    /** 任务所需方向 */
    @Excel(name = "任务所需方向")
    private Long requiredDirection;

    /** 奖励积分 */
    @Excel(name = "奖励积分")
    private Long rewardPoints;

    /** 任务截止时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "任务截止时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date deadline;

    /** 提交要求 */
    @Excel(name = "提交要求")
    private String requirements;

    /** 交流群平台 */
    @Excel(name = "交流群平台")
    private String groupPlatform;

    /** 交流群号码 */
    @Excel(name = "交流群号码")
    private String groupCode;

    /** 交流群二维码 */
    @Excel(name = "交流群二维码")
    private String groupQrcodeUrl;

    /** 任务创建者 */
    @Excel(name = "任务创建者")
    private Long createdBy;

    /** 任务状态 */
    @Excel(name = "任务状态")
    private String status;

    /** 任务参与人数 */
    @Excel(name = "任务参与人数")
    private Long participantCount;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "创建时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date createdAt;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public void setTitle(String title) 
    {
        this.title = title;
    }

    public String getTitle() 
    {
        return title;
    }

    public void setDescription(String description) 
    {
        this.description = description;
    }

    public String getDescription() 
    {
        return description;
    }

    public void setRequiredLevel(String requiredLevel) 
    {
        this.requiredLevel = requiredLevel;
    }

    public String getRequiredLevel() 
    {
        return requiredLevel;
    }

    public void setRequiredDirection(Long requiredDirection) 
    {
        this.requiredDirection = requiredDirection;
    }

    public Long getRequiredDirection() 
    {
        return requiredDirection;
    }

    public void setRewardPoints(Long rewardPoints) 
    {
        this.rewardPoints = rewardPoints;
    }

    public Long getRewardPoints() 
    {
        return rewardPoints;
    }

    public void setDeadline(Date deadline) 
    {
        this.deadline = deadline;
    }

    public Date getDeadline() 
    {
        return deadline;
    }

    public void setRequirements(String requirements) 
    {
        this.requirements = requirements;
    }

    public String getRequirements() 
    {
        return requirements;
    }

    public void setGroupPlatform(String groupPlatform) 
    {
        this.groupPlatform = groupPlatform;
    }

    public String getGroupPlatform() 
    {
        return groupPlatform;
    }

    public void setGroupCode(String groupCode) 
    {
        this.groupCode = groupCode;
    }

    public String getGroupCode() 
    {
        return groupCode;
    }

    public void setGroupQrcodeUrl(String groupQrcodeUrl) 
    {
        this.groupQrcodeUrl = groupQrcodeUrl;
    }

    public String getGroupQrcodeUrl() 
    {
        return groupQrcodeUrl;
    }

    public void setCreatedBy(Long createdBy) 
    {
        this.createdBy = createdBy;
    }

    public Long getCreatedBy() 
    {
        return createdBy;
    }

    public void setStatus(String status) 
    {
        this.status = status;
    }

    public String getStatus() 
    {
        return status;
    }

    public void setParticipantCount(Long participantCount) 
    {
        this.participantCount = participantCount;
    }

    public Long getParticipantCount() 
    {
        return participantCount;
    }

    public void setCreatedAt(Date createdAt) 
    {
        this.createdAt = createdAt;
    }

    public Date getCreatedAt() 
    {
        return createdAt;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("title", getTitle())
            .append("description", getDescription())
            .append("requiredLevel", getRequiredLevel())
            .append("requiredDirection", getRequiredDirection())
            .append("rewardPoints", getRewardPoints())
            .append("deadline", getDeadline())
            .append("requirements", getRequirements())
            .append("groupPlatform", getGroupPlatform())
            .append("groupCode", getGroupCode())
            .append("groupQrcodeUrl", getGroupQrcodeUrl())
            .append("createdBy", getCreatedBy())
            .append("status", getStatus())
            .append("participantCount", getParticipantCount())
            .append("createdAt", getCreatedAt())
            .toString();
    }
}
