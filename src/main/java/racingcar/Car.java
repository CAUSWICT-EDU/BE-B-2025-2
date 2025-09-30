package racingcar;

public class Car {
    private final String name;
    private int position = 0;

    public Car(String name) {
        this.name = name;
    }

    // 전진 조건 (0-9 사이에서 무작위 값이 4 이상일 경우)을 확인하고 전진합니다.
    public void move(int randomNumber) {
        if (randomNumber >= 4) {
            position++;
        }
    }

    // 현재 상태를 출력 형식에 맞게 문자열로 반환합니다. (예: "pobi : ---")
    public String getDisplayStatus() {
        // 위치만큼 '-' 문자를 반복하여 표시합니다.
        return name + " : " + "-".repeat(position);
    }

    // 게터(Getter) 메서드: 외부에서 Car의 상태를 읽을 수 있도록 합니다.
    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }
}