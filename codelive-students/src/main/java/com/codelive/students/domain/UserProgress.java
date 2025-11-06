package com.codelive.students.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.codelive.common.annotation.Excel;
import com.codelive.common.core.domain.BaseEntity;

/**
 * 用户记录对象 yw_user_progress
 * 
 * @author codelive
 * @date 2025-10-27
 */
public class UserProgress extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** ID */
    private Long id;

    /** 用户ID */
    @Excel(name = "用户ID")
    private Long userId;

    /** 当前学习方向ID */
    @Excel(name = "当前学习方向ID")
    private Long currentDirectionId;

    /** 当前用户积分 */
    @Excel(name = "当前用户积分")
    private Long points;

    /** 最后更新时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "最后更新时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date lastUpdate;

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

    public void setCurrentDirectionId(Long currentDirectionId) 
    {
        this.currentDirectionId = currentDirectionId;
    }

    public Long getCurrentDirectionId() 
    {
        return currentDirectionId;
    }

    public void setPoints(Long points) 
    {
        this.points = points;
    }

    public Long getPoints() 
    {
        return points;
    }

    public void setLastUpdate(Date lastUpdate) 
    {
        this.lastUpdate = lastUpdate;
    }

    public Date getLastUpdate() 
    {
        return lastUpdate;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("userId", getUserId())
            .append("currentDirectionId", getCurrentDirectionId())
            .append("points", getPoints())
            .append("lastUpdate", getLastUpdate())
            .toString();
    }
}
