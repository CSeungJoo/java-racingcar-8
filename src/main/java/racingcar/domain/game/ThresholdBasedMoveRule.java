package racingcar.domain.game;

public class ThresholdBasedMoveRule implements MoveRule {
    private final int threshold;

    private ThresholdBasedMoveRule(int threshold) {
        this.threshold = threshold;
    }

    public boolean canMove(int randomValue) {
        return randomValue >= threshold;
    }

    public static ThresholdBasedMoveRule ofDefault() {
        ThresholdBasedMoveRule thresholdBasedMoveRule = new ThresholdBasedMoveRule(4);

        return thresholdBasedMoveRule;
    }

    public static ThresholdBasedMoveRule of(int threshold) {
        ThresholdBasedMoveRule thresholdBasedMoveRule = new ThresholdBasedMoveRule(threshold);

        return thresholdBasedMoveRule;
    }
}