package com.codelive.students.controller;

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
import com.codelive.students.domain.UserProgress;
import com.codelive.students.service.IUserProgressService;
import com.codelive.common.utils.poi.ExcelUtil;
import com.codelive.common.core.page.TableDataInfo;

/**
 * 用户记录Controller
 * 
 * @author codelive
 * @date 2025-10-27
 */
@RestController
@RequestMapping("/students/progress")
public class UserProgressController extends BaseController
{
    @Autowired
    private IUserProgressService userProgressService;

    /**
     * 查询用户记录列表
     */
    @PreAuthorize("@ss.hasPermi('students:progress:list')")
    @GetMapping("/list")
    public TableDataInfo list(UserProgress userProgress)
    {
        startPage();
        List<UserProgress> list = userProgressService.selectUserProgressList(userProgress);
        return getDataTable(list);
    }

    /**
     * 导出用户记录列表
     */
    @PreAuthorize("@ss.hasPermi('students:progress:export')")
    @Log(title = "用户记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, UserProgress userProgress)
    {
        List<UserProgress> list = userProgressService.selectUserProgressList(userProgress);
        ExcelUtil<UserProgress> util = new ExcelUtil<UserProgress>(UserProgress.class);
        util.exportExcel(response, list, "用户记录数据");
    }

    /**
     * 获取用户记录详细信息
     */
    @PreAuthorize("@ss.hasPermi('students:progress:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(userProgressService.selectUserProgressById(id));
    }

    /**
     * 新增用户记录
     */
    @PreAuthorize("@ss.hasPermi('students:progress:add')")
    @Log(title = "用户记录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody UserProgress userProgress)
    {
        return toAjax(userProgressService.insertUserProgress(userProgress));
    }

    /**
     * 修改用户记录
     */
    @PreAuthorize("@ss.hasPermi('students:progress:edit')")
    @Log(title = "用户记录", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody UserProgress userProgress)
    {
        return toAjax(userProgressService.updateUserProgress(userProgress));
    }

    /**
     * 删除用户记录
     */
    @PreAuthorize("@ss.hasPermi('students:progress:remove')")
    @Log(title = "用户记录", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(userProgressService.deleteUserProgressByIds(ids));
    }
}
