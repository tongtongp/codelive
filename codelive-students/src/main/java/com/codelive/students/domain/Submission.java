package com.codelive.students.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.codelive.common.annotation.Excel;
import com.codelive.common.core.domain.BaseEntity;

/**
 * 作业提交记录对象 yw_submission
 * 
 * @author ruoyi
 * @date 2025-10-27
 */
public class Submission extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 作业提交唯一标识 */
    private Long id;

    /** 作业 ID */
    @Excel(name = "作业 ID")
    private Long assignmentId;

    /** 提交者用户 ID */
    @Excel(name = "提交者用户 ID")
    private Long userId;

    /** 用户提交的代码/答案 */
    @Excel(name = "用户提交的代码/答案")
    private String submitCode;

    /** 最终得分 */
    @Excel(name = "最终得分")
    private Long finalScore;

    /** 评审反馈 */
    @Excel(name = "评审反馈")
    private String feedback;

    /** 状态 */
    @Excel(name = "状态")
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

    public void setAssignmentId(Long assignmentId) 
    {
        this.assignmentId = assignmentId;
    }

    public Long getAssignmentId() 
    {
        return assignmentId;
    }

    public void setUserId(Long userId) 
    {
        this.userId = userId;
    }

    public Long getUserId() 
    {
        return userId;
    }

    public void setSubmitCode(String submitCode) 
    {
        this.submitCode = submitCode;
    }

    public String getSubmitCode() 
    {
        return submitCode;
    }

    public void setFinalScore(Long finalScore) 
    {
        this.finalScore = finalScore;
    }

    public Long getFinalScore() 
    {
        return finalScore;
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
            .append("assignmentId", getAssignmentId())
            .append("userId", getUserId())
            .append("submitCode", getSubmitCode())
            .append("finalScore", getFinalScore())
            .append("feedback", getFeedback())
            .append("status", getStatus())
            .append("createdAt", getCreatedAt())
            .toString();
    }
}
