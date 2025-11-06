package com.codelive.challenge.mapper;

import java.util.List;
import com.codelive.challenge.domain.CourseChapter;
import com.codelive.challenge.domain.CourseRecom;
import org.apache.ibatis.annotations.Mapper;

/**
 * 章节管理Mapper接口
 * 
 * @author codelive
 * @date 2025-10-24
 */
@Mapper
public interface CourseChapterMapper 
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
     * 删除章节管理
     * 
     * @param id 章节管理主键
     * @return 结果
     */
    public int deleteCourseChapterById(Long id);

    /**
     * 批量删除章节管理
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteCourseChapterByIds(Long[] ids);

    /**
     * 批量删除课程推荐资源
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteCourseRecomByChapterIds(Long[] ids);
    
    /**
     * 批量新增课程推荐资源
     * 
     * @param courseRecomList 课程推荐资源列表
     * @return 结果
     */
    public int batchCourseRecom(List<CourseRecom> courseRecomList);
    

    /**
     * 通过章节管理主键删除课程推荐资源信息
     * 
     * @param id 章节管理ID
     * @return 结果
     */
    public int deleteCourseRecomByChapterId(Long id);
}
