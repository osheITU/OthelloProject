public abstract class Eval {

    public static int disksOnBoard(GameState s) {
        int c = 0;

        for (int[] col : s.getBoard())
            for (int v : col)
                if (v != 0) c++;
        
        return c;
    }

    @Deprecated
    public static float phase(GameState s) {
        return disksOnBoard(s) / 64f;
    }

    public static int mobility(GameState s) {
        int mobilityPlayer = s.legalMoves().size();
        s.changePlayer();
        int mobilityOpponent = s.legalMoves().size();
        s.changePlayer();

        return 100 * (mobilityPlayer - mobilityOpponent) / (mobilityPlayer + mobilityOpponent + 1);
    }

    public static int cornerScore(GameState s) {
        return cornerOwnership(s);
    }

    private static int cornerOwnership(GameState s) {
        int black = 0;
        int white = 0;

        int[][] b = s.getBoard();
        int sz = b.length - 1;

        int[] corners = new int[] {
            b[0][0], b[sz][0], b[0][sz], b[sz][sz]
        };

        for (int c : corners) {
            if (c == 1) black++;
            if (c == 2) white++;
        }

        return (s.getPlayerInTurn() == 1) ?
            25 * (black - white) :
            25 * (white - black);
    }
    
    @Deprecated
    @SuppressWarnings("unused")
    private static int cornerAdjacency(GameState s) {
        int black = 0;
        int white = 0;

        int[][] b = s.getBoard();
        int sz = b.length - 1;

        int[] xSquares = new int[] {
            b[1][1], b[sz][1], b[1][sz], b[sz][sz]
        };
        int[] cSquares = new int[] {
            b[1][0], b[sz-1][0], b[0][1], b[sz][1],
            b[0][sz-1], b[sz][sz-1], b[1][sz], b[sz-1][sz]
        };

        return 0;
    }

    public static int staticBoardHeuristic(GameState s) {
        int[][] b = s.getBoard();
        int sz = b.length;

        if (sz != 8) return 0; // Only use positional weight matrix if boardsize is 8

        int[][] pwm = {
            {100, -20, 10,  5,  5, 10, -20, 100},
            {-20, -50, -2, -2, -2, -2, -50, -20},
            { 10,  -2, -1, -1, -1, -1,  -2,  10},
            {  5,  -2, -1, -1, -1, -1,  -2,   5},
            {  5,  -2, -1, -1, -1, -1,  -2,   5},
            { 10,  -2, -1, -1, -1, -1,  -2,  10},
            {-20, -50, -2, -2, -2, -2, -50, -20},
            {100, -20, 10,  5,  5, 10, -20, 100}
        };

        int p = s.getPlayerInTurn();
        int c = 0;

        for (int x = 0; x < sz; x++)
            for (int y = 0; y < sz; y++)
                if (b[x][y] == p) c += pwm[x][y];

        return c;
    }
}
