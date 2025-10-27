package racingcar.domain.car;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.common.NumberGenerator;
import racingcar.domain.game.ThresholdBasedMoveRule;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

class CarSnapshotTest {

    @Test
    @DisplayName("Car 객체로부터 CarSnapshot을 생성한다")
    void createFromCar() {
        // given
        NumberGenerator numberGenerator = () -> 4;
        ThresholdBasedMoveRule thresholdBasedMoveRule = ThresholdBasedMoveRule.ofDefault();

        Car car = Car.of("테스트카");

        // when
        car.tryMove(numberGenerator, thresholdBasedMoveRule);
        car.tryMove(numberGenerator, thresholdBasedMoveRule);

        CarSnapshot snapshot = CarSnapshot.from(car);

        car.tryMove(numberGenerator, thresholdBasedMoveRule);

        // then
        assertThat(snapshot.getName()).isEqualTo("테스트카");
        assertThat(snapshot.progress()).isEqualTo("--");
    }

    @Test
    @DisplayName("position에 따라 진행 상황이 올바르게 표시된다")
    void progressDisplaysCorrectly() {
        // given
        NumberGenerator numberGenerator = () -> 4;
        ThresholdBasedMoveRule thresholdBasedMoveRule = ThresholdBasedMoveRule.ofDefault();

        Car car = Car.of("테스트카");

        // when
        car.tryMove(numberGenerator, thresholdBasedMoveRule);
        car.tryMove(numberGenerator, thresholdBasedMoveRule);
        car.tryMove(numberGenerator, thresholdBasedMoveRule);
        car.tryMove(numberGenerator, thresholdBasedMoveRule);
        car.tryMove(numberGenerator, thresholdBasedMoveRule);

        CarSnapshot snapshot = CarSnapshot.from(car);

        // then
        assertThat(snapshot.progress()).isEqualTo("-----");
        assertThat(snapshot.progress().length()).isEqualTo(5);
    }


}