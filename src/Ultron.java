/**
 * OthelloAI-implementation.
 * @author Oliver Flinck Sheye
 * @version 24.3.2026
 */
public class Ultron implements IOthelloAI {
    
    private record UtilMoveDTO(float util, Position move) {}
    
    private static final float NEGINF = Float.NEGATIVE_INFINITY;
    private static final float POSINF = Float.POSITIVE_INFINITY;
    private static final String XPLRD = "States explored: %s\n";
    private static final int CUTOFFMS = 50;

    private long t0;
    private long statesExplored;

    public Ultron() {
        this.t0 = -1;
        this.statesExplored = -1;
    }

    @Override
    public Position decideMove(GameState s) {
        t0 = System.currentTimeMillis();
        statesExplored = 0;
        
        Position move =  switch (s.getPlayerInTurn()) {
            case 1 -> maxValue(s, NEGINF, POSINF, 0).move();
            case 2 -> minValue(s, NEGINF, POSINF, 0).move();
            default -> throw new IllegalStateException("Illegal player");
        };

        System.out.printf(XPLRD, Util.prettyLongToString(statesExplored));

        return move;
    }

    private UtilMoveDTO maxValue(GameState s, float α, float β, int d) {
        statesExplored++;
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
        statesExplored++;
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
        // TODO iterative deepening? quiesence states?
        boolean c1 = s.legalMoves().isEmpty();
        boolean c2 = s.isFinished();
        boolean c3 = System.currentTimeMillis() - t0 > CUTOFFMS;
        boolean c4 = d == 9;

        return c1 || c2 || c3 || c4;
    }

    private float eval(GameState s) {
        if (s.isFinished()) return 1;

        int eval = 
            40 * Eval.cornerScore(s) +
            10 * Eval.mobility(s) +
            10 * Eval.staticBoardHeuristic(s);
        
        return (s.getPlayerInTurn() == 1)? eval : -eval;
    }

    private static GameState result(GameState s, Position a) {
        int[][] board = s.getBoard();
        int player = s.getPlayerInTurn();

        GameState newState = new GameState(board, player);
        newState.insertToken(a);

        return newState;
    }

}
