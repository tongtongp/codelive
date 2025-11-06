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
import com.codelive.students.domain.UserSkill;
import com.codelive.students.service.IUserSkillService;
import com.codelive.common.utils.poi.ExcelUtil;
import com.codelive.common.core.page.TableDataInfo;

/**
 * 技能进度表Controller
 * 
 * @author ruoyi
 * @date 2025-10-27
 */
@RestController
@RequestMapping("/students/skill")
public class UserSkillController extends BaseController
{
    @Autowired
    private IUserSkillService userSkillService;

    /**
     * 查询技能进度表列表
     */
    @PreAuthorize("@ss.hasPermi('students:skill:list')")
    @GetMapping("/list")
    public TableDataInfo list(UserSkill userSkill)
    {
        startPage();
        List<UserSkill> list = userSkillService.selectUserSkillList(userSkill);
        return getDataTable(list);
    }

    /**
     * 导出技能进度表列表
     */
    @PreAuthorize("@ss.hasPermi('students:skill:export')")
    @Log(title = "技能进度表", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, UserSkill userSkill)
    {
        List<UserSkill> list = userSkillService.selectUserSkillList(userSkill);
        ExcelUtil<UserSkill> util = new ExcelUtil<UserSkill>(UserSkill.class);
        util.exportExcel(response, list, "技能进度表数据");
    }

    /**
     * 获取技能进度表详细信息
     */
    @PreAuthorize("@ss.hasPermi('students:skill:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(userSkillService.selectUserSkillById(id));
    }

    /**
     * 新增技能进度表
     */
    @PreAuthorize("@ss.hasPermi('students:skill:add')")
    @Log(title = "技能进度表", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody UserSkill userSkill)
    {
        return toAjax(userSkillService.insertUserSkill(userSkill));
    }

    /**
     * 修改技能进度表
     */
    @PreAuthorize("@ss.hasPermi('students:skill:edit')")
    @Log(title = "技能进度表", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody UserSkill userSkill)
    {
        return toAjax(userSkillService.updateUserSkill(userSkill));
    }

    /**
     * 删除技能进度表
     */
    @PreAuthorize("@ss.hasPermi('students:skill:remove')")
    @Log(title = "技能进度表", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(userSkillService.deleteUserSkillByIds(ids));
    }
}
