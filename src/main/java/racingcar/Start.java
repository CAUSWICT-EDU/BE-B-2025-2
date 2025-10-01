package racingcar;

import camp.nextstep.edu.missionutils.Console;

public class Start {

    public String[] getCars(){
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String[] carNames = Console.readLine().split(",");
        for (int i = 0; i < carNames.length; i++){
            carNames[i] = carNames[i].strip();
        }
        for(String name : carNames){
            if(name.length()>5){
                throw new IllegalArgumentException("The car name must not be longer than 5 characters");
            }
        }
        return carNames;
    }

    public int getRounds() {
        System.out.println("시도할 회수는 몇회인가요?");
        String round = Console.readLine();
        return Integer.parseInt(round);
    }
}