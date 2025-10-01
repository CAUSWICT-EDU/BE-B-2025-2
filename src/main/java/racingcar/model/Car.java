// model/Car.java
package racingcar.model;

import camp.nextstep.edu.missionutils.Randoms;

public class Car {
    // 이름은 생성 후 변경되지 않으므로 final로 선언.
    private final String name;
    // 위치는 게임 중 변경되니까 private으로 선언.
    private int position;

    public Car(String name) {
        System.out.println("DEBUG: 입력된 이름 = [" + name + "], 길이 = " + name.length() + ", trim 후 길이 = " + name.trim().length());

        if (name == null || name.trim().isEmpty() || name.trim().length() > 5) {
            throw new IllegalArgumentException("자동차 이름은 1자 이상 5자 이하여야 합니다.");
        }
        this.name = name.trim();
        this.position = 0;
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

