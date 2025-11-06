package com.codelive.challenge.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.codelive.common.annotation.Excel;
import com.codelive.common.core.domain.BaseEntity;

/**
 * 职业方向对象 yw_direction
 * 
 * @author codelive
 * @date 2025-10-24
 */
public class Direction extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 方向唯一标识 */
    private Long id;

    /** 方向名称（如前端/后端/AI等） */
    @Excel(name = "方向名称", readConverterExp = "如=前端/后端/AI等")
    private String name;

    /** 方向描述 */
    @Excel(name = "方向描述")
    private String description;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public void setName(String name) 
    {
        this.name = name;
    }

    public String getName() 
    {
        return name;
    }

    public void setDescription(String description) 
    {
        this.description = description;
    }

    public String getDescription() 
    {
        return description;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("name", getName())
            .append("description", getDescription())
            .toString();
    }
}
