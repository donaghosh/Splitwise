package strategy;

import dto.ParticipantInput;
import enums.SplitType;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EqualSplitStrategy implements SplitStrategy {
    @Override
    public Map<String, BigDecimal> calculateSplits(List<ParticipantInput> participants, BigDecimal totalAmount) {
        Map<String, BigDecimal> split = new HashMap<>();
        for (ParticipantInput participant : participants) {
            BigDecimal amount = totalAmount.divide(BigDecimal.valueOf(participants.size()), 2, RoundingMode.CEILING);
            split.put(participant.getUserId(), amount);
        }
        return split;
    }

    @Override
    public SplitType getSplitType() {
        return SplitType.EQUAL;
    }
}
