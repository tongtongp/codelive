package com.codelive.challenge.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.codelive.challenge.mapper.DirectionSkillMapper;
import com.codelive.challenge.domain.DirectionSkill;
import com.codelive.challenge.service.IDirectionSkillService;

/**
 * 关联表Service业务层处理
 *
 * @author ruoyi
 * @date 2025-10-24
 */
@Service
public class DirectionSkillServiceImpl implements IDirectionSkillService
{
    @Autowired
    private DirectionSkillMapper directionSkillMapper;

    /**
     * 查询关联表
     *
     * @param id 关联表主键
     * @return 关联表
     */
    @Override
    public DirectionSkill selectDirectionSkillById(Long id)
    {
        return directionSkillMapper.selectDirectionSkillById(id);
    }

    /**
     * 查询关联表列表
     *
     * @param directionSkill 关联表
     * @return 关联表
     */
    @Override
    public List<DirectionSkill> selectDirectionSkillList(DirectionSkill directionSkill)
    {
        return directionSkillMapper.selectDirectionSkillList(directionSkill);
    }

    /**
     * 新增关联表
     *
     * @param directionSkill 关联表
     * @return 结果
     */
    @Override
    public int insertDirectionSkill(DirectionSkill directionSkill)
    {
        return directionSkillMapper.insertDirectionSkill(directionSkill);
    }

    /**
     * 修改关联表
     *
     * @param directionSkill 关联表
     * @return 结果
     */
    @Override
    public int updateDirectionSkill(DirectionSkill directionSkill)
    {
        return directionSkillMapper.updateDirectionSkill(directionSkill);
    }

    /**
     * 批量删除关联表
     *
     * @param ids 需要删除的关联表主键
     * @return 结果
     */
    @Override
    public int deleteDirectionSkillByIds(Long[] ids)
    {
        return directionSkillMapper.deleteDirectionSkillByIds(ids);
    }

    /**
     * 删除关联表信息
     *
     * @param id 关联表主键
     * @return 结果
     */
    @Override
    public int deleteDirectionSkillById(Long id)
    {
        return directionSkillMapper.deleteDirectionSkillById(id);
    }
}
