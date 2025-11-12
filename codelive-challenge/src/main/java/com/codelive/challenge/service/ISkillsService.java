package com.codelive.challenge.service;

import java.util.List;
import com.codelive.challenge.domain.Skills;

/**
 * 技能定义Service接口
 * 
 * @author ruoyi
 * @date 2025-11-11
 */
public interface ISkillsService 
{
    /**
     * 查询技能定义
     * 
     * @param id 技能定义主键
     * @return 技能定义
     */
    public Skills selectSkillsById(Long id);

    /**
     * 查询技能定义列表
     * 
     * @param skills 技能定义
     * @return 技能定义集合
     */
    public List<Skills> selectSkillsList(Skills skills);

    /**
     * 新增技能定义
     * 
     * @param skills 技能定义
     * @return 结果
     */
    public int insertSkills(Skills skills);

    /**
     * 修改技能定义
     * 
     * @param skills 技能定义
     * @return 结果
     */
    public int updateSkills(Skills skills);

    /**
     * 批量删除技能定义
     * 
     * @param ids 需要删除的技能定义主键集合
     * @return 结果
     */
    public int deleteSkillsByIds(Long[] ids);

    /**
     * 删除技能定义信息
     * 
     * @param id 技能定义主键
     * @return 结果
     */
    public int deleteSkillsById(Long id);
}
