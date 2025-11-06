package com.codelive.challenge.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.codelive.challenge.mapper.DirectionMapper;
import com.codelive.challenge.domain.Direction;
import com.codelive.challenge.service.IDirectionService;

/**
 * 职业方向Service业务层处理
 * 
 * @author codelive
 * @date 2025-10-24
 */
@Service
public class DirectionServiceImpl implements IDirectionService 
{
    @Autowired
    private DirectionMapper directionMapper;

    /**
     * 查询职业方向
     * 
     * @param id 职业方向主键
     * @return 职业方向
     */
    @Override
    public Direction selectDirectionById(Long id)
    {
        return directionMapper.selectDirectionById(id);
    }

    /**
     * 查询职业方向列表
     * 
     * @param direction 职业方向
     * @return 职业方向
     */
    @Override
    public List<Direction> selectDirectionList(Direction direction)
    {
        return directionMapper.selectDirectionList(direction);
    }

    /**
     * 新增职业方向
     * 
     * @param direction 职业方向
     * @return 结果
     */
    @Override
    public int insertDirection(Direction direction)
    {
        return directionMapper.insertDirection(direction);
    }

    /**
     * 修改职业方向
     * 
     * @param direction 职业方向
     * @return 结果
     */
    @Override
    public int updateDirection(Direction direction)
    {
        return directionMapper.updateDirection(direction);
    }

    /**
     * 批量删除职业方向
     * 
     * @param ids 需要删除的职业方向主键
     * @return 结果
     */
    @Override
    public int deleteDirectionByIds(Long[] ids)
    {
        return directionMapper.deleteDirectionByIds(ids);
    }

    /**
     * 删除职业方向信息
     * 
     * @param id 职业方向主键
     * @return 结果
     */
    @Override
    public int deleteDirectionById(Long id)
    {
        return directionMapper.deleteDirectionById(id);
    }
}
