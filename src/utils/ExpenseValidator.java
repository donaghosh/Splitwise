package utils;

import dto.ParticipantInput;
import entity.Group;
import enums.SplitType;
import repository.GroupRepository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public class ExpenseValidator {

    private final GroupRepository groupRepository;

    public ExpenseValidator(GroupRepository groupRepository) {
        this.groupRepository = groupRepository;
    }

    public boolean validate(BigDecimal amount, String groupId, SplitType splitType, List<ParticipantInput> participants, String payerId) {
        if (amount == null || groupId == null || splitType == null || participants == null || payerId == null) {
            return false;
        }
        if (participants.isEmpty()) {
            return false;
        }
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            return false;
        }
        Optional<Group> group = groupRepository.findByGroupId(groupId);
        return group.map(value -> value.getUsers().stream().anyMatch(user -> user.getId().equals(payerId))).orElse(false);
    }
}
