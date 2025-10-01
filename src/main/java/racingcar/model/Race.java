// model/Car.java
package racingcar.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Race {
    private final List<Car> cars; // cars 변수 선언

    // 경주에 참여할 자동차 목록을 생성자를 통해 받는다.
    public Race(List<Car> cars) {
        this.cars = cars;
    }

    // 레이스 실행 로직 구현: 모든 차를 1회 이동.
    public void runOneRound() {
        for (Car car : cars) {
            car.run(); // Car 객체의 run 메소드를 호출하여 전진 여부를 결정.
        }
    }

    // 우승자 판별 로직 구현
    public List<Car> findWinners() {
        // 1. 초기 최대 위치값 설정
        int maxPosition = 0;

        // 2. 모든 자동차를 순회하며 최대 위치값 찾기
        for (Car car : cars) {
            if (car.getPosition() > maxPosition) {
                maxPosition = car.getPosition(); // 더 큰 값을 발견하면 갱신
            }
        }

        // 3. 최대 위치와 같은 자동차들을 우승자 목록에 추가
        List<Car> winners = new ArrayList<>();
        for (Car car : cars) {
            if (car.getPosition() == maxPosition) {
                winners.add(car);
            }
        }

        return winners;
    }

    // OutputView에서 사용될 Car 목록 Getter (현재 상태를 출력하기 위해 필요)
    public List<Car> getCars() {
        return cars;
    }
}
