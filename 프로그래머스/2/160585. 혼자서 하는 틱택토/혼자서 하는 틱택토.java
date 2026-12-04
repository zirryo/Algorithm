class Solution {
    public int solution(String[] board) {
        int oCount = 0;
        int xCount = 0;

        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                char cell = board[r].charAt(c);
                if (cell == 'O') {
                    oCount++;
                } else if (cell == 'X') {
                    xCount++;
                }
            }
        }

        if (oCount < xCount || oCount > xCount + 1) {
            return 0;
        }

        boolean oWin = hasWon(board, 'O');
        boolean xWin = hasWon(board, 'X');

        if (oWin && xWin) {
            return 0;
        }
        if (oWin && oCount != xCount + 1) {
            return 0;
        }
        if (xWin && oCount != xCount) {
            return 0;
        }

        return 1;
    }

    private boolean hasWon(String[] board, char player) {
        for (int i = 0; i < 3; i++) {
            if (board[i].charAt(0) == player && 
                board[i].charAt(1) == player && board[i].charAt(2) == player) {
                return true;
            }
            if (board[0].charAt(i) == player && 
                board[1].charAt(i) == player && board[2].charAt(i) == player) {
                return true;
            }
        }

        if (board[0].charAt(0) == player && 
            board[1].charAt(1) == player && board[2].charAt(2) == player) {
            return true;
        }
        if (board[0].charAt(2) == player && 
            board[1].charAt(1) == player && board[2].charAt(0) == player) {
            return true;
        }

        return false;
    }
}