package racingcar;

import racingcar.application.service.car.CarService;
import racingcar.application.service.game.GameService;
import racingcar.domain.car.LengthBasedNameRule;
import racingcar.infrastructure.GameRandom;
import racingcar.presentation.controller.GameController;

public class Application {
    private static void run() {
        GameRandom gameRandom = GameRandom.ofDefault();
        LengthBasedNameRule lengthBasedNameRule = LengthBasedNameRule.ofDefault();
        CarService carService = new CarService(lengthBasedNameRule);
        GameService gameService = new GameService(carService, gameRandom);
        GameController gameController = new GameController(gameService);

        gameController.runGame();
    }

    public static void main(String[] args) {
        run();
    }
}
