package racingcar;

import racingcar.manager.RaceManager;

public class Application {
    public static void main(String[] args) {
        RaceManager raceManager = new RaceManager();

        try {
            raceManager.startGame();
        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR] " + e.getMessage());
            throw e;  // 이 줄을 추가! 예외를 다시 던져야 테스트가 감지할 수 있음
        }
    }
}
