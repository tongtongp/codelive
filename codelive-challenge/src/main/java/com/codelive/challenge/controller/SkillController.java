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
import com.codelive.challenge.domain.Skill;
import com.codelive.challenge.service.ISkillService;
import com.codelive.common.utils.poi.ExcelUtil;
import com.codelive.common.core.page.TableDataInfo;

/**
 * 技能管理Controller
 * 
 * @author codelive
 * @date 2025-10-23
 */
@RestController
@RequestMapping("/challenge/skill")
public class SkillController extends BaseController
{
    @Autowired
    private ISkillService skillService;

    /**
     * 查询技能管理列表
     */
    @PreAuthorize("@ss.hasPermi('challenge:skill:list')")
    @GetMapping("/list")
    public TableDataInfo list(Skill skill)
    {
        startPage();
        List<Skill> list = skillService.selectSkillList(skill);
        return getDataTable(list);
    }

    /**
     * 导出技能管理列表
     */
    @PreAuthorize("@ss.hasPermi('challenge:skill:export')")
    @Log(title = "技能管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Skill skill)
    {
        List<Skill> list = skillService.selectSkillList(skill);
        ExcelUtil<Skill> util = new ExcelUtil<Skill>(Skill.class);
        util.exportExcel(response, list, "技能管理数据");
    }

    /**
     * 获取技能管理详细信息
     */
    @PreAuthorize("@ss.hasPermi('challenge:skill:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(skillService.selectSkillById(id));
    }

    /**
     * 新增技能管理
     */
    @PreAuthorize("@ss.hasPermi('challenge:skill:add')")
    @Log(title = "技能管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Skill skill)
    {
        return toAjax(skillService.insertSkill(skill));
    }

    /**
     * 修改技能管理
     */
    @PreAuthorize("@ss.hasPermi('challenge:skill:edit')")
    @Log(title = "技能管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Skill skill)
    {
        return toAjax(skillService.updateSkill(skill));
    }

    /**
     * 删除技能管理
     */
    @PreAuthorize("@ss.hasPermi('challenge:skill:remove')")
    @Log(title = "技能管理", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(skillService.deleteSkillByIds(ids));
    }
}
