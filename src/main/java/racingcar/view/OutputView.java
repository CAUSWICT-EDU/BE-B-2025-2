// view/OutputView.java
package racingcar.view;

import racingcar.model.Car;
import java.util.List;

public class OutputView {

    // 차수별 실행 결과 출력 기능
    public void printRaceStatus(List<Car> cars) {
        for (Car car : cars) {
            System.out.println(car.getName() + " : " + "-".repeat(car.getPosition()));
        }
        System.out.println(); // 개행
    }

    // 우승자 판별 및 최종 출력 (우승자 리스트를 받아서 출력)
    public void printFinalWinners(List<Car> winners) {
        // 1. 결과 문자열을 담을 변수를 생성하고 초기화
        String winnerNames = "";

        // 2. 우승자 목록 하나씩 돌아가면서 확인
        for (int i = 0; i < winners.size(); i++) {
            // Car 객체의 이름을 가져옴.
            String name = winners.get(i).getName();

            // 이름 추가
            winnerNames += name;

            // 마지막 우승자가 아니라면 쉼표와 공백을 추가
            if (i < winners.size() - 1) {
                winnerNames += ", ";
            }
        }

        // 3. 최종 결과를 출력.
        System.out.println("최종 우승자 : " + winnerNames);
    }

    // 추가: 게임 시작 전 헤더 출력 (가독성을 위해)
    public void printStartHeader() {
        System.out.println("\n실행 결과");
    }
}
