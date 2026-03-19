/**
 * OthelloAI-implementation.
 * @author Oliver Flinck Sheye
 * @version 18.3.2026
 */
public class Ultron implements IOthelloAI {

    private static final float NEGINF = Float.NEGATIVE_INFINITY;
    private static final float POSINF = Float.POSITIVE_INFINITY;

    private record UtilMoveDTO(float util, Position move) {}

    @Override
    public Position decideMove(GameState s) {
        int player = s.getPlayerInTurn();

        return switch (player) {
            case 1 -> maxValue(s, NEGINF, POSINF, 0).move();
            case 2 -> minValue(s, NEGINF, POSINF, 0).move();
            default -> throw new IllegalStateException("Player should be 1 or 2, is " + player);
        };
    }

    private UtilMoveDTO maxValue(GameState s, float α, float β, int d) {
        if (isCutoff(s, d)) return new UtilMoveDTO(eval(s), null);

        float v = NEGINF;
        Position move = null;
        for (Position a : s.legalMoves()) {
            float v2 = minValue(result(s, a), α, β, d+1).util();
            if (v2 > v) {
                v = v2;
                move = a;
                α = Math.max(α, v);
            }
            if (v >= β) break; // Beta-pruning
        }

        return new UtilMoveDTO(v, move);
    }

    private UtilMoveDTO minValue(GameState s, float α, float β, int d) {
        if (isCutoff(s, d)) return new UtilMoveDTO(eval(s), null);
        
        float v = POSINF;
        Position move = null;
        for (Position a : s.legalMoves()) {
            float v2 = maxValue(result(s, a), α, β, d+1).util();
            if (v2 < v) {
                v = v2;
                move = a;
                β = Math.min(β, v);
            }
            if (v <= α) break; // Alpha-pruning
        }

        return new UtilMoveDTO(v, move);
    }

    private boolean isCutoff(GameState s, int d) {
        throw new UnsupportedOperationException("Unimplemented method");
    }

    private float eval(GameState s) {
        throw new UnsupportedOperationException("Unimplemented method");
    }

    private static GameState result(GameState s, Position a) {
        int[][] board = s.getBoard();
        int player = s.getPlayerInTurn();

        GameState newState = new GameState(board, player);
        newState.insertToken(a);

        return newState;
    }

}
