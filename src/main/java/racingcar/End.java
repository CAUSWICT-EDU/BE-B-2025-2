package racingcar;

import java.util.ArrayList;

public class End {
    public ArrayList<String> findWinner(ArrayList<Car> cars) {
        ArrayList<String> winners = new ArrayList<>();
        int max = 0;
        for (Car car : cars) {
            if(max == car.getLoc())
                winners.add(car.getName());
            else if(max < car.getLoc()){
                max = car.getLoc();
                winners.clear(); // winners 초기화
                winners.add(car.getName());
            }
        }
        return winners;
    }
    public void printWinner(ArrayList<Car> cars) {
        ArrayList<String> winners = findWinner(cars);
        System.out.print("최종 우승자 : ");
        String print = String.join(", ", winners);
        System.out.print(print);

    }
}


