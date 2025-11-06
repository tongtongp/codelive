package com.codelive.tasks.service;

import java.util.List;
import com.codelive.tasks.domain.Reward;

/**
 * 积分记录Service接口
 * 
 * @author ruoyi
 * @date 2025-10-27
 */
public interface IRewardService 
{
    /**
     * 查询积分记录
     * 
     * @param id 积分记录主键
     * @return 积分记录
     */
    public Reward selectRewardById(Long id);

    /**
     * 查询积分记录列表
     * 
     * @param reward 积分记录
     * @return 积分记录集合
     */
    public List<Reward> selectRewardList(Reward reward);

    /**
     * 新增积分记录
     * 
     * @param reward 积分记录
     * @return 结果
     */
    public int insertReward(Reward reward);

    /**
     * 修改积分记录
     * 
     * @param reward 积分记录
     * @return 结果
     */
    public int updateReward(Reward reward);

    /**
     * 批量删除积分记录
     * 
     * @param ids 需要删除的积分记录主键集合
     * @return 结果
     */
    public int deleteRewardByIds(Long[] ids);

    /**
     * 删除积分记录信息
     * 
     * @param id 积分记录主键
     * @return 结果
     */
    public int deleteRewardById(Long id);
}
