package com.codelive.challenge.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import com.codelive.common.utils.StringUtils;
import org.springframework.transaction.annotation.Transactional;
import com.codelive.challenge.domain.CourseRecom;
import com.codelive.challenge.mapper.CourseChapterMapper;
import com.codelive.challenge.domain.CourseChapter;
import com.codelive.challenge.service.ICourseChapterService;

/**
 * 章节管理Service业务层处理
 * 
 * @author codelive
 * @date 2025-10-24
 */
@Service
public class CourseChapterServiceImpl implements ICourseChapterService 
{
    @Autowired
    private CourseChapterMapper courseChapterMapper;

    /**
     * 查询章节管理
     * 
     * @param id 章节管理主键
     * @return 章节管理
     */
    @Override
    public CourseChapter selectCourseChapterById(Long id)
    {
        return courseChapterMapper.selectCourseChapterById(id);
    }

    /**
     * 查询章节管理列表
     * 
     * @param courseChapter 章节管理
     * @return 章节管理
     */
    @Override
    public List<CourseChapter> selectCourseChapterList(CourseChapter courseChapter)
    {
        return courseChapterMapper.selectCourseChapterList(courseChapter);
    }

    /**
     * 新增章节管理
     * 
     * @param courseChapter 章节管理
     * @return 结果
     */
    @Transactional
    @Override
    public int insertCourseChapter(CourseChapter courseChapter)
    {
        int rows = courseChapterMapper.insertCourseChapter(courseChapter);
        insertCourseRecom(courseChapter);
        return rows;
    }

    /**
     * 修改章节管理
     * 
     * @param courseChapter 章节管理
     * @return 结果
     */
    @Transactional
    @Override
    public int updateCourseChapter(CourseChapter courseChapter)
    {
        courseChapterMapper.deleteCourseRecomByChapterId(courseChapter.getId());
        insertCourseRecom(courseChapter);
        return courseChapterMapper.updateCourseChapter(courseChapter);
    }

    /**
     * 批量删除章节管理
     * 
     * @param ids 需要删除的章节管理主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteCourseChapterByIds(Long[] ids)
    {
        courseChapterMapper.deleteCourseRecomByChapterIds(ids);
        return courseChapterMapper.deleteCourseChapterByIds(ids);
    }

    /**
     * 删除章节管理信息
     * 
     * @param id 章节管理主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteCourseChapterById(Long id)
    {
        courseChapterMapper.deleteCourseRecomByChapterId(id);
        return courseChapterMapper.deleteCourseChapterById(id);
    }

    /**
     * 新增课程推荐资源信息
     * 
     * @param courseChapter 章节管理对象
     */
    public void insertCourseRecom(CourseChapter courseChapter)
    {
        List<CourseRecom> courseRecomList = courseChapter.getCourseRecomList();
        Long id = courseChapter.getId();
        if (StringUtils.isNotNull(courseRecomList))
        {
            List<CourseRecom> list = new ArrayList<CourseRecom>();
            for (CourseRecom courseRecom : courseRecomList)
            {
                courseRecom.setChapterId(id);
                list.add(courseRecom);
            }
            if (list.size() > 0)
            {
                courseChapterMapper.batchCourseRecom(list);
            }
        }
    }
}
