package com.codelive.challenge.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.codelive.common.annotation.Excel;
import com.codelive.common.core.domain.BaseEntity;

/**
 * 关联表对象 yw_direction_skill
 *
 * @author ruoyi
 * @date 2025-10-24
 */
public class DirectionSkill extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 方向-技能关系记录ID */
    private Long id;

    /** 职业方向ID */
    @Excel(name = "职业方向ID")
    private Long directionId;

    /** 技能ID */
    @Excel(name = "技能ID")
    private Long skillId;

    /** 技能解锁条件（JSON或描述文本） */
    @Excel(name = "技能解锁条件", readConverterExp = "J=SON或描述文本")
    private String unlockCondition;

    /** 技能所属学习阶段 */
    @Excel(name = "技能所属学习阶段")
    private String stage;

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId()
    {
        return id;
    }

    public void setDirectionId(Long directionId)
    {
        this.directionId = directionId;
    }

    public Long getDirectionId()
    {
        return directionId;
    }

    public void setSkillId(Long skillId)
    {
        this.skillId = skillId;
    }

    public Long getSkillId()
    {
        return skillId;
    }

    public void setUnlockCondition(String unlockCondition)
    {
        this.unlockCondition = unlockCondition;
    }

    public String getUnlockCondition()
    {
        return unlockCondition;
    }

    public void setStage(String stage)
    {
        this.stage = stage;
    }

    public String getStage()
    {
        return stage;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("directionId", getDirectionId())
                .append("skillId", getSkillId())
                .append("unlockCondition", getUnlockCondition())
                .append("stage", getStage())
                .toString();
    }
}
