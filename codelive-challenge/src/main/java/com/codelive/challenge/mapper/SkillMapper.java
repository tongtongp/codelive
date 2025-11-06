package com.codelive.challenge.mapper;

import java.util.List;
import com.codelive.challenge.domain.Skill;
import org.apache.ibatis.annotations.Mapper;

/**
 * 技能管理Mapper接口
 * 
 * @author codelive
 * @date 2025-10-23
 */
@Mapper
public interface SkillMapper 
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
     * 删除技能管理
     * 
     * @param id 技能管理主键
     * @return 结果
     */
    public int deleteSkillById(Long id);

    /**
     * 批量删除技能管理
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteSkillByIds(Long[] ids);
}
