package com.codelive.challenge.mapper;

import java.util.List;
import com.codelive.challenge.domain.DirectionSkill;
import org.apache.ibatis.annotations.Mapper;

/**
 * 关联表Mapper接口
 *
 * @author ruoyi
 * @date 2025-10-24
 */
@Mapper
public interface DirectionSkillMapper
{
    /**
     * 查询关联表
     *
     * @param id 关联表主键
     * @return 关联表
     */
    public DirectionSkill selectDirectionSkillById(Long id);

    /**
     * 查询关联表列表
     *
     * @param directionSkill 关联表
     * @return 关联表集合
     */
    public List<DirectionSkill> selectDirectionSkillList(DirectionSkill directionSkill);

    /**
     * 新增关联表
     *
     * @param directionSkill 关联表
     * @return 结果
     */
    public int insertDirectionSkill(DirectionSkill directionSkill);

    /**
     * 修改关联表
     *
     * @param directionSkill 关联表
     * @return 结果
     */
    public int updateDirectionSkill(DirectionSkill directionSkill);

    /**
     * 删除关联表
     *
     * @param id 关联表主键
     * @return 结果
     */
    public int deleteDirectionSkillById(Long id);

    /**
     * 批量删除关联表
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteDirectionSkillByIds(Long[] ids);
}
