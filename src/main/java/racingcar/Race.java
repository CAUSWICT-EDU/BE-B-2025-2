package racingcar;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.ArrayList;

public class Race {
    private ArrayList<Car> cars;
    private int round;

    public Race(String[] carNames, int round){
        this.cars = new ArrayList<>();
        for(String carName : carNames){
            cars.add(new Car(carName));
        }
        this.round = round;
    }

    public void playRound(){
        for (Car car : cars) {
            car.move(Randoms.pickNumberInRange(0, 9));
            System.out.println(car.getName()+" : "+"-".repeat(car.getLoc()));
        }
    }

    // test를 위해서 Random 숫자를 파라미터로 받는 playRound 작성
    public void playRound(int randomNum){
        for (Car car : cars) {
            car.move(randomNum);
            System.out.println(car.getName()+" : "+"-".repeat(car.getLoc()));
        }
    }

    public void playAllRound(){
        System.out.println("실행 결과");
        for (int i = 0; i < round; i++) {
            playRound();
            System.out.println();
        }
    }

    public int getRound(){
        return round;
    }
    public ArrayList<Car> getCars(){
        return cars;
    }
}