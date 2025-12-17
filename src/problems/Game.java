package problems;

import java.util.List;

public interface Game<A> {

    List<A> getAllRemainingMoves();

    int utility();

    boolean isTerminal();

    void execute(A move, boolean isMax);


    void undo(A move, boolean isMax);

    boolean markedSquare(Square square);
}
