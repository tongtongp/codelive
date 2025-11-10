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
import com.codelive.students.domain.UserExtend;
import com.codelive.students.service.IUserExtendService;
import com.codelive.common.utils.poi.ExcelUtil;
import com.codelive.common.core.page.TableDataInfo;
import com.codelive.common.utils.SecurityUtils;

/**
 * 用户扩展信息Controller
 * 
 * @author codelive
 * @date 2025-11-07
 */
@RestController
@RequestMapping("/students/extend")
public class UserExtendController extends BaseController
{
    @Autowired
    private IUserExtendService userExtendService;

    /**
     * 查询用户扩展信息列表
     */
    @PreAuthorize("@ss.hasPermi('students:extend:list')")
    @GetMapping("/list")
    public TableDataInfo list(UserExtend userExtend)
    {
        startPage();
        List<UserExtend> list = userExtendService.selectUserExtendList(userExtend);
        return getDataTable(list);
    }

    /**
     * 导出用户扩展信息列表
     */
    @PreAuthorize("@ss.hasPermi('students:extend:export')")
    @Log(title = "用户扩展信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, UserExtend userExtend)
    {
        List<UserExtend> list = userExtendService.selectUserExtendList(userExtend);
        ExcelUtil<UserExtend> util = new ExcelUtil<UserExtend>(UserExtend.class);
        util.exportExcel(response, list, "用户扩展信息数据");
    }

    /**
     * 获取用户扩展信息详细信息
     */
    @PreAuthorize("@ss.hasPermi('students:extend:query')")
    @GetMapping(value = "/{userId}")
    public AjaxResult getInfo(@PathVariable("userId") Long userId)
    {
        return success(userExtendService.selectUserExtendByUserId(userId));
    }

    /**
     * 新增用户扩展信息
     */
    @PreAuthorize("@ss.hasPermi('students:extend:add')")
    @Log(title = "用户扩展信息", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody UserExtend userExtend)
    {
        return toAjax(userExtendService.insertUserExtend(userExtend));
    }

    /**
     * 修改用户扩展信息
     */
    @PreAuthorize("@ss.hasPermi('students:extend:edit')")
    @Log(title = "用户扩展信息", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody UserExtend userExtend)
    {
        return toAjax(userExtendService.updateUserExtend(userExtend));
    }

    /**
     * 删除用户扩展信息
     */
    @PreAuthorize("@ss.hasPermi('students:extend:remove')")
    @Log(title = "用户扩展信息", businessType = BusinessType.DELETE)
	@DeleteMapping("/{userIds}")
    public AjaxResult remove(@PathVariable Long[] userIds)
    {
        return toAjax(userExtendService.deleteUserExtendByUserIds(userIds));
    }

    /**
     * 获取当前用户扩展信息（用于打卡功能）
     */
    @GetMapping("/current")
    public AjaxResult getCurrentUserExtend()
    {
        Long userId = SecurityUtils.getUserId();
        UserExtend userExtend = userExtendService.selectUserExtendByUserId(userId);
        if (userExtend == null) {
            // 如果用户扩展信息不存在，创建默认的
            userExtend = new UserExtend();
            userExtend.setUserId(userId);
            userExtend.setCheckinCount(0L);
            userExtend.setPoints(0L);
            userExtendService.insertUserExtend(userExtend);
        }
        return success(userExtend);
    }

    /**
     * 用户打卡
     */
    @PostMapping("/checkin")
    @Log(title = "用户打卡", businessType = BusinessType.UPDATE)
    public AjaxResult checkin()
    {
        Long userId = SecurityUtils.getUserId();
        boolean result = userExtendService.doCheckin(userId);
        if (result) {
            return success("打卡成功！");
        } else {
            return error("今日已打卡！");
        }
    }

    /**
     * 更新当前用户学习方向
     */
    @PostMapping("/updateDirection")
    @Log(title = "更新学习方向", businessType = BusinessType.UPDATE)
    public AjaxResult updateLearningDirection(@RequestBody com.codelive.students.dto.UpdateDirectionDto dto)
    {
        Long userId = SecurityUtils.getUserId();
        String learningDirection = dto.getLearningDirection();
        
        if (learningDirection == null || learningDirection.trim().isEmpty()) {
            return error("学习方向不能为空！");
        }
        
        boolean result = userExtendService.updateLearningDirection(userId, learningDirection);
        if (result) {
            return success("学习方向更新成功！");
        } else {
            return error("学习方向更新失败！");
        }
    }
}
