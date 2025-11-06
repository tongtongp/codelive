package com.codelive.challenge.mapper;

import java.util.List;
import com.codelive.challenge.domain.Assignment;
import org.apache.ibatis.annotations.Mapper;

/**
 * 挑战题库Mapper接口
 * 
 * @author codelive
 * @date 2025-10-24
 */
@Mapper
public interface AssignmentMapper 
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
     * 删除挑战题库
     * 
     * @param id 挑战题库主键
     * @return 结果
     */
    public int deleteAssignmentById(Long id);

    /**
     * 批量删除挑战题库
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteAssignmentByIds(Long[] ids);
}
