import java.util.HashMap;

public class AIPlayer {

    HashMap<String, Integer> memo = new HashMap<>();

    public int minimax(GameLogic game, boolean isMax) {
        String key = boardToString(game.board);
        if (memo.containsKey(key)) return memo.get(key);

        if (game.checkWin('O')) return 1;
        if (game.checkWin('X')) return -1;
        if (game.isFull()) return 0;

        int best = isMax ? Integer.MIN_VALUE : Integer.MAX_VALUE;

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {

                if (game.board[i][j] == ' ') {
                    game.board[i][j] = isMax ? 'O' : 'X';

                    int score = minimax(game, !isMax);

                    game.board[i][j] = ' ';

                    if (isMax)
                        best = Math.max(best, score);
                    else
                        best = Math.min(best, score);
                }
            }
        }

        memo.put(key, best);
        return best;
    }

    public int[] bestMove(GameLogic game) {
        int bestScore = Integer.MIN_VALUE;
        int[] move = new int[2];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {

                if (game.board[i][j] == ' ') {
                    game.board[i][j] = 'O';

                    int score = minimax(game, false);

                    game.board[i][j] = ' ';

                    if (score > bestScore) {
                        bestScore = score;
                        move[0] = i;
                        move[1] = j;
                    }
                }
            }
        }
        return move;
    }

    private String boardToString(char[][] b) {
        String s = "";
        for (char[] row : b)
            for (char c : row)
                s += c;
        return s;
    }
}