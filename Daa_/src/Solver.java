import java.util.*;

public class Solver {

    private Grid grid;

    // Memoization cache to avoid recomputation
    private static Map<String, Boolean> dpCache = new HashMap<>();

    public Solver(Grid g) {
        this.grid = g;
    }

    // Serialize the current board into a string for DP/memoization
    private String serialize() {
        StringBuilder sb = new StringBuilder();
        char[][] b = grid.get();

        for (int r = 0; r < Grid.SIZE; r++) {
            for (int c = 0; c < Grid.SIZE; c++) {
                sb.append(b[r][c]);
            }
        }

        return sb.toString();
    }

    // Solve the board recursively
    public boolean solve() {
        String state = serialize();

        if (dpCache.containsKey(state))
            return dpCache.get(state);

        for (int r = 0; r < Grid.SIZE; r++) {
            for (int c = 0; c < Grid.SIZE; c++) {

                // Only fill cells that are empty and not fixed
                if (grid.empty(r, c) && !grid.isFixed(r, c)) {

                    for (char color : new char[]{'B', 'W'}) {

                        if (RuleCheck.valid(grid, r, c, color)) {

                            grid.put(r, c, color);

                            if (solve()) {
                                dpCache.put(serialize(), true); // store solved state
                                return true;
                            }

                            // Backtrack
                            grid.put(r, c, '.');
                        }
                    }

                    // No valid color for this cell
                    dpCache.put(state, false);
                    return false;
                }
            }
        }

        // If all cells filled, check the final board validity
        boolean valid = BoardValidator.validate(grid);
        dpCache.put(state, valid);
        return valid;
    }

    // Clear DP cache (call before solving a new board)
    public static void clearDP() {
        dpCache.clear();
    }
}