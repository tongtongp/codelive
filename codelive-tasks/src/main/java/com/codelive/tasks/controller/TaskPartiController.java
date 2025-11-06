package com.codelive.tasks.controller;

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
import com.codelive.tasks.domain.TaskParti;
import com.codelive.tasks.service.ITaskPartiService;
import com.codelive.common.utils.poi.ExcelUtil;
import com.codelive.common.core.page.TableDataInfo;

/**
 * 任务参与记录Controller
 * 
 * @author ruoyi
 * @date 2025-10-27
 */
@RestController
@RequestMapping("/tasks/participate")
public class TaskPartiController extends BaseController
{
    @Autowired
    private ITaskPartiService taskPartiService;

    /**
     * 查询任务参与记录列表
     */
    @PreAuthorize("@ss.hasPermi('tasks:participate:list')")
    @GetMapping("/list")
    public TableDataInfo list(TaskParti taskParti)
    {
        startPage();
        List<TaskParti> list = taskPartiService.selectTaskPartiList(taskParti);
        return getDataTable(list);
    }

    /**
     * 导出任务参与记录列表
     */
    @PreAuthorize("@ss.hasPermi('tasks:participate:export')")
    @Log(title = "任务参与记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, TaskParti taskParti)
    {
        List<TaskParti> list = taskPartiService.selectTaskPartiList(taskParti);
        ExcelUtil<TaskParti> util = new ExcelUtil<TaskParti>(TaskParti.class);
        util.exportExcel(response, list, "任务参与记录数据");
    }

    /**
     * 获取任务参与记录详细信息
     */
    @PreAuthorize("@ss.hasPermi('tasks:participate:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(taskPartiService.selectTaskPartiById(id));
    }

    /**
     * 新增任务参与记录
     */
    @PreAuthorize("@ss.hasPermi('tasks:participate:add')")
    @Log(title = "任务参与记录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody TaskParti taskParti)
    {
        return toAjax(taskPartiService.insertTaskParti(taskParti));
    }

    /**
     * 修改任务参与记录
     */
    @PreAuthorize("@ss.hasPermi('tasks:participate:edit')")
    @Log(title = "任务参与记录", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody TaskParti taskParti)
    {
        return toAjax(taskPartiService.updateTaskParti(taskParti));
    }

    /**
     * 删除任务参与记录
     */
    @PreAuthorize("@ss.hasPermi('tasks:participate:remove')")
    @Log(title = "任务参与记录", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(taskPartiService.deleteTaskPartiByIds(ids));
    }
}
