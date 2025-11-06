package com.codelive.challenge.domain;

import java.util.List;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.codelive.common.annotation.Excel;
import com.codelive.common.core.domain.BaseEntity;

/**
 * 章节管理对象 yw_course_chapter
 * 
 * @author codelive
 * @date 2025-10-24
 */
public class CourseChapter extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 章节唯一标识 */
    private Long id;

    /** 所属课程 ID（外键） */
    @Excel(name = "所属课程 ID", readConverterExp = "外=键")
    private Long courseId;

    /** 章节标题 */
    @Excel(name = "章节标题")
    private String title;

    /** 章节顺序（用于前端展示） */
    @Excel(name = "章节顺序", readConverterExp = "用=于前端展示")
    private Long orderIndex;

    /** 本章主文档链接 */
    @Excel(name = "本章主文档链接")
    private String mainDocUrl;

    /** 章节简介或学习目标 */
    @Excel(name = "章节简介或学习目标")
    private String summary;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "创建时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date createdAt;

    /** 课程推荐资源信息 */
    private List<CourseRecom> courseRecomList;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public void setCourseId(Long courseId) 
    {
        this.courseId = courseId;
    }

    public Long getCourseId() 
    {
        return courseId;
    }

    public void setTitle(String title) 
    {
        this.title = title;
    }

    public String getTitle() 
    {
        return title;
    }

    public void setOrderIndex(Long orderIndex) 
    {
        this.orderIndex = orderIndex;
    }

    public Long getOrderIndex() 
    {
        return orderIndex;
    }

    public void setMainDocUrl(String mainDocUrl) 
    {
        this.mainDocUrl = mainDocUrl;
    }

    public String getMainDocUrl() 
    {
        return mainDocUrl;
    }

    public void setSummary(String summary) 
    {
        this.summary = summary;
    }

    public String getSummary() 
    {
        return summary;
    }

    public void setCreatedAt(Date createdAt) 
    {
        this.createdAt = createdAt;
    }

    public Date getCreatedAt() 
    {
        return createdAt;
    }

    public List<CourseRecom> getCourseRecomList()
    {
        return courseRecomList;
    }

    public void setCourseRecomList(List<CourseRecom> courseRecomList)
    {
        this.courseRecomList = courseRecomList;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("courseId", getCourseId())
            .append("title", getTitle())
            .append("orderIndex", getOrderIndex())
            .append("mainDocUrl", getMainDocUrl())
            .append("summary", getSummary())
            .append("createdAt", getCreatedAt())
            .append("courseRecomList", getCourseRecomList())
            .toString();
    }
}
