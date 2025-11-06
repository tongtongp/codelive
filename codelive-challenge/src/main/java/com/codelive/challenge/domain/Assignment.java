package com.codelive.challenge.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.codelive.common.annotation.Excel;
import com.codelive.common.core.domain.BaseEntity;

/**
 * 挑战题库对象 yw_assignment
 * 
 * @author codelive
 * @date 2025-10-24
 */
public class Assignment extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 作业/挑战唯一标识 */
    private Long id;

    /** 关联技能 ID */
    @Excel(name = "关联技能 ID")
    private Long skillId;

    /** 作业标题 */
    @Excel(name = "作业标题")
    private String title;

    /** 作业类型 */
    @Excel(name = "作业类型")
    private String type;

    /** 题目描述 */
    @Excel(name = "题目描述")
    private String description;

    /** 出题管理员 ID */
    private Long createdBy;

    /** 创建时间 */
    private Date createdAt;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public void setSkillId(Long skillId) 
    {
        this.skillId = skillId;
    }

    public Long getSkillId() 
    {
        return skillId;
    }

    public void setTitle(String title) 
    {
        this.title = title;
    }

    public String getTitle() 
    {
        return title;
    }

    public void setType(String type) 
    {
        this.type = type;
    }

    public String getType() 
    {
        return type;
    }

    public void setDescription(String description) 
    {
        this.description = description;
    }

    public String getDescription() 
    {
        return description;
    }

    public void setCreatedBy(Long createdBy) 
    {
        this.createdBy = createdBy;
    }

    public Long getCreatedBy() 
    {
        return createdBy;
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
            .append("skillId", getSkillId())
            .append("title", getTitle())
            .append("type", getType())
            .append("description", getDescription())
            .append("createdBy", getCreatedBy())
            .append("createdAt", getCreatedAt())
            .toString();
    }
}
