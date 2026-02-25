public class RuleCheck {

    // Checks whether placing a color at (r, c) is a valid move
    // A move is valid only if it satisfies all Unruly rules
    public static boolean valid(Grid g, int r, int c, char col) {

        // Move is valid only if:
        // 1. It does not create three consecutive same-colored cells
        // 2. It keeps the row and column balanced
        return noTriple(g, r, c, col) && balanced(g, r, c, col);
    }

    // Rule 1: No three consecutive cells of the same color
    static boolean noTriple(Grid g, int r, int c, char col) {

        // Get the grid to check rows and columns
        char[][] b = g.get();

        // Store the original value of the cell
        char temp = b[r][c];

        // Temporarily place the color to simulate the move
        b[r][c] = col;

        // Check row and column for three consecutive same colors
        for(int i = 0; i < Grid.SIZE - 2; i++) {

            // Check horizontally in the same row
            if(b[r][i] == col && b[r][i + 1] == col && b[r][i + 2] == col) {
                // Restore original value before returning
                b[r][c] = temp;
                return false;
            }

            // Check vertically in the same column
            if(b[i][c] == col && b[i + 1][c] == col && b[i + 2][c] == col) {
                // Restore original value before returning
                b[r][c] = temp;
                return false;
            }
        }

        // Restore the original value after simulation
        b[r][c] = temp;

        // No triple found, move is valid for this rule
        return true;
    }

    // Rule 2: Row and column must have balanced number of colors
    static boolean balanced(Grid g, int r, int c, char col) {

        // Count how many times the color appears in the row and column
        // It must be less than half of the grid size
        return g.rowCount(r, col) < Grid.SIZE / 2 &&
               g.colCount(c, col) < Grid.SIZE / 2;
    }
}