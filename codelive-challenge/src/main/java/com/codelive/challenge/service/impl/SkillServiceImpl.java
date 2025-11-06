package com.codelive.challenge.service.impl;

import java.util.List;

import com.codelive.challenge.service.ISkillService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.codelive.challenge.mapper.SkillMapper;
import com.codelive.challenge.domain.Skill;

/**
 * 技能管理Service业务层处理
 * 
 * @author codelive
 * @date 2025-10-23
 */
@Service
public class SkillServiceImpl implements ISkillService
{
    @Autowired
    private SkillMapper skillMapper;

    /**
     * 查询技能管理
     * 
     * @param id 技能管理主键
     * @return 技能管理
     */
    @Override
    public Skill selectSkillById(Long id)
    {
        return skillMapper.selectSkillById(id);
    }

    /**
     * 查询技能管理列表
     * 
     * @param skill 技能管理
     * @return 技能管理
     */
    @Override
    public List<Skill> selectSkillList(Skill skill)
    {
        return skillMapper.selectSkillList(skill);
    }

    /**
     * 新增技能管理
     * 
     * @param skill 技能管理
     * @return 结果
     */
    @Override
    public int insertSkill(Skill skill)
    {
        return skillMapper.insertSkill(skill);
    }

    /**
     * 修改技能管理
     * 
     * @param skill 技能管理
     * @return 结果
     */
    @Override
    public int updateSkill(Skill skill)
    {
        return skillMapper.updateSkill(skill);
    }

    /**
     * 批量删除技能管理
     * 
     * @param ids 需要删除的技能管理主键
     * @return 结果
     */
    @Override
    public int deleteSkillByIds(Long[] ids)
    {
        return skillMapper.deleteSkillByIds(ids);
    }

    /**
     * 删除技能管理信息
     * 
     * @param id 技能管理主键
     * @return 结果
     */
    @Override
    public int deleteSkillById(Long id)
    {
        return skillMapper.deleteSkillById(id);
    }
}
