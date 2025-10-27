package racingcar.domain.car;

public class LengthBasedNameRule implements NameRule {
    private final int maxLength;

    private LengthBasedNameRule(int maxLength) {
        this.maxLength = maxLength;
    }

    public static LengthBasedNameRule ofDefault() {
        LengthBasedNameRule lengthBasedNameRule = new LengthBasedNameRule(5);

        return lengthBasedNameRule;
    }

    public static LengthBasedNameRule of(int maxLength) {
        LengthBasedNameRule lengthBasedNameRule = new LengthBasedNameRule(maxLength);

        return lengthBasedNameRule;
    }

    public void validate(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("자동차 이름은 빈값일 수 없습니다.");
        }
        if (name.length() > maxLength) {
            throw new IllegalArgumentException("자동차 이름은 최대 " + maxLength + "자여야 합니다.");
        }
    }
}
