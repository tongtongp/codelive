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
import com.codelive.tasks.domain.Task;
import com.codelive.tasks.service.ITaskService;
import com.codelive.common.utils.poi.ExcelUtil;
import com.codelive.common.core.page.TableDataInfo;

/**
 * 任务表Controller
 * 
 * @author ruoyi
 * @date 2025-10-27
 */
@RestController
@RequestMapping("/tasks/task")
public class TaskController extends BaseController
{
    @Autowired
    private ITaskService taskService;

    /**
     * 查询任务表列表
     */
    @PreAuthorize("@ss.hasPermi('tasks:task:list')")
    @GetMapping("/list")
    public TableDataInfo list(Task task)
    {
        startPage();
        List<Task> list = taskService.selectTaskList(task);
        return getDataTable(list);
    }

    /**
     * 导出任务表列表
     */
    @PreAuthorize("@ss.hasPermi('tasks:task:export')")
    @Log(title = "任务表", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Task task)
    {
        List<Task> list = taskService.selectTaskList(task);
        ExcelUtil<Task> util = new ExcelUtil<Task>(Task.class);
        util.exportExcel(response, list, "任务表数据");
    }

    /**
     * 获取任务表详细信息
     */
    @PreAuthorize("@ss.hasPermi('tasks:task:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(taskService.selectTaskById(id));
    }

    /**
     * 新增任务表
     */
    @PreAuthorize("@ss.hasPermi('tasks:task:add')")
    @Log(title = "任务表", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Task task)
    {
        return toAjax(taskService.insertTask(task));
    }

    /**
     * 修改任务表
     */
    @PreAuthorize("@ss.hasPermi('tasks:task:edit')")
    @Log(title = "任务表", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Task task)
    {
        return toAjax(taskService.updateTask(task));
    }

    /**
     * 删除任务表
     */
    @PreAuthorize("@ss.hasPermi('tasks:task:remove')")
    @Log(title = "任务表", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(taskService.deleteTaskByIds(ids));
    }
}
