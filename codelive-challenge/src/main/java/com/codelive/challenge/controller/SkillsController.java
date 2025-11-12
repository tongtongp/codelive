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
import com.codelive.challenge.domain.Skills;
import com.codelive.challenge.service.ISkillsService;
import com.codelive.common.utils.poi.ExcelUtil;
import com.codelive.common.core.page.TableDataInfo;

/**
 * 技能定义Controller
 * 
 * @author ruoyi
 * @date 2025-11-11
 */
@RestController
@RequestMapping("/challenge/skills")
public class SkillsController extends BaseController
{
    @Autowired
    private ISkillsService skillsService;

    /**
     * 查询技能定义列表
     */
    @PreAuthorize("@ss.hasPermi('challenge:skills:list')")
    @GetMapping("/list")
    public TableDataInfo list(Skills skills)
    {
        startPage();
        List<Skills> list = skillsService.selectSkillsList(skills);
        return getDataTable(list);
    }

    /**
     * 导出技能定义列表
     */
    @PreAuthorize("@ss.hasPermi('challenge:skills:export')")
    @Log(title = "技能定义", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Skills skills)
    {
        List<Skills> list = skillsService.selectSkillsList(skills);
        ExcelUtil<Skills> util = new ExcelUtil<Skills>(Skills.class);
        util.exportExcel(response, list, "技能定义数据");
    }

    /**
     * 获取技能定义详细信息
     */
    @PreAuthorize("@ss.hasPermi('challenge:skills:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(skillsService.selectSkillsById(id));
    }

    /**
     * 新增技能定义
     */
    @PreAuthorize("@ss.hasPermi('challenge:skills:add')")
    @Log(title = "技能定义", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Skills skills)
    {
        return toAjax(skillsService.insertSkills(skills));
    }

    /**
     * 修改技能定义
     */
    @PreAuthorize("@ss.hasPermi('challenge:skills:edit')")
    @Log(title = "技能定义", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Skills skills)
    {
        return toAjax(skillsService.updateSkills(skills));
    }

    /**
     * 删除技能定义
     */
    @PreAuthorize("@ss.hasPermi('challenge:skills:remove')")
    @Log(title = "技能定义", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(skillsService.deleteSkillsByIds(ids));
    }
}
