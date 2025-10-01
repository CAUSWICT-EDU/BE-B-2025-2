package racingcar.view;

import camp.nextstep.edu.missionutils.Console;
import racingcar.model.Car;
import java.util.ArrayList;
import java.util.List;

public class InputView {

    // [Input] 자동차 이름 목록 입력 기능 구현
    public List<Car> getCarNames() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String input = Console.readLine();

        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException("입력은 비어 있을 수 없습니다.");
        }

        List<Car> carList = new ArrayList<>();
        String[] names = input.split(",");

        for (String name : names) {
            // Car 생성자에서 이름 길이(5자 이하) 유효성 검사를 하니까, 여기서는 Car 객체 생성만 하는걸로.
            carList.add(new Car(name.trim()));
        }

        // 추가 유효성 검사: 최소 1대 이상의 자동차가 있는지 확인. 1대만 있으면 그 1대가 우승자.
        if (carList.isEmpty()) {
            throw new IllegalArgumentException("경주할 자동차는 최소 한 대 이상이어야 합니다.");
        }

        return carList;
    }

    // [Input] 시도 횟수 입력 및 유효성 검사 구현
    public int getAttemptCount() {
        System.out.println("시도할 회수는 몇회인가요?");
        String input = Console.readLine();

        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException("시도 횟수는 비어 있을 수 없습니다.");
        }

        try {
            int count = Integer.parseInt(input);
            // 횟수는 1 이상의 양수여야 함을 검증
            if (count <= 0) {
                throw new IllegalArgumentException("시도 횟수는 1 이상의 숫자여야 합니다.");
            }
            return count;
        } catch (NumberFormatException e) {
            // 숫자가 아닌 문자가 포함된 경우 NumberFormatException이 발생하면 잡아서 변환
            throw new IllegalArgumentException("시도 횟수는 숫자여야 합니다.");
        }
    }
}
