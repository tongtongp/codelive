package com.codelive.challenge.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.codelive.common.annotation.Excel;
import com.codelive.common.core.domain.BaseEntity;

/**
 * 课程管理对象 yw_course
 * 
 * @author codelive
 * @date 2025-10-24
 */
public class Course extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 课程唯一标识 */
    private Long id;

    /** 关联技能 ID（外键） */
    @Excel(name = "关联技能 ID", readConverterExp = "外=键")
    private Long skillId;

    /** 课程标题 */
    @Excel(name = "课程标题")
    private String title;

    /** 课程简介 */
    @Excel(name = "课程简介")
    private String description;

    /** 课程难度 */
    @Excel(name = "课程难度")
    private String difficulty;

    /** 创建者（管理员ID） */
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

    public void setDescription(String description) 
    {
        this.description = description;
    }

    public String getDescription() 
    {
        return description;
    }

    public void setDifficulty(String difficulty) 
    {
        this.difficulty = difficulty;
    }

    public String getDifficulty() 
    {
        return difficulty;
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
            .append("description", getDescription())
            .append("difficulty", getDifficulty())
            .append("createdBy", getCreatedBy())
            .append("createdAt", getCreatedAt())
            .toString();
    }
}
