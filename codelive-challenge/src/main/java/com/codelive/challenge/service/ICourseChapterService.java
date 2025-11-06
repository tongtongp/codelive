package com.codelive.challenge.service;

import java.util.List;
import com.codelive.challenge.domain.CourseChapter;

/**
 * 章节管理Service接口
 * 
 * @author codelive
 * @date 2025-10-24
 */
public interface ICourseChapterService 
{
    /**
     * 查询章节管理
     * 
     * @param id 章节管理主键
     * @return 章节管理
     */
    public CourseChapter selectCourseChapterById(Long id);

    /**
     * 查询章节管理列表
     * 
     * @param courseChapter 章节管理
     * @return 章节管理集合
     */
    public List<CourseChapter> selectCourseChapterList(CourseChapter courseChapter);

    /**
     * 新增章节管理
     * 
     * @param courseChapter 章节管理
     * @return 结果
     */
    public int insertCourseChapter(CourseChapter courseChapter);

    /**
     * 修改章节管理
     * 
     * @param courseChapter 章节管理
     * @return 结果
     */
    public int updateCourseChapter(CourseChapter courseChapter);

    /**
     * 批量删除章节管理
     * 
     * @param ids 需要删除的章节管理主键集合
     * @return 结果
     */
    public int deleteCourseChapterByIds(Long[] ids);

    /**
     * 删除章节管理信息
     * 
     * @param id 章节管理主键
     * @return 结果
     */
    public int deleteCourseChapterById(Long id);
}
