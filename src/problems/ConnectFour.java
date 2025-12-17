package problems;

import java.util.*;

/**
 * Represents a Connect Four game.
 *
 * - 'X' is the MAX player (human)
 * - 'O' is the MIN player (AI)
 */
public class ConnectFour implements Game<Square> {

    private static final int ROWS = 6;
    private static final int COLS = 7;
    private final Map<Square, Mark> board;

    public ConnectFour() {
        this.board = new HashMap<>();
    }

    @Override
    public List<Square> getAllRemainingMoves() {
        List<Square> result = new ArrayList<>();
        for (int col = 0; col < COLS; col++) {
            Square top = new Square(0, col);
            if (!board.containsKey(top)) {
                result.add(top);
            }
        }
        return result;
    }

    @Override
    public int utility() {
        for (int row = 0; row < ROWS; row++) {
            for (int col = 0; col < COLS; col++) {
                Square square = new Square(row, col);
                if (!board.containsKey(square)) continue;
                Mark mark = board.get(square);
                if (checkDirection(row, col, 1, 0, mark) ||
                        checkDirection(row, col, 0, 1, mark) ||
                        checkDirection(row, col, 1, 1, mark) ||
                        checkDirection(row, col, 1, -1, mark))
                {
                    return mark == Mark.X ? 1 : -1;
                }
            }
        }
        return 0;
    }

    private boolean checkDirection(int row, int col, int dRow, int dCol, Mark mark) {
        for (int i = 0; i < 4; i++) {
            int r = row + i * dRow;
            int c = col + i * dCol;
            Square current = new Square(r, c);
            if (r < 0 || r >= ROWS || c < 0 || c >= COLS || board.get(current) != mark) {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean isTerminal() {
        return utility() != 0 || getAllRemainingMoves().isEmpty();
    }

    @Override
    public void execute(Square move, boolean isMax) {
        Mark mark = isMax ? Mark.X : Mark.O;
        for (int row = ROWS - 1; row >= 0; row--) {
            Square candidate = new Square(row, move.column());
            if (!board.containsKey(candidate)) {
                board.put(candidate, mark);
                break;
            }
        }
    }

    @Override
    public void undo(Square move, boolean isMax) {
        for (int row = 0; row < ROWS; row++) {
            Square candidate = new Square(row, move.column());
            if (board.containsKey(candidate)) {
                board.remove(candidate);
                break;
            }
        }
    }

    @Override
    public boolean markedSquare(Square square) {
        return board.containsKey(square);
    }

    public void printBoard() {
        String RESET = "\u001B[0m";
        String RED = "\u001B[31m";
        String CYAN = "\u001B[36m";

        System.out.print("   ");
        for (int col = 0; col < COLS; col++) {
            System.out.print(" " + col + "  ");
        }
        System.out.println();

        for (int row = 0; row < ROWS; row++) {
            System.out.print("   ");
            for (int col = 0; col < COLS; col++) {
                Square square = new Square(row, col);
                if (board.containsKey(square)) {
                    Mark mark = board.get(square);
                    String colored = mark == Mark.X ? RED + mark + RESET : CYAN + mark + RESET;
                    System.out.print(" " + colored + " ");
                } else {
                    System.out.print("   ");
                }
                if (col < COLS - 1) {
                    System.out.print("|");
                }
            }
            System.out.println();

            if (row < ROWS - 1) {
                System.out.print("   ");
                for (int col = 0; col < COLS; col++) {
                    System.out.print("---");
                    if (col < COLS - 1) {
                        System.out.print("+");
                    }
                }
                System.out.println();
            }
        }
    }
}
