package com.codelive.challenge.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.codelive.common.annotation.Log;
import com.codelive.common.core.controller.BaseController;
import com.codelive.common.core.domain.AjaxResult;
import com.codelive.common.enums.BusinessType;
import com.codelive.challenge.domain.CourseChapter;
import com.codelive.challenge.service.ICourseChapterService;
import com.codelive.common.utils.poi.ExcelUtil;
import com.codelive.common.core.page.TableDataInfo;

/**
 * 章节管理Controller
 * 
 * @author codelive
 * @date 2025-10-24
 */
@RestController
@RequestMapping("/challenge/chapter")
public class CourseChapterController extends BaseController
{
    @Autowired
    private ICourseChapterService courseChapterService;

    /**
     * 查询章节管理列表
     */
    @PreAuthorize("@ss.hasPermi('challenge:chapter:list')")
    @GetMapping("/list")
    public TableDataInfo list(CourseChapter courseChapter)
    {
        startPage();
        List<CourseChapter> list = courseChapterService.selectCourseChapterList(courseChapter);
        return getDataTable(list);
    }

    /**
     * 导出章节管理列表
     */
    @PreAuthorize("@ss.hasPermi('challenge:chapter:export')")
    @Log(title = "章节管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, CourseChapter courseChapter)
    {
        List<CourseChapter> list = courseChapterService.selectCourseChapterList(courseChapter);
        ExcelUtil<CourseChapter> util = new ExcelUtil<CourseChapter>(CourseChapter.class);
        util.exportExcel(response, list, "章节管理数据");
    }

    /**
     * 获取章节管理详细信息
     */
    @PreAuthorize("@ss.hasPermi('challenge:chapter:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(courseChapterService.selectCourseChapterById(id));
    }

    /**
     * 新增章节管理
     */
    @PreAuthorize("@ss.hasPermi('challenge:chapter:add')")
    @Log(title = "章节管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody CourseChapter courseChapter)
    {
        return toAjax(courseChapterService.insertCourseChapter(courseChapter));
    }

    /**
     * 修改章节管理
     */
    @PreAuthorize("@ss.hasPermi('challenge:chapter:edit')")
    @Log(title = "章节管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody CourseChapter courseChapter)
    {
        return toAjax(courseChapterService.updateCourseChapter(courseChapter));
    }

    /**
     * 删除章节管理
     */
    @PreAuthorize("@ss.hasPermi('challenge:chapter:remove')")
    @Log(title = "章节管理", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(courseChapterService.deleteCourseChapterByIds(ids));
    }
}
