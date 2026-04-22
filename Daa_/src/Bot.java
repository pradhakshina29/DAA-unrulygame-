import java.util.*;

public class Bot {

    private CellGraph graph;

    public Bot(CellGraph graph) {
        this.graph = graph;
    }

    public void move(Grid g) {

        List<int[]> moves = new ArrayList<>();

        for (int r = 0; r < Grid.SIZE; r++) {
            for (int c = 0; c < Grid.SIZE; c++) {

                if (g.empty(r, c) && !g.isFixed(r, c)) {
                    moves.add(new int[]{r, c, score(g, r, c)});
                }
            }
        }

        mergeSortMoves(moves);

        for (int[] m : moves) {

            for (char col : new char[]{'B', 'W'}) {

                if (RuleCheck.valid(g, m[0], m[1], col)) {

                    g.put(m[0], m[1], col);

                    return; // place ONE move only
                }
            }
        }

        // ❌ removed solver fallback
        return;
    }

    private int score(Grid g, int r, int c) {

        int s = 0;

        if (graph.bfs(g, r, c, 'B') > 4) s++;
        if (graph.bfs(g, r, c, 'W') > 4) s++;

        if (g.rowCount(r, 'B') < Grid.SIZE / 2) s++;
        if (g.colCount(c, 'W') < Grid.SIZE / 2) s++;

        return s;
    }

    private void mergeSortMoves(List<int[]> a) {

        if (a.size() <= 1) return;

        int mid = a.size() / 2;

        List<int[]> left = new ArrayList<>(a.subList(0, mid));
        List<int[]> right = new ArrayList<>(a.subList(mid, a.size()));

        mergeSortMoves(left);
        mergeSortMoves(right);

        mergeInto(a, left, right);
    }

    private void mergeInto(List<int[]> a, List<int[]> L, List<int[]> R) {

        int i = 0, j = 0, k = 0;

        while (i < L.size() && j < R.size()) {

            if (L.get(i)[2] <= R.get(j)[2])
                a.set(k++, L.get(i++));
            else
                a.set(k++, R.get(j++));
        }

        while (i < L.size()) a.set(k++, L.get(i++));
        while (j < R.size()) a.set(k++, R.get(j++));
    }

    public boolean canMove(Grid g) {

        for (int r = 0; r < Grid.SIZE; r++) {
            for (int c = 0; c < Grid.SIZE; c++) {

                if (g.empty(r, c) && !g.isFixed(r, c)) {

                    if (RuleCheck.valid(g, r, c, 'B') ||
                        RuleCheck.valid(g, r, c, 'W')) {
                        return true;
                    }
                }
            }
        }

        return false;
    }
}