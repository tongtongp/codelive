package com.codelive.students.mapper;

import java.util.List;
import com.codelive.students.domain.UserSkill;

/**
 * 技能进度表Mapper接口
 * 
 * @author ruoyi
 * @date 2025-10-27
 */
public interface UserSkillMapper 
{
    /**
     * 查询技能进度表
     * 
     * @param id 技能进度表主键
     * @return 技能进度表
     */
    public UserSkill selectUserSkillById(Long id);

    /**
     * 查询技能进度表列表
     * 
     * @param userSkill 技能进度表
     * @return 技能进度表集合
     */
    public List<UserSkill> selectUserSkillList(UserSkill userSkill);

    /**
     * 新增技能进度表
     * 
     * @param userSkill 技能进度表
     * @return 结果
     */
    public int insertUserSkill(UserSkill userSkill);

    /**
     * 修改技能进度表
     * 
     * @param userSkill 技能进度表
     * @return 结果
     */
    public int updateUserSkill(UserSkill userSkill);

    /**
     * 删除技能进度表
     * 
     * @param id 技能进度表主键
     * @return 结果
     */
    public int deleteUserSkillById(Long id);

    /**
     * 批量删除技能进度表
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteUserSkillByIds(Long[] ids);
}
