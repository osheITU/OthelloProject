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

    private UtilMoveDTO maxValue(GameState s, float a, float b, int d) {
        throw new UnsupportedOperationException("Unimplemented method");
    }

    private UtilMoveDTO minValue(GameState s, float a, float b, int d) {
        throw new UnsupportedOperationException("Unimplemented method");
    }

    private boolean isCutoff(GameState s, int d) {
        throw new UnsupportedOperationException("Unimplemented method");
    }

    private float eval(GameState s) {
        throw new UnsupportedOperationException("Unimplemented method");
    }

    private GameState result(GameState s, Position a) {
        throw new UnsupportedOperationException("Unimplemented method");
    }

}
