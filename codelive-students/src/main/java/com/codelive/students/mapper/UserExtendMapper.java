package com.codelive.students.mapper;

import java.util.List;
import com.codelive.students.domain.UserExtend;

/**
 * 用户扩展信息Mapper接口
 * 
 * @author codelive
 * @date 2025-11-07
 */
public interface UserExtendMapper 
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
     * 删除用户扩展信息
     * 
     * @param userId 用户扩展信息主键
     * @return 结果
     */
    public int deleteUserExtendByUserId(Long userId);

    /**
     * 批量删除用户扩展信息
     * 
     * @param userIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteUserExtendByUserIds(Long[] userIds);
}
