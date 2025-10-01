package racingcar;

import camp.nextstep.edu.missionutils.Console;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mockStatic;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class StartTest {


    // Console.readLine()을 모킹(mocking)하기 위한 객체
    private MockedStatic<Console> mockConsole;

    @BeforeEach
    void setUp() {
        // 각 테스트가 실행되기 전에 Console 클래스의 모든 정적 메서드를 모킹하도록 설정
        // 이렇게 하면 실제 콘솔 입력을 기다리지 않음
        mockConsole = mockStatic(Console.class);
    }

    @AfterEach
    void tearDown() {
        // 각 테스트가 끝난 후 모킹을 해제하여 다른 테스트에 영향을 주지 않도록 함
        mockConsole.close();
    }

    @Test
    void testgetCars() {
        Start start = new Start();
        String input = "A,B,C";
        mockConsole.when(Console::readLine).thenReturn(input);
        String[] expected = {"A", "B", "C"};
        String[] carNames = start.getCars();
        for (int i = 0; i < carNames.length; i++) {
            assertThat(carNames[i]).isEqualTo(expected[i]);
        }
    }
    @Test
    void testGetCarsError() {
        // Arrange
        Start start = new Start();
        String input = "pobi,javajigi"; // "javajigi"는 5자 초과
        mockConsole.when(Console::readLine).thenReturn(input);

        // Act & Assert
        // getCars()를 실행했을 때 특정 예외가 발생하는지 검증
        assertThatThrownBy(start::getCars)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("The car name must not be longer than 5 characters");
    }

    @Test
    void testGetRounds() {
        // Arrange
        Start start = new Start();
        String input = "5";
        mockConsole.when(Console::readLine).thenReturn(input);

        // Act
        int rounds = start.getRounds();

        // Assert
        assertThat(rounds).isEqualTo(5);
    }
}
