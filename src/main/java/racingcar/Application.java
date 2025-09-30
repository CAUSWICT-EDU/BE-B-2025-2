package racingcar;
import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.List;

public class Application {

    public static void main(String[] args) {
        try {
            // 1. 입력 단계
            List<Car> cars = readCarNames();
            int tryCount = readTryCount();

            // 2. 게임 실행 단계
            System.out.println("\n실행 결과");
            runGame(cars, tryCount);

            // 3. 결과 출력 단계
            printWinners(cars);

        } catch (IllegalArgumentException e) {
            // 요구사항: 잘못된 입력 시 IllegalArgumentException 발생 후 애플리케이션 종료
            System.out.println("[ERROR] " + e.getMessage());
        }
        // 프로그램 종료 시 System.exit()를 호출하지 않습니다.
    }

    // =========================================================================
    // 1. 입력 처리 메서드 (ValidationUtils 사용)
    // =========================================================================

    private static List<Car> readCarNames() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String input = Console.readLine();

        // 쉼표로 분리 (공백이 있을 수 있으니 trim()을 적용하여 배열 생성)
        String[] names = input.split(",");

        // 유효성 검사 (static 메서드를 사용하여 indent depth 1 유지)
        ValidationUtils.validateCarNames(names);

        // Car 객체 리스트 생성
        List<Car> cars = new ArrayList<>();
        for (String name : names) {
            cars.add(new Car(name.trim()));
        }
        return cars;
    }

    private static int readTryCount() {
        System.out.println("시도할 회수는 몇회인가요?");
        String input = Console.readLine();

        // 유효성 검사 및 정수로 변환
        return ValidationUtils.validateTryCount(input);
    }

    // =========================================================================
    // 2. 게임 실행 메서드 (Car 객체 사용)
    // =========================================================================

    private static void runGame(List<Car> cars, int tryCount) {
        for (int i = 0; i < tryCount; i++) {
            moveCars(cars);
            printRoundResult(cars);
            System.out.println(); // 차수별 결과를 구분하기 위한 공백
        }
    }

    private static void moveCars(List<Car> cars) {
        for (Car car : cars) {
            // Randoms.pickNumberInRange()를 사용하여 0-9 사이 무작위 값 추출
            int randomNumber = Randoms.pickNumberInRange(0, 9);
            car.move(randomNumber); // Car 객체가 자신의 위치를 업데이트
        }
    }

    private static void printRoundResult(List<Car> cars) {
        for (Car car : cars) {
            System.out.println(car.getDisplayStatus());
        }
    }

    // =========================================================================
    // 3. 결과 출력 메서드
    // =========================================================================

    private static void printWinners(List<Car> cars) {
        int maxPosition = findMaxPosition(cars);

        List<String> winners = new ArrayList<>();
        for (Car car : cars) {
            if (car.getPosition() == maxPosition) {
                winners.add(car.getName());
            }
        }

        // 우승자가 여러 명일 경우 쉼표로 구분하여 출력
        System.out.println("최종 우승자 : " + String.join(", ", winners));
    }

    private static int findMaxPosition(List<Car> cars) {
        int maxPosition = 0;
        for (Car car : cars) {
            // C나 Python에서 max() 함수를 쓰는 것처럼, 위치를 비교하여 최대값을 찾습니다.
            if (car.getPosition() > maxPosition) {
                maxPosition = car.getPosition();
            }
        }
        return maxPosition;
    }
}

class ValidationUtils {
    public static void validateCarNames(String[] names) {
        if (names.length == 0 || (names.length == 1 && names[0].trim().isEmpty())) {
            throw new IllegalArgumentException("자동차 이름은 1개 이상이어야 합니다.");
        }
        for (String name : names) {
            if (name.trim().length() > 5 || name.trim().isEmpty()) {
                throw new IllegalArgumentException("자동차 이름은 1자 이상, 5자 이하만 가능합니다. (이름: " + name + ")");
            }
        }
    }

    public static int validateTryCount(String input) {
        try {
            int count = Integer.parseInt(input);
            if (count <= 0) {
                throw new IllegalArgumentException("시도 횟수는 1 이상의 정수만 가능합니다.");
            }
            return count;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 숫자만 가능합니다.", e);
        }
    }
}