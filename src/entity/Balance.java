package entity;

import java.math.BigDecimal;
import java.util.Map;

public class Balance {
    private String id;
    private String userId;
    private String groupId;
    private Map<String, BigDecimal> owedBalances;

    public Balance(String id, String userId, String groupId, Map<String, BigDecimal> owedBalances) {
        this.id = id;
        this.userId = userId;
        this.groupId = groupId;
        this.owedBalances = owedBalances;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getGroupId() {
        return groupId;
    }

    public void setGroupId(String groupId) {
        this.groupId = groupId;
    }

    public Map<String, BigDecimal> getOwedBalances() {
        return owedBalances;
    }

    public void setOwedBalances(Map<String, BigDecimal> owedBalances) {
        this.owedBalances = owedBalances;
    }
}
