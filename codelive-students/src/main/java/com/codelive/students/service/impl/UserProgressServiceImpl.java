package com.codelive.students.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.codelive.students.mapper.UserProgressMapper;
import com.codelive.students.domain.UserProgress;
import com.codelive.students.service.IUserProgressService;

/**
 * 用户记录Service业务层处理
 * 
 * @author codelive
 * @date 2025-10-27
 */
@Service
public class UserProgressServiceImpl implements IUserProgressService 
{
    @Autowired
    private UserProgressMapper userProgressMapper;

    /**
     * 查询用户记录
     * 
     * @param id 用户记录主键
     * @return 用户记录
     */
    @Override
    public UserProgress selectUserProgressById(Long id)
    {
        return userProgressMapper.selectUserProgressById(id);
    }

    /**
     * 查询用户记录列表
     * 
     * @param userProgress 用户记录
     * @return 用户记录
     */
    @Override
    public List<UserProgress> selectUserProgressList(UserProgress userProgress)
    {
        return userProgressMapper.selectUserProgressList(userProgress);
    }

    /**
     * 新增用户记录
     * 
     * @param userProgress 用户记录
     * @return 结果
     */
    @Override
    public int insertUserProgress(UserProgress userProgress)
    {
        return userProgressMapper.insertUserProgress(userProgress);
    }

    /**
     * 修改用户记录
     * 
     * @param userProgress 用户记录
     * @return 结果
     */
    @Override
    public int updateUserProgress(UserProgress userProgress)
    {
        return userProgressMapper.updateUserProgress(userProgress);
    }

    /**
     * 批量删除用户记录
     * 
     * @param ids 需要删除的用户记录主键
     * @return 结果
     */
    @Override
    public int deleteUserProgressByIds(Long[] ids)
    {
        return userProgressMapper.deleteUserProgressByIds(ids);
    }

    /**
     * 删除用户记录信息
     * 
     * @param id 用户记录主键
     * @return 结果
     */
    @Override
    public int deleteUserProgressById(Long id)
    {
        return userProgressMapper.deleteUserProgressById(id);
    }
}
