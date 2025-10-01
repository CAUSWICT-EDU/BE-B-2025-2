package racingcar;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;


public class CarTest {

    @Test
    void test_getName(){
        Car car = new Car("Ford");
        assertThat(car.getName()).isEqualTo("Ford");
    }

    @Test
    void test_getLocation(){
        Car car = new Car("Ford");
        assertThat(car.getLoc()).isEqualTo(0);
    }
    @Test
    void test_move(){
        Car car = new Car("Ford");
        for (int i = 0; i<4; i++){
            car.move(i);
            assertThat(car.getLoc()).isEqualTo(0);
        }
        for(int i = 4; i<10; i++){
            car.move(i);
            assertThat(car.getLoc()).isEqualTo(i-3);
        }
    }

}
