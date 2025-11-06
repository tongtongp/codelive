package com.codelive.students.service;

import java.util.List;
import com.codelive.students.domain.UserProgress;

/**
 * 用户记录Service接口
 * 
 * @author codelive
 * @date 2025-10-27
 */
public interface IUserProgressService 
{
    /**
     * 查询用户记录
     * 
     * @param id 用户记录主键
     * @return 用户记录
     */
    public UserProgress selectUserProgressById(Long id);

    /**
     * 查询用户记录列表
     * 
     * @param userProgress 用户记录
     * @return 用户记录集合
     */
    public List<UserProgress> selectUserProgressList(UserProgress userProgress);

    /**
     * 新增用户记录
     * 
     * @param userProgress 用户记录
     * @return 结果
     */
    public int insertUserProgress(UserProgress userProgress);

    /**
     * 修改用户记录
     * 
     * @param userProgress 用户记录
     * @return 结果
     */
    public int updateUserProgress(UserProgress userProgress);

    /**
     * 批量删除用户记录
     * 
     * @param ids 需要删除的用户记录主键集合
     * @return 结果
     */
    public int deleteUserProgressByIds(Long[] ids);

    /**
     * 删除用户记录信息
     * 
     * @param id 用户记录主键
     * @return 结果
     */
    public int deleteUserProgressById(Long id);
}
