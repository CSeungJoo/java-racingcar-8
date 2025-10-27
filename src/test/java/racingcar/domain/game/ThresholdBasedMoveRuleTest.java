package racingcar.domain.game;


import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;

class ThresholdBasedMoveRuleTest {

    @Test
    @DisplayName("기본 MoveRule은 임계값이 4로 생성된다")
    void ofDefault_CreatesRuleWithThresholdFour() {
        // when
        ThresholdBasedMoveRule thresholdBasedMoveRule = ThresholdBasedMoveRule.ofDefault();

        // then
        assertThat(thresholdBasedMoveRule.canMove(4)).isTrue();
        assertThat(thresholdBasedMoveRule.canMove(3)).isFalse();
    }

    @Test
    @DisplayName("지정한 임계값으로 MoveRule을 생성할 수 있다")
    void of_CreatesRuleWithSpecifiedThreshold() {
        // when
        ThresholdBasedMoveRule thresholdBasedMoveRule = ThresholdBasedMoveRule.of(3);

        // then
        assertThat(thresholdBasedMoveRule.canMove(3)).isTrue();
        assertThat(thresholdBasedMoveRule.canMove(2)).isFalse();
    }

    @ParameterizedTest
    @ValueSource(ints = {4, 5, 6, 7, 8, 9})
    @DisplayName("임계값 이상의 값에 대해 이동 가능하다고 판단한다")
    void canMove_ReturnsTrueForValuesAboveOrEqualToThreshold(int value) {
        // given
        ThresholdBasedMoveRule thresholdBasedMoveRule = ThresholdBasedMoveRule.ofDefault(); // 임계값 4

        // when & then
        assertThat(thresholdBasedMoveRule.canMove(value)).isTrue();
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 1, 2, 3})
    @DisplayName("임계값 미만의 값에 대해 이동 불가능하다고 판단한다")
    void canMove_ReturnsFalseForValuesBelowThreshold(int value) {
        // given
        ThresholdBasedMoveRule thresholdBasedMoveRule = ThresholdBasedMoveRule.ofDefault(); // 임계값 4

        // when & then
        assertThat(thresholdBasedMoveRule.canMove(value)).isFalse();
    }

    @Test
    @DisplayName("임계값이 0인 MoveRule은 모든 양수 값에 대해 이동 가능하다")
    void canMove_WithZeroThreshold_AllowsAllPositiveValues() {
        // given
        ThresholdBasedMoveRule thresholdBasedMoveRule = ThresholdBasedMoveRule.of(0);

        // when & then
        assertThat(thresholdBasedMoveRule.canMove(0)).isTrue();
        assertThat(thresholdBasedMoveRule.canMove(1)).isTrue();
    }
}
