package com.codelive.tasks.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.codelive.tasks.mapper.RewardMapper;
import com.codelive.tasks.domain.Reward;
import com.codelive.tasks.service.IRewardService;

/**
 * 积分记录Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-10-27
 */
@Service
public class RewardServiceImpl implements IRewardService 
{
    @Autowired
    private RewardMapper rewardMapper;

    /**
     * 查询积分记录
     * 
     * @param id 积分记录主键
     * @return 积分记录
     */
    @Override
    public Reward selectRewardById(Long id)
    {
        return rewardMapper.selectRewardById(id);
    }

    /**
     * 查询积分记录列表
     * 
     * @param reward 积分记录
     * @return 积分记录
     */
    @Override
    public List<Reward> selectRewardList(Reward reward)
    {
        return rewardMapper.selectRewardList(reward);
    }

    /**
     * 新增积分记录
     * 
     * @param reward 积分记录
     * @return 结果
     */
    @Override
    public int insertReward(Reward reward)
    {
        return rewardMapper.insertReward(reward);
    }

    /**
     * 修改积分记录
     * 
     * @param reward 积分记录
     * @return 结果
     */
    @Override
    public int updateReward(Reward reward)
    {
        return rewardMapper.updateReward(reward);
    }

    /**
     * 批量删除积分记录
     * 
     * @param ids 需要删除的积分记录主键
     * @return 结果
     */
    @Override
    public int deleteRewardByIds(Long[] ids)
    {
        return rewardMapper.deleteRewardByIds(ids);
    }

    /**
     * 删除积分记录信息
     * 
     * @param id 积分记录主键
     * @return 结果
     */
    @Override
    public int deleteRewardById(Long id)
    {
        return rewardMapper.deleteRewardById(id);
    }
}
