package com.codelive.challenge.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.codelive.challenge.mapper.AssignmentMapper;
import com.codelive.challenge.domain.Assignment;
import com.codelive.challenge.service.IAssignmentService;

/**
 * 挑战题库Service业务层处理
 * 
 * @author codelive
 * @date 2025-10-24
 */
@Service
public class AssignmentServiceImpl implements IAssignmentService 
{
    @Autowired
    private AssignmentMapper assignmentMapper;

    /**
     * 查询挑战题库
     * 
     * @param id 挑战题库主键
     * @return 挑战题库
     */
    @Override
    public Assignment selectAssignmentById(Long id)
    {
        return assignmentMapper.selectAssignmentById(id);
    }

    /**
     * 查询挑战题库列表
     * 
     * @param assignment 挑战题库
     * @return 挑战题库
     */
    @Override
    public List<Assignment> selectAssignmentList(Assignment assignment)
    {
        return assignmentMapper.selectAssignmentList(assignment);
    }

    /**
     * 新增挑战题库
     * 
     * @param assignment 挑战题库
     * @return 结果
     */
    @Override
    public int insertAssignment(Assignment assignment)
    {
        return assignmentMapper.insertAssignment(assignment);
    }

    /**
     * 修改挑战题库
     * 
     * @param assignment 挑战题库
     * @return 结果
     */
    @Override
    public int updateAssignment(Assignment assignment)
    {
        return assignmentMapper.updateAssignment(assignment);
    }

    /**
     * 批量删除挑战题库
     * 
     * @param ids 需要删除的挑战题库主键
     * @return 结果
     */
    @Override
    public int deleteAssignmentByIds(Long[] ids)
    {
        return assignmentMapper.deleteAssignmentByIds(ids);
    }

    /**
     * 删除挑战题库信息
     * 
     * @param id 挑战题库主键
     * @return 结果
     */
    @Override
    public int deleteAssignmentById(Long id)
    {
        return assignmentMapper.deleteAssignmentById(id);
    }
}
