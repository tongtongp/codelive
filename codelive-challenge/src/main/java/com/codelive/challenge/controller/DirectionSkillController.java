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
import com.codelive.challenge.domain.DirectionSkill;
import com.codelive.challenge.service.IDirectionSkillService;
import com.codelive.common.utils.poi.ExcelUtil;
import com.codelive.common.core.page.TableDataInfo;

/**
 * 关联表Controller
 * 
 * @author ruoyi
 * @date 2025-10-24
 */
@RestController
@RequestMapping("/challenge/mapping")
public class DirectionSkillController extends BaseController
{
    @Autowired
    private IDirectionSkillService directionSkillService;

    /**
     * 查询关联表列表
     */
    @PreAuthorize("@ss.hasPermi('challenge:mapping:list')")
    @GetMapping("/list")
    public TableDataInfo list(DirectionSkill directionSkill)
    {
        startPage();
        List<DirectionSkill> list = directionSkillService.selectDirectionSkillList(directionSkill);
        return getDataTable(list);
    }

    /**
     * 导出关联表列表
     */
    @PreAuthorize("@ss.hasPermi('challenge:mapping:export')")
    @Log(title = "关联表", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, DirectionSkill directionSkill)
    {
        List<DirectionSkill> list = directionSkillService.selectDirectionSkillList(directionSkill);
        ExcelUtil<DirectionSkill> util = new ExcelUtil<DirectionSkill>(DirectionSkill.class);
        util.exportExcel(response, list, "关联表数据");
    }

    /**
     * 获取关联表详细信息
     */
    @PreAuthorize("@ss.hasPermi('challenge:mapping:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(directionSkillService.selectDirectionSkillById(id));
    }

    /**
     * 新增关联表
     */
    @PreAuthorize("@ss.hasPermi('challenge:mapping:add')")
    @Log(title = "关联表", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody DirectionSkill directionSkill)
    {
        return toAjax(directionSkillService.insertDirectionSkill(directionSkill));
    }

    /**
     * 修改关联表
     */
    @PreAuthorize("@ss.hasPermi('challenge:mapping:edit')")
    @Log(title = "关联表", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody DirectionSkill directionSkill)
    {
        return toAjax(directionSkillService.updateDirectionSkill(directionSkill));
    }

    /**
     * 删除关联表
     */
    @PreAuthorize("@ss.hasPermi('challenge:mapping:remove')")
    @Log(title = "关联表", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(directionSkillService.deleteDirectionSkillByIds(ids));
    }
}
