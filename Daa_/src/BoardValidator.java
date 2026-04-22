import java.util.*;

public class BoardValidator {

    private static Boolean[][] rowCache;
    private static Boolean[][] colCache;

    // Full board validation (used after game ends or for final validation)
    public static boolean validate(Grid g) {
        int n = Grid.SIZE;
        rowCache = new Boolean[n][n / 2 + 1];
        colCache = new Boolean[n][n / 2 + 1];
        return validateRows(g, 0, n - 1);
    }

    private static boolean validateRows(Grid g, int start, int end) {
        if (start == end) return checkRowBalance(g, start);

        int mid = (start + end) / 2;
        boolean upper = validateRows(g, start, mid);
        boolean lower = validateRows(g, mid + 1, end);
        return upper && lower;
    }

    private static boolean checkRowBalance(Grid g, int r) {
        int b = 0, w = 0;
        char[][] board = g.get();

        for (int c = 0; c < Grid.SIZE; c++) {
            if (board[r][c] == 'B') b++;
            if (board[r][c] == 'W') w++;
        }

        if (rowCache[r][b] != null) return rowCache[r][b];

        boolean valid = (b <= Grid.SIZE / 2 && w <= Grid.SIZE / 2);
        rowCache[r][b] = valid;

        // Column DP cache
        for (int c = 0; c < Grid.SIZE; c++) {
            int bc = g.colCount(c, 'B');
            int wc = g.colCount(c, 'W');
            if (colCache[c][bc] == null)
                colCache[c][bc] = (bc <= Grid.SIZE / 2 && wc <= Grid.SIZE / 2);
        }

        return valid;
    }

    // ✅ NEW: Partial board validation for solver recursion
    // Checks only the "no triple" and row/column count limits for cells filled so far
    public static boolean validatePartial(Grid g) {
        char[][] board = g.get();

        for (int r = 0; r < Grid.SIZE; r++) {
            int bRow = 0, wRow = 0;

            for (int c = 0; c < Grid.SIZE; c++) {
                char ch = board[r][c];

                if (ch == 'B') bRow++;
                if (ch == 'W') wRow++;

                // Check no triple horizontally
                if (c >= 2 && ch != '.' &&
                    board[r][c] == board[r][c - 1] && board[r][c] == board[r][c - 2]) {
                    return false;
                }

                // Check no triple vertically
                if (r >= 2 && ch != '.' &&
                    board[r][c] == board[r - 1][c] && board[r][c] == board[r - 2][c]) {
                    return false;
                }

                // Row/column cannot exceed half size
                if (bRow > Grid.SIZE / 2 || wRow > Grid.SIZE / 2) return false;
                if (g.colCount(c, 'B') > Grid.SIZE / 2 || g.colCount(c, 'W') > Grid.SIZE / 2) return false;
            }
        }
        return true;
    }
}