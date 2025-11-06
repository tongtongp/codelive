package com.codelive.tasks.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.codelive.common.annotation.Excel;
import com.codelive.common.core.domain.BaseEntity;

/**
 * 积分记录对象 yw_reward
 * 
 * @author ruoyi
 * @date 2025-10-27
 */
public class Reward extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 奖励/积分变动记录 ID */
    private Long id;

    /** 关联用户 ID */
    @Excel(name = "关联用户 ID")
    private Long userId;

    /** 积分类型 */
    @Excel(name = "积分类型")
    private String type;

    /** 积分来源 */
    @Excel(name = "积分来源")
    private String source;

    /** 积分变动数量 */
    @Excel(name = "积分变动数量")
    private Long amount;

    /** 记录时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "记录时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date createdAt;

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

    public void setType(String type) 
    {
        this.type = type;
    }

    public String getType() 
    {
        return type;
    }

    public void setSource(String source) 
    {
        this.source = source;
    }

    public String getSource() 
    {
        return source;
    }

    public void setAmount(Long amount) 
    {
        this.amount = amount;
    }

    public Long getAmount() 
    {
        return amount;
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
            .append("userId", getUserId())
            .append("type", getType())
            .append("source", getSource())
            .append("amount", getAmount())
            .append("createdAt", getCreatedAt())
            .toString();
    }
}
