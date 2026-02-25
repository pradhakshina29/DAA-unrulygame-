import java.util.*;
//his class implements a game-playing bot. It evaluates all possible valid moves on the board, assigns each move a heuristic score, sorts the moves using a Divide and Conquer algorithm (Merge Sort), and then greedily selects the best valid move.”
public class Bot {

    private CellGraph graph;
//CellGraph is a helper structure.
    //Used to analyze the board using graph algorithms like BFS.
    public Bot(CellGraph graph){
        this.graph = graph;
    }
//Constructor

//Stores the graph object for later use.

// Concept used: Object-Oriented Programming (constructor, encapsulation)
    public void move(Grid g){
        List<int[]> moves = new ArrayList<>(); // {row, col, score}
//why array list 
        // collect candidate moves
        for(int r = 0; r < Grid.SIZE; r++)
            for(int c = 0; c < Grid.SIZE; c++)
                if(g.empty(r,c) && !g.isFixed(r,c))
                    moves.add(new int[]{r,c,score(g,r,c)});
        /*Each move is stored as:

row index

column index

heuristic score*/

        // D&C sorting — Merge Sort
        mergeSortMoves(moves);

        // greedy pick after sorting
        for(int[] m : moves){
            if(RuleCheck.valid(g,m[0],m[1],'B')){
                g.put(m[0],m[1],'B');
                return;
            }
            if(RuleCheck.valid(g,m[0],m[1],'W')){
                g.put(m[0],m[1],'W');
                return;
            }
        }
    }

    // ---------- Heuristic score ----------
    private int score(Grid g,int r,int c){
        int s = 0;

        if(graph.bfs(g,r,c,'B') > 4) s++;
        if(graph.bfs(g,r,c,'W') > 4) s++;

        // small improvement bonus (logic upgrade)
        if(g.rowCount(r,'B') < Grid.SIZE/2) s++;
        if(g.colCount(c,'W') < Grid.SIZE/2) s++;

        return s;
    }

    // =====================================================
    //  Divide & Conquer — Merge Sort for move list
    // Sorts by score (index 2 of int[])
    // =====================================================

    private void mergeSortMoves(List<int[]> a){
        if(a.size() <= 1) return;

        int mid = a.size() / 2;

        List<int[]> left = new ArrayList<>(a.subList(0, mid));
        List<int[]> right = new ArrayList<>(a.subList(mid, a.size()));

        mergeSortMoves(left);
        mergeSortMoves(right);

        mergeInto(a, left, right);
    }

    private void mergeInto(List<int[]> a, List<int[]> L, List<int[]> R){
        int i = 0, j = 0, k = 0;

        while(i < L.size() && j < R.size()){
            if(L.get(i)[2] <= R.get(j)[2]) {
                a.set(k++, L.get(i++));
            } else {
                a.set(k++, R.get(j++));
            }
        }

        while(i < L.size())
            a.set(k++, L.get(i++));

        while(j < R.size())
            a.set(k++, R.get(j++));
    }

    // ---------- Can bot move ----------
    public boolean canMove(Grid g){
        for(int r=0;r<Grid.SIZE;r++)
            for(int c=0;c<Grid.SIZE;c++)
                if(g.empty(r,c) && !g.isFixed(r,c))
                    if(RuleCheck.valid(g,r,c,'B') ||
                       RuleCheck.valid(g,r,c,'W'))
                        return true;
        return false;
    }
}