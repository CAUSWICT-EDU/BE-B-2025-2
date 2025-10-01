package racingcar;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        Start start = new Start();
        Race race = new Race(start.getCars(), start.getRounds());
        End end = new End();
        System.out.println();
        race.playAllRound();
        end.printWinner(race.getCars());
    }
}