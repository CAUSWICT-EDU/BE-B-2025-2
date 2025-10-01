package racingcar;

import camp.nextstep.edu.missionutils.Randoms;

public class Car {
    private String name;
    private int loc;

    public Car(String name){
        this.name = name;
        loc = 0;
    }

    public void move(){
        if ( Randoms.pickNumberInRange(0, 9) >= 4)
            loc++;
    }

    // test를 위한 move 와 clear 함수
    public void move(int num){
        if(num>=4)
            loc++;
    }


    public int getLoc(){
        return loc;
    }

    public String getName(){
        return name;
    }
}
