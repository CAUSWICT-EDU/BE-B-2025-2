package racingcar;

import racingcar.manager.RaceManager; // RaceManager를 별도 패키지에 둔다면 경로 수정 필요

public class Application {
    public static void main(String[] args) {
        // 게임의 전체 흐름을 담당하는 RaceManager 객체를 생성합니다.
        RaceManager raceManager = new RaceManager();

        try {
            // 게임 시작 메소드를 호출합니다.
            raceManager.startGame();
        } catch (IllegalArgumentException e) {
            // 요구사항: 잘못된 입력 시 오류 메시지 출력 후 애플리케이션 종료
            System.out.println("[ERROR] " + e.getMessage());
        }
    }
}
