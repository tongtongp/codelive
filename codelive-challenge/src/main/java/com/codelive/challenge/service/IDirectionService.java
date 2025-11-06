package com.codelive.challenge.service;

import java.util.List;
import com.codelive.challenge.domain.Direction;

/**
 * 职业方向Service接口
 * 
 * @author codelive
 * @date 2025-10-24
 */
public interface IDirectionService 
{
    /**
     * 查询职业方向
     * 
     * @param id 职业方向主键
     * @return 职业方向
     */
    public Direction selectDirectionById(Long id);

    /**
     * 查询职业方向列表
     * 
     * @param direction 职业方向
     * @return 职业方向集合
     */
    public List<Direction> selectDirectionList(Direction direction);

    /**
     * 新增职业方向
     * 
     * @param direction 职业方向
     * @return 结果
     */
    public int insertDirection(Direction direction);

    /**
     * 修改职业方向
     * 
     * @param direction 职业方向
     * @return 结果
     */
    public int updateDirection(Direction direction);

    /**
     * 批量删除职业方向
     * 
     * @param ids 需要删除的职业方向主键集合
     * @return 结果
     */
    public int deleteDirectionByIds(Long[] ids);

    /**
     * 删除职业方向信息
     * 
     * @param id 职业方向主键
     * @return 结果
     */
    public int deleteDirectionById(Long id);
}
