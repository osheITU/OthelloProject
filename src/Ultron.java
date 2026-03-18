/**
 * OthelloAI-implementation.
 * @author Oliver Flinck Sheye
 * @version 18.3.2026
 */
public class Ultron implements IOthelloAI {

    private record UtilMoveDTO(float util, Position move) {}

    @Override
    public Position decideMove(GameState s) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'decideMove'");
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

}
