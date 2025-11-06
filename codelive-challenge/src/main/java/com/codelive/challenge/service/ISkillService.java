package com.codelive.challenge.service;

import java.util.List;
import com.codelive.challenge.domain.Skill;

/**
 * 技能管理Service接口
 * 
 * @author codelive
 * @date 2025-10-23
 */
public interface ISkillService 
{
    /**
     * 查询技能管理
     * 
     * @param id 技能管理主键
     * @return 技能管理
     */
    public Skill selectSkillById(Long id);

    /**
     * 查询技能管理列表
     * 
     * @param skill 技能管理
     * @return 技能管理集合
     */
    public List<Skill> selectSkillList(Skill skill);

    /**
     * 新增技能管理
     * 
     * @param skill 技能管理
     * @return 结果
     */
    public int insertSkill(Skill skill);

    /**
     * 修改技能管理
     * 
     * @param skill 技能管理
     * @return 结果
     */
    public int updateSkill(Skill skill);

    /**
     * 批量删除技能管理
     * 
     * @param ids 需要删除的技能管理主键集合
     * @return 结果
     */
    public int deleteSkillByIds(Long[] ids);

    /**
     * 删除技能管理信息
     * 
     * @param id 技能管理主键
     * @return 结果
     */
    public int deleteSkillById(Long id);
}
