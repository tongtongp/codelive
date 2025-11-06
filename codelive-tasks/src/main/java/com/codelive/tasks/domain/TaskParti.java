package com.codelive.tasks.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.codelive.common.annotation.Excel;
import com.codelive.common.core.domain.BaseEntity;

/**
 * 任务参与记录对象 yw_task_parti
 * 
 * @author ruoyi
 * @date 2025-10-27
 */
public class TaskParti extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /**  ID */
    private Long id;

    /** 任务 ID */
    @Excel(name = "任务 ID")
    private Long taskId;

    /** 参与用户 ID */
    @Excel(name = "参与用户 ID")
    private Long userId;

    /** 评审意见 */
    @Excel(name = "评审意见")
    private String feedback;

    /** 状态（待审核/通过/驳回） */
    @Excel(name = "状态", readConverterExp = "待=审核/通过/驳回")
    private String status;

    /** 提交时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "提交时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date createdAt;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public void setTaskId(Long taskId) 
    {
        this.taskId = taskId;
    }

    public Long getTaskId() 
    {
        return taskId;
    }

    public void setUserId(Long userId) 
    {
        this.userId = userId;
    }

    public Long getUserId() 
    {
        return userId;
    }

    public void setFeedback(String feedback) 
    {
        this.feedback = feedback;
    }

    public String getFeedback() 
    {
        return feedback;
    }

    public void setStatus(String status) 
    {
        this.status = status;
    }

    public String getStatus() 
    {
        return status;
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
            .append("taskId", getTaskId())
            .append("userId", getUserId())
            .append("feedback", getFeedback())
            .append("status", getStatus())
            .append("createdAt", getCreatedAt())
            .toString();
    }
}
