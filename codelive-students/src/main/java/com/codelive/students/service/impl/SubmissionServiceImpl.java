package com.codelive.students.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.codelive.students.mapper.SubmissionMapper;
import com.codelive.students.domain.Submission;
import com.codelive.students.service.ISubmissionService;

/**
 * 作业提交记录Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-10-27
 */
@Service
public class SubmissionServiceImpl implements ISubmissionService 
{
    @Autowired
    private SubmissionMapper submissionMapper;

    /**
     * 查询作业提交记录
     * 
     * @param id 作业提交记录主键
     * @return 作业提交记录
     */
    @Override
    public Submission selectSubmissionById(Long id)
    {
        return submissionMapper.selectSubmissionById(id);
    }

    /**
     * 查询作业提交记录列表
     * 
     * @param submission 作业提交记录
     * @return 作业提交记录
     */
    @Override
    public List<Submission> selectSubmissionList(Submission submission)
    {
        return submissionMapper.selectSubmissionList(submission);
    }

    /**
     * 新增作业提交记录
     * 
     * @param submission 作业提交记录
     * @return 结果
     */
    @Override
    public int insertSubmission(Submission submission)
    {
        return submissionMapper.insertSubmission(submission);
    }

    /**
     * 修改作业提交记录
     * 
     * @param submission 作业提交记录
     * @return 结果
     */
    @Override
    public int updateSubmission(Submission submission)
    {
        return submissionMapper.updateSubmission(submission);
    }

    /**
     * 批量删除作业提交记录
     * 
     * @param ids 需要删除的作业提交记录主键
     * @return 结果
     */
    @Override
    public int deleteSubmissionByIds(Long[] ids)
    {
        return submissionMapper.deleteSubmissionByIds(ids);
    }

    /**
     * 删除作业提交记录信息
     * 
     * @param id 作业提交记录主键
     * @return 结果
     */
    @Override
    public int deleteSubmissionById(Long id)
    {
        return submissionMapper.deleteSubmissionById(id);
    }
}
