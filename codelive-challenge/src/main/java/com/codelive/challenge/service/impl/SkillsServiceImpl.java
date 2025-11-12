package com.codelive.challenge.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.codelive.challenge.mapper.SkillsMapper;
import com.codelive.challenge.domain.Skills;
import com.codelive.challenge.service.ISkillsService;

/**
 * 技能定义Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-11-11
 */
@Service
public class SkillsServiceImpl implements ISkillsService 
{
    @Autowired
    private SkillsMapper skillsMapper;

    /**
     * 查询技能定义
     * 
     * @param id 技能定义主键
     * @return 技能定义
     */
    @Override
    public Skills selectSkillsById(Long id)
    {
        return skillsMapper.selectSkillsById(id);
    }

    /**
     * 查询技能定义列表
     * 
     * @param skills 技能定义
     * @return 技能定义
     */
    @Override
    public List<Skills> selectSkillsList(Skills skills)
    {
        return skillsMapper.selectSkillsList(skills);
    }

    /**
     * 新增技能定义
     * 
     * @param skills 技能定义
     * @return 结果
     */
    @Override
    public int insertSkills(Skills skills)
    {
        return skillsMapper.insertSkills(skills);
    }

    /**
     * 修改技能定义
     * 
     * @param skills 技能定义
     * @return 结果
     */
    @Override
    public int updateSkills(Skills skills)
    {
        return skillsMapper.updateSkills(skills);
    }

    /**
     * 批量删除技能定义
     * 
     * @param ids 需要删除的技能定义主键
     * @return 结果
     */
    @Override
    public int deleteSkillsByIds(Long[] ids)
    {
        return skillsMapper.deleteSkillsByIds(ids);
    }

    /**
     * 删除技能定义信息
     * 
     * @param id 技能定义主键
     * @return 结果
     */
    @Override
    public int deleteSkillsById(Long id)
    {
        return skillsMapper.deleteSkillsById(id);
    }
}
