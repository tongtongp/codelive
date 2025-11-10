package com.codelive.students.dto;

/**
 * 更新学习方向DTO
 * 
 * @author codelive
 * @date 2025-11-10
 */
public class UpdateDirectionDto {
    
    /** 学习方向 */
    private String learningDirection;
    
    /** 方向ID */
    private Long directionId;

    public String getLearningDirection() {
        return learningDirection;
    }

    public void setLearningDirection(String learningDirection) {
        this.learningDirection = learningDirection;
    }

    public Long getDirectionId() {
        return directionId;
    }

    public void setDirectionId(Long directionId) {
        this.directionId = directionId;
    }

    @Override
    public String toString() {
        return "UpdateDirectionDto{" +
                "learningDirection='" + learningDirection + '\'' +
                ", directionId=" + directionId +
                '}';
    }
}