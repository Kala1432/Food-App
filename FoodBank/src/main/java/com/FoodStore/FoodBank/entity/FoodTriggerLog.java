package com.FoodStore.FoodBank.entity;



import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "food_logs")
public class FoodTriggerLog {

    public FoodTriggerLog() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    public FoodTriggerLog(Long id, Integer foodId, String actionType, LocalDateTime triggeredAt) {
		super();
		this.id = id;
		this.foodId = foodId;
		this.actionType = actionType;
		this.triggeredAt = triggeredAt;
	}

	@Column(name = "food_id")
    private Integer foodId;

    @Column(name = "operation_type")
    private String actionType;

    @Column(name = "timestamp")
    private LocalDateTime triggeredAt;

    // Constructor, Getters, and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getFoodId() {
        return foodId;
    }

    public void setFoodId(Integer foodId) {
        this.foodId = foodId;
    }

    public String getActionType() {
        return actionType;
    }

    public void setActionType(String actionType) {
        this.actionType = actionType;
    }

    public LocalDateTime getTriggeredAt() {
        return triggeredAt;
    }

    public void setTriggeredAt(LocalDateTime triggeredAt) {
        this.triggeredAt = triggeredAt;
    }
}
