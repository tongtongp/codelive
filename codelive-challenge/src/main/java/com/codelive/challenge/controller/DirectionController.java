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
import com.codelive.challenge.domain.Direction;
import com.codelive.challenge.service.IDirectionService;
import com.codelive.common.utils.poi.ExcelUtil;
import com.codelive.common.core.page.TableDataInfo;

/**
 * 职业方向Controller
 * 
 * @author codelive
 * @date 2025-10-24
 */
@RestController
@RequestMapping("/challenge/direction")
public class DirectionController extends BaseController
{
    @Autowired
    private IDirectionService directionService;

    /**
     * 查询职业方向列表
     */
    @PreAuthorize("@ss.hasPermi('challenge:direction:list')")
    @GetMapping("/list")
    public TableDataInfo list(Direction direction)
    {
        startPage();
        List<Direction> list = directionService.selectDirectionList(direction);
        return getDataTable(list);
    }

    /**
     * 导出职业方向列表
     */
    @PreAuthorize("@ss.hasPermi('challenge:direction:export')")
    @Log(title = "职业方向", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Direction direction)
    {
        List<Direction> list = directionService.selectDirectionList(direction);
        ExcelUtil<Direction> util = new ExcelUtil<Direction>(Direction.class);
        util.exportExcel(response, list, "职业方向数据");
    }

    /**
     * 获取职业方向详细信息
     */
    @PreAuthorize("@ss.hasPermi('challenge:direction:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(directionService.selectDirectionById(id));
    }

    /**
     * 新增职业方向
     */
    @PreAuthorize("@ss.hasPermi('challenge:direction:add')")
    @Log(title = "职业方向", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Direction direction)
    {
        return toAjax(directionService.insertDirection(direction));
    }

    /**
     * 修改职业方向
     */
    @PreAuthorize("@ss.hasPermi('challenge:direction:edit')")
    @Log(title = "职业方向", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Direction direction)
    {
        return toAjax(directionService.updateDirection(direction));
    }

    /**
     * 删除职业方向
     */
    @PreAuthorize("@ss.hasPermi('challenge:direction:remove')")
    @Log(title = "职业方向", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(directionService.deleteDirectionByIds(ids));
    }
}
