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
import com.codelive.tasks.domain.Certification;
import com.codelive.tasks.service.ICertificationService;
import com.codelive.common.utils.poi.ExcelUtil;
import com.codelive.common.core.page.TableDataInfo;

/**
 * 认证证书Controller
 * 
 * @author ruoyi
 * @date 2025-10-27
 */
@RestController
@RequestMapping("/tasks/certification")
public class CertificationController extends BaseController
{
    @Autowired
    private ICertificationService certificationService;

    /**
     * 查询认证证书列表
     */
    @PreAuthorize("@ss.hasPermi('tasks:certification:list')")
    @GetMapping("/list")
    public TableDataInfo list(Certification certification)
    {
        startPage();
        List<Certification> list = certificationService.selectCertificationList(certification);
        return getDataTable(list);
    }

    /**
     * 导出认证证书列表
     */
    @PreAuthorize("@ss.hasPermi('tasks:certification:export')")
    @Log(title = "认证证书", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Certification certification)
    {
        List<Certification> list = certificationService.selectCertificationList(certification);
        ExcelUtil<Certification> util = new ExcelUtil<Certification>(Certification.class);
        util.exportExcel(response, list, "认证证书数据");
    }

    /**
     * 获取认证证书详细信息
     */
    @PreAuthorize("@ss.hasPermi('tasks:certification:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(certificationService.selectCertificationById(id));
    }

    /**
     * 新增认证证书
     */
    @PreAuthorize("@ss.hasPermi('tasks:certification:add')")
    @Log(title = "认证证书", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Certification certification)
    {
        return toAjax(certificationService.insertCertification(certification));
    }

    /**
     * 修改认证证书
     */
    @PreAuthorize("@ss.hasPermi('tasks:certification:edit')")
    @Log(title = "认证证书", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Certification certification)
    {
        return toAjax(certificationService.updateCertification(certification));
    }

    /**
     * 删除认证证书
     */
    @PreAuthorize("@ss.hasPermi('tasks:certification:remove')")
    @Log(title = "认证证书", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(certificationService.deleteCertificationByIds(ids));
    }
}
