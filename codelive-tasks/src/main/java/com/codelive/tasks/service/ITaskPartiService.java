package com.codelive.tasks.service;

import java.util.List;
import com.codelive.tasks.domain.TaskParti;

/**
 * 任务参与记录Service接口
 * 
 * @author ruoyi
 * @date 2025-10-27
 */
public interface ITaskPartiService 
{
    /**
     * 查询任务参与记录
     * 
     * @param id 任务参与记录主键
     * @return 任务参与记录
     */
    public TaskParti selectTaskPartiById(Long id);

    /**
     * 查询任务参与记录列表
     * 
     * @param taskParti 任务参与记录
     * @return 任务参与记录集合
     */
    public List<TaskParti> selectTaskPartiList(TaskParti taskParti);

    /**
     * 新增任务参与记录
     * 
     * @param taskParti 任务参与记录
     * @return 结果
     */
    public int insertTaskParti(TaskParti taskParti);

    /**
     * 修改任务参与记录
     * 
     * @param taskParti 任务参与记录
     * @return 结果
     */
    public int updateTaskParti(TaskParti taskParti);

    /**
     * 批量删除任务参与记录
     * 
     * @param ids 需要删除的任务参与记录主键集合
     * @return 结果
     */
    public int deleteTaskPartiByIds(Long[] ids);

    /**
     * 删除任务参与记录信息
     * 
     * @param id 任务参与记录主键
     * @return 结果
     */
    public int deleteTaskPartiById(Long id);
}
