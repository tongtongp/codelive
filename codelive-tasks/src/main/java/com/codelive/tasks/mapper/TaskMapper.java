package com.codelive.tasks.mapper;

import java.util.List;
import com.codelive.tasks.domain.Task;

/**
 * 任务表Mapper接口
 * 
 * @author ruoyi
 * @date 2025-10-27
 */
public interface TaskMapper 
{
    /**
     * 查询任务表
     * 
     * @param id 任务表主键
     * @return 任务表
     */
    public Task selectTaskById(Long id);

    /**
     * 查询任务表列表
     * 
     * @param task 任务表
     * @return 任务表集合
     */
    public List<Task> selectTaskList(Task task);

    /**
     * 新增任务表
     * 
     * @param task 任务表
     * @return 结果
     */
    public int insertTask(Task task);

    /**
     * 修改任务表
     * 
     * @param task 任务表
     * @return 结果
     */
    public int updateTask(Task task);

    /**
     * 删除任务表
     * 
     * @param id 任务表主键
     * @return 结果
     */
    public int deleteTaskById(Long id);

    /**
     * 批量删除任务表
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteTaskByIds(Long[] ids);
}
