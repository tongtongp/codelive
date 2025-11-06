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
import com.codelive.challenge.domain.Assignment;
import com.codelive.challenge.service.IAssignmentService;
import com.codelive.common.utils.poi.ExcelUtil;
import com.codelive.common.core.page.TableDataInfo;

/**
 * 挑战题库Controller
 * 
 * @author codelive
 * @date 2025-10-24
 */
@RestController
@RequestMapping("/challenge/assignment")
public class AssignmentController extends BaseController
{
    @Autowired
    private IAssignmentService assignmentService;

    /**
     * 查询挑战题库列表
     */
    @PreAuthorize("@ss.hasPermi('challenge:assignment:list')")
    @GetMapping("/list")
    public TableDataInfo list(Assignment assignment)
    {
        startPage();
        List<Assignment> list = assignmentService.selectAssignmentList(assignment);
        return getDataTable(list);
    }

    /**
     * 导出挑战题库列表
     */
    @PreAuthorize("@ss.hasPermi('challenge:assignment:export')")
    @Log(title = "挑战题库", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Assignment assignment)
    {
        List<Assignment> list = assignmentService.selectAssignmentList(assignment);
        ExcelUtil<Assignment> util = new ExcelUtil<Assignment>(Assignment.class);
        util.exportExcel(response, list, "挑战题库数据");
    }

    /**
     * 获取挑战题库详细信息
     */
    @PreAuthorize("@ss.hasPermi('challenge:assignment:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(assignmentService.selectAssignmentById(id));
    }

    /**
     * 新增挑战题库
     */
    @PreAuthorize("@ss.hasPermi('challenge:assignment:add')")
    @Log(title = "挑战题库", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Assignment assignment)
    {
        return toAjax(assignmentService.insertAssignment(assignment));
    }

    /**
     * 修改挑战题库
     */
    @PreAuthorize("@ss.hasPermi('challenge:assignment:edit')")
    @Log(title = "挑战题库", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Assignment assignment)
    {
        return toAjax(assignmentService.updateAssignment(assignment));
    }

    /**
     * 删除挑战题库
     */
    @PreAuthorize("@ss.hasPermi('challenge:assignment:remove')")
    @Log(title = "挑战题库", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(assignmentService.deleteAssignmentByIds(ids));
    }
}
