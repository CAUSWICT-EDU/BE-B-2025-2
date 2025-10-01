package racingcar.manager;

import racingcar.model.Car;
import racingcar.model.Race;
import racingcar.view.InputView;
import racingcar.view.OutputView;

import java.util.List;

public class RaceManager {
    // 필드: 입출력 및 핵심 로직을 담당할 다른 객체들의 인스턴스를 가짐
    private final InputView inputView;
    private final OutputView outputView;

    public RaceManager() {
        this.inputView = new InputView();
        this.outputView = new OutputView();
    }

    public void startGame() {
        // TODO) 1.입력 받기 : 자동차 이름과 시도 횟수
        List<Car> carList = inputView.getCarNames();
        int attemptCount = inputView.getAttemptCount();

        System.out.println("게임 관리자 초기화 완료");
        System.out.println("입력된 자동차: " + carList.size() + "대");
        System.out.println("시도 횟수: " + attemptCount + "회");

        // TODO) 2.게임 실행: 시도 횟수만큼 반복하며 각 차수 결과 출력
        Race race = new Race(carList);
        outputView.printStartHeader(); // "실행 결과" 헤더 출력
        // 게임 실행: 시도 횟수만큼 반복
        for (int i = 0; i < attemptCount; i++) {
            race.runOneRound(); // 1회 이동 실행
            outputView.printRaceStatus(race.getCars()); // 현재 상태 출력
        }

        // TODO) 3.최종 결과 출력
        List<Car> winners = race.findWinners();
        outputView.printFinalWinners(winners);


    }

    }