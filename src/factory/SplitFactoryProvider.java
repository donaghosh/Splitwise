package factory;

import enums.SplitType;
import strategy.SplitStrategy;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SplitFactoryProvider {
    private Map<SplitType, SplitStrategy> splitStrategies;

    public SplitFactoryProvider(List<SplitStrategy> splitStrategyList) {
        splitStrategies = new HashMap<>();
        for (SplitStrategy splitStrategy : splitStrategyList){
            splitStrategies.put(splitStrategy.getSplitType(), splitStrategy);
        }
    }

    public SplitStrategy getSplitStrategy(SplitType splitType) {
        return splitStrategies.get(splitType);
    }
}
