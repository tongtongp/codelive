package com.codelive.tasks.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.codelive.tasks.mapper.TaskPartiMapper;
import com.codelive.tasks.domain.TaskParti;
import com.codelive.tasks.service.ITaskPartiService;

/**
 * 任务参与记录Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-10-27
 */
@Service
public class TaskPartiServiceImpl implements ITaskPartiService 
{
    @Autowired
    private TaskPartiMapper taskPartiMapper;

    /**
     * 查询任务参与记录
     * 
     * @param id 任务参与记录主键
     * @return 任务参与记录
     */
    @Override
    public TaskParti selectTaskPartiById(Long id)
    {
        return taskPartiMapper.selectTaskPartiById(id);
    }

    /**
     * 查询任务参与记录列表
     * 
     * @param taskParti 任务参与记录
     * @return 任务参与记录
     */
    @Override
    public List<TaskParti> selectTaskPartiList(TaskParti taskParti)
    {
        return taskPartiMapper.selectTaskPartiList(taskParti);
    }

    /**
     * 新增任务参与记录
     * 
     * @param taskParti 任务参与记录
     * @return 结果
     */
    @Override
    public int insertTaskParti(TaskParti taskParti)
    {
        return taskPartiMapper.insertTaskParti(taskParti);
    }

    /**
     * 修改任务参与记录
     * 
     * @param taskParti 任务参与记录
     * @return 结果
     */
    @Override
    public int updateTaskParti(TaskParti taskParti)
    {
        return taskPartiMapper.updateTaskParti(taskParti);
    }

    /**
     * 批量删除任务参与记录
     * 
     * @param ids 需要删除的任务参与记录主键
     * @return 结果
     */
    @Override
    public int deleteTaskPartiByIds(Long[] ids)
    {
        return taskPartiMapper.deleteTaskPartiByIds(ids);
    }

    /**
     * 删除任务参与记录信息
     * 
     * @param id 任务参与记录主键
     * @return 结果
     */
    @Override
    public int deleteTaskPartiById(Long id)
    {
        return taskPartiMapper.deleteTaskPartiById(id);
    }
}
