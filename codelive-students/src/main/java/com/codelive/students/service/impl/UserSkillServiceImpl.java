package com.codelive.students.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.codelive.students.mapper.UserSkillMapper;
import com.codelive.students.domain.UserSkill;
import com.codelive.students.service.IUserSkillService;

/**
 * 技能进度表Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-10-27
 */
@Service
public class UserSkillServiceImpl implements IUserSkillService 
{
    @Autowired
    private UserSkillMapper userSkillMapper;

    /**
     * 查询技能进度表
     * 
     * @param id 技能进度表主键
     * @return 技能进度表
     */
    @Override
    public UserSkill selectUserSkillById(Long id)
    {
        return userSkillMapper.selectUserSkillById(id);
    }

    /**
     * 查询技能进度表列表
     * 
     * @param userSkill 技能进度表
     * @return 技能进度表
     */
    @Override
    public List<UserSkill> selectUserSkillList(UserSkill userSkill)
    {
        return userSkillMapper.selectUserSkillList(userSkill);
    }

    /**
     * 新增技能进度表
     * 
     * @param userSkill 技能进度表
     * @return 结果
     */
    @Override
    public int insertUserSkill(UserSkill userSkill)
    {
        return userSkillMapper.insertUserSkill(userSkill);
    }

    /**
     * 修改技能进度表
     * 
     * @param userSkill 技能进度表
     * @return 结果
     */
    @Override
    public int updateUserSkill(UserSkill userSkill)
    {
        return userSkillMapper.updateUserSkill(userSkill);
    }

    /**
     * 批量删除技能进度表
     * 
     * @param ids 需要删除的技能进度表主键
     * @return 结果
     */
    @Override
    public int deleteUserSkillByIds(Long[] ids)
    {
        return userSkillMapper.deleteUserSkillByIds(ids);
    }

    /**
     * 删除技能进度表信息
     * 
     * @param id 技能进度表主键
     * @return 结果
     */
    @Override
    public int deleteUserSkillById(Long id)
    {
        return userSkillMapper.deleteUserSkillById(id);
    }
}
