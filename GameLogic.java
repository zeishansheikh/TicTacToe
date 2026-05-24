public class GameLogic {
    char[][] board = new char[3][3];

    public GameLogic() {
        resetBoard();
    }

    public void resetBoard() {
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                board[i][j] = ' ';
    }

    public boolean isMoveValid(int r, int c) {
        return board[r][c] == ' ';
    }

    public void makeMove(int r, int c, char player) {
        board[r][c] = player;
    }

    public boolean checkWin(char p) {
        for (int i = 0; i < 3; i++) {
            if (board[i][0] == p && board[i][1] == p && board[i][2] == p) return true;
            if (board[0][i] == p && board[1][i] == p && board[2][i] == p) return true;
        }
        if (board[0][0] == p && board[1][1] == p && board[2][2] == p) return true;
        if (board[0][2] == p && board[1][1] == p && board[2][0] == p) return true;

        return false;
    }

    public boolean isFull() {
        for (char[] row : board)
            for (char c : row)
                if (c == ' ') return false;
        return true;
    }
}