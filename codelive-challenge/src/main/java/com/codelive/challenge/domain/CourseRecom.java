package com.codelive.challenge.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.codelive.common.annotation.Excel;
import com.codelive.common.core.domain.BaseEntity;

/**
 * 课程推荐资源对象 yw_course_recom
 * 
 * @author codelive
 * @date 2025-10-24
 */
public class CourseRecom extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 推荐资源唯一标识 */
    private Long id;

    /** 所属章节 ID */
    @Excel(name = "所属章节 ID")
    private Long chapterId;

    /** 推荐资源标题 */
    @Excel(name = "推荐资源标题")
    private String title;

    /** 推荐资源链接 */
    @Excel(name = "推荐资源链接")
    private String url;

    /** 推荐资源类型 */
    @Excel(name = "推荐资源类型")
    private String type;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setChapterId(Long chapterId) 
    {
        this.chapterId = chapterId;
    }

    public Long getChapterId() 
    {
        return chapterId;
    }
    public void setTitle(String title) 
    {
        this.title = title;
    }

    public String getTitle() 
    {
        return title;
    }
    public void setUrl(String url) 
    {
        this.url = url;
    }

    public String getUrl() 
    {
        return url;
    }
    public void setType(String type) 
    {
        this.type = type;
    }

    public String getType() 
    {
        return type;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("chapterId", getChapterId())
            .append("title", getTitle())
            .append("url", getUrl())
            .append("type", getType())
            .toString();
    }
}
