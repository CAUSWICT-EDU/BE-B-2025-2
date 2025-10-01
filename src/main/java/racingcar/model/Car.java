package racingcar.model;

import camp.nextstep.edu.missionutils.Randoms;

public class Car {
    // 이름은 생성 후 변경되지 않으므로 final로 선언.
    private final String name;
    // 위치는 게임 중 변경되니까 private으로 선언.
    private int position;

    public Car(String name) {
        // 이름 유효성 검사 (5자 이하여야함)
        if (!isValidName(name)) {
            // 요구사항: 잘못된 값 입력 시 IllegalArgumentException 발생
            throw new IllegalArgumentException("자동차 이름은 1자 이상 5자 이하여야 합니다.");
        }
        this.name = name;
        this.position = 0; // 초기 위치는 0으로 설정
    }

    // 이름 유효성을 확인하는 private 메소드, Indent Dept 제한 준수하기위함임.
    private boolean isValidName(String name) {
        // 이름이 null이 아니며, 공백이 아니고, 길이가 5 이하인지 확인
        return name != null && !name.trim().isEmpty() && name.length() <= 5;
    }

    // Getter 구현 (다른 클래스에 접근할수있어야하니까 public 사용)
    public String getName() {
        return this.name;
    }

    public int getPosition() {
        return this.position;
    }

    public void run() {
        int randomNumber = Randoms.pickNumberInRange(0, 9);
        if (isMovable(randomNumber)) {
            this.position++;
        }
    }

    private boolean isMovable(int number) {
        return number >= 4; // 전달받은 숫자가 4 이상이면 true 반환
    }
}

