package strategy;

import dto.ParticipantInput;
import enums.SplitType;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

public interface SplitStrategy {
    Map<String, BigDecimal> calculateSplits(List<ParticipantInput> participants, BigDecimal totalAmount);
    SplitType getSplitType();
}
