package core_algorithms;

import problems.Game;
import java.util.ArrayList;
import java.util.List;

public class AlphaBetaMinimax<A> {
    protected final Game<A> game;
    private final int maxDepth;

    public record ScoreMove<A>(int score, List<A> pathOfMoves) {}

    public AlphaBetaMinimax(Game<A> game, int maxDepth) {
        this.game = game;
        this.maxDepth = maxDepth;
    }

    public A minimaxSearch() {
        ScoreMove<A> result = max(Integer.MIN_VALUE, Integer.MAX_VALUE, 0);
        return result.pathOfMoves().isEmpty() ? null : result.pathOfMoves().get(0);
    }

    public ScoreMove<A> max(int alpha, int beta, int depth) {
        if (game.isTerminal() || depth == maxDepth) {
            return new ScoreMove<>(evaluate(), new ArrayList<>());
        }

        int bestScore = Integer.MIN_VALUE;
        List<A> bestPath = new ArrayList<>();

        for (A move : game.getAllRemainingMoves()) {
            game.execute(move, true);
            ScoreMove<A> result = min(alpha, beta, depth + 1);
            game.undo(move, true);

            if (result.score() > bestScore) {
                bestScore = result.score();
                bestPath = new ArrayList<>(result.pathOfMoves());
                bestPath.add(0, move);
            }

            alpha = Math.max(alpha, bestScore);
            if (beta <= alpha) break;
        }

        return new ScoreMove<>(bestScore, bestPath);
    }

    public ScoreMove<A> min(int alpha, int beta, int depth) {
        if (game.isTerminal() || depth == maxDepth) {
            return new ScoreMove<>(evaluate(), new ArrayList<>());
        }

        int bestScore = Integer.MAX_VALUE;
        List<A> bestPath = new ArrayList<>();

        for (A move : game.getAllRemainingMoves()) {
            game.execute(move, false);
            ScoreMove<A> result = max(alpha, beta, depth + 1);
            game.undo(move, false);

            if (result.score() < bestScore) {
                bestScore = result.score();
                bestPath = new ArrayList<>(result.pathOfMoves());
                bestPath.add(0, move);
            }

            beta = Math.min(beta, bestScore);
            if (beta <= alpha) break;
        }

        return new ScoreMove<>(bestScore, bestPath);
    }

    private int evaluate() {
        if (game.isTerminal()) return game.utility();
        return 0;
    }
}

