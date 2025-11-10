package com.codelive.students.service;

import java.util.List;
import com.codelive.students.domain.UserExtend;

/**
 * 用户扩展信息Service接口
 * 
 * @author codelive
 * @date 2025-11-07
 */
public interface IUserExtendService 
{
    /**
     * 查询用户扩展信息
     * 
     * @param userId 用户扩展信息主键
     * @return 用户扩展信息
     */
    public UserExtend selectUserExtendByUserId(Long userId);

    /**
     * 查询用户扩展信息列表
     * 
     * @param userExtend 用户扩展信息
     * @return 用户扩展信息集合
     */
    public List<UserExtend> selectUserExtendList(UserExtend userExtend);

    /**
     * 新增用户扩展信息
     * 
     * @param userExtend 用户扩展信息
     * @return 结果
     */
    public int insertUserExtend(UserExtend userExtend);

    /**
     * 修改用户扩展信息
     * 
     * @param userExtend 用户扩展信息
     * @return 结果
     */
    public int updateUserExtend(UserExtend userExtend);

    /**
     * 批量删除用户扩展信息
     * 
     * @param userIds 需要删除的用户扩展信息主键集合
     * @return 结果
     */
    public int deleteUserExtendByUserIds(Long[] userIds);

    /**
     * 删除用户扩展信息信息
     * 
     * @param userId 用户扩展信息主键
     * @return 结果
     */
    public int deleteUserExtendByUserId(Long userId);

    /**
     * 用户打卡
     * 
     * @param userId 用户ID
     * @return 是否打卡成功
     */
    public boolean doCheckin(Long userId);

    /**
     * 更新用户学习方向
     * 
     * @param userId 用户ID
     * @param learningDirection 学习方向
     * @return 是否更新成功
     */
    public boolean updateLearningDirection(Long userId, String learningDirection);
}
