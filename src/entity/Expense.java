package entity;

import enums.SplitType;

import java.math.BigDecimal;
import java.util.Map;

public class Expense {
    private String id;
    private String description;
    private BigDecimal amount;
    private String createdAt;
    private SplitType splitType;
    private String groupId;
    private String payerId;
    private Map<String, BigDecimal> userSplit;

    public Expense(String id, String description, BigDecimal amount, String createdAt, SplitType splitType, String groupId, String payerId, Map<String, BigDecimal> userSplit) {
        this.id = id;
        this.description = description;
        this.amount = amount;
        this.createdAt = createdAt;
        this.splitType = splitType;
        this.groupId = groupId;
        this.payerId = payerId;
        this.userSplit = userSplit;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

    public SplitType getSplitType() {
        return splitType;
    }

    public void setSplitType(SplitType splitType) {
        this.splitType = splitType;
    }

    public String getGroupId() {
        return groupId;
    }

    public void setGroupId(String groupId) {
        this.groupId = groupId;
    }

    public Map<String, BigDecimal> getUserSplit() {
        return userSplit;
    }

    public void setUserSplit(Map<String, BigDecimal> userSplit) {
        this.userSplit = userSplit;
    }

    public String getPayerId() {
        return payerId;
    }

    public void setPayerId(String payerId) {
        this.payerId = payerId;
    }
}
