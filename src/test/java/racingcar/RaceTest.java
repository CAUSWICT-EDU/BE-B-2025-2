package racingcar;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.ArrayList;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;


public class RaceTest {

    @Test
    void testCars(){
        String[] names = {"A", "B", "C"};
        int round = 3;
        Race race = new Race(names, round);
        int i = 0;
        for (Car car : race.getCars()){
            assertThat(car.getName()).isEqualTo(names[i++]);
        }
        assertThat(race.getRound()).isEqualTo(round);
    }

    // 출력을 가로챌 스트림
    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    // 원래의 표준 출력 스트림
    private final PrintStream originalOut = System.out;

    @BeforeEach
    public void setUpStreams() {
        // 표준 출력을 outContent로 재지정
        System.setOut(new PrintStream(outContent));
    }

    @AfterEach
    public void restoreStreams() {
        // 표준 출력을 원래대로 복원
        System.setOut(originalOut);
    }

    @Test
    void testPlayRound(){
        String[] names = {"A", "B", "C"};
        int round = 1;
        Race race = new Race(names, round);
        race.playRound(5);
        String expected = "A : -"+System.lineSeparator()+"B : -"+System.lineSeparator()+"C : -"+System.lineSeparator();
        String output = outContent.toString();
        assertEquals(expected, output);
    }
}

