package ex6;

public class TicTacToe {
    private static final int[][] WINNING_LINES = {
            {0, 1, 2}, {3, 4, 5}, {6, 7, 8},
            {0, 3, 6}, {1, 4, 7}, {2, 5, 8},
            {0, 4, 8}, {2, 4, 6}
    };

    public StringBuffer board;

    public TicTacToe(String s) {
        board = new StringBuffer(s);
    }

    public TicTacToe(String s, int position, char player) {
        this(s);
        board.setCharAt(position, player);
    }

    public int suggestMove(char player) {
        for (int i = 0; i < 9; i++) {
            if (isEmpty(i) && makeMove(i, player).winner() == player) {
                return i;
            }
        }
        for (int i = 0; i < 9; i++) {
            if (isEmpty(i)) {
                return i;
            }
        }
        return -1;
    }

    private boolean isEmpty(int position) {
        return board.charAt(position) == '-';
    }

    public TicTacToe makeMove(int i, char player) {
        return new TicTacToe(board.toString(), i, player);
    }

    public char winner() {
        for (int[] line : WINNING_LINES) {
            char first = board.charAt(line[0]);
            if (first != '-' && first == board.charAt(line[1]) && first == board.charAt(line[2])) {
                return first;
            }
        }
        return '-';
    }
}
