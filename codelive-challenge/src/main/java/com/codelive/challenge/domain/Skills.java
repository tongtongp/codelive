package com.codelive.challenge.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.codelive.common.annotation.Excel;
import com.codelive.common.core.domain.BaseEntity;

/**
 * 技能定义对象 yw_skill
 * 
 * @author ruoyi
 * @date 2025-11-11
 */
public class Skills extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 技能唯一标识 */
    private Long id;

    /** 技能名称 */
    @Excel(name = "技能名称")
    private String name;

    /** 技能描述 */
    @Excel(name = "技能描述")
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
