package solutions;

import core_algorithms.AlphaBetaMinimax;
import problems.ConnectFour;
import problems.Mark;
import problems.Square;

import java.util.Scanner;
public class ConnectFourRunner extends AlphaBetaMinimax<Square> {

    private final ConnectFour game;
    private Mark turn = Mark.X;

    public ConnectFourRunner(ConnectFour game, int maxDepth) {
        super(game, maxDepth);
        this.game = game;
    }

    public void play() {
        while (!game.isTerminal()) {
            game.printBoard();
            System.out.println();

            if (turn == Mark.X) {
                game.execute(getUserMove(), true);
                turn = Mark.O;
            } else {
                System.out.println("AI is thinking...");
                Square aiMove = minimaxSearch();
                if (aiMove != null) {
                    game.execute(aiMove, false);
                }
                turn = Mark.X;
            }
        }

        game.printBoard();
        announceWinner(game.utility());
    }

    private Square getUserMove() {
        Scanner scanner = new Scanner(System.in);
        int col = -1;

        while (true) {
            System.out.print("Your turn! Enter column (0-6): ");
            if (scanner.hasNextInt()) {
                col = scanner.nextInt();
                Square move = new Square(0, col);
                if (col >= 0 && col < 7 && game.getAllRemainingMoves().contains(move)) {
                    return move;
                }
            } else {
                scanner.next();
            }
            System.out.println("Invalid input. Try again.");
        }
    }

    private void announceWinner(int utility) {
        switch (utility) {
            case 1 -> System.out.println("\nPlayer (X) wins!");
            case -1 -> System.out.println("\nAI (O) wins!");
            default -> System.out.println("\nIt's a draw!");
        }
    }

    public static void main(String[] args) {
        ConnectFour game = new ConnectFour();
        int maxDepth = 6;
        ConnectFourRunner runner = new ConnectFourRunner(game, maxDepth);
        runner.play();
    }
}
