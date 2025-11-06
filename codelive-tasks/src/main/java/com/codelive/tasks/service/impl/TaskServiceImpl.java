package com.codelive.tasks.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.codelive.tasks.mapper.TaskMapper;
import com.codelive.tasks.domain.Task;
import com.codelive.tasks.service.ITaskService;

/**
 * 任务表Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-10-27
 */
@Service
public class TaskServiceImpl implements ITaskService 
{
    @Autowired
    private TaskMapper taskMapper;

    /**
     * 查询任务表
     * 
     * @param id 任务表主键
     * @return 任务表
     */
    @Override
    public Task selectTaskById(Long id)
    {
        return taskMapper.selectTaskById(id);
    }

    /**
     * 查询任务表列表
     * 
     * @param task 任务表
     * @return 任务表
     */
    @Override
    public List<Task> selectTaskList(Task task)
    {
        return taskMapper.selectTaskList(task);
    }

    /**
     * 新增任务表
     * 
     * @param task 任务表
     * @return 结果
     */
    @Override
    public int insertTask(Task task)
    {
        return taskMapper.insertTask(task);
    }

    /**
     * 修改任务表
     * 
     * @param task 任务表
     * @return 结果
     */
    @Override
    public int updateTask(Task task)
    {
        return taskMapper.updateTask(task);
    }

    /**
     * 批量删除任务表
     * 
     * @param ids 需要删除的任务表主键
     * @return 结果
     */
    @Override
    public int deleteTaskByIds(Long[] ids)
    {
        return taskMapper.deleteTaskByIds(ids);
    }

    /**
     * 删除任务表信息
     * 
     * @param id 任务表主键
     * @return 结果
     */
    @Override
    public int deleteTaskById(Long id)
    {
        return taskMapper.deleteTaskById(id);
    }
}
