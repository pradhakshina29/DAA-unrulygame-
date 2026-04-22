public class Grid {

    public static final int SIZE = 6;
    private char[][] grid = new char[SIZE][SIZE];
    private boolean[][] fixed = new boolean[SIZE][SIZE];

    public Grid() {
        // Initialize empty board
        for (int i = 0; i < SIZE; i++)
            for (int j = 0; j < SIZE; j++)
                grid[i][j] = '.';

        // Lock pre-filled cells (original puzzle)
        lock(0, 1, 'W');
        lock(1, 0, 'B');
        lock(2, 2, 'W');
        lock(3, 1, 'B');
        lock(4, 0, 'W');
        lock(5, 2, 'B');
        lock(1, 4, 'B');
        lock(2, 5, 'B');
        lock(3, 4, 'W');
        lock(5, 5, 'W');
    }

    private void lock(int r, int c, char ch) {
        grid[r][c] = ch;
        fixed[r][c] = true;
    }

    public char[][] get() {
        return grid;
    }

    public boolean isFixed(int r, int c) {
        return fixed[r][c];
    }

    public boolean empty(int r, int c) {
        return grid[r][c] == '.';
    }

    public void put(int r, int c, char ch) {
        grid[r][c] = ch;
    }

    public int rowCount(int r, char ch) {
        int cnt = 0;
        for (int c = 0; c < SIZE; c++)
            if (grid[r][c] == ch) cnt++;
        return cnt;
    }

    public int colCount(int c, char ch) {
        int cnt = 0;
        for (int r = 0; r < SIZE; r++)
            if (grid[r][c] == ch) cnt++;
        return cnt;
    }

    public void setFixed(int r, int c, boolean value) {
        fixed[r][c] = value;
    }

    // Mark all non-empty cells as fixed (useful for bot or solver)
    public void markAllNonEmptyCellsFixed() {
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                if (grid[r][c] != '.') {
                    fixed[r][c] = true;
                }
            }
        }
    }

    // ✅ Deep copy of the grid (required for solver)
    public Grid copy() {
        Grid g = new Grid();

        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                g.grid[r][c] = this.grid[r][c];
                g.fixed[r][c] = this.fixed[r][c];
            }
        }

        return g;
    }
}