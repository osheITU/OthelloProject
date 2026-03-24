import java.util.List;
import java.util.Random;

public class Randy implements IOthelloAI {

    @Override
    public Position decideMove(GameState s) {
        List<Position> schmooves = s.legalMoves();
        int sz = schmooves.size();
        int idx = new Random().nextInt(sz);
        return schmooves.get(idx);
    }
    
}
