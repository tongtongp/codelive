package com.codelive.challenge.service;

import java.util.List;
import com.codelive.challenge.domain.Assignment;

/**
 * 挑战题库Service接口
 * 
 * @author codelive
 * @date 2025-10-24
 */
public interface IAssignmentService 
{
    /**
     * 查询挑战题库
     * 
     * @param id 挑战题库主键
     * @return 挑战题库
     */
    public Assignment selectAssignmentById(Long id);

    /**
     * 查询挑战题库列表
     * 
     * @param assignment 挑战题库
     * @return 挑战题库集合
     */
    public List<Assignment> selectAssignmentList(Assignment assignment);

    /**
     * 新增挑战题库
     * 
     * @param assignment 挑战题库
     * @return 结果
     */
    public int insertAssignment(Assignment assignment);

    /**
     * 修改挑战题库
     * 
     * @param assignment 挑战题库
     * @return 结果
     */
    public int updateAssignment(Assignment assignment);

    /**
     * 批量删除挑战题库
     * 
     * @param ids 需要删除的挑战题库主键集合
     * @return 结果
     */
    public int deleteAssignmentByIds(Long[] ids);

    /**
     * 删除挑战题库信息
     * 
     * @param id 挑战题库主键
     * @return 结果
     */
    public int deleteAssignmentById(Long id);
}
