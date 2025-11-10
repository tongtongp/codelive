package com.codelive.students.service.impl;

import java.util.List;
import java.util.Date;
import java.util.Calendar;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.codelive.students.mapper.UserExtendMapper;
import com.codelive.students.domain.UserExtend;
import com.codelive.students.service.IUserExtendService;

/**
 * 用户扩展信息Service业务层处理
 * 
 * @author codelive
 * @date 2025-11-07
 */
@Service
public class UserExtendServiceImpl implements IUserExtendService 
{
    @Autowired
    private UserExtendMapper userExtendMapper;

    /**
     * 查询用户扩展信息
     * 
     * @param userId 用户扩展信息主键
     * @return 用户扩展信息
     */
    @Override
    public UserExtend selectUserExtendByUserId(Long userId)
    {
        return userExtendMapper.selectUserExtendByUserId(userId);
    }

    /**
     * 查询用户扩展信息列表
     * 
     * @param userExtend 用户扩展信息
     * @return 用户扩展信息
     */
    @Override
    public List<UserExtend> selectUserExtendList(UserExtend userExtend)
    {
        return userExtendMapper.selectUserExtendList(userExtend);
    }

    /**
     * 新增用户扩展信息
     * 
     * @param userExtend 用户扩展信息
     * @return 结果
     */
    @Override
    public int insertUserExtend(UserExtend userExtend)
    {
        return userExtendMapper.insertUserExtend(userExtend);
    }

    /**
     * 修改用户扩展信息
     * 
     * @param userExtend 用户扩展信息
     * @return 结果
     */
    @Override
    public int updateUserExtend(UserExtend userExtend)
    {
        return userExtendMapper.updateUserExtend(userExtend);
    }

    /**
     * 批量删除用户扩展信息
     * 
     * @param userIds 需要删除的用户扩展信息主键
     * @return 结果
     */
    @Override
    public int deleteUserExtendByUserIds(Long[] userIds)
    {
        return userExtendMapper.deleteUserExtendByUserIds(userIds);
    }

    /**
     * 删除用户扩展信息信息
     * 
     * @param userId 用户扩展信息主键
     * @return 结果
     */
    @Override
    public int deleteUserExtendByUserId(Long userId)
    {
        return userExtendMapper.deleteUserExtendByUserId(userId);
    }

    /**
     * 用户打卡
     * 
     * @param userId 用户ID
     * @return 是否打卡成功
     */
    @Override
    public boolean doCheckin(Long userId)
    {
        // 获取用户扩展信息
        UserExtend userExtend = userExtendMapper.selectUserExtendByUserId(userId);
        
        // 如果用户扩展信息不存在，创建默认的
        if (userExtend == null) {
            userExtend = new UserExtend();
            userExtend.setUserId(userId);
            userExtend.setCheckinCount(0L);
            userExtend.setPoints(0L);
            userExtendMapper.insertUserExtend(userExtend);
        }
        
        // 检查今天是否已经打卡
        Date today = new Date();
        Date lastCheckinDate = userExtend.getLastCheckinDate();
        
        if (lastCheckinDate != null && isSameDay(today, lastCheckinDate)) {
            return false; // 今日已打卡
        }
        
        // 更新打卡信息
        userExtend.setLastCheckinDate(today);
        Long currentCount = userExtend.getCheckinCount();
        if (currentCount == null) {
            currentCount = 0L;
        }
        userExtend.setCheckinCount(currentCount + 1);
        
        // 更新数据库
        userExtendMapper.updateUserExtend(userExtend);
        
        return true;
    }
    
    /**
     * 判断两个日期是否为同一天
     */
    private boolean isSameDay(Date date1, Date date2) {
        Calendar cal1 = Calendar.getInstance();
        cal1.setTime(date1);
        Calendar cal2 = Calendar.getInstance();
        cal2.setTime(date2);
        
        return cal1.get(Calendar.YEAR) == cal2.get(Calendar.YEAR) &&
               cal1.get(Calendar.DAY_OF_YEAR) == cal2.get(Calendar.DAY_OF_YEAR);
    }

    /**
     * 更新用户学习方向
     * 
     * @param userId 用户ID
     * @param learningDirection 学习方向
     * @return 是否更新成功
     */
    @Override
    public boolean updateLearningDirection(Long userId, String learningDirection) {
        // 获取用户扩展信息
        UserExtend userExtend = userExtendMapper.selectUserExtendByUserId(userId);
        
        // 如果用户扩展信息不存在，创建新的记录
        if (userExtend == null) {
            userExtend = new UserExtend();
            userExtend.setUserId(userId);
            userExtend.setLearningDirection(learningDirection);
            userExtend.setCheckinCount(0L);
            userExtend.setPoints(0L);
            userExtend.setCreatedTime(new Date());
            userExtend.setUpdatedTime(new Date());
            return userExtendMapper.insertUserExtend(userExtend) > 0;
        } else {
            // 更新学习方向
            userExtend.setLearningDirection(learningDirection);
            userExtend.setUpdatedTime(new Date());
            return userExtendMapper.updateUserExtend(userExtend) > 0;
        }
    }
}
